# Booking Automation Suite

ეს პროექტი არის [Booking.com](https://www.booking.com)-ის UI ტესტირების ავტომატიზაციის ჩარჩო. ის ამოწმებს სასტუმროების ძებნას, ფილტრებს, დახარისხებას, გვერდის ადაპტურობას სხვადასხვა მოწყობილობაზე და Data-Driven ტესტებს, სადაც ტესტის მონაცემები მოდის SQL Server ბაზიდან. ანგარიშებისთვის გამოიყენება Allure.

## გამოყენებული ტექნოლოგიები

| ტექნოლოგია | დანიშნულება |
|---|---|
| Java 17 | პროგრამირების ენა |
| Maven | პროექტის მართვა და დამოკიდებულებები |
| Playwright 1.52.0 | ბრაუზერის ავტომატიზაცია (Chromium, WebKit) |
| TestNG 7.10.1 | ტესტების გაშვება, პარამეტრიზაცია, პარალელური გაშვება |
| MS SQL Server (mssql-jdbc 12.8.1) | ტესტის მონაცემების წამოღება ბაზიდან |
| Allure 2.27.0 + AspectJ | ტესტის ანგარიშები და ბიჯების ლოგირება |

## პროექტის სტრუქტურა

Page Object + Step პატერნზეა აგებული:

```
src
├── main
│   ├── java
│   │   ├── pages/        # ელემენტების ლოკატორები (Home, Offers, Desktop, Tablet, Mobile ...)
│   │   ├── steps/        # ტესტის ბიჯები (@Step ანოტაციით Allure-სთვის)
│   │   ├── Enums/        # ReservationPolicy, ReviewScore - ფილტრების მნიშვნელობები
│   │   ├── model/        # offers - შეთავაზების მოდელი
│   │   ├── data/         # Constants, dataProvider (TestNG DataProvider ბაზიდან)
│   │   └── utils/        # MSSQLConnection, DBConfiguration, DatabaseSteps
│   └── resources/
│       └── database.properties   # ბაზასთან დაკავშირების პარამეტრები
└── test
    ├── java
    │   ├── Base.java                   # ბრაუზერის გაშვება ძირითადი ტესტებისთვის
    │   ├── baseforUI.java              # ბრაუზერის გაშვება (chrome/webkit) ადაპტურობის ტესტებისთვის
    │   ├── CoreFunctionalityTests.java # ძირითადი ფუნქციონალი
    │   ├── UIResponsivenessTest.java   # ადაპტურობა
    │   ├── DataDrivenTest.java         # ტესტები ბაზის მონაცემებით
    │   └── BookingMockTests.java       # API მოქი (ამჟამად დაკომენტარებულია)
    └── resources/allure.properties
testNG.xml                              # TestNG suite
```

## რას ამოწმებს ტესტები

### CoreFunctionalityTests
ტესტები ერთმანეთზეა დამოკიდებული (`dependsOnMethods`) და სრულდება თანმიმდევრობით:

1. **searchTest** – ძებნა მიმართულებით (Tbilisi), თარიღებითა და სტუმრების რაოდენობით; შედეგად ჩანს სასტუმროების შეთავაზებები.
2. **filterApplicationTest** – ფილტრები შეფასებით („Wonderful: 9+“) და დაჯავშნის პირობით („Free cancellation“, „No prepayment“); ყველა შეთავაზება შეესაბამება არჩეულ ფილტრს.
3. **sortByPrice** – დახარისხება ფასით (დაბლიდან მაღლისკენ) და ფასების თანმიმდევრობის შემოწმება.

### UIResponsivenessTest
| ტესტი | Viewport | რას ამოწმებს |
|---|---|---|
| DesktopTest | 1920x1080 | ჰამბურგერ მენიუ არ ჩანს |
| TabletTest | 768x1023 | საძიებო ზოლი ჩანს |
| MobileTest | 375x667 | ჰამბურგერ მენიუ ჩანს, ფუტერის ლინკები ვერტიკალურადაა განლაგებული |

ტესტები გადის ორ ბრაუზერზე: Chrome (Chromium) და WebKit.

### DataDrivenTest
**fillBooking** – ჯავშნის ფორმას ავსებს მონაცემებით (მიმართულება, check-in, check-out, სტუმრების რაოდენობა), რომლებიც იკითხება SQL Server-ის ცხრილიდან `booking_cases` `@DataProvider`-ის მეშვეობით.

### BookingMockTests
Playwright-ის `page.route` გამოყენებით ცარიელი სია, ნელი პასუხი და 500 შეცდომა. ეს ტესტები ამჟამად დაკომენტარებულია და გამორთულია.

## გაშვების წინაპირობები

- JDK 17
- Maven
- ინტერნეტ კავშირი
- SQL Server (მხოლოდ `DataDrivenTest`-ისთვის) და მასში ცხრილი `booking_cases` სვეტებით: `id`, `destination`, `check_in`, `check_out`, `guests`
- Allure Commandline (ანგარიშის საყურებლად)

Playwright-ის ბრაუზერები პირველ გაშვებისას ავტომატურად ჩამოიტვირთება.

## ბაზის კონფიგურაცია

პარამეტრები იწერება `src/main/resources/database.properties` ფაილში:

```properties
db.url=jdbc:sqlserver://localhost\\SQLEXPRESS:<port>;database=<database>;trustServerCertificate=true;
db.username=<username>
db.password=<password>
```

## ტესტების გაშვება

```bash
git clone https://github.com/anakiladze1/booking-automation-suite.git
cd booking-automation-suite
mvn clean test
```

`testNG.xml` suite ორ ტესტს ერთდროულად (parallel, 2 thread) უშვებს: Chrome-ზე სამივე კლასს, WebKit-ზე კი მხოლოდ `UIResponsivenessTest`-ს. ბრაუზერი ინიშნება `browser` პარამეტრით.

ბრაუზერი იხსნება ხილვად რეჟიმში (`headless=false`) და ტესტები განზრახ ანელებულია (`slowMo=1500` მწმ).

## Allure ანგარიში

შედეგები ინახება `target/allure-results`-ში. ანგარიშის გასახსნელად:

```bash
allure serve target/allure-results
```

ტესტებზე გამოყენებულია `@Epic`, `@Feature`, `@Story`, `@Severity` ანოტაციები, ბიჯებზე კი `@Step`.

## ცნობილი შენიშვნები

- `PropertyDetailsConsistencyTest` (სიასა და დეტალურ გვერდზე სათაურის, შეფასებისა და მისამართის შედარება) დაკომენტარებულია.
- მობილურზე sticky ჰედერი არ ჩანს, ამიტომ ეს შემოწმება არ ტარდება.
- Booking.com-ზე review-ით დახარისხება არასწორად მუშაობდა, ამიტომ დახარისხება ფასით გაკეთდა.
