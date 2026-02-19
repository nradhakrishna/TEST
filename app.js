const DATA_URL = "./data/smells.json";

function $(sel, root = document) {
  return root.querySelector(sel);
}

function escapeHtml(s) {
  return s
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#039;");
}

async function fetchText(url) {
  const res = await fetch(url, { cache: "no-store" });
  if (!res.ok) throw new Error(`Failed to load ${url} (${res.status})`);
  return await res.text();
}

function detectLanguage(filename, fallback = "java") {
  const lower = (filename || "").toLowerCase();
  if (lower.endsWith(".diff") || lower.endsWith(".patch")) return "diff";
  if (lower.endsWith(".xml")) return "xml";
  if (lower.endsWith(".json")) return "json";
  if (lower.endsWith(".md")) return "markdown";
  if (lower.endsWith(".html")) return "html";
  if (lower.endsWith(".css")) return "css";
  if (lower.endsWith(".js")) return "javascript";
  if (lower.endsWith(".java")) return "java";
  return fallback;
}

function setTheme(theme) {
  document.documentElement.dataset.theme = theme;
  localStorage.setItem("siteTheme", theme);
  const btn = $("#toggleTheme");
  if (btn) btn.setAttribute("aria-pressed", theme === "light" ? "true" : "false");
}

function initTheme() {
  const saved = localStorage.getItem("siteTheme");
  if (saved === "light" || saved === "dark") {
    setTheme(saved);
    return;
  }
  const prefersLight = window.matchMedia?.("(prefers-color-scheme: light)").matches;
  setTheme(prefersLight ? "light" : "dark");
}

function renderUml(umlItems) {
  const grid = $("#umlGrid");
  grid.innerHTML = "";

  for (const item of umlItems) {
    const card = document.createElement("article");
    card.className = "card";
    card.innerHTML = `
      <button class="umlBtn" type="button" data-src="${escapeHtml(item.src)}" data-caption="${escapeHtml(
        item.caption
      )}" style="all: unset; display: block; cursor: pointer">
        <img class="uml-thumb" src="${escapeHtml(item.src)}" alt="${escapeHtml(item.alt)}" loading="lazy" />
        <div class="card__body">
          <div class="card__title">${escapeHtml(item.title)}</div>
          <div class="card__meta">${escapeHtml(item.caption)}</div>
        </div>
      </button>
    `;
    grid.appendChild(card);
  }

  // dialog
  const dialog = $("#imageDialog");
  const dialogImg = $("#dialogImg");
  const dialogCaption = $("#dialogCaption");
  const closeBtn = $("#closeDialog");

  grid.addEventListener("click", (e) => {
    const btn = e.target.closest(".umlBtn");
    if (!btn) return;
    const src = btn.dataset.src;
    const caption = btn.dataset.caption || "";
    dialogImg.src = src;
    dialogImg.alt = caption;
    dialogCaption.textContent = caption;
    dialog.showModal();
  });

  closeBtn.addEventListener("click", () => dialog.close());
  dialog.addEventListener("click", (e) => {
    if (e.target === dialog) dialog.close();
  });
}

function makeBadge(status) {
  const badge = document.createElement("span");
  badge.className = `badge ${status === "implemented" ? "badge--implemented" : "badge--proposed"}`;
  badge.textContent = status === "implemented" ? "Implemented" : "Proposed";
  return badge;
}

function makeChip(text, href) {
  const a = document.createElement("a");
  a.className = "chip";
  a.href = href;
  a.textContent = text;
  return a;
}

