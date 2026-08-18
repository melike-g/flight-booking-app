# ✈️ Flight Booking Application (Many-to-Many JPA Modeling)

A Spring Boot RESTful API microservice demonstrating complex entity relationship mappings, join table configurations, and bidirectional data consistency in relational databases.

## 🏗️ Architecture & Entity Relationship Specs

The core architecture models a **Many-to-Many (N:M)** relationship between `Ucus` (Flight) and `Yolcu` (Passenger) entities using Jakarta Persistence Annotations:

* **Bidirectional Many-to-Many Mapping:** Modeled via `@ManyToMany`. `Ucus` acts as the relationship owner, defining the join table structure (`ucus_yolcu`) with `ucus_id` and `yolcu_id` foreign keys.
* **Cascade Strategies:** Implements `CascadeType.PERSIST` and `CascadeType.MERGE` to automatically propagate state changes to associated entities without triggering destructive deletes.
* **Bidirectional Sync Helpers:** Contains explicit helper methods (`addYolcu`, `removeYolcu`) within the `Ucus` entity to maintain object memory synchronization across both ends of the relationship.
* **Data Integrity:** Utilizes `Set<T>` collections instead of `List<T>` to guarantee unique associations and prevent duplicate bookings.

## 🛠️ Tech Stack
* **Language:** Java
* **Framework:** Spring Boot, Spring Data JPA
* **ORM / Persistence:** Hibernate, Jakarta JPA
* **Utilities:** Lombok (`@Data`)
