# Лаборатори №15 — Git workflow, PR review ба CI

**Оюутан:** М. Билгүүн-Эрдэнэ  
**Оюутны код:** B222270046  
**Хичээл:** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест  
**Гүйцэтгэсэн хэлбэр:** Ганцаарчилсан

## Ашигласан орчин

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Tools\apache-maven-3.9.9
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 10", version: "10.0", arch: "amd64", family: "windows"
```

## Лабораторийн зорилго

Git ашиглан салбар үүсгэх, Pull Request нээх, кодын хяналт хийх,
тасралтгүй интеграцын шалгалтуудыг ажиллуулах болон хамгаалагдсан
үндсэн салбарт өөрчлөлт нэгтгэх үйл явцыг турших зорилготой.

## 1. Репозиторийн тохиргоо болон салбарын хамгаалалт

Эхлэлийн төслийг GitHub репозиторт байршуулж, Maven verify
командаар анхны шалгалтыг ажиллуулсан.

| Шалгуур | Үр дүн |
|---|---|
| Анхны тестийн тоо | 4 |
| Checkstyle зөрчил | 0 |
| JaCoCo хамралтын шаардлага | Хангасан |
| Build | SUCCESS |

### Main салбарын хамгаалалт

GitHub Rulesets ашиглан дараах тохиргоог хийсэн.

| Тохиргоо | Утга |
|---|---|
| Ruleset нэр | Protect main |
| Target branch | main |
| Enforcement | Active |
| Require a pull request before merging | Идэвхтэй |
| Required approvals | 0 |
| Required status check | build |
| Require branches to be up to date | Идэвхтэй |
| Block force pushes | Идэвхтэй |
| Restrict deletions | Идэвхтэй |
| Bypass list | Хоосон |

Ганцаарчилсан хувилбараар гүйцэтгэсэн тул шаардлагатай
зөвшөөрлийн тоог 0 болгосон.

### Шууд push хийх туршилт

Main салбар дээр түр өөрчлөлт хийж commit үүсгэн шууд push
хийхэд GitHub дараах байдлаар татгалзсан.

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.        
remote: - Changes must be made through a pull request.        
remote: - Required status check "build" is expected.        
```

Ингэснээр үндсэн салбарын хамгаалалт ажиллаж байгааг баталгаажуулсан.
Туршилтын commit-ийг локал салбараас буцаасан.

- [Анхны шалгалтын үр дүн](results/mvn-verify-start.txt)
- [Шууд push хийх туршилтын үр дүн](results/direct-push-rejected.txt)

## 2. Pull Request №1 — Үржүүлэх болон хуваах үйлдэл

