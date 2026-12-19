# AI review — PR #1, PR #2

Энэ нь AI туслахын review; хүний self-review биш.

## PR #1 — Checklist

- Correctness: add/subtract хэвээр; multiply/divide үндсэн тохиолдолд зөв. int overflow нь заавал алдаа шидэхийг шаардлага заагаагүй.
- Readability: camelCase, операторын зай, жижиг методууд.
- Testing: 10 тестийн анхны багц амжилттай; тэг хүртвэрийн тест нэмж өргөжүүлнэ.
- Security: гаднын оролт, сүлжээ, өгөгдлийн сан ашиглаагүй; тэг хуваагчийг шалгасан.
- Design: жижиг функцүүд Calculator-д байрласан; өмнөх функцүүдийг өөрчлөөгүй.
- Process: жижиг PR, утгатай commit, юу/яагаад/хэрхэн тестэлсэн тайлбар, ногоон CI. Хүний self-review баталгаажаагүй.

| Олдвор | Чиглэл | AI тусламжтай хэрэгжүүлсэн шийдвэр |
|---|---|---|
| [int overflow](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665549) | Correctness | Javadoc-д Java int overflow-ийн гэрээг баримтжуулсан. |
| [Тэг хүртвэрийн тест дутуу](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665555) | Testing | divideZeroNumerator тест нэмсэн. |

## PR #2 — бодит AI review

[GitHub review (COMMENTED)](https://github.com/MoonLigth247/Lab15/pull/2#pullrequestreview-6426057068). AI нь Checkstyle-ийн 6 зөрчил засагдсан, тэг хуваагчийн салаа, энгийн хувь болон тэг хүртвэрийн тест, `return 0` гэрээг шалгасан. Энэ нь PR-ийн ерөнхий review, inline comment биш. CI-ийн улаан → улаан → ногоон үр дүн README-д холбоостой. Хүний review-ийн олдвор гэж тооцохгүй.

## PR #6 — Нэмэлт AI тусламжтай review

[PR #6](https://github.com/MoonLigth247/Lab15/pull/6) нь хил хязгаарын нэмэлт тестийн PR. [Review](https://github.com/MoonLigth247/Lab15/pull/6#pullrequestreview-6426178660) нь checklist-ийн 6 чиглэлийг хамарсан.

| Олдвор | Чиглэл | AI тусламжтай засварын шийдвэр |
|---|---|---|
| [Integer.MIN_VALUE / -1-ийн баримтжуулалт дутуу](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989788603) | Correctness | Java int-ийн одоогийн гэрээг хадгалж, Javadoc-д тодруулсан. |
| [Сөрөг хүртвэр, хоёр сөрөг оролтын тест дутуу](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989788609) | Testing | percentOfNegativeNumerator болон percentOfBothNegative гэсэн хоёр тест нэмсэн. |

Readability: жижиг функц, Javadoc тодруулсан. Security: гаднын I/O байхгүй, тэг хуваагчийн гэрээ хэвээр. Design: API, класс болон үүрэг өөрчлөгдөөгүй. Process: жижиг PR, CI, inline сэтгэгдэл болон засварын commit. Хүний бие даасан self-review болон нэг цагийн завсарлага хангагдсан гэж энэ review-г тооцоогүй.
