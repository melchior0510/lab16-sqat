# Лаб 16 — Тест дизайны хүснэгт (Хэсэг 1)

Спецификаци — `TicketPricing.java`-гийн Javadoc. Хүлээгдэх үр дүн бүгд СПЕЦИФИКАЦИАС тооцсон (кодоос биш).

## 1. Equivalence partitioning — ангиуд

basePrice(age):

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|------|-----|------------------|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

finalPrice(age, weekend, groupSize):

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|------|----------|-----------------|
| F1 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F2 | Хүчингүй нас | age E1 эсвэл E6 | IllegalArgumentException (basePrice-аас) |
| F3 | Энгийн өдөр | weekend = false | нэмэгдэлгүй: үнэ = basePrice |
| F4 | Амралтын өдөр | weekend = true | үнэ = base + base * 20% |
| F5 | Жижиг бүлэг | 1 <= groupSize <= 9 | хөнгөлөлтгүй |
| F6 | Том бүлэг | groupSize >= 10 | нэмэгдлийн ДАРААХ үнээс 15% хөнгөлөлт |
| F7 | Хослол | weekend = true ба groupSize >= 10 | (base * 1.2) * 0.85 |

## 2. Boundary value analysis — зааг утгууд

| Зааг | Тестлэх утгууд | Яагаад |
|------|----------------|--------|
| E1/E2 | -1, 0 | Хүчингүй/багачуудын зааг |
| E2/E3 | 5, 6 | Үнэгүй -> 5000 шилжих цэг |
| E3/E4 | 17, 18 | Хүүхэд -> том хүн |
| E4/E5 | 64, 65 | Том хүн -> ахмад |
| E5/E6 | 120, 121 | Хүчинтэй дээд / хүчингүй |
| F1/F5 | 0, 1 | groupSize хамгийн бага хүчинтэй утга |
| F5/F6 | 9, 10 | Хөнгөлөлт эхлэх зааг |
| F3/F4 | false, true | Нэмэгдлийн хоёр тал (хэмжээг яг шалгана: 20%) |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T1 | basePrice(-1) | IllegalArgumentException | E1 |
| T2 | basePrice(0) | 0 | E2 зааг |
| T3 | basePrice(5) | 0 | E2/E3 зааг |
| T4 | basePrice(6) | 5000 | E2/E3 зааг |
| T5 | basePrice(17) | 5000 | E3/E4 зааг |
| T6 | basePrice(18) | 10000 | E3/E4 зааг |
| T7 | basePrice(64) | 10000 | E4/E5 зааг |
| T8 | basePrice(65) | 4000 | E4/E5 зааг |
| T9 | basePrice(120) | 4000 | E5/E6 зааг |
| T10 | basePrice(121) | IllegalArgumentException | E6 |
| T11 | basePrice(-100), basePrice(1000) | IllegalArgumentException | E1, E6 |
| T12-T18 | finalPrice(age, true, 1), age = 3, 5, 6, 12, 18, 30, 65, 70 | 0, 0, 6000, 6000, 12000, 12000, 4800, 4800 | F4 (20% хэмжээ) |
| T19-T22 | finalPrice(age, false, 1), age = 5, 6, 30, 65 | 0, 5000, 10000, 4000 | F3 |
| T23-T30 | finalPrice(30, false, n), n = 1, 2, 9, 10, 11, 100; finalPrice(30, true, n), n = 9, 10 | 10000, 10000, 10000, 8500, 8500, 8500; 12000, 10200 | F5/F6 зааг |
| T31-T33 | finalPrice(age, true, 10), age = 12, 70, 3 | 5100, 4080, 0 | F7 |
| T34-T36 | finalPrice(30, false, n), n = 0, -1, MIN_VALUE | IllegalArgumentException | F1 |
| T37-T38 | finalPrice(-1, false, 1), finalPrice(121, false, 1) | IllegalArgumentException | F2 |
