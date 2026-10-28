<<<<<<< HEAD
SE3 Lab 01 — Invoice Refactoring
1. Project Overview
This project refactors an invoice application for Software Engineering 3.

The original implementation is located in package s1.lab1, while the refactored implementation is located in package s1.lab2.

The main goal is to separate responsibilities, improve class cohesion, reduce unnecessary coupling, and preserve the original program's behavior and output.
2. Team Members
Team 1721122998 — confirm the names and university IDs, and replace the unverified GitHub display names with each member's actual username before submission.
-----------------------------------------------
| Full name | University ID | GitHub username | Role |

Sarah Al-Garmani | 1721122998 | sarahAl099 | Build lab2 and verification

Sana Eid | 1721122862 |Sana Eid | Build lab1

Karam Al-Hadi | 1721144892 |Karam Al-Hadi| README

Murshed Mansour | 1721123250 |Murshed Mansour| UML

Rami Tanta | 1714039813| Moh Rami Tanta| LCOM1 

---------------------------------------------------
3. Project Structure
se3-lab01-invoice-team1721122998/
├── src/
│   └── s1/
│       ├── lab1/
│       │   ├── Main.java
│       │   ├── Invoice.java
│       │   └── InvoiceItem.java
│       └── lab2/
│           ├── Main.java
│           ├── Invoice.java
│           ├── InvoiceItem.java
│           ├── InvoiceCalculator.java
│           ├── InvoiceFormatter.java
│           ├── InvoiceStorage.java
│           ├── DatabaseStorage.java
│           ├── FileStorage.java
│           ├── InvoiceSender.java
│           ├── EmailSender.java
│           ├── WhatsAppSender.java
│           └── InvoiceService.java
├── docs/
│   ├── uml-before.png
│   ├── uml-after.png
│   ├── verification-screenshots/
│   └── verification.pdf
├── README.md
└── .gitignore
## اﻟﺘﺸﻐﯿﻞ

`s1.lab1.Main` ﻋﻠﻰ Java Application ﺛﻢ Run As :اﻟﻨﺴﺨﺔ اﻟﻘﺪﯾﻤﺔ 
`s1.lab2.Main` ﻋﻠﻰ Java Application ﺛﻢ Run As :اﻟﻨﺴﺨﺔ اﻟﺠﺪﯾﺪة ## اﻟﺘﺼﻤﯿﻢ اﻟﺠﺪﯾ
ﺪ
docs/uml-before.png :ﻗﺒﻞ UML ﻣﺨﻄﻂ 
docs/uml-after.png :ﺑﻌﺪ UML ﻣﺨﻄﻂ 
The Eclipse project metadata files (such as .project and .classpath) should also be kept at the project root if the project was created as a plain Eclipse Java project.
5. Original Design
The original s1.lab1.Invoice class combines several responsibilities:
- Storing invoice information.
- Managing invoice items.
- Calculating totals, discounts, and taxes.
- Formatting and printing invoices.
- Saving invoice records.
- Initiating email and WhatsApp sending behavior.
Combining these responsibilities makes the class harder to maintain and modify. For example, changing the storage mechanism or invoice formatting can require changes to the same class.
5. Refactored Design
The refactored implementation separates responsibilities into dedicated classes and interfaces.
Class or Interface	Responsibility
Invoice	Holds invoice information and coordinates invoice data operations.
InvoiceItem	Represents an individual invoice item and its subtotal.
InvoiceCalculator	Calculates the invoice total, discount, and tax.
InvoiceFormatter	Formats invoice information into printable text.
InvoiceStorage	Defines the storage interface.
DatabaseStorage	Implements database-style record storage.
FileStorage	Implements file-style record storage.
InvoiceSender	Defines the sending interface.
EmailSender	Implements email sending behavior.
WhatsAppSender	Implements WhatsApp sending behavior.
InvoiceService	Coordinates storage and sending through injected dependencies.


