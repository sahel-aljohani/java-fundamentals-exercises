[English](README.md) | **العربية**

<div dir="rtl">

# تمارين أساسيات جافا

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)

مجموعة برامج قصيرة من أول مواد جافا درستها. وكل ملف يشتغل لحاله.

| الملف | وش يسوي | المفاهيم |
|---|---|---|
| `MatrixAddition.java` | يقرأ مصفوفتين 2×2 ويطبع مجموعهم | المصفوفات ثنائية الأبعاد، والحلقات المتداخلة، والدوال |
| `TopTwoStudents.java` | يقرأ أسماء الطلاب ودرجاتهم، ويطلع أعلى اثنين | الحلقات، والشروط، وتتبع أعلى قيمة |
| `MathPractice.java` | يطبق العملية اللي تختارها على رقمين عشوائيين | `switch`، و`Random`، والدوال، و`printf` |
| `ShapesPolymorphism.java` | يحسب مساحة الدوائر والمستطيلات | الوراثة، وتعدد الأشكال، وإعادة التعريف |
| `ExceptionHandlingDemo.java` | يمسك أخطاء التشغيل المشهورة | `try/catch/finally` و`throw` |

## هيكل المشروع
```
java-fundamentals-exercises/
├── src/
│   ├── MatrixAddition.java
│   ├── TopTwoStudents.java
│   ├── MathPractice.java
│   ├── ShapesPolymorphism.java
│   └── ExceptionHandlingDemo.java
└── docs/
    ├── WALKTHROUGH.md
    └── WALKTHROUGH.ar.md
```

## طريقة التشغيل
```bash
javac src/*.java
java -cp src MatrixAddition
```
وبدل `MatrixAddition` اكتب اسم أي ملف ثاني.

## شرح الكود
كل برنامج مشروح خطوة خطوة في **[docs/WALKTHROUGH.ar.md](docs/WALKTHROUGH.ar.md)**.

---
*عمل جامعي، نظم المعلومات، جامعة طيبة.*

</div>
