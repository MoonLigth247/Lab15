# Лаборатори №15 — Git workflow, PR review ба CI

**Оюутан:** Н.Мөнхбаяр (N.Munkhbayr)  
**Оюутны код:** B242270058  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)  
**Репозитор:** [Lab15](https://github.com/MoonLigth247/Lab15)

## 1. Ажлын орчин ба эхлэлийн шалгалт

Оюутны өөрийн Debian терминалаас ирүүлсэн бодит орчны мэдээлэл (команд болон гаралтыг өөрчлөлгүй оруулсан):

```text
debain13@debian:~$ java -version
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)
debain13@debian:~$ mvn -version
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /usr/lib/jvm/temurin-17-jdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.122+deb13-amd64", arch: "amd64", family: "unix"
```

[Локал хувилбарын мэдээлэл](results/versions.txt). Терминалын `java` нь OpenJDK 21.0.13.1, харин Maven нь Java 17.0.21.1 ашиглаж байгаа тул төсөлд тавьсан Java 17-ын шаардлагад Maven build тохирсон. [GitHub Actions runner-ийн өмнөх хувилбарын гаралт](results/ci-versions.txt) тусдаа хадгалагдсан. `results/mvn-verify-start.txt` нь доорх түүхэн commit-ийг GitHub Actions-ийн терминал дээр `tee` ашиглан давтан ажиллуулсан бодит гаралт. Эхний CI-ийн өөрчлөгдөөгүй хуулбар нь [results/original-ci/mvn-verify-start.txt](results/original-ci/mvn-verify-start.txt).

[Эхлэлийн CI](https://github.com/MoonLigth247/Lab15/actions/runs/50531788360): Checkstyle 0 зөрчил, JUnit 4 тест, JaCoCo PASS.

## 2. Main branch хамгаалалт

Лабораторийн шаардлагатай тохиргоо:

- Ruleset: protect-main, Enforcement: Active, target: main
- Require a pull request before merging; ганцаарчилсан хувилбарт 0 approval
- Require status checks to pass: build
- Require branches to be up to date
- Block force pushes; restrict deletions; bypass list хоосон

**Баталгаажуулалтын төлөв:** [protect-main ruleset (Active)](https://github.com/MoonLigth247/Lab15/settings/rules/30003884). `main`-аас агуулгагүй туршилтын commit үүсгэн, GitHub Actions-ийн Linux терминалаар бодит `git push origin HEAD:refs/heads/main 2>&1 | tee direct-push-rejected.txt` командыг гүйцэтгэсэн. GitHub `GH013` алдаагаар татгалзаж, exit code 1 болон main-ийн SHA өөрчлөгдөөгүйг баталсан. [Түүхий job-ийн лог](https://github.com/MoonLigth247/Lab15/actions/runs/50535028926/job/155929868528), [хадгалсан нотолгоо](results/direct-push-rejected.txt).

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
 ! [remote rejected] HEAD -> main (push declined due to repository rule violations)
GIT_PUSH_EXIT=1
```

Туршилтыг GitHub Actions runner дээр хийсэн тул энэ нь жинхэнэ git CLI гаралт боловч оюутны өөрийн локал компьютероос авсан гаралт биш. Өмнөх автоматжуулалтын орчинд TLS сертификатын алдаа гарч Maven суулгагдаагүй байсан; оюутны өөрийн Debian компьютерийн Maven хувилбарын мэдээллийг тусад нь дээр оруулсан. Бүх үндсэн өөрчлөлтийг feature branch, PR, squash merge-ээр оруулсан.

## 3. PR #1 — Multiply ба Divide

[PR #1 — feat: multiply and divide with tests](https://github.com/MoonLigth247/Lab15/pull/1)

Calculator-д multiply, divide үйлдлүүд нэмэгдсэн. Divide нь бүхэл ноогдвор буцаах бөгөөд хуваагч тэг үед IllegalArgumentException шиднэ. Эерэг, сөрөг, тэг утга болон таслагдах хуваалт, assertThrows тестээр шалгасан. Эхний build 10 тесттэй, review засварын дараа 11 тесттэй болов.

| Review олдвор | Checklist-ийн чиглэл | AI тусламжтай засварын хариу |
|---|---|---|
| [int overflow зан төлөв](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665549) | Correctness | Java int гэрээг хадгалж, Javadoc-д overflow зан төлөвийг тодруулсан. |
| [Тэг хүртвэрийн тест дутуу](https://github.com/MoonLigth247/Lab15/pull/1#discussion_r4989665555) | Testing / boundary | divideZeroNumerator тест нэмсэн. |

Дээрх нь бодит AI inline review, AI тусламжтай хариу болон кодын засвар юм. AI review-ийн дэлгэрэнгүйг [review-ai.md](review-ai.md)-д тусгасан.

### Хамтрагч / self-review-ийн төлөв

Ганцаарчилсан хувилбар сонгосон тул Required approvals = 0. Анхны PR #1 merge болохоос өмнөх нэг цагийн завсарлага ба 2+ хүний inline олдвор баталгаажаагүй. AI review-г хүний self-review гэж тооцоогүй. Өмнөх merge-ийн түүхийг өөрчлөлгүй, нэмэлт PR-д оюутан review-checklist.md-ийн зургаан чиглэлээр бие даан шалгаж бодит inline сэтгэгдэл, хариу, шаардлагатай засвараа үлдээх нь нөхөх боломж юм. Анхны PR-ийн хугацааны шаардлага нөхөгдөх эсэхийг багш шийднэ.

### Нэмэлт PR #6-ийн review

[PR #6 — boundary tests](https://github.com/MoonLigth247/Lab15/pull/6)-д [AI тусламжтай review](https://github.com/MoonLigth247/Lab15/pull/6#pullrequestreview-6426178660) хийж хоёр бодит inline олдворын дагуу засвар нэмсэн.

| Олдвор | Checklist | Хариу, засвар |
|---|---|---|
| [Бүхэл хуваалтын overflow гэрээ](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989788603) | Correctness | Java int-ийн дүрмийг Javadoc-д тодруулсан. |
| [Сөрөг оролтын хувийн тест дутуу](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989788609) | Testing | Сөрөг хүртвэр ба хоёулаа сөрөг тохиолдлын хоёр тест нэмсэн. |

AI review-ийн саналуудын дагуу засвар хийсэн. PR #6-д нийт 22 тест ажиллахаар нэмэгдсэн. Оюутны хүсэлтээр ногоон CI-ийн дараа PR-ийг squash merge хийхээр шийдсэн; оюутны өөрийн хоёр олдворыг доорх хэсэгт merge-ийн дараах review хэлбэрээр тусгасан. Анхны нэг цагийн завсарлага болон merge-ээс өмнөх хүний review-ийн шаардлага нөхөгдөөгүй.

[PR #1 анхны CI](https://github.com/MoonLigth247/Lab15/actions/runs/50532432999): 10 тест, амжилттай. [Review-ийн дараах CI](https://github.com/MoonLigth247/Lab15/actions/runs/50532520377): 11 тест, амжилттай. Ногоон CI-ийн дараа squash merge хийсэн.

### Оюутны өөрийн нэмэлт review (merge-ийн дараах бүртгэл)

[Н.Мөнхбаярын өгсөн хоёр санал](https://github.com/MoonLigth247/Lab15/pull/6#pullrequestreview-6426268630) нь оюутнаас чатад өөрөөс нь ирсэн агуулга бөгөөд кириллээр найруулан GitHub-д оруулсан. PR #6 merge хийгдсэний дараа бүртгэгдсэн; анхны PR-ийн нэг цагийн завсарлага, merge-ээс өмнөх review-г нөхсөн гэж тооцоогүй.

| Олдвор | Checklist-ийн чиглэл | Шийдвэр ба үндэслэл |
|---|---|---|
| [MIN_VALUE / -1, үржвэрийн overflow-ийн тест](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989869148) | Correctness | Санал үндэслэлтэй: int хүрээнээс давсан үр дүн нь математикийн яг хариу биш. Лабораторид overflow exception шаардлага өгөөгүй тул Java int гэрээг зориуд хадгалсан, тест нь тухайн гэрээг батална. Бодит системд checked arithmetic эсвэл том төрлийг сонгох асуудлыг тусдаа шаардлагаар шийднэ. Javadoc-д тодруулсан. |
| [divide ба percentOf-ийн тэг хуваагчийн ялгаа](https://github.com/MoonLigth247/Lab15/pull/6#discussion_r4989869149) | Design / Correctness | Саналыг зөвшөөрч API-ийн ялгааг баримтжуулсан. Багшийн заавар divide-д IllegalArgumentException, percentOf-д 0 буцаах гэрээг тус тус заасан тул зан төлөвийг хадгалсан. Тэг хуваагчийн 0 нь математикийн хувь биш тусгай буцаах утга юм. |

## 4. PR #2 — Checkstyle улаан → JaCoCo улаан → ногоон

[PR #2 — feat: percent calculation](https://github.com/MoonLigth247/Lab15/pull/2)

| Commit | Checkstyle | JUnit | JaCoCo | Checks |
|---|---|---|---|---|
| `561ed1c` зориуд буруу код | FAIL, 6 зөрчил | Ажиллаагүй | Ажиллаагүй | [Улаан](https://github.com/MoonLigth247/Lab15/actions/runs/50532625920) |
| `f5abe81` хэв маяг зассан | PASS | 11/11 | FAIL, 70% < 80% | [Улаан](https://github.com/MoonLigth247/Lab15/actions/runs/50532712056) |
| `d80cd6b` тест нэмсэн | PASS | 14/14 | PASS | [Ногоон](https://github.com/MoonLigth247/Lab15/actions/runs/50532779856) |

### Commit 1 — Checkstyle

```text
You have 6 Checkstyle violations.
BUILD FAILURE
```

MethodName (Percent_Of), NeedBraces (if-ийн хаалт), WhitespaceAround (* болон / оператор) гэсэн зөрчлүүд гарсан. Бодит лог: [results/pr2-1-checkstyle.txt](results/pr2-1-checkstyle.txt).

### Commit 2 — JaCoCo

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] BUILD FAILURE
```

Бодит лог: [results/pr2-2-coverage.txt](results/pr2-2-coverage.txt).

### Commit 3 — Бүх хаалга ногоон

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 14, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

Бодит лог: [results/pr2-3-green.txt](results/pr2-3-green.txt). PercentOf-ийн энгийн хувь, тэг хуваагч, тэг хүртвэрийг JUnit 5-аар шалгасан. [PR #2-ийн бодит AI review сэтгэгдэл](https://github.com/MoonLigth247/Lab15/pull/2#pullrequestreview-6426057068) нь Checkstyle засвар, тэг хуваагчийн гэрээ, тестийн үр дүнг шалгасан COMMENTED review юм. Inline сэтгэгдэл биш; хүний review гэж тооцохгүй. Энэ AI review болон ногоон CI-ийн дараа PR #2-ыг squash merge хийсэн.

### Түүхэн build-үүдийг tee ашиглан давтан баталгаажуулсан нь

[Бодит GitHub Actions replay run](https://github.com/MoonLigth247/Lab15/actions/runs/50537311984), [түүхий job лог](https://github.com/MoonLigth247/Lab15/actions/runs/50537311984/job/155937009876). Түүхэн commit бүр дээр JDK 17 ашиглан `mvn -B verify 2>&1 | tee <filename>` ажиллуулж, Maven-ийн exit code-г шалгасан. Хэрэглэгчийн өөрийн Debian компьютер биш, GitHub Actions-ийн терминал дээр давтан ажиллуулсан. Tee-ийн гаралтыг `results/`-д, өмнөх CI Checks-ийн эх логийг [results/original-ci/](results/original-ci/) хавтаст хэвээр хадгалсан.

| Шат | Түүхэн commit | Exit | Үр дүн |
|---|---|---|---|
| Starter | `0e049a9` | 0 | 4/4 тест |
| PR #1 сүүлчийн commit | `b8b5e28` | 0 | 11/11 тест |
| PR #2 эхний commit | `561ed1c` | 1 | Checkstyle 6 зөрчил |
| PR #2 хоёр дахь commit | `f5abe81` | 1 | JaCoCo 70% / 80% |
| PR #2 гурав дахь commit | `d80cd6b` | 0 | 14/14 тест |

### Maven lifecycle

Checkstyle нь Maven-ийн validate шатанд ажилладаг. Validate дээр алдаа гарвал build зогсож, test шатны Surefire болон verify шатны JaCoCo ажиллахгүй. Хэв маяг засагдмагц тестүүд ажиллаж, JaCoCo 0.70 хамралтыг 0.80 босготой харьцуулж алдаа илрүүлсэн. Тестүүд нэмэгдсэн дараагийн build-д гурван хаалга бүгд ногоон болсон.

## 5. Дүгнэлт

AI review нь int overflow-ийн зан төлөвийг тодорхой баримтжуулах шаардлагатайг болон тэг хүртвэрийн тест дутууг илрүүлсэн. Checkstyle кодын хэв маягийн зургаан тодорхой зөрчлийг автоматаар олсон. JaCoCo шинэ percentOf-ийн мөрүүд тестээр хамрагдаагүйг 70 хувийн хамралтаар илэрхийлсэн. Тус тусдаа commit нь алдаа гарах шалтгааныг ялгаж, засварын үр нөлөөг шалгахад хялбар болгосон. Жижиг PR-тай байх нь review хийх өөрчлөлтийн хүрээг багасгаж, CI-ийн үр дүнг мөрдөх боломж олгодог. Ногоон CI нь merge хийхийн өмнөх автомат баталгаа болох боловч хүний review-г бүрэн орлохгүй. Main branch-ийн хамгаалалт идэвхтэй болсон бөгөөд хүний review болон автомат CI-ийг хамтад нь ашиглах нь зүйтэй.

## Локал давтан ажиллуулах

```bash
mvn -B verify
```

Java/Maven хувилбарын мэдээллийг оюутны өөрийн Debian терминалын бодит гаралтаар сольсон. Maven build-ийн түүхэн үр дүнг GitHub Actions терминал дээр бодит `tee` командаар дахин баталгаажуулсан; оюутны өөрийн локал Maven build-ийн гаралт ирээгүй тул хувийн компьютерийн build ажиллуулсан гэж тэмдэглээгүй. GitHub Actions дээрх git push туршилт `tee` ашиглан бодит GitHub GH013 татгалзлыг авсан.
