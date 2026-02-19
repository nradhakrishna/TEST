## UML & Refactoring Showcase Site

This is a small static website to browse:

- UML diagrams (Task 1)
- Design smells (Task 2) with **Before / After** code embeddings (implemented refactors + proposed refactors)

### Run locally

From the repo root:

```bash
cd docs/site
python3 -m http.server 8000
```

Then open `http://localhost:8000`.

### Data sources

- Smell catalog: `docs/site/data/smells.json`
- Snippets: `docs/site/data/snippets/*`
- UML images are referenced from `docs/task1-*`

