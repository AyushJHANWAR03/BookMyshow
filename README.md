# BookMyShow - Low Level Design (LLD)

A movie ticket booking system built with **Java Spring Boot** for practicing machine coding and LLD interviews.

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Lombok
- **In-Memory Database** (HashMap-based storage - no external DB required)

## Problem Statement

Design a movie ticket booking system (like BookMyShow) that supports:

1. **User Management** - Register users (Customer/Admin)
2. **Theater & Movie Management** - Admin can add theaters, movies, and shows
3. **Show Discovery** - Users can browse shows by city or by movie+city
4. **Seat Selection** - View available seats for a show
5. **Booking & Payment** - Book seats and process payment
6. **Cancellation** - Cancel booking with refund

## Data Model

| Entity | Fields |
|--------|--------|
| **User** | userId (PK), name, email, phone, role |
| **Movie** | movieId (PK), title, genre, language, duration, rating |
| **Theater** | theaterId (PK), name, location |
| **Screen** | screenId (PK), theaterId (FK), name, capacity |
| **Seat** | seatId (PK), screenId (FK), seatNumber, type, price, status |
| **Show** | showId (PK), movieId (FK), theaterId (FK), screenId (FK), startTime, endTime |
| **ShowSeat** | showSeatId (PK), showId (FK), screenId (FK), seatId, seatNumber, price, status |
| **Booking** | bookingId (PK), userId (FK), showId (FK), status, paymentId (FK), seatIds |
| **Payment** | paymentId (PK), bookingId (FK), amount, status, method |
| **Notification** | notificationId (PK), userId (FK), message, type, status |

## Enums

```
Role: CUSTOMER, ADMIN
SeatType: REGULAR, PREMIUM, ACCESSIBLE, RECLINER
SeatStatus: AVAILABLE, BOOKED
BookingStatus: PENDING, CONFIRMED, CHECKED_IN, CANCELED
PaymentStatus: UNPAID, PENDING, COMPLETED, DECLINED, CANCELED, REFUNDED
PaymentMethod: CASH, CREDIT_CARD, DEBIT_CARD, UPI, NET_BANKING
NotificationType: EMAIL, SMS
NotificationStatus: PENDING, SENT, FAILED
```

## API Endpoints

### User APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register a new user |
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/users` | Get all users |

### Admin APIs (requires `userId` header with ADMIN role)
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/admin/theaters` | Add a theater |
| GET | `/api/admin/theaters` | Get all theaters |
| POST | `/api/admin/movies` | Add a movie |
| GET | `/api/admin/movies` | Get all movies |
| POST | `/api/admin/shows` | Create a show (with seats) |
| GET | `/api/admin/shows` | Get all shows |

### Show APIs (Customer)
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/shows?city={city}` | Get shows by city |
| GET | `/api/shows/movie/{movieId}?city={city}` | Get shows by movie and city |
| GET | `/api/shows/{id}` | Get show by ID |

### Seat APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/seats/show/{showId}/available` | Get available seats for a show |
| GET | `/api/seats/show/{showId}` | Get all seats for a show |

### Booking APIs
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings` | Book seats (with payment) |
| GET | `/api/bookings/{bookingId}` | Get booking by ID |
| GET | `/api/bookings/user/{userId}` | Get user's bookings |
| POST | `/api/bookings/{bookingId}/cancel` | Cancel booking (with refund) |

## Sample API Requests

### 1. Register Admin User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Admin User",
    "email": "admin@bookmyshow.com",
    "phone": "9876543210",
    "role": "ADMIN"
  }'
```

### 2. Register Customer
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "9876543211",
    "role": "CUSTOMER"
  }'
```

### 3. Add Theater (Admin)
```bash
curl -X POST http://localhost:8080/api/admin/theaters \
  -H "Content-Type: application/json" \
  -H "userId: 1" \
  -d '{
    "name": "PVR Phoenix",
    "location": "Mumbai"
  }'
