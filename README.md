# 🦞 LetsChillBeaty - Beauty Salon Booking System

> A full-stack beauty salon booking management application with admin dashboard, customer portal, and public pricing pages.

## 📋 Overview

LetsChillBeaty is a production-ready beauty salon management system with three main interfaces:

1. **Admin Dashboard** — Staff login required. Full management for bookings, customers, services, schedules, pricing, branches, staff, reviews, and analytics.
2. **Customer Portal (Public)** — No login required. View services/pricing, register for an account, or log in.
3. **Customer Dashboard** — Login required. Book appointments, view booking history, manage profile.

---

## 🛠 Tech Stack

| Layer | Technology | Version |
|-------|-----------|---------|
| Frontend | React + Vite + TypeScript + Tailwind CSS | React 18+, Vite 5+, TS 5+, Tailwind 3 |
| Routing | React Router DOM | v6+ |
| HTTP Client | Axios | Latest |
| Calendar | FullCalendar | v6+ |
| Charts | Chart.js + react-chartjs-2 | Latest |
| Backend | Spring Boot | 3.x (Jakarta EE 10) |
| Backend Language | Java | 17 |
| Packaging | WAR | JBoss EAP 8.0 |
| ORM | Spring Data JPA (Hibernate) | Latest |
| Security | Spring Security + JWT | Latest |
| API Docs | SpringDoc OpenAPI 3 | Latest |
| Database | PostgreSQL | 18 |
| Migrations | Flyway | Latest |
| Email | SendGrid | (Placeholder) |
| SMS | Twilio | (Placeholder) |

---

## 🚀 Prerequisites

- **Java 17** (JDK 17+)
- **Maven 3.8+**
- **Node.js 18+** and **npm 9+**
- **PostgreSQL 15+** running on `localhost:5432`
- **JBoss EAP 8.0** (for production deployment)

---

## 🔧 Setup Instructions

### 1. Database Setup

PostgreSQL must be running. Create the database if it doesn't exist:

```bash
psql -U postgres -c "CREATE DATABASE salondb2;"
```

Default credentials:
- Host: `localhost`
- Port: `5432`
- Database: `salondb2`
- User: `postgres`
- Password: `postgres`

> ⚠️ Change credentials in `application-prod.yml` for production.

### 2. Backend Setup

```bash
cd D:\APPS_ClaudeCode\letschillbeauty

# Build the project (includes Flyway migrations & seed data)
mvn clean package -P dev

# Run for development (uses embedded properties, not embedded Tomcat)
# For JBoss deployment, deploy the WAR from target/letschillbeauty.war
```

Flyway will automatically:
1. Apply `V1__initial_schema.sql` to create all tables
2. Apply `V2__seed_data.sql` to populate initial data

#### Profiles

- **dev** — Local development (PostgreSQL on localhost, debug logging)
- **prod** — Production (uses production database, minimal logging)

### 3. Frontend Setup

```bash
cd D:\APPS_REACT\reactLetsChillBeauty

# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build
```

The development server runs on `http://localhost:5173`.

### 4. Environment Variables

Backend (`application.yml` / environment variables):

| Variable | Description | Default (dev) |
|----------|-------------|---------------|
| `SPRING_DATASOURCE_URL` | JDBC URL | `jdbc:postgresql://localhost:5432/salondb2` |
| `SPRING_DATASOURCE_USERNAME` | DB username | `postgres` |
| `SPRING_DATASOURCE_PASSWORD` | DB password | `postgres` |
| `JWT_SECRET` | JWT signing key (256-bit min) | (Embedded in config) |
| `JWT_EXPIRATION` | JWT expiry in ms | `86400000` |
| `SENDGRID_API_KEY` | SendGrid API key | (Optional placeholder) |
| `TWILIO_ACCOUNT_SID` | Twilio account SID | (Optional placeholder) |
| `TWILIO_AUTH_TOKEN` | Twilio auth token | (Optional placeholder) |
| `TWILIO_PHONE_NUMBER` | Twilio from number | (Optional placeholder) |

---

## 🏗 Building & Deploying to JBoss EAP 8.0

### Build WAR

