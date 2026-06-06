package cloudflare

import kotlin.js.Promise

@JsExport
@OptIn(ExperimentalJsExport::class)
class MyDurableObject(private val state: DurableObjectState, private val env: Env) {
    @Suppress("UNCHECKED_CAST_TO_EXTERNAL_INTERFACE", "unused")
    fun fetch(request: Request): Promise<Response> {
        val url = request.url
        if (url.endsWith("/websocket")) {
            val pair = js("new WebSocketPair()")
            val client = pair[0]
            val server = pair[1]

            state.acceptWebSocket(server)

            val responseInit = js("{}")
            responseInit.status = 101
            responseInit.webSocket = client
            return Promise.resolve(JsResponse(null, responseInit) as Response)
        }

        val p: dynamic = state.storage.get("count")
        return p.then { countObj: dynamic ->
            val count = if (countObj != undefined && countObj != null) countObj as Int else 0
            val newCount = count + 1
            val putPromise: dynamic = state.storage.put("count", newCount)
            putPromise.then {
                JsResponse("Durable Object Count: $newCount")
            }
        }.unsafeCast<Promise<Response>>()
    }

    fun webSocketMessage(ws: WebSocket, message: String) {
        ws.send("Echo from DO: $message")
        
        // Broadcast to all other websockets
        val sockets = state.getWebSockets()
        for (i in sockets.indices) {
            val socket = sockets[i]
            if (socket != ws) {
                socket.send("Broadcast: $message")
            }
        }
    }

    fun webSocketClose(ws: WebSocket, code: Int, reason: String, wasClean: Boolean) {
        ws.close()
    }
}
