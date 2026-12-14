# Rotten Potatoes (310-2205 à¸§à¸´à¸¨à¸§à¸à¸£à¸£à¸¡à¸‹à¸­à¸Ÿà¸•à¹Œà¹à¸§à¸£à¹Œ 2/2569)

Template repository for Lab L1 (310-2205 Software Engineering, semester 2/2569).

![ci](https://github.com/Thisawat-Thongsiri/rottenpotatoes-pair-6810301041/actions/workflows/ci.yml/badge.svg)

à¹à¸à¹‰ `<you>/<repo>` à¹ƒà¸™à¸šà¸£à¸£à¸—à¸±à¸”à¸šà¸™à¹€à¸›à¹‡à¸™à¸Šà¸·à¹ˆà¸­ GitHub à¹à¸¥à¸°à¸Šà¸·à¹ˆà¸­ repository à¸‚à¸­à¸‡à¸„à¸¸à¸“
(Replace `<you>/<repo>` above with your GitHub user and repository name.)

## à¹€à¸£à¸´à¹ˆà¸¡à¸—à¸µà¹ˆà¸™à¸µà¹ˆ (Start here)

1. à¹€à¸‚à¹‰à¸²à¸ªà¸¹à¹ˆà¸£à¸°à¸šà¸š GitHub à¹à¸¥à¹‰à¸§à¸à¸”à¸›à¸¸à¹ˆà¸¡ **Use this template** à¸”à¹‰à¸²à¸™à¸‚à¸§à¸²à¸šà¸™ à¹€à¸¥à¸·à¸­à¸ **Create a new repository**
2. Owner = à¸šà¸±à¸à¸Šà¸µà¸‚à¸­à¸‡à¸„à¸¸à¸“, Repository name = `rottenpotatoes-<à¸£à¸«à¸±à¸ªà¸™à¸±à¸à¸¨à¸¶à¸à¸©à¸²>`, Public, à¹„à¸¡à¹ˆà¸•à¸´à¹Šà¸ Include all branches à¹à¸¥à¹‰à¸§à¸à¸” **Create repository from template**
3. à¹€à¸›à¸´à¸” IntelliJ IDEA à¸à¸” **Clone Repository**, à¹€à¸¥à¸·à¸­à¸ GitHub à¸”à¹‰à¸²à¸™à¸‹à¹‰à¸²à¸¢, à¹€à¸¥à¸·à¸­à¸ repository à¹ƒà¸«à¸¡à¹ˆà¸‚à¸­à¸‡à¸„à¸¸à¸“, à¸à¸” Clone à¹à¸¥à¹‰à¸§à¸à¸” **Trust Project**
4. à¹€à¸›à¸´à¸” Terminal à¹ƒà¸™ IntelliJ à¹à¸¥à¹‰à¸§à¸£à¸±à¸™ `./mvnw -B verify` (Windows: `mvnw.cmd -B verify`) à¸•à¹‰à¸­à¸‡à¸ˆà¸šà¸”à¹‰à¸§à¸¢ `BUILD SUCCESS`
5. à¸—à¸³ Lab L1 à¸•à¸²à¸¡à¸ªà¹„à¸¥à¸”à¹Œ à¹à¸¥à¹‰à¸§à¸à¸£à¸­à¸ `docs/L1.md`

(Sign in, use this template to create `rottenpotatoes-<student id>` under your own account, clone it in IntelliJ IDEA, run `./mvnw -B verify`, then follow the L1 slides.)

## à¸§à¸´à¸˜à¸µ build

How to build. Requires JDK 25 (check with `java -version`).

```bash
./mvnw -B verify      # macOS / Linux
mvnw.cmd -B verify    # Windows
```

## à¹‚à¸„à¸£à¸‡à¸ªà¸£à¹‰à¸²à¸‡

Project structure.

```
.devcontainer/devcontainer.json   à¸•à¸±à¹‰à¸‡à¸„à¹ˆà¸² Dev Container / Codespaces (JDK 25)
.github/workflows/ci.yml          CI: build + test + coverage à¸—à¸¸à¸à¸„à¸£à¸±à¹‰à¸‡à¸—à¸µà¹ˆ push
.mvn/wrapper/, mvnw, mvnw.cmd     Maven Wrapper (à¹„à¸¡à¹ˆà¸•à¹‰à¸­à¸‡à¸•à¸´à¸”à¸•à¸±à¹‰à¸‡ Maven à¹€à¸­à¸‡)
docs/L1.md                        lab passport à¸‚à¸­à¸‡ L1 à¸—à¸µà¹ˆà¸•à¹‰à¸­à¸‡à¸à¸£à¸­à¸
docs/AI_LOG.md                    à¸šà¸±à¸™à¸—à¸¶à¸à¸à¸²à¸£à¹ƒà¸Šà¹‰ AI
pom.xml                           à¹„à¸Ÿà¸¥à¹Œ build: Java 25, Spring Boot 4.1.2, JaCoCo, Checkstyle
src/main/java/.../Greeting.java   class à¸•à¸±à¸§à¸­à¸¢à¹ˆà¸²à¸‡à¹ƒà¸«à¹‰ build à¹€à¸‚à¸µà¸¢à¸§à¸•à¸±à¹‰à¸‡à¹à¸•à¹ˆà¸§à¸±à¸™à¹à¸£à¸
src/test/java/.../GreetingTest.java  test à¸•à¸±à¸§à¸­à¸¢à¹ˆà¸²à¸‡ (JUnit 6 + AssertJ)
```

## L1 checklist

Lab L1 checklist.

- [ ] build à¹€à¸‚à¸µà¸¢à¸§: `./mvnw -B verify` à¸œà¹ˆà¸²à¸™à¸šà¸™à¹€à¸„à¸£à¸·à¹ˆà¸­à¸‡à¸‚à¸­à¸‡à¸„à¸¸à¸“ (build is green)
- [ ] commit à¹à¸”à¸‡: à¹€à¸žà¸´à¹ˆà¸¡ `FizzBuzzTest` à¹à¸¥à¹‰à¸§ commit à¸•à¸­à¸™à¸—à¸µà¹ˆ test à¸¢à¸±à¸‡à¹„à¸¡à¹ˆà¸œà¹ˆà¸²à¸™ (red commit)
- [ ] commit à¹€à¸‚à¸µà¸¢à¸§: à¹€à¸‚à¸µà¸¢à¸™ `FizzBuzz` à¹ƒà¸«à¹‰ test à¸œà¹ˆà¸²à¸™ à¹à¸¥à¹‰à¸§ commit (green commit)
- [ ] push à¹à¸¥à¹‰à¸§ CI à¹€à¸‚à¸µà¸¢à¸§à¸šà¸™ GitHub (push and CI is green)
- [ ] à¸à¸£à¸­à¸ `docs/L1.md` à¸„à¸£à¸š (lab passport filled in)

## à¸—à¸µà¹ˆà¸¡à¸²à¸‚à¸­à¸‡à¹€à¸„à¸£à¸·à¹ˆà¸­à¸‡à¸¡à¸·à¸­

Where the tools come from. à¸—à¸¸à¸à¸£à¸²à¸¢à¸à¸²à¸£à¸”à¸²à¸§à¸™à¹Œà¹‚à¸«à¸¥à¸”à¸ˆà¸²à¸à¸œà¸¹à¹‰à¸žà¸±à¸’à¸™à¸²à¹‚à¸”à¸¢à¸•à¸£à¸‡à¸œà¹ˆà¸²à¸™ HTTPS (checked 6 Nov 2026).

| à¹€à¸„à¸£à¸·à¹ˆà¸­à¸‡à¸¡à¸·à¸­ (tool) | à¸œà¸¹à¹‰à¸”à¸¹à¹à¸¥ (maintainer) | à¹à¸«à¸¥à¹ˆà¸‡ (source) |
|---|---|---|
| JDK 25 Eclipse Temurin | Eclipse Adoptium | adoptium.net; Windows `winget install EclipseAdoptium.Temurin.25.JDK`; macOS `brew install --cask temurin@25` |
| Git | Git project, Git for Windows | git-scm.com (macOS: Xcode Command Line Tools) |
| IntelliJ IDEA (free, unified since 2025.3) | JetBrains | jetbrains.com/idea |
| Apache Maven 3.9.11 | Apache Software Foundation | `mvnw` downloads it from repo.maven.apache.org and checks the SHA-256 pinned in `.mvn/wrapper/maven-wrapper.properties` |
| Spring Boot 4.1.2, JUnit 6.0.3, AssertJ 3.27.7, Mockito 5.23.0, JaCoCo 0.8.14, maven-checkstyle-plugin 3.6.0 | Spring team (Broadcom), JUnit, AssertJ, Mockito, EclEmma, Apache Maven, Checkstyle | Maven Central, versions from the Spring Boot BOM (`./mvnw dependency:tree`) |
| GitHub Actions `actions/checkout@v7`, `actions/setup-java@v6`, `actions/upload-artifact@v7` | GitHub | github.com/actions |
| Dev container `mcr.microsoft.com/devcontainers/java:25`; VS Code extensions Extension Pack for Java (Microsoft), Spring Boot Tools (VMware), Cucumber (Cucumber) | Microsoft, VMware, Cucumber | mcr.microsoft.com, marketplace.visualstudio.com |

à¸–à¹‰à¸²à¹€à¸žà¸´à¹ˆà¸¡ dependency à¹ƒà¸«à¸¡à¹ˆ à¹ƒà¸«à¹‰à¸•à¸£à¸§à¸ˆà¸œà¸¹à¹‰à¸”à¸¹à¹à¸¥à¹à¸¥à¸°à¹à¸«à¸¥à¹ˆà¸‡à¹à¸šà¸šà¹€à¸”à¸µà¸¢à¸§à¸à¸±à¸™ à¹à¸¥à¹‰à¸§à¸šà¸±à¸™à¸—à¸¶à¸à¹ƒà¸™ `docs/L1.md` (Before adding a dependency, check its maintainer and source the same way and record it.)

## à¸™à¹‚à¸¢à¸šà¸²à¸¢ AI à¸‚à¸±à¹‰à¸™ R0

AI policy, level R0: à¸–à¸²à¸¡à¹ƒà¸«à¹‰ AI à¸­à¸˜à¸´à¸šà¸²à¸¢à¹„à¸”à¹‰ à¹à¸•à¹ˆà¸«à¹‰à¸²à¸¡à¸§à¸²à¸‡code à¸«à¸£à¸·à¸­ test à¸—à¸µà¹ˆ AI à¹€à¸‚à¸µà¸¢à¸™à¹ƒà¸«à¹‰ à¹à¸¥à¸°à¹ƒà¸«à¹‰à¹€à¸‚à¸µà¸¢à¸™à¸šà¸£à¸£à¸—à¸±à¸” `AI used for: â€¦ / none` à¹ƒà¸™ `docs/L1.md`
(Ask AI to explain, never paste AI-written code or tests; record it in the `AI used for:` line.)

## Team Backlog & Velocity (W05)

- **SMART Stories & Ordering:** Refine stories against SMART criteria, order backlog items with the team, and record customer proxy confirmation here once agreed.
  - Customer proxy confirmation: pending team/customer proxy sign-off
- **Velocity Tracking:** Update planned and completed story points once confirmed:
  - Iteration 1: planned = pending | completed = pending
  - Iteration 2: planned = pending | completed = pending