```bash
cd D:\APPS_ClaudeCode\letschillbeauty
mvn clean package
```

The WAR file will be at `target/letschillbeauty.war`.

### Deploy to JBoss EAP 8.0

1. **Copy the WAR** to JBoss deployment directory:
   ```bash
   cp target/letschillbeauty.war /path/to/jboss-eap-8.0/standalone/deployments/
   ```

2. **Configure Datasource** in JBoss:
   - Add a PostgreSQL driver module in `modules/org/postgresql/main/`
   - Add datasource in `standalone.xml`:
   ```xml
   <datasource jndi-name="java:jboss/datasources/salondb2" pool-name="salondb2">
       <connection-url>jdbc:postgresql://localhost:5432/salondb2</connection-url>
       <driver>postgresql</driver>
       <security>
           <user-name>postgres</user-name>
           <password>postgres</password>
       </security>
   </datasource>
   ```

3. **Production profile**: Ensure `spring.profiles.active=prod` is set:
   ```bash
   ./standalone.sh -Dspring.profiles.active=prod
   ```

> ⚠️ JBoss EAP 8.0 uses Jakarta EE 10. The WAR is configured to exclude embedded Tomcat and uses `jakarta.*` packages.

### Frontend Production Build

For production, build the frontend and serve it:

```bash
cd D:\APPS_REACT\reactLetsChillBeauty
npm run build
```

The built files will be in `dist/`. You can:
- Serve via nginx/Apache
- Or copy to JBoss as static resources
- Update the API base URL in `src/services/api.ts` to the production backend URL

---

## 👥 Default Accounts

| Role | Email | Password |
|------|-------|----------|
| Admin | `admin@salon.com` | `Admin123!` |
| Customer | `jane@example.com` | `Customer123!` (if configured) |
| Customer | `john@example.com` | Pending approval |

---

## 📡 API Endpoints

Full API documentation available via Swagger UI after starting the backend:

**Swagger UI:** `http://localhost:8080/swagger-ui.html`
**OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

### Public Endpoints (`/api/public/**`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/public/services` | List all services with pricing |
| GET | `/api/public/branches` | List all branches |
| GET | `/api/public/branches/{id}` | Get branch details with schedule |
| GET | `/api/public/reviews` | List visible reviews |

