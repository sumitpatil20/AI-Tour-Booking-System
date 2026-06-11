# 🌍 Tour Booking and AI Planner System

A full-stack Tour Booking and Travel Planning platform developed using Spring Boot, ReactJS, JWT Security, MySQL, and Google Gemini AI.

---

# 📌 Project Overview

The Tour Booking and AI Planner System is a role-based travel management platform that enables:

- Customers to explore tour packages, book tours, manage travellers, make payments, maintain wishlists, submit reviews, and generate AI-powered travel plans.
- Tour Planners to create and manage tour packages, itineraries, images, and package content.
- Admins to manage destinations, approve/reject packages, handle notifications, and monitor platform activity.

---

# 🚀 Technology Stack

## Backend

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- Spring Security
- JWT Authentication & Authorization
- ModelMapper
- Lombok
- Maven

## Frontend

- ReactJS
- React Router DOM
- Axios
- Bootstrap 5
- React Icons
- React Toastify

## Database

- MySQL 8+

## AI Integration

- Google Gemini AI

---

# 🏗 System Architecture

```text
React Frontend
      |
      | Axios REST API Calls
      ▼
Spring Boot Backend
      |
      ▼
Service Layer
      |
      ▼
Repository Layer
      |
      ▼
MySQL Database
```

---

# 🔐 Authentication Flow

```text
Login Page
    |
    ▼
POST /auth/login
    |
    ▼
Spring Security
    |
    ▼
AuthenticationManager
    |
    ▼
JWT Token Generation
    |
    ▼
Token Returned
    |
    ▼
Stored In Local Storage
```

---

# 🔒 Authorization Flow

```text
JWT Token
     |
     ▼
JwtAuthenticationFilter
     |
     ▼
Security Context
     |
     ▼
Protected Endpoints
```

---

# 👥 User Roles

## CUSTOMER

Features:

- Registration & Login
- Browse Packages
- Search Packages
- Package Details
- Booking Creation
- Traveller Management
- Payment Processing
- Wishlist
- Reviews & Ratings
- Notifications
- AI Trip Planner

---

## PLANNER

Features:

- Dashboard
- Create Package
- Edit Package
- Delete Package
- Add Images
- Add Itinerary
- View Own Packages

---

## ADMIN

Features:

- Dashboard Analytics
- Manage Destinations
- Package Approval Workflow
- Manage Notifications
- View Contact Messages

---

# 📂 Project Structure

```text
src
│
├── api
│
├── components
│
├── context
│
├── pages
│   │
│   ├── auth
│   ├── public
│   ├── customer
│   ├── planner
│   └── admin
│
├── services
│
├── routes
│
├── styles
│
└── App.jsx
```

---

# ⚙ MVC Flow

## Example: Booking Creation

```text
BookingCreate.jsx
       |
       ▼
Axios Service
       |
       ▼
BookingController
       |
       ▼
BookingService
       |
       ▼
BookingRepository
       |
       ▼
MySQL
```

Response Flow:

```text
MySQL
   ▲
Repository
   ▲
Service
   ▲
Controller
   ▲
Axios
   ▲
React UI
```

---

# 🗄 Database Tables

## users

Stores all system users.

| Column | Description |
|----------|------------|
| user_id | Primary Key |
| full_name | User Name |
| email | Login Email |
| mobile | Mobile Number |
| password | BCrypt Password |
| profile_image | User Profile Image |
| user_role | ADMIN / CUSTOMER / PLANNER |

Relationship:

```text
User
 |
 +---- Bookings
 |
 +---- Reviews
 |
 +---- Wishlist
 |
 +---- Notifications
 |
 +---- AI Queries
```

---

## destinations

Stores travel destinations.

| Column |
|----------|
| id |
| destination_name |
| city |
| state |
| country |
| description |
| best_season |

Relationship:

```text
Destination
      |
      +---- Tour Packages
```

---

## tour_packages

Stores tour package information.

| Column |
|----------|
| id |
| package_name |
| description |
| duration_days |
| price |
| total_seats |
| available_seats |
| start_date |
| end_date |
| status |

