# Ride Sharing App

# Functional Requirements

## User Management
    Riders can register, update profile, request rides.
    Drivers can register, set availability (online/offline), and update location.
## Ride Request Flow
    A rider requests a ride by providing pickup and destination.
    The system finds the most suitable driver (closest/lowest ETA).
## Driver can accept/decline.
    If accepted, the ride is created and tracked until completion.
## Matching Algorithm
Find drivers near a rider’s pickup point.
Select the best driver based on ETA, distance, rating, or fairness.
## Ride Tracking
    Track ride status: REQUESTED → ACCEPTED → IN_PROGRESS → COMPLETED → CANCELLED.
    Track trip distance and time.
# Payments (Simplified)
    Calculate fare based on distance/time.
    Associate payment with rider’s account.

# Entities / Classes
User (abstract)
Rider
Driver (with vehicle info, availability, current location)
Ride (pickup, drop, status, fare, assigned driver & rider)
Location (latitude, longitude)
MatchingService (find nearest driver, assign ride)
PaymentService (calculate fare, process payment)
