# Contributing to Flux Extension

Thank you for your interest in contributing to **Flux**, a lightweight, powerful API client for App Inventor platforms. We welcome developers, testers, writers, and anyone who wants to help improve the project.

## Code of Conduct

> **This project is built and maintained strictly for halal, ethical, moral, and legal purposes only.**

By contributing, you agree **not** to submit, promote, or suggest features that would enable or support:
- Nudity, pornography, or adult content
- Gambling, betting, or financial speculation tools
- Alcohol, drugs, or intoxicants
- Hate, harassment, or exploitation
- Misinformation or illegal activity

This applies to **all contributions**: code, documentation, or otherwise.

## 🛠 How to Contribute

### 1. Fork the Repository
Click "Fork" to create your own copy of the repo.

### 2. Clone Your Fork
```bash
git clone https://github.com/your-username/flux-extension.git
````

### 3. Create a Feature Branch

```bash
git checkout -b your-feature-name
```

### 4. Make Your Changes

Edit the Java source (`Flux.java`) inside `src/com/aarizish/flux/`. You can use:

* [Niotron IDE](https://ide.niotron.com/ide) (recommended)
* Local IDE (if set up with App Inventor dependencies)

### 5. Commit and Push

```bash
git add .
git commit -m "Describe your change"
git push origin your-feature-name
```

### 6. Create a Pull Request

Go to your forked repo and click **New Pull Request**. Please describe what you changed and why.

## Contribution Guidelines

* **Document your code** with inline comments where needed.
* Keep functionality **generic and reusable** (don’t hardcode API specifics).
* Stick to the existing folder structure and naming conventions.
* Make sure your code compiles and behaves correctly in **Niotron IDE** or App Inventor distros.
* Keep all `.jar` files in the `lib/` folder, if dependencies are added.

## Ideas You Can Help With

* Add POST support with raw JSON payloads
* Add timeout or retry config support
* Improve error reporting (e.g. status codes, headers)
* Add UI helper examples (companion blocks, parsing JSON in App Inventor)
* Translate docs into other languages

## License

By contributing, you agree that your code will be licensed under the same [MIT License](../LICENSE) as the main project.

## May it benefit

This tool is created with the intention of benefit, not harm. Contributions should reflect the spirit of open knowledge, responsible development, and ethical technology.

---

*Thank you for making Flux better.*