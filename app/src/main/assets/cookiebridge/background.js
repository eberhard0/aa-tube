// Sends the Google / YouTube cookies to the app whenever they change (and every 1.5 s until
// the app has received them). Nothing else is read or sent anywhere.
const KEEP = /(^|\.)(google\.com|google\.co\.id|youtube\.com)$/;
let last = "";
async function push() {
  try {
    const all = await browser.cookies.getAll({});
    const list = all
      .filter(c => KEEP.test(c.domain.replace(/^\./, "")))
      .map(c => ({
        name: c.name, value: c.value, domain: c.domain, hostOnly: c.hostOnly,
        path: c.path || "/", secure: c.secure, httpOnly: c.httpOnly,
        sameSite: c.sameSite || "", expirationDate: c.expirationDate || 0,
      }));
    const s = JSON.stringify(list);
    if (s === last) return;
    await browser.runtime.sendNativeMessage("aatube", { cookies: list });
    last = s;
  } catch (e) { /* app not listening yet: try again on the next tick */ }
}
browser.cookies.onChanged.addListener(() => setTimeout(push, 300));
setInterval(push, 1500);
push();