[Pull Request №1](https://github.com/Zekken544/Test_Lab15/pull/1)

`feature/multiply-divide` салбар үүсгэж Calculator класст
multiply болон divide методуудыг нэмсэн.

### Хэрэгжүүлсэн үйлдлүүд

| Метод | Үүрэг |
|---|---|
| multiply(a, b) | Хоёр тооны үржвэрийг буцаана. |
| divide(a, b) | Хоёр тооны бүхэл хуваалтын үр дүнг буцаана. |
| divide(a, 0) | IllegalArgumentException шиднэ. |

### Нэгжийн тест

JUnit 5 ашиглан эерэг, сөрөг, тэг болон хязгаарын
утгуудад тулгуурласан тестүүд бичсэн.

| Туршилт | Хүлээгдэж буй үр дүн |
|---|---|
| multiply(6, 4) | 24 |
| multiply(8, 0) | 0 |
| multiply(-3, 5) | -15 |
| multiply(-3, -4) | 12 |
| divide(10, 2) | 5 |
| divide(-7, 2) | -3 |
| divide(10, 0) | IllegalArgumentException |
| divide(12, -1) | -12 |

Эхний хувилбарт 11 шинэ тест нэмснээр нийт 15 тест амжилттай
ажилласан. Кодын хяналтын дараа нэг тест нэмж нийт 16 болгосон.

- [PR №1 тестийн үр дүн](results/mvn-verify-pr1.txt)
- [Засварын дараах үр дүн](results/mvn-verify-review.txt)

## 3. Кодын хяналт (Code Review)

Pull Request нээснээс хойш нэг цагаас дээш хугацааны дараа
review-checklist.md файлын дагуу өөрийн кодыг дахин шалгасан.
Хоёр олдворыг GitHub дээр тухайн кодын мөрөнд сэтгэгдэл болгон
оруулж, засвар хийсний дараа хариулт бичсэн.

### Өөрийн хяналтын олдворууд

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| Үлдэгдэлтэй хуваалтын тайлбар дутуу | Уншигдах байдал | Зассан. Javadoc тайлбарт бутархай хэсгийг таслах зарчим болон жишээ нэмсэн. |
| Exception-ийн мэдээллийг шалгаагүй | Тестүүд | Зассан. getMessage() ашиглан алдааны мэдээллийг давхар шалгасан. |

### AI ашигласан кодын хяналт

ChatGPT ашиглан өөрчлөгдсөн кодыг checklist-ийн зургаан
чиглэлээр шалгуулсан.

| Олдвор | Чиглэл | Шийдвэр |
|---|---|---|
| Үржвэрийн overflow | Зөв байдал | Хэрэгжүүлээгүй. Даалгаварт overflow-ийн тусгай зохицуулалт заагаагүй. |
| Exception-ийн мэдээллийг шалгаагүй | Тестүүд | Зөвшөөрч зассан. |
| -1 хуваагчийн тест байхгүй | Тестүүд | Зөвшөөрч шинэ тест нэмсэн. |
| divide методын тайлбар дутуу | Уншигдах байдал | Зөвшөөрч тайлбарыг дэлгэрүүлсэн. |

Хяналтын дараах засварыг 8c125bb commit-д тусад нь оруулсан.
CI амжилттай ажилласны дараа Squash and merge ашиглан
үндсэн салбарт нэгтгэсэн.

- [AI review](review-ai.md)
- [Review болон хариултууд](https://github.com/Zekken544/Test_Lab15/pull/1)
- [Засварын commit](https://github.com/Zekken544/Test_Lab15/commit/8c125bb)

## 4. Pull Request №2 — CI шалгалтын туршилт

[Pull Request №2](https://github.com/Zekken544/Test_Lab15/pull/2)

`feature/percent` салбар үүсгэж хувь тооцоолох percentOf
метод нэмсэн. CI шалгалтуудын ажиллах дарааллыг гурван
тусдаа commit ашиглан туршсан.

### 4.1. Checkstyle шалгалтыг зориудаар унагах

Эхний хувилбарт дараах кодыг оруулсан.

```java
public double Percent_Of(int a, int b) {
    if (b == 0) return 0;
    return a*100.0/b;
}
```

| Зөрчил | Тоо |
|---|---:|
| MethodName | 1 |
| NeedBraces | 1 |
| WhitespaceAround | 4 |
| Нийт | 6 |

Шалгалтын логийн хэсэг

```text
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:40:19: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'. [MethodName]
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:41:9: 'if' construct must use '{}'s. [NeedBraces]
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:42:17: '*' is not followed by whitespace. [WhitespaceAround]
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:42:17: '*' is not preceded with whitespace. [WhitespaceAround]
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:42:23: '/' is not followed by whitespace. [WhitespaceAround]
[ERROR] C:\Users\Kass.mn\Desktop\New folder\Lab15\src\main\java\mn\edu\must\sqat\Calculator.java:42:23: '/' is not preceded with whitespace. [WhitespaceAround]
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-checkstyle-plugin:3.3.1:check (checkstyle-check) on project lab15-review-ci: You have 6 Checkstyle violations. -> [Help 1]
```

Checkstyle нь Maven-ийн validate үе шатанд ажилладаг.
Энэ шатанд зөрчил илэрсэн тул build зогсож, дараагийн
test болон verify үе шатанд хүрээгүй. Иймээс эхний логт
JaCoCo хамралтын шалгалтын үр дүн гараагүй.

[Checkstyle лог](results/pr2-1-checkstyle.txt)

### 4.2. JaCoCo хамралтын шалгалтыг унагах

Методын нэрийг camelCase болгож, if нөхцөлд хаалт нэмэн,
операторуудын зайг зассан. Шинэ методод тест нэмээгүй.

```java
public double percentOf(int a, int b) {
    if (b == 0) {
        return 0;
    }
    return a * 100.0 / b;
}
```

Checkstyle болон 16 нэгжийн тест амжилттай ажилласан боловч
шинэ методын мөрүүд тестэд хамрагдаагүй тул мөрийн хамралт
70% болсон.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

Шаардлагатай доод хэмжээ 80% байсан учраас build амжилтгүй болсон.

[JaCoCo лог](results/pr2-2-coverage.txt)

### 4.3. Нэгжийн тест нэмэх

percentOf методод дараах зургаан тест нэмсэн.

| Оролт | Хүлээгдэж буй утга |
|---|---:|
| percentOf(25, 50) | 50 |
| percentOf(10, 0) | 0 |
| percentOf(0, 100) | 0 |
| percentOf(-25, 100) | -25 |
| percentOf(1, 3) | 33.333333 орчим |
| percentOf(150, 100) | 150 |

Бутархай үр дүнг шалгахдаа 0.0001 нарийвчлал ашигласан.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 22, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.243 s -- in mn.edu.must.sqat.CalculatorTest
[INFO] Tests run: 22, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

[Эцсийн шалгалтын лог](results/pr2-3-green.txt)

### 4.4. CI шалгалтын харьцуулалт

| Commit | Checkstyle | JUnit | JaCoCo | Үр дүн |
|---|---|---|---|---|
| 49566bb | 6 зөрчил | Ажиллаагүй | Ажиллаагүй | FAILURE |
| 12e3e8e | Тэнцсэн | 16/16 | 70% | FAILURE |
| 87c8df0 | Тэнцсэн | 22/22 | Шаардлага хангасан | SUCCESS |

### GitHub Actions

- [Эхний шалгалт — Checkstyle](https://github.com/Zekken544/Test_Lab15/actions/runs/50624969085)
- [Хоёр дахь шалгалт — JaCoCo](https://github.com/Zekken544/Test_Lab15/actions/runs/50625306490)
- [Гурав дахь шалгалт — Амжилттай](https://github.com/Zekken544/Test_Lab15/actions/runs/50625508556)

Шалгалтууд амжилттай болсны дараа өөрийн кодыг дахин
хянаж, Pull Request-ийг үндсэн салбарт нэгтгэсэн.

## 5. Дүгнэлт

Энэ лабораторийн ажлаар Git салбар ашиглан хөгжүүлэлт хийхээс эхлээд өөрчлөлтийг үндсэн салбарт нэгтгэх хүртэлх үйл явцыг туршсан.
Кодын хяналтаар автомат шалгалтаар илрээгүй тайлбарын дутагдал болон тестийн шалгалт дутуу байгааг олж харсан.
Checkstyle нь анзааралгүй өнгөрөөж болох кодын хэв маягийн зургаан зөрчлийг илрүүлсэн.
Бүх нэгжийн тест амжилттай ажилласан ч шинэ код тестэд хамрагдаагүй тохиолдолд хамралтын шаардлага хангагдахгүй болохыг JaCoCo-ийн туршилтаар ойлгосон.
Өөрчлөлтүүдийг тусдаа commit болгосноор алдаа аль шатанд үүссэнийг тодорхойлоход хялбар байсан.
Жижиг Pull Request үүсгэж, өөрчлөлт бүрийн дараа шалгалт ажиллуулах нь алдааг хурдан засахад үр дүнтэй байсан.
Цаашид курсын төсөлдөө үндсэн салбарын хамгаалалт, кодын хяналт болон автомат тестийн шалгалтыг ашиглана.