async function renderSmells(smells) {
  const list = $("#smellList");
  const nav = $("#smellNav");
  list.innerHTML = "";
  nav.innerHTML = "";

  for (const smell of smells) {
    const id = smell.id;

    const navLink = document.createElement("a");
    navLink.className = "nav__link";
    navLink.href = `#${id}`;
    navLink.textContent = `${smell.number}. ${smell.title}`;
    nav.appendChild(navLink);

    const article = document.createElement("article");
    article.className = "smell";
    article.id = id;

    const header = document.createElement("div");
    header.className = "smell__header";
    header.innerHTML = `
      <div class="smell__title-row">
        <h3 class="smell__title">${escapeHtml(smell.number + ". " + smell.title)}</h3>
        <div class="badge-row" id="${id}-badges"></div>
      </div>
      <p class="smell__desc">${escapeHtml(smell.description)}</p>
    `;

    const badges = header.querySelector(`#${CSS.escape(id)}-badges`);
    badges.appendChild(makeBadge(smell.status));
    if (smell.impact) {
      const impact = document.createElement("span");
      impact.className = "badge";
      impact.textContent = `Impact: ${smell.impact}`;
      badges.appendChild(impact);
    }

    const body = document.createElement("div");
    body.className = "smell__body";

    if (smell.links?.length) {
      const linksRow = document.createElement("div");
      linksRow.className = "smell__links";
      for (const l of smell.links) {
        linksRow.appendChild(makeChip(l.label, l.href));
      }
      body.appendChild(linksRow);
    }

    const tabs = document.createElement("div");
    tabs.className = "tabs";

    const beforePanel = document.createElement("div");
    beforePanel.className = "codepanel";
    beforePanel.innerHTML = `
      <div class="codepanel__head">
        <div>
          <div class="codepanel__title">Before</div>
          <div class="codepanel__meta">${escapeHtml(smell.before?.label || "")}</div>
        </div>
      </div>
      <pre><code class="language-${escapeHtml(
        detectLanguage(smell.before?.src, smell.language)
      )}">Loading…</code></pre>
    `;

    const afterPanel = document.createElement("div");
    afterPanel.className = "codepanel";
    afterPanel.innerHTML = `
      <div class="codepanel__head">
        <div>
          <div class="codepanel__title">After</div>
          <div class="codepanel__meta">${escapeHtml(smell.after?.label || "")}</div>
        </div>
      </div>
      <pre><code class="language-${escapeHtml(
        detectLanguage(smell.after?.src, smell.language)
      )}">Loading…</code></pre>
    `;

    tabs.appendChild(beforePanel);
    tabs.appendChild(afterPanel);
    body.appendChild(tabs);

    article.appendChild(header);
    article.appendChild(body);
    list.appendChild(article);

    // load snippets
    const beforeCode = beforePanel.querySelector("code");
    const afterCode = afterPanel.querySelector("code");

    try {
      const [beforeText, afterText] = await Promise.all([
        fetchText(smell.before.src),
        fetchText(smell.after.src),
      ]);
      beforeCode.innerHTML = escapeHtml(beforeText.trimEnd());
      afterCode.innerHTML = escapeHtml(afterText.trimEnd());
      if (window.Prism?.highlightAllUnder) {
        window.Prism.highlightAllUnder(article);
      }
    } catch (err) {
      beforeCode.textContent = `Error loading snippets: ${err.message}`;
      afterCode.textContent = `Error loading snippets: ${err.message}`;
    }
  }
}

function installScrollSpy() {
  const links = Array.from(document.querySelectorAll(".nav__link")).filter((a) =>
    a.getAttribute("href")?.startsWith("#smell-")
  );
  const targets = links
    .map((a) => document.getElementById(a.getAttribute("href").slice(1)))
    .filter(Boolean);

  const observer = new IntersectionObserver(
    (entries) => {
      const visible = entries.filter((e) => e.isIntersecting).sort((a, b) => b.intersectionRatio - a.intersectionRatio)[0];
      if (!visible) return;
      const id = visible.target.id;
      for (const a of links) {
        a.setAttribute("aria-current", a.getAttribute("href") === `#${id}` ? "true" : "false");
      }
    },
    { root: null, threshold: [0.2, 0.35, 0.5, 0.65] }
  );

  for (const t of targets) observer.observe(t);
}

function installSearch(smells) {
  const input = $("#search");
  input.addEventListener("input", () => {
    const q = input.value.trim().toLowerCase();
    const cards = Array.from(document.querySelectorAll(".smell"));
    const navLinks = Array.from(document.querySelectorAll("#smellNav .nav__link"));

    for (const card of cards) {
      const smell = smells.find((s) => s.id === card.id);
      if (!smell) continue;
      const hay = `${smell.number} ${smell.title} ${smell.description}`.toLowerCase();
      const show = q === "" || hay.includes(q);
      card.style.display = show ? "" : "none";
    }

    for (const a of navLinks) {
      const href = a.getAttribute("href");
      const id = href?.slice(1);
      const smell = smells.find((s) => s.id === id);
      if (!smell) continue;
      const hay = `${smell.number} ${smell.title} ${smell.description}`.toLowerCase();
      const show = q === "" || hay.includes(q);
      a.style.display = show ? "" : "none";
    }
  });
}

async function main() {
  initTheme();
  $("#toggleTheme").addEventListener("click", () => {
    const current = document.documentElement.dataset.theme || "dark";
    setTheme(current === "dark" ? "light" : "dark");
  });

  const res = await fetch(DATA_URL, { cache: "no-store" });
  const data = await res.json();

  renderUml(data.uml);
  await renderSmells(data.smells);
  installScrollSpy();
  installSearch(data.smells);
}

main().catch((err) => {
  const list = $("#smellList");
  if (list) list.textContent = `Failed to load site data: ${err.message}`;
  console.error(err);
});

