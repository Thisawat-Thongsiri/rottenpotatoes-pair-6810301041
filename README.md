# Rotten Potatoes (310-2205 วิศวกรรมซอฟต์แวร์ 2/2569)

Template repository for Lab L1 (310-2205 Software Engineering, semester 2/2569).

![ci](https://github.com/Thisawat-Thongsiri/rottenpotatoes-pair-6810301041/actions/workflows/ci.yml/badge.svg)

## วิธี build

Requires JDK 25 (java -version).

./mvnw -B verify      # macOS / Linux
mvnw.cmd -B verify    # Windows

## เอกสารและไฟล์สำคัญของงาน

- src/main/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalog.java — เมธอด indByRating(Rating) และเมธอดโดเมน
- src/test/java/th/ac/cdti/rottenpotatoes/domain/MovieCatalogTest.java — เทสต์สัญญาและกรณีขอบเขต
- docs/A1.md — ใบวิจารณ์ร่าง AI (VERIFY, ข้อบกพร่อง, ข้อเสนอที่เก็บไว้, สิ่งที่แก้, Reflection)
- docs/AI_LOG.md — บันทึกการใช้ AI