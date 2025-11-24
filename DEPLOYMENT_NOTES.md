Deployment checklist and environment variables

Overview
--------
This file lists the minimal changes required to run the backend in production and how to build and deploy the Docker image.

Required environment variables (recommended names):
- SPRING_DATASOURCE_URL - JDBC URL, e.g. `jdbc:mysql://db-host:3306/crmspringbootapp`
- SPRING_DATASOURCE_USERNAME - DB user
- SPRING_DATASOURCE_PASSWORD - DB password
- JWT_SECRET - secret for signing JWTs (will override default)
- JWT_EXPIRATION - (optional) milliseconds
- SPRING_FLYWAY_ENABLED - set to `true` if you enable Flyway migrations on deploy
- PORT - (optional) HTTP port, default 8080
- app.cors.allowed-origins - comma-separated allowed origins for frontend, or `***DEFAULT***` to allow all origins locally

Build and run locally (Docker)
------------------------------
1. Build with Maven (from project root):

```cmd
.\mvnw.cmd -DskipTests package
```

2. Build Docker image:

```cmd
docker build -t yourdockeruser/crm-backend:latest .
```

3. Run container (example):

```cmd
docker run -e SPRING_DATASOURCE_URL="jdbc:mysql://host:3306/crmspringbootapp" -e SPRING_DATASOURCE_USERNAME="dbuser" -e SPRING_DATASOURCE_PASSWORD="dbpass" -e JWT_SECRET="your_jwt_secret" -p 8080:8080 yourdockeruser/crm-backend:latest
```

Health checks
-------------
- The application exposes management endpoints: `/actuator/health` and `/actuator/info`. Configure your platform to use `/actuator/health` for readiness/liveness probes.

CORS
----
- Configure `app.cors.allowed-origins` in environment variables for production (e.g. `https://your-frontend.vercel.app`).
- For local development, the default `***DEFAULT***` allows all origins.

Database migrations
-------------------
- Flyway is disabled by default due to a compatibility issue. To enable server-side migrations set `SPRING_FLYWAY_ENABLED=true` and ensure Flyway compatibility with your MySQL connector.
- Alternatively, run `src/main/resources/db/migration/V1__init.sql` and `V2__seed_data.sql` manually against your production DB.

Next steps for deployment automation
-----------------------------------
- Add a GitHub Actions workflow to build the JAR and push the Docker image to a container registry, then deploy to Render/AWS/GCP/Azure.
- Optionally enable Flyway after verifying connector and Flyway versions on the target platform.

Contact
-------
If you want, I can push a small GitHub Actions workflow and prepare Render/Vercel config files next.