6. Design Principles
Separation of Responsibilities
Calculation, formatting, storage, and sending are assigned to separate classes or interfaces.
Interfaces
InvoiceStorage abstracts storage operations, while InvoiceSender abstracts sending operations. This allows different implementations to be used through the same interface.
Dependency Injection
InvoiceService receives storage and sender implementations through its constructor instead of creating those dependencies internally. This makes implementations easier to replace and test.
Preserving Behavior
The refactored implementation is expected to preserve the original program's observable output, including the order of invoice details and the sending messages.
7. Business Rules
The application follows these rules:
1. Each item's subtotal is calculated as price × quantity.
2. A 5% discount is applied when the subtotal is strictly greater than 1000.
3. A 15% tax is applied after the discount.
4. The invoice total is displayed with two decimal places.
5. A subtotal equal to 1000 does not receive the discount.
6. The refactored implementation must preserve the original application's output.
Example Results
Item	Subtotal	Discount	Total Before Tax	Final Total
Book × 2 at 100	200.00	0.00	200.00	230.00
Computer × 1 at 1200	1200.00	60.00	1140.00	1311.00
Items with subtotal exactly 1000	1000.00	0.00	1000.00	1150.00


8. How to Run
Open the project in Visual Studio Code with a Java extension installed and a JDK configured.

Run the original implementation:
s1.lab1.Main
Run the refactored implementation:
s1.lab2.Main
In VS Code, open the relevant Main.java file and select Run Java above the main method, or use the Java Projects view to run the corresponding class.

Compare both outputs to verify that the refactored implementation preserves the original behavior. The output comparison should include both invoices, storage records, printed invoice text, sending messages, and calculated totals.
9. LCOM1 Analysis
LCOM1 measures the lack of cohesion between methods based on shared instance fields.

For this project's calculations:
- Constructors are excluded.
- Getters are excluded.
- Static fields are excluded.
- A pair is connected if both analyzed methods directly use at least one common instance field.
- P is the number of unconnected method pairs.
- Q is the number of connected method pairs.
The formula is:
LCOM1 = max(P - Q, 0)
For classes with no instance fields, the formula may produce zero because there are no method pairs, but this should not be interpreted as meaningful field-sharing cohesion. Such cases are marked N/A in the interpretation column.
9.1 Original s1.lab1.Invoice
The analyzed methods are:
- addItem()
- calculateTotal()
- printInvoice()
- saveToDatabase()
- sendEmail()
- sendwhatsapp()
The instance fields considered are number, customerEmail, and items. Static fields such as DATABASE and FILES are excluded.
Complete Method-Pair Table
Method Pair	Shared Instance Field	Result
addItem() – calculateTotal()	items	Connected
addItem() – printInvoice()	items	Connected
addItem() – saveToDatabase()	None	Unconnected
addItem() – sendEmail()	None	Unconnected
addItem() – sendwhatsapp()	None	Unconnected
calculateTotal() – printInvoice()	items	Connected
calculateTotal() – saveToDatabase()	None	Unconnected
calculateTotal() – sendEmail()	None	Unconnected
calculateTotal() – sendwhatsapp()	None	Unconnected
printInvoice() – saveToDatabase()	number	Connected
printInvoice() – sendEmail()	number	Connected
printInvoice() – sendwhatsapp()	number	Connected
saveToDatabase() – sendEmail()	number, customerEmail	Connected
saveToDatabase() – sendwhatsapp()	number, customerEmail	Connected
sendEmail() – sendwhatsapp()	number, customerEmail	Connected


LCOM1 Summary
Metric	Value
Analyzed methods	6
Total method pairs	15
Connected pairs (Q)	9
Unconnected pairs (P)	6
LCOM1	0


Calculation:
LCOM1 = max(P - Q, 0)
LCOM1 = max(6 - 9, 0) = 0
Although the original class has an LCOM1 value of zero under this direct-field-sharing calculation, it still combines several different responsibilities. LCOM1 alone does not establish that a class has a good design.
9.2 Refactored InvoiceItem
Instance fields: name, price, and qty.

