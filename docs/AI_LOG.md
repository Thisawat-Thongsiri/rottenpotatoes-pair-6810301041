# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-06 | Thisawat-Thongsiri | Gemini | Gherkin feature scenarios, Cucumber step definitions, pom.xml suite setup, and docs/L3.md | Verified via ./mvnw -B verify and GitHub Actions CI (19/19 tests passing) | Kept |
| 2026-12-14 | Thisawat-Thongsiri | none (instructor sample draft) | A1 review (docs/A1.md), findByRating fix, and contract tests | 4 contract tests on draft (3 failed), then 28 tests green via ./mvnw.cmd -B verify | Kept rating filtering approach; rejected null-returns-all, sorting, and mutable list |
