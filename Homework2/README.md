# مشروع إدارة طلبات التجارة الإلكترونية
## واجب الأنماط التصميمية (Design Patterns)

### معلومات المجموعة

**رقم الجروب:** .................... *(يُستكمل قبل التسليم)*

| اسم الطالب | الرقم الامتحاني |
|---|---:|
| سارة أنور الجرماني | 1721122998 |
| سنا نزيه عيد | 1721122862 |
| كرم غسان الهادي | 1721144892 |
| مرشد خليل منصور | 1721123250 |
| محمد رامي طنطا | 1714039813 |

---

## 1. طريقة تشغيل المشروع

### المتطلبات
- تثبيت Java Development Kit (JDK).
- تثبيت Visual Studio Code مع إضافة **Extension Pack for Java**.

### التشغيل من Visual Studio Code
1. فك ضغط مجلد `Homework2`.
2. افتح المجلد `Homework2` نفسه في Visual Studio Code.
3. افتح الملف `src/homework2/Main.java`.
4. اضغط **Run** فوق الدالة `main`.
5. استخدم قائمة الأوامر التي تظهر في نافذة Terminal.

### التشغيل من الطرفية (اختياري)
من داخل مجلد `Homework2` نفّذ:

```bash
javac -d out $(find src -name "*.java")
java -cp out homework2.Main
```

على Windows PowerShell يمكن استخدام زر Run في VS Code لتجنب اختلاف صيغة أمر `find`.

---

## 2. جدول الأنماط التصميمية

| النمط | الكلاسات والواجهات | الملفات (`.java`) | المشكلة التي يحلها |
|---|---|---|---|
| **State** | `Order`, `OrderState`, `PendingState`, `PaidState`, `ShippedState`, `DeliveredState`, `CancelledState` | `src/homework2/state/Order.java`, `src/homework2/state/OrderState.java`, `src/homework2/state/PendingState.java`, `src/homework2/state/PaidState.java`, `src/homework2/state/ShippedState.java`, `src/homework2/state/DeliveredState.java`, `src/homework2/state/CancelledState.java` | تنظيم حالات الطلب ومنع الانتقالات غير المسموح بها. |
| **Strategy** | `PaymentStrategy`, `PaymentContext`, `CardPayment`, `CashOnDelivery` | `src/homework2/strategy/PaymentStrategy.java`, `src/homework2/strategy/PaymentContext.java`, `src/homework2/strategy/CardPayment.java`, `src/homework2/strategy/CashOnDelivery.java` | دعم طرق دفع متعددة وإمكانية تبديل الطريقة أثناء التشغيل. |
| **Adapter** | `PayPalAdapter`, `ExternalPayPalLib` | `src/homework2/adapter/PayPalAdapter.java`, `src/homework2/adapter/ExternalPayPalLib.java` | جعل مكتبة PayPal ذات الواجهة المختلفة متوافقة مع `PaymentStrategy`. |
| **Facade** | `CheckoutFacade`, `InventoryService`, `ShippingService`, `NotificationService` | `src/homework2/facade/CheckoutFacade.java`, `src/homework2/facade/InventoryService.java`, `src/homework2/facade/ShippingService.java`, `src/homework2/facade/NotificationService.java` | تقديم واجهة واحدة تنسق خطوات إتمام الطلب بدل التعامل مع كل خدمة مباشرة. |
| **Decorator** | `OrderService`, `BasicOrderService`, `OrderServiceDecorator`, `LoggingDecorator`, `CachingDecorator` | `src/homework2/decorator/OrderService.java`, `src/homework2/decorator/BasicOrderService.java`, `src/homework2/decorator/OrderServiceDecorator.java`, `src/homework2/decorator/LoggingDecorator.java`, `src/homework2/decorator/CachingDecorator.java` | إضافة Logging وCaching دون تعديل الخدمة الأساسية. |

---

## 3. مخطط UML Class Diagram

يوضح المخطط الكلاسات والواجهات والعلاقات بينها، مع الإشارة إلى الأنماط الخمسة.

![UML Class Diagram](UML_Class_Diagram.png)

مصدر المخطط القابل للتعديل: `UML_Class_Diagram.mmd`.

---

## 4. أمثلة التشغيل والاختبار

القائمة الرئيسية في التطبيق:

1. Create Order
2. Choose Payment
3. Pay / Complete Checkout
4. Ship Order
5. Deliver Order
6. Cancel Order
7. Show Order Status
8. Exit

تم إرفاق لقطات شاشة للاختبارات التالية ضمن مجلد `Screenshots`:
- نجاح الدفع بالبطاقة الائتمانية.
- نجاح الدفع عند الاستلام.
- نجاح الدفع باستخدام PayPal عبر `PayPalAdapter`.
- منع انتقال غير مسموح به (محاولة شحن طلب تم تسليمه).
- اختبار Logging وCaching وإظهار cache hit بعد الطلب الأول.

**مثال مختصر لمخرجات الدفع بالبطاقة:**

```text
--- CHECKOUT STARTED ---
Checking product inventory...
Inventory available.
Paid 500.0 using Credit Card.
Preparing shipping...
Shipping prepared.
Sending notification...
Notification sent.
--- CHECKOUT COMPLETED ---
```

إذا حاول المستخدم إتمام Checkout لطلب ليس في حالة `PendingState`، يرفض النظام العملية قبل تنفيذ الدفع.

---

## 5. شرح الأنماط والفرق بين Strategy وAdapter

الشرح المختصر لكل نمط، ومكان تطبيقه وسبب اختياره، موجود في الملف:

[Pattern_Explanation.md](Pattern_Explanation.md)

**الفرق الأساسي:** Strategy يتيح تبديل طريقة الدفع المستخدمة، أما Adapter فيحوّل واجهة مكتبة PayPal الخارجية لتتوافق مع واجهة الدفع التي يعتمدها النظام.

---

**ملاحظة قبل التسليم:** يرجى تعبئة رقم الجروب في الأعلى، ثم رفع مجلد `Homework2` داخل مستودع GitHub القديم نفسه، دون إنشاء مستودع جديد أو تعديل ملفات Homework1.