Relationship:

```text
TourPackage
 |
 +---- Package Images
 |
 +---- Itinerary
 |
 +---- Reviews
 |
 +---- Bookings
 |
 +---- Hotels
```

---

## package_images

Stores package image URLs.

```text
TourPackage
      |
      +---- PackageImage
```

Used For:

- Package Cards
- Package Details Carousel
- Planner Image Management

---

## package_itinerary

Stores day-wise itinerary.

Fields:

```text
Day No
Title
Description
```

Relationship:

```text
TourPackage
      |
      +---- Itinerary
```

---

## hotels

Stores hotel details.

Relationship:

```text
Hotel
    |
    +---- PackageHotel
```

---

## package_hotels

Bridge table for many-to-many relationship.

```text
TourPackage
      |
PackageHotel
      |
Hotel
```

---

## bookings

Stores customer bookings.

Relationship:

```text
Customer
      |
Booking
      |
TourPackage
```

Status:

```text
PENDING
CONFIRMED
COMPLETED
CANCELLED
```

---

## travellers

Stores traveller information.

Fields:

```text
Traveller Name
Age
Gender
```

Relationship:

```text
Booking
     |
     +---- Travellers
```

---

## payments

Stores payment details.

Relationship:

```text
Booking
     |
     +---- Payment
```

Modes:

```text
UPI
CARD
NET_BANKING
CASH
```

Status:

```text
SUCCESS
FAILED
PENDING
REFUNDED
```

---

## reviews

Stores customer reviews.

Relationship:

```text
Customer
      |
      +---- Review
      |
      +---- TourPackage
```

Fields:

```text
Rating
Review Text
```

---

## wishlist

Stores customer saved packages.

Relationship:

```text
Customer
      |
      +---- Wishlist
      |
      +---- TourPackage
```

---

## notifications

Stores system notifications.

Relationship:

```text
Admin
     |
Notification
     |
Customer
```

---

## contact_messages

Stores contact form submissions.

Fields:

```text
Name
Email
Mobile
Message
```

---

## ai_queries

Stores AI planner history.

Fields:

```text
Customer Query
Gemini AI Response
Customer ID
```

---

# 🔄 Entity Relationship Overview

```text
User
 |
 +----------------------+
 |                      |
Bookings            Reviews
 |
Travellers
 |
Payments

Destination
      |
TourPackage
 |      |       |
 |      |       |
Images  Itinerary Hotels
 |
Wishlist
 |
Reviews
 |
Bookings
```

---

# 🤖 AI Trip Planner

The application integrates Google Gemini AI to generate personalized travel plans.

### Request

```json
{
  "destination": "Goa",
  "days": 5,
  "budget": 25000,
  "interests": "Beaches, Adventure"
}
```

### Flow

```text
Customer
   |
AI Planner Form
   |
POST /customer/ai/trip-plan
   |
AIQueryController
   |
AIQueryService
   |
Google Gemini AI
   |
Generated Plan
   |
Stored In AI Queries
```

### Response

```text
Day Wise Itinerary
Recommended Attractions
Budget Suggestions
Travel Tips
```

---

# 🔐 JWT Security Components

## JwtUtils

Responsibilities:

- Generate JWT Token
- Validate Token
- Extract Username

---

## JwtAuthenticationFilter

Responsibilities:

- Intercept Requests
- Validate JWT
- Populate Security Context

---

## CustomUserDetails

Responsibilities:

- User Authentication
- Role Management

---

## SecurityConfig

Responsibilities:

- Endpoint Authorization
- Role-Based Access Control

---

# 🌐 Axios Communication Flow

```text
React Component
       |
Axios Service
       |
REST API
       |
Spring Boot
       |
MySQL
```

---

# 📦 Package Approval Workflow

```text
Planner
   |
Create Package
   |
PENDING_APPROVAL
   |
Admin Review
   |
+-------------+
|             |
Approve    Reject
|             |
APPROVED   REJECTED
```

---

# 🔍 Search Features

Customers can search packages using:

- Package Name
- Destination
- Price
- Duration

