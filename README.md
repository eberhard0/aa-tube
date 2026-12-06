# AA Tube

**YouTube on your Android Auto screen** — a YouTube-only fork of
[AA Browser](https://github.com/kododake/AABrowser) by kododake (GPLv3).

AA Tube is AA Browser locked to YouTube:

- Opens on **YouTube**. The start page has six big tiles: **Home, Subscriptions, History, You, Shorts, YouTube Music**.
- Anything you type in the address bar becomes a **YouTube search**.
- Links to other websites are **ignored**, so you stay on YouTube. (Google sign-in pages are allowed so you can log in.)
- Only YouTube links open in AA Tube; it is not offered as a browser for other websites.
- **No usage reporting.** The upstream app's anonymous "app opened" ping is switched off.
- Installs **next to** AA Browser (package `com.eberhard.aatube`), signed with the Hindsight key.
- Everything else (fullscreen video, tabs, desktop/mobile switch, UI scaling, dark theme) works as in AA Browser 3.5.

Requires **Android 15 or later**.

---

## 📲 Install

1. Download `AATube-x.y.z.apk` (from Releases, or the copy in the phone's Downloads).
2. Open it and tap **Install**. If Android asks, allow installing from this source.
3. Open **AA Tube** once on the phone and allow what it asks for.
4. Do the Android Auto steps below, then connect to the car.

### 🔑 Signing in to YouTube

Google blocks sign-in inside Android's built-in web view ("This browser or app may not be secure").
So when you tap **Sign in** on YouTube, AA Tube opens its own **Sign in to YouTube** screen that runs
on **Firefox's engine** (GeckoView), which Google accepts.

1. Do this **on the phone**, before driving.
2. Tap the avatar / **Sign in** on YouTube in AA Tube.
3. Log in with Google on the screen that opens.
4. AA Tube copies the login over and goes back to YouTube, signed in. (If it waits, tap **Done**.)

The login is only copied inside the app (Firefox screen → YouTube view). Nothing is sent anywhere else.

---

## 📱 Quick Start & Safety 🚦

#### 🛑 Developer's Safety Request

- **Driver's Duty:** If you're the one steering, **DO NOT LOOK AT THIS APP.** If you think your eyes might wander while driving, **uninstall it right now!** Seriously, your safety is my top priority.
- **Passenger's Joy:** This app is for your passengers or for when you are safely parked.
- **Legal Note:** I built the code, but the **GPLv3 license** means I am **NOT RESPONSIBLE** for your actions. Drive smart!

---

#### 🛠️ How to Enable Unknown Sources on Android Auto

To use this app, you must unlock the hidden Developer Settings.

1. **Open Android Auto Settings:** Search for "Android Auto" in your phone's settings.
2. **Unlock Developer Mode:** Scroll to the bottom and **tap the "Version" section 10 times**. Tap **OK** on the pop-up.
3. **Open Developer Settings:** Tap the **three-dot menu (⋮)** in the top-right corner -> **Developer settings**.
4. **Enable Unknown Sources:** Find the **Unknown sources** checkbox and turn it on.

---

## ❓ Troubleshooting

**App not starting?**
If the app fails to launch, try opening a non-Google Maps navigation app (such as **Waze**) first, then open AA Tube.

---

## ⚠️ Known limits

- 🚫 **No ad blocking.** YouTube ads play as normal.
- 📦 The Firefox engine for sign-in makes the APK bigger (arm64 phones only).
- 🚗 **Stationary use only.**

---

## 📜 License & credit

AA Tube is a modified version of **AA Browser** — https://github.com/kododake/AABrowser —
by kododake and contributors, licensed under the **GNU GPL v3** (see `LICENSE`).
This fork is also GPLv3. YouTube is a trademark of Google LLC; AA Tube is not affiliated with Google or YouTube.

## 🤝 Contributors

Every contribution makes AA Browser better!

- 🐛 **Found a bug?** Check for existing issues and open a new one with reproduction steps if none are found.
- 💡 **Got an idea?** Start a discussion.
- 🔧 **Wanna code?** Fork the repo and submit a PR!
- 📸 **Show it off:** Share a photo of AA Browser on your dashboard in the Discussions tab!

<table width="100%">
  <tr>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/kododake">
        <img src="https://github.com/kododake.png?s=100" width="60" alt="kododake"/><br />
        <sub><b>kododake</b></sub>
      </a><br />
      <sub>Project Lead & Maintainer</sub>
    </td>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/cmacrowther">
        <img src="https://github.com/cmacrowther.png?s=100" width="60" alt="Colin Crowther"/><br />
        <sub><b>Colin Crowther</b></sub>
      </a><br />
      <sub>Original Design</sub>
    </td>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/jigneshbhavani">
        <img src="https://github.com/jigneshbhavani.png?s=100" width="60" alt="jigneshbhavani"/><br />
        <sub><b>jigneshbhavani</b></sub>
      </a><br />
      <sub>Microphone Support</sub>
    </td>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/xecli">
        <img src="https://github.com/xecli.png?s=100" width="60" alt="SaveEditors"/><br />
        <sub><b>SaveEditors</b></sub>
      </a><br />
      <sub>Multi-tab support, Original Home screen</sub>
    </td>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/gregorixG">
        <img src="https://github.com/gregorixG.png?s=100" width="60" alt="gregorixG"/><br />
        <sub><b>gregorixG</b></sub>
      </a><br />
      <sub>Desktop site UA handling</sub>
    </td>
    <td align="center" valign="top" width="20%">
      <a href="https://github.com/breakzplatform">
        <img src="https://github.com/breakzplatform.png?s=100" width="60" alt="breakzplatform"/><br />
        <sub><b>breakzplatform</b></sub>
      </a><br />
      <sub>Custom UA handling</sub>
    </td>
  </tr>
</table>

---

## 🛡️ Privacy

AA Tube sends **no analytics** at all (the upstream Umami ping is disabled). YouTube/Google see what they normally see in a browser.

---

## <img src="https://github.com/kododake/AAAnything/blob/main/assets/icon.png?raw=true" width="32" height="32" valign="middle" alt="AA Anything Logo" /> Want More Than a Browser? Try **AA Anything**!

<p align="center">
  <a href="https://github.com/kododake/AAAnything">
    <img src="https://raw.githubusercontent.com/kododake/AAAnything/refs/heads/main/assets/aaanything.png" alt="AA Anything in Action — Bring Your Favorite Apps to Android Auto" width="80%">
  </a>
</p>


Love **AA Browser**, but wish you could also run your other favorite apps on your car's screen? Check out **[AA Anything](https://github.com/kododake/AAAnything)** — a brand-new tool I built to unlock your dashboard for everyday Android apps!
### **Transform your car into an advanced entertainment space using VLC for free!** 🎬🍿  

- 🎬 **Bring Your Apps to the Dash:** Project media players (like **VLC** — completely **free to use!**), plus unlock **third-party web browsers**, finance trackers, and handy utilities directly on Android Auto *(excluding apps with strict DRM or Play Integrity restrictions)*.
- 📱 **No Root, No PC Required:** Forget complicated ADB commands. Everything happens right on your phone in just a few taps—pick an app, tap **Patch & Install**, and plug in!
- 🔄 **Effortless In-Place Updates:** Keep all your app data and login sessions intact when updating apps or after Android system updates.
- 🛡️ **100% Safe for Your Vehicle:** Operates purely over standard Android Auto projection on **Android 15+** with zero modifications to your car's head unit.

<div align="center">
  <a href="https://github.com/kododake/AAAnything/releases/latest">
    <img src="https://img.shields.io/badge/Download_APK-GitHub_Releases-181717?style=for-the-badge&logo=github&logoColor=white" height="40" alt="Get AA Anything on GitHub Releases">
  </a>
</div>

---

## ☕ Support the Project

I'm a solo student developer building and maintaining **AA Browser** in my spare time (mostly while fighting `./gradlew` crashes on my machine 😅). If this app makes your parked breaks or road trips a little more enjoyable, please consider buying me a coffee! Your support helps keep me caffeinated, upgrade my dev environment, and keep this project alive.

<div align="center">
  <a href="https://buymeacoffee.com/kododake">
    <img src="docs/img/bmc-white-button.png" alt="Buy Me A Coffee" height="48">
  </a>
  &nbsp;
  <a href="https://github.com/sponsors/kododake">
    <img src="https://img.shields.io/badge/Sponsor_on-GitHub-EA4AAA?style=for-the-badge&logo=githubsponsors&logoColor=white" height="48" alt="Sponsor on GitHub">
  </a>
</div>

*If you sponsor the project, please let me know in the Discussions! I'd love to add you to our sponsors list as a token of my gratitude.*

---
**Stay safe, keep your eyes on the road, and happy browsing! 🚗💨**
