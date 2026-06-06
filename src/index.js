// noinspection JSUnusedGlobalSymbols

import { cloudflare } from '../build/dist/js/productionExecutable/worker.js';

export default {
    fetch(request, env, ctx) {
        return cloudflare.WorkerHandler.fetch(request, env, ctx);
    }
};

export class MyDurableObject {
    constructor(state, env) {
        this.impl = new cloudflare.MyDurableObject(state, env);
    }

    fetch(request) {
        return this.impl.fetch(request);
    }

    webSocketMessage(ws, message) {
        if (this.impl.webSocketMessage) {
            this.impl.webSocketMessage(ws, message);
        }
    }

    webSocketClose(ws, code, reason, wasClean) {
        if (this.impl.webSocketClose) {
            this.impl.webSocketClose(ws, code, reason, wasClean);
        }
    }

    webSocketError(ws, error) {
        if (this.impl.webSocketError) {
            this.impl.webSocketError(ws, error);
        }
    }
}
