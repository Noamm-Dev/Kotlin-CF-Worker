# Kotlin Cloudflare Worker Template

A minimal, robust template for deploying Cloudflare Workers written in Kotlin/JS. This template supports full interoperability with Cloudflare's runtime, including WebSockets and Durable Objects!

## Features

- **Kotlin/JS setup:** Pre-configured with Gradle to compile Kotlin to JavaScript ES modules.
- **Durable Objects:** Includes an example `MyDurableObject` that works as a persistent cache.
- **WebSockets:** The example Durable Object handles WebSocket upgrades, messaging, and broadcasting.
- **Wrangler integration:** Pre-configured `wrangler.toml` and an `index.js` shim so you can deploy instantly.

## Getting Started

### Prerequisites

- [Node.js](https://nodejs.org/en/) & npm
- [Java Development Kit (JDK)](https://adoptium.net/) (version 11 or higher)
- [Wrangler CLI](https://developers.cloudflare.com/workers/wrangler/install-and-update/) installed (`npm install -g wrangler` or use `npx wrangler`)

### Building

You can compile your Kotlin code into JavaScript using the Gradle wrapper:

```bash
./gradlew build
```

This generates a Webpack bundle in `build/dist/js/productionExecutable/worker.js`. 

### Local Development

Run Wrangler in development mode to test your worker locally:

```bash
npx wrangler dev
```

You can then visit `http://localhost:8787/do/` to see the Durable Object counter, or connect a WebSocket to `ws://localhost:8787/do/websocket`.

### Deployment

To deploy your worker to Cloudflare's edge network:

```bash
npx wrangler deploy
```

## Structure

- `src/main/kotlin/cloudflare/Cloudflare.kt`: External interfaces for Cloudflare JS APIs.
- `src/main/kotlin/cloudflare/MyDurableObject.kt`: Implementation of the Durable Object persistent cache and WebSocket broadcaster.
- `src/main/kotlin/cloudflare/WorkerHandler.kt`: The main request router.
- `src/index.js`: The JavaScript shim that Wrangler uses to export the Kotlin/JS generated classes.
- `build.gradle.kts`: Gradle configuration for building the Kotlin/JS project.
- `wrangler.toml`: Cloudflare Worker configuration, defining entrypoints and bindings.
