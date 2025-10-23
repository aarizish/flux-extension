# 📘 Flux Extension - Usage Guide

Welcome to the **Flux Extension** for App Inventor and its compatible distros (Niotron, Kodular, etc.). This guide walks you through how to configure and use Flux to make dynamic API requests, especially from **RapidAPI**, using only blocks.

## ⚙️ Getting Started

### 1. Importing the Extension
- Download the compiled `.aix` from the [Releases](https://github.com/your-username/flux-extension/releases) section.
- In your App Inventor project:
  - Click **Extensions > Import extension (.aix)**.
  - Upload the file and drag the component into your workspace.

## 🧩 Available Blocks & How to Use Them

### 🔑 `SetApiKey(text key)`
Sets your API key (e.g., a **RapidAPI** key).

```plaintext
SetApiKey("your-rapidapi-key-here")
````

---

### 🌐 `SetApiUrl(text url)`

Defines the full API endpoint.

```plaintext
SetApiUrl("https://example.p.rapidapi.com/search")
```

---

### 🧾 `SetHeaders(text jsonHeaders)`

Sets custom request headers as a JSON string.

```plaintext
SetHeaders("{\"x-rapidapi-host\": \"example.p.rapidapi.com\"}")
```

---

### 📌 `SetParameters(text paramString)`

Sets query parameters as a string.

```plaintext
SetParameters("query=cat&limit=5")
```

---

### 🚀 `MakeApiCall()`

Sends the GET or POST request with the current configuration.

> Make sure you call `SetApiKey`, `SetApiUrl`, and any headers/parameters *before* this.

---

### 🟢 `GotResponse(responseJson)`

Event triggered when the API returns a successful response. Returns the raw JSON response as a string.

---

### 🔴 `Error(errorMessage)`

Event triggered when the request fails or encounters an issue. Provides a helpful error message for debugging.

---

## 🧪 Example: Using RapidAPI's Joke API

```plaintext
SetApiKey("your-rapidapi-key")

SetApiUrl("https://facts-by-api-ninjas.p.rapidapi.com/v1/facts")

SetHeaders("{\"x-rapidapi-host\": \"facts-by-api-ninjas.p.rapidapi.com\"}")

SetParameters("")  // No query params needed in this case

MakeApiCall()
```

Once the request succeeds, the `GotResponse` event will return a JSON array of random facts. Use `Web.JsonTextDecode` or a similar block to parse the response and display the data in your app.

---

## ✅ Best Practices

* Always check if the API requires **GET** or **POST** and configure accordingly (support for POST with JSON body is coming).
* Use `Web_JsonTextDecode` or similar blocks to extract values from the JSON response.
* Keep your API keys **secure** and avoid hardcoding them in shared apps.
* Test your request using the [Flux Companion App](https://github.com/your-org/flux-companion) before adding it to production apps.

---

## ⚠️ Ethical Use Disclaimer

> 🚨 **Strict Usage Policy**
>
> Flux is developed **strictly for halal, ethical, moral, and legal purposes only**.
>
> By using this tool, you agree **not to** use it in any context that supports or promotes:
>
> * Nudity or pornography
> * Gambling or betting
> * Alcohol or intoxicants
> * Hate, harassment, or exploitation
> * Illegal or deceptive content
> * Any use that violates local or international law

This extension is made in the spirit of benefit, creativity, and learning, not harm or vice. Let its use reflect that intention.

---

## 📎 Resources

* 📚 [Full Docs](https://flux.aarizish.in)
* 🛠 [Developer Guide](contribution.md)
* 💬 [Community & Issues](https://github.com/your-org/flux-extension/issues)

---

**Start building smarter, safer, and more responsible apps with Flux.**