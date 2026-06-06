package cloudflare

import kotlin.js.Promise

@JsExport
@OptIn(ExperimentalJsExport::class)
object WorkerHandler {
    @Suppress("unused", "UNCHECKED_CAST_TO_EXTERNAL_INTERFACE")
    fun fetch(request: Request, env: Env, ctx: dynamic): Promise<Response> {
        val url = request.url
        if (url.contains("/do/")) {
            val id = env.MY_DURABLE_OBJECT.idFromName("global-room")
            val stub = env.MY_DURABLE_OBJECT.get(id)
            return stub.fetch(request)
        }

        return Promise.resolve(JsResponse("Hello! Visit /do/ to hit the Durable Object, or /do/websocket for the WS.") as Response)
    }
}