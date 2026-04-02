## SOLID Principles Applied
 
| Principle | How It Is Applied |
|-----------|-------------------|
| **S** — Single Responsibility | Each class handles exactly one concern: `OrderCalculator` only calculates, `OrderService` only places orders, `EmailNotificationService` only sends emails |
| **O** — Open/Closed | New notification channels (e.g. SMS) or invoice formats can be added by creating new classes — no existing code is modified |
| **L** — Liskov Substitution | `EmailNotificationService` and `SmsNotificationService` are fully interchangeable; `OrderProcessor` works correctly with either |
| **I** — Interface Segregation | `NotificationService` and `InvoiceService` are separate, focused interfaces — clients depend only on what they use |
| **D** — Dependency Inversion | `OrderProcessor` depends on `NotificationService` and `InvoiceService` interfaces, not on concrete classes; implementations are injected at the `OrderTest` entry point |