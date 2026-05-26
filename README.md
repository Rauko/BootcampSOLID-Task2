# Task 2 - SOLID: Dependency Inversion

## Які принципи порушено

1. **DIP (Dependency Inversion Principle)** - `NotificationService` залежав від конкретних типів повідомлень і деталей їх відправки.
2. **OCP (Open/Closed Principle)** - для додавання нового типу повідомлення потрібно було змінювати код `NotificationService`.

## Новий варіант

`NotificationService` залежить від абстракції `Notification`.

Новий тип повідомлення додається новим класом, який реалізує `Notification`. Сам `NotificationService` змінювати не потрібно.