### Auth Endpoints (`/api/auth/**`)
| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/auth/register` | Register new customer account |
| POST | `/api/auth/login` | Login, returns JWT token |

### Customer Endpoints (`/api/customers/**` — JWT Required)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/customers/me` | Get my profile |
| PUT | `/api/customers/me` | Update my profile |
| PUT | `/api/customers/me/password` | Change password |
| GET | `/api/customers/bookings` | Get my bookings (filtered) |
| POST | `/api/customers/bookings` | Create a new booking |
| PUT | `/api/customers/bookings/{id}/cancel` | Cancel my booking |
| GET | `/api/customers/available-slots` | Get available time slots for a date/service/branch |
| POST | `/api/customers/reviews` | Leave a review for completed booking |

### Admin Endpoints (`/api/admin/**` — JWT Required, Admin Role)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/admin/bookings` | List all bookings (paginated, filterable) |
| PUT | `/api/admin/bookings/{id}/status` | Update booking status |
| PUT | `/api/admin/bookings/{id}/cancel` | Cancel booking (admin) |
| GET | `/api/admin/customers` | List all customers (paginated) |
| GET | `/api/admin/customers/{id}` | Get customer details |
| GET | `/api/admin/customers/{id}/bookings` | Get customer booking history |
| PUT | `/api/admin/customers/{id}/approve` | Approve customer registration |
| PUT | `/api/admin/customers/{id}/reject` | Reject customer registration |
| GET/POST/PUT/DELETE | `/api/admin/services` | CRUD services |
| GET/POST/PUT/DELETE | `/api/admin/staff` | CRUD staff |
| GET/POST/PUT/DELETE | `/api/admin/branches` | CRUD branches |
| GET/POST/PUT/DELETE | `/api/admin/schedule` | CRUD schedule settings |
| GET/POST/PUT/DELETE | `/api/admin/customers/{id}/notes` | CRUD customer notes |
| GET/PUT | `/api/admin/reviews` | List / moderate reviews |
| GET | `/api/admin/analytics` | Dashboard analytics data |

---

## 📁 Project Structure

### Backend (`letschillbeauty/`)
```
├── pom.xml
├── src/main/
│   ├── java/com/letschillbeauty/
│   │   ├── LetsChillBeautyApplication.java
│   │   ├── config/          # Security, JWT, CORS, OpenAPI config
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data transfer objects
│   │   ├── entity/          # JPA entities
│   │   ├── enums/           # Enumerations
│   │   ├── exception/       # Global exception handler
│   │   ├── mapper/          # MapStruct mappers
│   │   ├── repository/      # Spring Data JPA repositories
│   │   └── service/         # Business logic services
│   └── resources/
│       ├── application.yml
│       ├── application-dev.yml
│       ├── application-prod.yml
│       └── db/migration/    # Flyway SQL migrations
└── README.md
```

### Frontend (`reactLetsChillBeauty/`)
```
├── public/
│   └── logo.png
├── src/
│   ├── components/          # Reusable UI components
│   │   ├── Navbar.tsx
│   │   ├── Footer.tsx
│   │   ├── PrivateRoute.tsx
│   │   ├── AdminRoute.tsx
│   │   └── LoadingSpinner.tsx
│   ├── components/customer/ # Customer-specific components
│   ├── components/admin/    # Admin-specific components
│   ├── context/             # React Context (auth)
│   ├── pages/               # Page-level components
│   │   ├── PublicPortal.tsx
│   │   ├── Login.tsx
│   │   ├── Register.tsx
│   │   ├── customer/        # Customer dashboard pages
│   │   └── admin/           # Admin dashboard pages
│   ├── services/            # API service modules
│   ├── types/               # TypeScript interfaces
│   ├── utils/               # Helper functions
│   ├── App.tsx
│   ├── main.tsx
│   └── index.css
├── index.html
├── vite.config.ts
├── tailwind.config.js
├── tsconfig.json
└── package.json
```

---

## 🎨 Design Notes

- **Color Palette**: Gold/beige (#d4a574), cream (#f5e6d3), soft whites
- **Typography**: Clean, elegant sans-serif
- **Responsive**: Mobile-first, works on all screen sizes
- **Status Colors**:
  - 🟢 Confirmed — Green
  - 🔵 Completed — Blue
  - 🟠 Cancelled by Customer — Orange
  - 🔴 Cancelled by Admin — Red
  - 🟡 Pending (registration) — Yellow

---

## 🔒 Security Features

- BCrypt password hashing (Spring Security)
- JWT-based authentication with configurable expiry
- Role-based access control (Admin / Customer)
- Input validation on all endpoints
- SQL injection prevention via JPA/Hibernate
- CORS configuration for frontend origin
- Password change with old password verification

---

## 📧 Email & SMS (Placeholder)

Email (SendGrid) and SMS (Twilio) integrations are configured as placeholder services that log messages. To enable:

1. Set the respective API keys as environment variables
2. Implement the actual SendGrid/Twilio SDK calls in:
   - `EmailService.java`
   - `TwilioService.java`

---

## 📊 Analytics

The admin dashboard provides:
- Revenue trends (daily/weekly/monthly)
- Most popular services
- Busiest days/times
- Staff performance metrics
- Customer retention rate
- Average ratings per service
- Cancellation rate breakdown

---

## 🐛 Troubleshooting

**Backend won't start:**
- Ensure PostgreSQL is running: `pg_isready`
- Check database exists: `psql -U postgres -l`
- Verify credentials in `application-dev.yml`
- Check port 8080 is free

**Frontend can't connect:**
- Ensure backend is running on port 8080
- Check CORS configuration
- Verify API base URL in `src/services/api.ts`

**Flyway migration errors:**
- Clean and rebuild: `mvn flyway:clean flyway:migrate`
- Or manually drop and recreate: `DROP DATABASE salondb2; CREATE DATABASE salondb2;`

---

## 📝 License

Private — Internal use only.

---

*Built with 🦞 by Mr. Lobster for Jackie*
