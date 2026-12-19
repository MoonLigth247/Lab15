# PR #1 — AI review

Энэ нь AI туслахын review; хүний self-review биш.

## Checklist

- Correctness: add/subtract хэвээр; multiply/divide үндсэн тохиолдолд зөв. int overflow нь заавал алдаа шидэхийг шаардлага заагаагүй.
- Readability: camelCase, операторын зай, жижиг методууд.
- Testing: 10 тестийн анхны багц амжилттай; тэг хүртвэрийн тест нэмж өргөжүүлнэ.
- Edge case: хуваагч тэг үед IllegalArgumentException; үржихийн overflow зан төлөвийг тодруулна.
- Maintainability: эхний функцүүдийг өөрчлөөгүй, тусдаа тестүүдтэй.
- Security: гаднын оролт, сүлжээ, өгөгдлийн сан ашиглаагүй; тэг хуваагчийг шалгасан.

| Олдвор | Чиглэл | AI тусламжтай хэрэгжүүлсэн шийдвэр |
|---|---|---|
| [int overflow](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665549) | Correctness | Javadoc-д Java int overflow-ийн гэрээг баримтжуулсан. |
| [Тэг хүртвэрийн тест дутуу](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665555) | Testing | divideZeroNumerator тест нэмсэн. |
