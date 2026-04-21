# AuctionSystemEE

A real-time web-based auction platform built using **Jakarta EE**, demonstrating enterprise-level concepts such as **EJB (Stateless & Singleton Beans), JMS (Message-Driven Beans), concurrency handling, and session-based admin control**.

> This repository focuses on the **technical implementation** and architecture. Sample data is used for demonstration.

---

## Features

### User Side
- View all available auction items
- Dynamic display of:
  - Starting price / current highest bid
  - Auction end time
- Place bids via interactive prompt
- Real-time validation:
  - Bid must exceed current highest bid
  - Auction must still be active
- Immediate feedback:
  - ✔ Bid accepted
  - ✘ Bid rejected (with reason)

---

### Admin Panel
- Secure login (role-based validation)
- View **real-time bid notifications** (via JMS)
- View all auctions
- Manually **end auctions**
- View full **bid history**
- Session-based authentication with logout protection

---

### System Features
- Real-time bid tracking using **Singleton beans**
- Asynchronous message processing using **JMS + MDB**
- Concurrency-safe bid handling
- Separation of concerns using layered architecture

---

## Tech Stack

| Layer            | Technology |
|------------------|-----------|
| Backend          | Jakarta EE (EJB, Servlets, JSP) |
| Messaging        | JMS (Topic-based), MDB |
| Business Logic   | Stateless Session Beans |
| Shared State     | Singleton Session Beans |
| Frontend         | JSP, HTML, CSS, JavaScript |
| Database         | MySQL |
| ORM / Persistence| JPA (EclipseLink) |
| Server           | GlassFish 7 |
| Build Tool       | Maven |

---

## Architecture Overview

### EJB Components
- `BidManagerBean` *(Stateless)*  
  Handles bid validation, persistence, and business logic.

- `AuctionTrackerBean` *(Singleton)*  
  Maintains in-memory bid state for concurrency-safe real-time tracking.

- `BidMessageCollectorBean` *(Singleton)*  
  Stores JMS messages for admin dashboard display.

---

### JMS Integration
- **Topic:** `jms/BidTopic`
- **Producer:** Triggered during bid placement
- **Consumer:** `BidListenerBean` (MDB)

```java
@MessageDriven(mappedName = "jms/BidTopic")
public class BidListenerBean implements MessageListener {
    @Inject
    private BidMessageCollectorBean collector;

    public void onMessage(Message message) {
        // Collects bid notifications asynchronously
    }
}
````

---

### Concurrency Handling

* `@Lock(LockType.WRITE)` → Ensures safe bid updates
* `@Lock(LockType.READ)` → Allows concurrent reads

```java
@Singleton
public class AuctionTrackerBean {

    @Lock(LockType.WRITE)
    public void recordBid(Bid bid) { }

    @Lock(LockType.READ)
    public Bid getHighestBid(Long productId) { }
}
```

---

## Project Structure

```
src/main/java/lk/fortyfourss/auction/
│
├── ejb/                 # Business logic (Stateless + MDB)
│   ├── BidManagerBean
│   ├── BidListenerBean
│   └── AuctionExpiryScheduler
│
├── singleton/           # Shared state beans
│   ├── AuctionTrackerBean
│   └── BidMessageCollectorBean
│
├── servlet/             # Controllers
│   ├── BidServlet
│   ├── AdminLoginServlet
│   ├── AdminPanelServlet
│   ├── AllAuctionsServlet
│   ├── BidHistoryServlet
│   ├── EndAuctionServlet
│   └── LogoutServlet
│
├── service/             # Service layer (EJB)
│   ├── ProductService
│   └── UserService
│
├── model/               # Entities
│   ├── Product
│   ├── Bid
│   └── User
```

---

## Key Workflows

### Bid Submission Flow

1. User submits bid via UI
2. `BidServlet` validates:

   * Auction status
   * Minimum bid requirement
3. If valid:

   * Stored via `BidManagerBean`
   * Recorded in `AuctionTrackerBean`
   * JMS message sent
4. `BidListenerBean` (MDB):

   * Receives message
   * Stores in `BidMessageCollectorBean`
5. Admin panel updates in real-time

---

### Bid Rejection Flow

* Bid ≤ current highest → rejected
* Message displayed with required minimum

---

### Auction End Flow

* Admin clicks **End Auction**
* `EndAuctionServlet` updates product status
* Auction becomes inactive immediately

---

## Security

* Admin authentication via session:

```java
session.setAttribute("adminEmail", email);
```

* Protected routes:

```java
if (session.getAttribute("adminEmail") == null) {
    response.sendRedirect("admin_login.jsp");
}
```

* Session invalidation on logout

---

## UI Highlights

* Dynamic auction cards with countdown
* Disabled bidding for expired auctions
* Real-time admin notification feed
* Success / failure feedback screens
* Fallback image support:

```jsp
<img src="/images/${imageUrl != null ? imageUrl : 'default.jpg'}">
```

---

## Key Concepts Demonstrated

* Enterprise Java Beans (EJB)
* Message-Oriented Middleware (JMS)
* Message-Driven Beans (MDB)
* Singleton pattern for shared state
* Concurrency control with container-managed locking
* MVC architecture (Servlet + JSP)
* Session-based authentication
* Real-time system design

---

## How to Run

### Prerequisites

* JDK 17
* GlassFish 7
* MySQL

### Steps

1. Clone repository

```bash
git clone https://github.com/your-username/AuctionSystemEE.git
```

2. Configure MySQL database:

```sql
CREATE DATABASE auctionsys;
```

3. Update DB credentials in code (if needed)

4. Deploy to GlassFish:

* Build with Maven
* Deploy `.war` file

5. Access:

```
http://localhost:8080/auction-sys/
```

---

## Notes

* Uses **in-memory + database hybrid approach**
* JMS requires proper resource configuration in GlassFish:

  * `jms/BidTopic`
* Sample data included for testing

---

## 📄 License

This project is for **educational and demonstration purposes**.