The constructor and getters are excluded. The only remaining analyzed method is getSubtotal().
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0


Calculation:
LCOM1 = max(0 - 0, 0) = 0
There is only one analyzed method, so there are no method pairs to compare.
9.3 Refactored InvoiceCalculator
Instance fields: none.

Analyzed method: calculateTotal(List<InvoiceItem> items).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0
Interpretation	N/A — no instance fields


Calculation:
LCOM1 = max(0 - 0, 0) = 0
The class has no instance fields, so the formula result should not be interpreted as evidence of field-sharing cohesion.
9.4 Refactored InvoiceFormatter
Instance fields: none.

Analyzed method: formatInvoice(String number, List<InvoiceItem> items, double total).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0
Interpretation	N/A — no instance fields


Calculation:
LCOM1 = max(0 - 0, 0) = 0
The class has no instance fields, so the formula result should not be interpreted as evidence of field-sharing cohesion.
9.5 Refactored Invoice
Instance fields: number, customerEmail, items, calculator, and formatter.

The constructor and getters are excluded. The analyzed methods are addItem(), calculateTotal(), and printInvoice(). Using direct instance-field access, addItem() uses items, calculateTotal() uses calculator, and printInvoice() uses formatter and calculator.
Method Pair	Shared Instance Field	Result
addItem() – calculateTotal()	None	Unconnected
addItem() – printInvoice()	None	Unconnected
calculateTotal() – printInvoice()	calculator	Connected


Metric	Value
Analyzed methods	3
Total method pairs	3
Connected pairs (Q)	1
Unconnected pairs (P)	2
LCOM1	1


Calculation:
LCOM1 = max(2 - 1, 0) = 1
9.6 Refactored DatabaseStorage
Instance fields: none. The DATABASE field is static and excluded.

The getter getDatabase() is excluded. The only analyzed method is save(Invoice invoice, String type).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0
Interpretation	N/A — no instance fields


Calculation:
LCOM1 = max(0 - 0, 0) = 0
9.7 Refactored FileStorage
Instance fields: none. The FILES field is static and excluded.

The getter getFiles() is excluded. The only analyzed method is save(Invoice invoice, String type).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0
Interpretation	N/A — no instance fields


Calculation:
LCOM1 = max(0 - 0, 0) = 0
9.8 Refactored EmailSender
Instance field: formatter.

The constructor is excluded. The only analyzed method is send(Invoice invoice).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0


Calculation:
LCOM1 = max(0 - 0, 0) = 0
There is only one analyzed method, so no method pairs can be compared.
9.9 Refactored WhatsAppSender
Instance field: formatter.

The constructor is excluded. The only analyzed method is send(Invoice invoice).
Metric	Value
Analyzed methods	1
Total method pairs	0
Connected pairs (Q)	0
Unconnected pairs (P)	0
LCOM1 formula result	0


Calculation:
LCOM1 = max(0 - 0, 0) = 0
There is only one analyzed method, so no method pairs can be compared.
9.10 Refactored InvoiceService
Instance fields: storage, emailSender, and whatsAppSender.

The constructor is excluded. The analyzed methods are saveInvoice(), sendEmail(), and sendWhatsApp().
Method Pair	Shared Instance Field?	Result
saveInvoice() – sendEmail()	No	Unconnected
saveInvoice() – sendWhatsApp()	No	Unconnected
sendEmail() – sendWhatsApp()	No	Unconnected


Metric	Value
Analyzed methods	3
Total method pairs	3
Connected pairs (Q)	0
Unconnected pairs (P)	3
LCOM1	3


