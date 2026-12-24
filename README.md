# Sreejith P N — QA Portfolio Website

Portfolio site for linking from my resume: profile, skills, experience, and a live
test-automation demo. The ShopKart demo store (login, search, cart, checkout) can be
tested two ways:

1. **In the browser** — press **Run Tests** on the page; six end-to-end tests execute
   against the demo store with step-by-step logging and assertions.
2. **With real Selenium** — the `selenium-project/` folder contains the Java +
   Selenium WebDriver + Cucumber BDD + TestNG suite that drives this same page.
   Run it with `cd selenium-project && mvn test`. GitHub Actions
   (`.github/workflows/selenium.yml`) runs it headless on every push.

## Publish free with GitHub Pages
1. Create a public GitHub repo (e.g. `sreejith-qa-portfolio`) and push this folder.
2. Repo → Settings → Pages → Source: `main` branch, `/ (root)` → Save.
3. Your site goes live at `https://<username>.github.io/sreejith-qa-portfolio/`
4. Add that URL to the resume header next to LinkedIn.

Demo login for the store: `demo / demo123`. No real orders are processed.
