# Flux Extension for App Inventor

**Flux** is a powerful, lightweight App Inventor extension designed to simplify making API requests, especially with RapidAPI and other RESTful services. It enables App Inventor developers to dynamically specify API keys, custom headers, parameters, and get JSON responses asynchronously, all without writing complex code.

## Features

* Universal API client supporting any REST endpoint
* Dynamic setting of API Key, URL, headers (JSON format), and parameters (query string)
* Supports GET and POST requests (with JSON payload)
* Asynchronous calls with success and error callbacks
* Optimized for use with **RapidAPI** and similar API marketplaces

## Installation

1. Download the latest release `.aix` file from the [Releases](https://github.com/your-username/flux-extension/releases) page.
2. Open your App Inventor project.
3. Import the extension via the **Extensions** menu.
4. Drag and drop the **Flux** extension into your project.

## Usage

1. **SetApiKey** - Set your API key (e.g., RapidAPI key).
2. **SetApiUrl** - Provide the full API endpoint URL.
3. **SetHeaders** - Pass any custom headers as a JSON string (e.g., `{"x-rapidapi-host": "example.p.rapidapi.com"}`).
4. **SetParameters** - Define URL query parameters as a string (`param1=value1&param2=value2`).
5. **MakeApiCall** - Executes the API request.
6. **GotResponse** - Event triggered on successful response, returning JSON string.
7. **Error** - Event triggered on failure with descriptive error message.

For detailed instructions and code examples, check the [docs/usage.md](docs/usage.md).

Thanks for the context! Since you're using **Niotron IDE** and want to encourage users to import the project and build directly in that environment (without external tools like Gradle/Maven), here’s an updated **Development** section for your `README.md`, tailored to the **Niotron IDE workflow**:

## Development

The **Flux** extension is developed using:

* [Niotron IDE](https://ide.niotron.com/ide) – a powerful browser-based IDE for creating App Inventor extensions
* [OkHttp](https://square.github.io/okhttp/) – for HTTP networking
* [org.json](https://github.com/stleary/JSON-java) – for JSON parsing

### Building from Source (Using Niotron IDE)

You can modify or extend the Flux extension directly in the cloud-based **Niotron IDE**.

#### 🛠 Steps:

1. **Clone or Download** this repository as a ZIP.
   *(Or click “Code > Download ZIP”)*
2. Go to [Niotron IDE](https://ide.niotron.com/ide) and log in.
3. Choose **Import Project**, then upload the cloned/extracted project folder.
4. If prompted, manually upload the JAR dependencies from the `lib/` folder:

   * `okhttp-3.9.0.jar`
   * `okio-1.13.0.jar`
   * `json-20220924.jar`
5. Click **Build > Compile Extension (.aix)**.
6. Download the compiled `.aix` file from the build output.

You can now import the `.aix` into **App Inventor**, **Niotron**, or any compatible distribution.

> 💡 *If you're contributing, please see [docs/contribution.md](docs/contribution.md) before submitting changes.*

## License

This project is licensed under the **MIT License**. See [LICENSE](LICENSE) for details.

## Support & Community

For bugs, feature requests, or general help, please open an issue on GitHub.

## Acknowledgments

* In the name of **The Most Merciful**: for strength, clarity, and the inspiration to build tools for good. May this extension be used in ways that benefit, enlighten, and never harm. May it stay far from anything haram, unethical or degrading, including things like exploitation, addiction, or false glamor.
* Thanks to the **App Inventor community** for inspiring this project and making development accessible to all.
* Built upon the powerful **OkHttp** networking library and the incredible **RapidAPI** ecosystem.
* And somewhere between logic and light, 200/100 still makes perfect sense. For Light knows light.

---

**Start building smarter, faster apps with Flux!**