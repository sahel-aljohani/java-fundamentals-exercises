[English](WALKTHROUGH.md) | **العربية**

<div dir="rtl">

# شرح الكود: تمارين أساسيات جافا

قسم لكل برنامج:

1. MatrixAddition: جمع المصفوفات
2. TopTwoStudents: أعلى طالبين
3. MathPractice: تمرين العمليات الحسابية
4. ShapesPolymorphism: الأشكال وتعدد الأشكال
5. ExceptionHandlingDemo: التعامل مع الأخطاء

---

## 1. MatrixAddition: جمع المصفوفات
**الهدف:** يقرأ مصفوفتين 2×2 ويطبع مجموعهم.

### قراءة المصفوفات

</div>

```java
int rows = 2, cols = 2;
int[][] matrix1 = new int[rows][cols];
int[][] matrix2 = new int[rows][cols];

for (int i = 0; i < rows; i++) {
    for (int j = 0; j < cols; j++) {
        System.out.print("Enter value for matrix1[" + i + "][" + j + "]: ");
        matrix1[i][j] = scanner.nextInt();
    }
}
```

<div dir="rtl">

- `int[][]` **مصفوفة ثنائية الأبعاد**، يعني جدول فيه صفوف وأعمدة.
- **حلقات متداخلة**: الحلقة الخارجية `i` تختار الصف، والداخلية `j` تمر على كل عمود في هذا الصف.
- والرسالة توضح للمستخدم الخانة بالضبط، مثلاً `matrix1[0][1]`.

### الجمع: الدالة `addMatrix`

</div>

```java
public static int[][] addMatrix(int[][] a, int[][] b) {
    int rows = a.length;
    int cols = a[0].length;
    int[][] result = new int[rows][cols];
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            result[i][j] = a[i][j] + b[i][j];
        }
    }
    return result;
}
```

<div dir="rtl">

- `a.length` عدد الصفوف، و`a[0].length` عدد الأعمدة في أول صف. فالدالة ما تعتمد على الرقم 2، وتشتغل على أي حجم مصفوفة.
- كل خانة في الناتج مجموع الخانتين اللي في نفس المكان.

### الطباعة: الدالة `printMatrix`

</div>

```java
for (int[] row : matrix) {
    for (int value : row) {
        System.out.print(value + " ");
    }
    System.out.println();
}
```

<div dir="rtl">

حلقتين for محسّنة: الخارجية تاخذ كل صف، وهو بنفسه مصفوفة `int[]`، والداخلية تاخذ كل قيمة في الصف.

**مثال:**

</div>

```
[1 2]   [5 6]   [ 6  8]
[3 4] + [7 8] = [10 12]
```

<div dir="rtl">

---

## 2. TopTwoStudents: أعلى طالبين
**الهدف:** يقرأ الأسماء والدرجات، ويطبع صاحب أعلى درجة وصاحب ثاني أعلى درجة.

</div>

```java
int score,
    highest = 0,
    secondHigest = 0;
String name = "",
    student1 = "",
    student2 = "";
```

<div dir="rtl">

- `highest` و`student1` لأعلى درجة وصاحبها.
- `secondHigest` و`student2` لثاني أعلى درجة وصاحبها.

### المنطق مع كل طالب جديد

</div>

```java
if (i == 0) {
    highest = score;
    student1 = name;
}
else if (i == 1 && score > highest) {
    secondHigest = highest;
    highest = score;
    student2 = student1;
    student1 = name;
}
else if (i == 1) {
    secondHigest = score;
    student2 = name;
}
else if (i > 1 && score > highest && score > secondHigest) {
    secondHigest = highest;
    student2 = student1;
    highest = score;
    student1 = name;
}
else if (i > 1 && score > secondHigest) {
    student2 = name;
    secondHigest = score;
}
```

<div dir="rtl">

| الحالة | وش يصير |
|---|---|
| أول طالب | يصير هو الأعلى |
| ثاني طالب، وأعلى من الأول | الأول ينزل للمركز الثاني، والجديد يصير الأعلى |
| ثاني طالب، ومو أعلى | يصير هو الثاني |
| طالب بعدهم، وصار هو الأعلى | الأعلى القديم ينزل للمركز الثاني، والجديد ياخذ الأول |
| طالب بعدهم، بين الاثنين | ياخذ مكان الثاني |
| طالب بعدهم، أقل من الاثنين | ما يتغير شي |

أهم نقطة: لما تجي درجة أعلى جديدة، الأعلى القديم **ينزل** للمركز الثاني، ما ينحذف.

**مثال:** A درجته 80، وB درجته 95، وC درجته 70. الأعلى **B**، والثاني **A**.

---

## 3. MathPractice: تمرين العمليات الحسابية
**الهدف:** المستخدم يختار عملية، والبرنامج يطبقها على رقمين عشوائيين من 0 إلى 10.

</div>

```java
while (opChoice >= 1 || opChoice <= 5) {
    opChoice = S.nextInt();
    if (opChoice < 1 || opChoice > 5) {
        System.out.println("End of program!");
        break;
    }
    double num1 = R.nextInt(11);
    double num2 = R.nextInt(11);
```

<div dir="rtl">