```

### 4. Add Movie (Admin)
```bash
curl -X POST http://localhost:8080/api/admin/movies \
  -H "Content-Type: application/json" \
  -H "userId: 1" \
  -d '{
    "title": "Pushpa 2",
    "genre": "Action",
    "language": "Telugu",
    "duration": 180,
    "rating": 8.5
  }'
```

### 5. Create Show (Admin)
```bash
curl -X POST http://localhost:8080/api/admin/shows \
  -H "Content-Type: application/json" \
  -H "userId: 1" \
  -d '{
    "movieId": 1,
    "theaterId": 1,
    "screenId": 1,
    "startTime": "2024-12-07T18:00:00",
    "endTime": "2024-12-07T21:00:00",
    "totalSeats": 100,
    "seatPrice": 250.0
  }'
```

### 6. Get Shows by City
```bash
curl http://localhost:8080/api/shows?city=Mumbai
```

### 7. Get Shows by Movie and City
```bash
curl http://localhost:8080/api/shows/movie/1?city=Mumbai
```

### 8. Get Available Seats
```bash
curl http://localhost:8080/api/seats/show/1/available
```

### 9. Book Seats
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 2,
    "showId": 1,
    "screenId": 1,
    "seatIds": [1, 2, 3],
    "paymentMethod": "CREDIT_CARD"
  }'
```

### 10. Cancel Booking
```bash
curl -X POST http://localhost:8080/api/bookings/1/cancel
```

## Project Structure

```
src/main/java/com/bookmyshow/
├── BookMyShowApplication.java
├── controller/
│   ├── AdminController.java
│   ├── BookingController.java
│   ├── SeatController.java
│   ├── ShowController.java
│   └── UserController.java
├── dto/
│   ├── BookingRequest.java
│   ├── BookingResponse.java
│   ├── CreateShowRequest.java
│   └── ShowResponse.java
├── enums/
│   ├── BookingStatus.java
│   ├── NotificationStatus.java
│   ├── NotificationType.java
│   ├── PaymentMethod.java
│   ├── PaymentStatus.java
│   ├── Role.java
│   ├── SeatStatus.java
│   └── SeatType.java
├── model/
│   ├── Booking.java
│   ├── Movie.java
│   ├── Notification.java
│   ├── Payment.java
│   ├── Screen.java
│   ├── Seat.java
│   ├── Show.java
│   ├── ShowSeat.java
│   ├── Theater.java
│   └── User.java
├── repository/
│   ├── BookingRepository.java
│   ├── MovieRepository.java
│   ├── PaymentRepository.java
│   ├── SeatRepository.java
│   ├── ShowRepository.java
│   ├── ShowSeatRepository.java
│   ├── TheaterRepository.java
│   └── UserRepository.java
└── service/
    ├── BookingService.java
    ├── MovieService.java
    ├── SeatService.java
    ├── ShowService.java
    ├── TheaterService.java
    └── UserService.java
```

## How to Run

```bash
# Clone the repository
git clone https://github.com/AyushJHANWAR03/BookMyshow.git

# Navigate to project directory
cd BookMyshow

# Run the application
./mvnw spring-boot:run

# Or using Maven
mvn spring-boot:run
```

Application will start at `http://localhost:8080`

## Key Design Decisions

1. **In-Memory Storage**: Used `HashMap` with `ConcurrentHashMap` patterns for thread-safe ID generation using `AtomicLong`

2. **ShowSeat Entity**: Separate from Seat to track seat availability per show (same seat can be available for one show but booked for another)

3. **Role-based Access**: Admin APIs protected by checking user role from header

4. **Simplified Booking Flow**:
   - User selects seats → Payment processed → Seats marked as BOOKED
   - No seat locking mechanism (simplified for machine coding practice)

5. **Cancellation with Refund**: Cancelling a booking releases seats and refunds payment

## Future Enhancements (Not Implemented)

- Seat locking mechanism with TTL (Redis-based)
- JWT Authentication
- Real payment gateway integration
- Notification service (Email/SMS)
- Search filters (by genre, language, rating)
- Coupon/Discount system

## Author

Ayush Jhanwar

## License

This project is for learning and practicing LLD/Machine Coding interviews.