Calculation:
LCOM1 = max(3 - 0, 0) = 3
The methods use different dependencies, so no pair shares a directly accessed instance field under the stated calculation rule.
9.11 Refactored Interfaces
InvoiceStorage
InvoiceStorage is an interface with one method, save(Invoice invoice, String type). It has no instance fields and no method pairs to compare.
Metric	Value
Instance fields	0
Analyzed methods	1
Total method pairs	0
LCOM1	N/A


LCOM1 is not meaningfully applicable because the interface has no instance fields and only one method.
InvoiceSender
InvoiceSender is an interface with one method, send(Invoice invoice). It has no instance fields and no method pairs to compare.
Metric	Value
Instance fields	0
Analyzed methods	1
Total method pairs	0
LCOM1	N/A


LCOM1 is not meaningfully applicable because the interface has no instance fields and only one method.
9.12 LCOM1 Summary Table
Class or Interface	Analyzed Methods	P	Q	LCOM1 / Interpretation
Original s1.lab1.Invoice	6	6	9	0
InvoiceItem	1	0	0	0
InvoiceCalculator	1	0	0	0; N/A for field-sharing interpretation
InvoiceFormatter	1	0	0	0; N/A for field-sharing interpretation
Refactored Invoice	3	2	1	1
DatabaseStorage	1	0	0	0; N/A for field-sharing interpretation
FileStorage	1	0	0	0; N/A for field-sharing interpretation
EmailSender	1	0	0	0
WhatsAppSender	1	0	0	0
InvoiceService	3	3	0	3
InvoiceStorage	1	—	—	N/A — interface
InvoiceSender	1	—	—	N/A — interface


These values follow the direct instance-field-sharing rule stated at the start of this section. A low LCOM1 value should be interpreted alongside each class's actual responsibilities, since LCOM1 does not measure every aspect of design quality.
10. UML Diagrams
The UML diagrams document the design before and after refactoring.
- Original design: docs/uml-before.png
- Refactored design: docs/uml-after.png
Generate the diagrams and save them at these exact paths before submission. Ensure the diagrams show the main classes, fields, methods, interfaces, and relevant relationships.
Check the original diagram against the source before submission: `uml-before.png` currently labels `Invoice.number` as `String`, while the original `s1.lab1.Invoice` declares it as `int`.
11. Verification
The original and refactored applications have been run in Visual Studio Code.

The observed outputs include:
- Book invoice total: 230.00.
- Computer invoice total: 1311.00.
- Invoice records stored with the invoice number, customer email, and total.
- Invoice details printed before the email and WhatsApp sending messages.
The final verification document is `docs/verification.pdf`. It contains the original and refactored console screenshots side by side and records that the outputs match. The original screenshots are retained under `docs/verification-screenshots/`.

Required file: `docs/verification.pdf`

The screenshots show the complete application runs, and the original/refactored source flows were checked line by line, including invoice text, stored records, send messages, and totals.
12. Git and Submission
The project should be committed to the team's private GitHub repository: https://github.com/sarahAl099/se3-lab01-invoice-team1721122998

The repository name should follow the assignment convention:
se3-lab01-invoice-team1721122998
Add the required collaborator:
HaldunMatar
Create the submission tag:
lab01-submission
Before submitting, verify that the repository contains:
- All original source files under src/s1/lab1.
- All refactored source files under src/s1/lab2.
- This README.md.
- docs/uml-before.png.
- docs/uml-after.png.
- docs/verification.pdf.
- .gitignore, including an entry to ignore compiled output such as bin/.
Final submission checks:
- Confirm the team-member names and university IDs, and fill in the missing GitHub usernames.
- Confirm `HaldunMatar` has access to the private repository and verify the submitted branch and tag on GitHub.

The project now includes a `.gitignore` with a `bin/` entry. Eclipse `.project`/`.classpath` metadata is not present; add it if this project is submitted as a plain Eclipse Java project.
=======
# se3-lab01-invoice-team1721122998
>>>>>>> 0ddff818d0ab1957f7fa3b75b26acf81c452238b
