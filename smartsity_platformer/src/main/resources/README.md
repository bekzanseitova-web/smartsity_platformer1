# SmartCity Platformer

##  Жобаның мақсаты
SmartCity Platformer — азаматтардың қалалық мәселелерді (жол, жарық, қоқыс және т.б.) онлайн түрде әкімдікке жіберуін жеңілдететін веб-платформа.  
Жүйе арқылы азаматтар арыз қалдырып, мәселенің күрделілік деңгейін көрсете алады және сауалнама арқылы қоғамдық пікірді жинақтауға мүмкіндік бар.

---

## ⚙ Технологиялар
- **Backend:** Java (Spring Boot)
- **Frontend:** HTML, CSS (Bootstrap)
- **Дерекқор:** PostgreSQL / H2 (жергілікті нұсқада)
- **IDE:** IntelliJ IDEA
- **Модель:** MVC (Controller – Service – Repository – Model құрылымы)

---

##  Жоба құрылымы
smartcity_platformer/
│
├── src/
│ ├── main/
│ │ ├── java/com/example/smartcity_platformer/
│ │ │ ├── controller/
│ │ │ │ ├── HomeController.java
│ │ │ │ ├── CitizenController.java
│ │ │ │ └── ReportController.java
│ │ │ ├── model/
│ │ │ │ ├── Citizen.java
│ │ │ │ └── Report.java
│ │ │ ├── service/
│ │ │ │ ├── CitizenService.java
│ │ │ │ └── ReportService.java
│ │ │ └── SmartcityPlatformerApplication.java
│ │ └── resources/
│ │ ├── static/
│ │ └── templates/
│ │ ├── index.html
│ │ ├── citizens.html
│ │ └── reports.html
│ └── test/
│
├── README.md
└── application.properties

---

## 🚀 Қолдану нұсқаулығы
1. IntelliJ IDEA ашып, `smartcity_platformer` жобасын импортта.
2. `SmartcityPlatformerApplication.java` файлын іске қос.
3. Браузерде аш: [http://localhost:8080](http://localhost:8080)
4. Мысалы:
    - `/citizens` → азаматтар тізімі
    - `/reports` → мәселелер тізімі
    - `/` → басты бет

---

## 🧠 Функционалдық мүмкіндіктер
- Азамат тіркеліп, мәселе жөнінде өтініш қалдыра алады
- Әр мәселенің **күрделілік деңгейі** көрсетіледі
- **Сауалнама** режимі бар (қала тұрғындарының пікірін білу үшін)
- Әкімдік қызметкері кіріп, **өтініштерді тексереді және өңдейді**
- Жүйе администраторы **қызметкерлерді тексеруден өткізеді**

---

## 🔒 Рөлдер
| Рөл | Мүмкіндігі |
|-----|-------------|
| Азамат | Арыз қалдыру, сауалнамаға қатысу |
| Әкімдік қызметкері | Мәселелерді қарау және жауап беру |
| Администратор | Қызметкерлерді тіркеу және жүйені бақылау |

---

## 🧱 Архитектура
- **Model:** Entity кластар (Citizen, Report)
- **Repository:** Мәліметтер базасымен байланыс
- **Service:** Негізгі бизнес логика
- **Controller:** Web сұраныстарды өңдеу
- **View:** HTML беттер (Thymeleaf/Bootstrap)

---

## 👥 Авторы
**Сейтов Бекжан**  
Astana IT University колледжі, 3-курс, 1-семестр  
Жоба: “Ақылды қала платформасы”
