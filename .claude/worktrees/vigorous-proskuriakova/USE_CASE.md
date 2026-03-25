# Use Case: Find All Matching Guitars

**Use Case ID:** UC-02
**Use Case Name:** Find All Matching Guitars
**Author:** CPS122
**Date:** 2026-03-23
**Version:** 1.0

---

## 1. Brief Description

The customer searches the guitar inventory using one or more optional criteria. The system returns a list of every guitar that satisfies all provided criteria.

---

## 2. Actors

| Actor    | Type    | Description                         |
|----------|---------|-------------------------------------|
| Customer | Primary | A person looking to buy a guitar     |

---

## 3. Preconditions

- The inventory system is running.
- At least one guitar has been added to the inventory.

---

## 4. Postconditions

- A list of matching guitars (possibly empty) is returned to the customer.
- The inventory is not modified.

---

## 5. Main Flow

| Step | Actor    | Action                                                                                   |
|------|----------|------------------------------------------------------------------------------------------|
| 1    | Customer | Provides search criteria: builder, model, type, back wood, top wood. All fields optional.|
| 2    | System   | Receives the criteria and begins iterating through the inventory.                        |
| 3    | System   | For each guitar, checks whether it satisfies all non-null criteria.                      |
| 4    | System   | Adds every guitar that passes all checks to a result list.                               |
| 5    | System   | Returns the result list to the customer.                                                 |

---

## 6. Alternate Flows

### 6a. No Match Found (branches from step 3)

| Step | Actor  | Action                                              |
|------|--------|-----------------------------------------------------|
| 3a   | System | No guitar in the inventory satisfies all criteria.  |
| 4a   | System | Returns an empty list (not null) to the customer.   |

### 6b. All Criteria Are Empty (branches from step 1)

| Step | Actor    | Action                                                             |
|------|----------|--------------------------------------------------------------------|
| 1b   | Customer | Submits the search form with all fields left blank.                |
| 2b   | System   | Treats every criterion as a wildcard; all guitars pass.            |
| 3b   | System   | Returns a list containing every guitar in the inventory.           |

---

## 7. Exception Flows

| ID  | Trigger                              | System Response                                      |
|-----|--------------------------------------|------------------------------------------------------|
| E1  | Inventory is empty                   | Returns an empty list immediately.                   |
| E2  | Invalid enum value entered (UI only) | Displays an error message; does not invoke searchAll.|

---

## 8. Collection Design

A key OOA/D decision for this use case is choosing the right Java collection for the return type.

| Collection           | Consideration                                                                 |
|----------------------|-------------------------------------------------------------------------------|
| `List<Guitar>`       | **Selected.** Preserves insertion order; allows duplicates (different serial numbers, same specs). |
| `Set<Guitar>`        | Would incorrectly merge guitars that share specs but have different serial numbers, unless `equals`/`hashCode` is overridden. |
| `LinkedList<Guitar>` | Ordered but slower for random access; no advantage over ArrayList here.       |
| `Map<String,Guitar>` | Wrong abstraction for search results; suited for key-based lookup, not filtering. |

**Decision:** `List<Guitar>` (ArrayList) is the correct collection because results are ordered, duplicates are valid, and no key-based lookup is needed.

---

## 9. Method Signature

```java
// Inventory.java
public List<Guitar> searchAll(Guitar searchGuitar)
```

---

## 10. Student Exercise

### Phase 1 — Write Tests First (Red)

Open `FindAllGuitarsTest.java` and fill in each test method body.
Run `./gradlew test` — the four new tests should **fail** because `searchAll()` returns `null`. That is expected.

### Phase 2 — Implement (Green)

Open `Inventory.java` and implement `searchAll()` following the Main Flow and Alternate Flows above.
Run `./gradlew test` until all tests pass.

### Phase 3 — Reflect (Refactor)

- Could you extract shared matching logic between `search()` and `searchAll()`?
- What would change if results needed to be sorted by price?
- Under what conditions would a `Set` or `Map` be a better choice?