---

# 🎨 Frontend Libraries

### React Router DOM

Used For:

- Route Management
- Protected Routes
- Role-Based Navigation

### Axios

Used For:

- REST API Communication
- JWT Token Headers

### Bootstrap

Used For:

- Responsive Layout
- Cards
- Forms
- Navbar
- Dashboard UI

### React Icons

Used For:

- Wishlist Icons
- Navigation Icons
- Dashboard Icons



# 🚀 Future Enhancements

- Cloudinary Image Upload
- Razorpay Payment Gateway
- Email Notifications
- SMS Notifications
- AI Chatbot Assistant
- Recommendation Engine
- Dynamic Pricing
- Analytics Dashboard
- Multi-language Support

---
## 🏠 Guest Home Page

![Guest Home Page](Screenshots/GuestPage.png)

## 🔍 Guest Search Packages

![Guest Search](Screenshots/GuestSearch.png)

---
# 👤 Customer Module

## 🏡 Customer Home Page

![Customer Home](Screenshots/CustomerHomePage.png)

## 🌍 Popular Destinations

![Popular Destinations](Screenshots/CustomerPopularDestination.png)

## 📦 Browse Tour Packages

![Tour Packages](Screenshots/CustomerSeeTourPackages.png)

## 📄 Package Details

![Package Details](Screenshots/CutomerViewDetails.png)

## ❤️ Wishlist Management

![Wishlist](Screenshots/CustomerWishlist.png)

## 📝 Create Booking & Add Travellers

![Create Booking](Screenshots/CreateBookingAddNoOfTraveller.png)

## 📋 My Bookings

![My Bookings](Screenshots/CutomerMyBookings.png)

## 🔔 Customer Notifications

![Notifications](Screenshots/CustomerSeeNotificationCreatedByAdmin.png)

## 📩 Contact Page

![Contact Page](Screenshots/CustomerContactPage.png)

## 📤 Send Message to Admin

![Send Message](Screenshots/CustomerSendMessageThroughContact.png)

# 🤖 AI Travel Planner

## ✨ AI Powered Travel Planning

![AI Tour Planner](Screenshots/AITourPlanner.png)


# 🧳 Tour Planner Module

## 📦 Manage Tour Packages

![Manage Packages](Screenshots/EditPlannerPackage.png)

## 🗺️ Package Itinerary

![Package Itinerary](Screenshots/PackageItinerary.png)

## 📅 Day Wise Itinerary

![Day Wise Itinerary](Screenshots/PackageItenaryDays.png)

## 👀 View Day Wise Itinerary

![View Itinerary Days](Screenshots/PackageItineraryDaysView.png)


# 👨‍💼 Admin Module

## 📊 Admin Dashboard

![Admin Dashboard](Screenshots/AdminDashboard.png)

## 🌍 Manage Destinations

![Manage Destinations](Screenshots/AdminManageDestinations.png)

## ➕ Add Destination

![Add Destination](Screenshots/AdminAddedDestination.png)

## 🔔 Create Notification

![Create Notification](Screenshots/AdminManageNotifications.png)

## 📢 View Notifications

![View Notifications](Screenshots/AdminNotifications.png)

## ❌ Delete Notification

![Delete Notification](Screenshots/AdminDeleteNotification.png)

## 📩 Customer Messages

![Customer Messages](Screenshots/AdminCotactSeeTheMsgOfCustomer.png)

# 👨‍💻 Developer

**Sumit Vijay Patil**

BE Computer Engineer  
Full Stack Java Developer

---

# 📜 Conclusion

The Tour Booking System is a complete enterprise-level travel management platform implementing:

- JWT Authentication & Authorization
- Role-Based Access Control
- Package Approval Workflow
- AI-Powered Travel Planning
- Online Booking Management
- Wishlist & Reviews
- Notification System
- Spring Boot REST APIs
- ReactJS Frontend
- MySQL Relational Database Design
- Google Gemini AI Integration

This project demonstrates real-world full-stack development, secure API design, database modeling, AI integration, and responsive frontend development.
