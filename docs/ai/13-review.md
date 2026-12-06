# AI Review: ตรวจสอบร่างจาก AI (Lab L3)

| รายการจากร่าง AI | การตัดสินใจ | เหตุผลในการตรวจสอบ (เทียบกับ Intent) |
| :--- | :--- | :--- |
| 1. Filter by Rating & Sort Movies | **เก็บ** | ตรงกับ Proposed Outcome ใน movie-filter.md ที่ต้องการให้กรองตาม Rating และเรียงลำดับได้ |
| 2. Search by Director & Save Filter Preferences | **ตัด** | เกินขอบเขต (Scope Creep) ไม่ได้ระบุไว้ใน Intent ของรอบนี้ และยังไม่มีระบบ Session/User Profile |
| 3. ถ้อยคำ Gherkin (When I check the "PG-13" rating checkbox) | **แก้** | เปลี่ยนถ้อยคำให้ตรงกับ Step Definition เดิมที่มีอยู่แล้วในโปรเจกต์ เพื่อไม่ต้องเขียน Step ใหม่ซ้ำซ้อนและไม่ผูกติดกับ UI (checkbox) มากเกินไป |
| 4. กรณีไม่เลือก Rating ใดเลย / ไม่พบหนัง (Sad Path) | **แก้** | เพิ่มเงื่อนไขให้ชัดเจนว่าถ้ากรองแล้วไม่เจอหนัง ระบบต้องไม่พังและคืนค่ารายการว่างให้ตรวจสอบได้ใน Test |