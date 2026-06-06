package cloudflare

import kotlin.js.Promise

external interface Request {
    val url: String
    val method: String
    fun text(): Promise<String>
}

external interface Response {
    val status: Int
    val webSocket: WebSocket?
}

external interface ResponseInit {
    var status: Int?
    var statusText: String?
    var headers: dynamic
    var webSocket: WebSocket?
}

@JsName("Response")
external class JsResponse(body: dynamic, init: ResponseInit? = definedExternally) : Response {
    override val status: Int
    override val webSocket: WebSocket?
}

external interface WebSocket {
    fun accept()
    fun addEventListener(type: String, listener: (dynamic) -> Unit)
    fun send(message: String)
    fun close(code: Int = definedExternally, reason: String = definedExternally)
}

external interface DurableObjectId {
    override fun toString(): String
}

external interface DurableObjectStub {
    fun fetch(request: Request): Promise<Response>
    fun fetch(url: String): Promise<Response>
}

external interface DurableObjectNamespace {
    fun newUniqueId(options: dynamic = definedExternally): DurableObjectId
    fun idFromName(name: String): DurableObjectId
    fun idFromString(id: String): DurableObjectId
    fun get(id: DurableObjectId): DurableObjectStub
}

external interface DurableObjectState {
    val id: DurableObjectId
    val storage: DurableObjectStorage
    fun acceptWebSocket(ws: WebSocket, tags: Array<String> = definedExternally)
    fun getWebSockets(tag: String = definedExternally): Array<WebSocket>
}

external interface DurableObjectStorage {
    fun get(key: String): Promise<dynamic>
    fun put(key: String, value: dynamic): Promise<Unit>
    fun delete(key: String): Promise<Boolean>
    fun deleteAll(): Promise<Unit>
}

external interface Env {
    val MY_DURABLE_OBJECT: DurableObjectNamespace
}