- `R.nextInt(11)` يعطي رقم صحيح عشوائي من 0 إلى 10.
- أي رقم برا 1 إلى 5 يوقف البرنامج بـ **`break`**. وشرط `while` دايماً صحيح، لأن أي رقم يا أكبر من أو يساوي 1 يا أصغر من أو يساوي 5، فالخروج الحقيقي يكون بـ `break`.

### العمليات

</div>

```java
switch (opChoice) {
    case 1: result = add(num1, num2);      ...
    case 2: result = subtract(num1, num2); ...
    case 3: result = multiply(num1, num2); ...
    case 4: result = divide(num1, num2);   ...
    case 5: result = power(num1, num2);    ...
}
```

<div dir="rtl">

كل عملية في دالة صغيرة لحالها، وهذا يخلي `main` قصيرة.

</div>

```java
public static double subtract(double num1, double num2) {
    if (num1 < num2) {
        double temp = num1;
        num1 = num2;
        num2 = temp;
    }
    return num1 - num2;
}
```

<div dir="rtl">

دالتين `subtract` و`divide` **تبدلان** الرقمين عشان يجي الأكبر أول. فالطرح ما يطلع ناتجه سالب أبداً، والسطر اللي ينطبع، وهو يستخدم `Math.max` و`Math.min`، يطابق الحسبة.

### الطباعة المنسقة

</div>

```java
System.out.printf("Division: %.0f / %.0f = %.2f%n", Math.max(num1, num2), Math.min(num1, num2), result);
```

<div dir="rtl">

- `%.0f` يطبع الرقم بدون كسور، و`%.2f` يطبعه برقمين بعد الفاصلة، و`%n` ينزل سطر جديد.

> القسمة على 0 بنوع `double` ما تطيّح البرنامج في جافا. تطبع `Infinity`، أو `NaN` لو كانت 0 على 0.

---

## 4. ShapesPolymorphism: الأشكال وتعدد الأشكال
**الهدف:** يوضح تعدد الأشكال، يعني نفس استدعاء الدالة ويطلع سلوك مختلف.

</div>

```java
class Shape {
    void calculateArea() {
        System.out.println("Unknown shape");
    }
}

class Circle extends Shape {
    private double radius;
    ...
    @Override
    void calculateArea() {
        System.out.println("Circle area: " + (Math.PI * radius * radius));
    }
}
```

<div dir="rtl">

- `Shape` هو الكلاس الأب، وفيه `calculateArea` عامة.
- `Circle` و`Rectangle` **يعيدون تعريفها** بقانونهم الخاص: πr² للدائرة، والطول × العرض للمستطيل.

</div>

```java
Shape[] shapes = new Shape[3];
shapes[0] = new Circle(5);
shapes[1] = new Rectangle(4, 6);
shapes[2] = new Rectangle(4, 7);

for (int i = 0; i < shapes.length; i++) {
    shapes[i].calculateArea();
}
```

<div dir="rtl">

- نوع المصفوفة `Shape`، بس فيها دائرة ومستطيلين. يعني متغير من نوع الأب يقدر يحمل كائن من نوع الابن.
- الحلقة تستدعي نفس الدالة كل مرة، بس جافا تشغّل نسخة **الكائن الحقيقي**:

</div>

```
Circle area: 78.53981633974483
Rectangle area: 24.0
Rectangle area: 28.0
```

<div dir="rtl">

وهذا هو **تعدد الأشكال**. ولو أضفت شكل جديد، مثلاً مثلث، ما تحتاج تغير شي في الحلقة.

---

## 5. ExceptionHandlingDemo: التعامل مع الأخطاء
**الهدف:** يسوي أربع أخطاء مشهورة بشكل متعمد، ويتعامل مع كل واحد بدون ما يطيح البرنامج.

</div>

```java
try {
    int i = 10/0 ;
} catch (ArithmeticException e){
    System.out.println("Error 1");
} finally {
    System.out.println("تنفيذ هذا السطر دائما(1)");
}
```

<div dir="rtl">

- **`try`**: الكود اللي ممكن يطلع فيه خطأ.
- **`catch`**: يشتغل بس إذا صار هذا النوع من الخطأ.
- **`finally`**: يشتغل **دايماً**، صار خطأ أو لا. ويستخدم للتنظيف، مثل تسكير الملفات.

| الجزء | الخطأ المتعمد | الاستثناء اللي انمسك |
|---|---|---|
| 1 | `10 / 0` | `ArithmeticException` |
| 2 | `y.length()` و`y` قيمتها `null` | `NullPointerException` |
| 3 | `x[4]` في مصفوفة فيها 3 عناصر بس | `ArrayIndexOutOfBoundsException` |
| 4 | العمر −5 | `IllegalArgumentException`، ونرميه بأنفسنا |

### رمي استثناء من عندك

</div>

```java
int age = -5;
if (age < 0) {
    throw new IllegalArgumentException("العمر لا يمكن أن يكون أقل من صفر");
}
```

<div dir="rtl">

جافا ما فيها قاعدة تمنع العمر السالب، فالبرنامج **يرمي** استثناء بنفسه مع رسالة "العمر لا يمكن أن يكون أقل من صفر". و`e.getMessage()` داخل `catch` يطبع هذي الرسالة.

</div>
