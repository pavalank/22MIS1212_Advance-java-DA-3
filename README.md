# Real Estate Listing Portal

This is a JSF + Hibernate sample web application for the Real Estate Listing Portal assignment.

Key features
- Property, Agent, Customer, Inquiry entities with Hibernate annotations and relationships
- JSF pages: `home.xhtml`, `add-listing.xhtml`, `listings.xhtml`, `contact-seller.xhtml`
- JSF Converters: Currency, LocalDate, PropertyCategory
- JSF Validator: EmailValidator
- Modern, responsive styling in `src/main/webapp/resources/css/styles.css` with consistent navigation across all pages
- Filtering/sorting via AJAX event listeners in `ListingBean`

Files changed
- `pom.xml`: added `javax.annotation-api` dependency so `@PostConstruct` compiles on JDK 11+
- `src/main/webapp/resources/css/styles.css`: centralised theme (navigation, cards, tables, forms)

Build and run
1. Build the WAR

   mvn -DskipTests package

   The WAR will be created at `target/real-estate-portal.war`.

2. Deploy to a servlet container (Tomcat/Payara/etc.)

   - Drop the `target/real-estate-portal.war` into your container's `webapps` folder and start the container.

   WildFly optional copy (opt-in)

   By default the build now only creates the WAR under `target/`.

   If you want the build to also copy the WAR into a WildFly `standalone/deployments` directory, enable the `wildfly` Maven profile. The default deployments directory used by the profile is:

   ```
   D:/WildFly server/wildfly-37.0.0.Final/standalone/deployments
   ```

   To build and copy the WAR into your WildFly deployments folder:

   ```
   mvn -Pwildfly -DskipTests package
   ```

   To override the deployments directory path:

   ```
   mvn -Pwildfly -DskipTests -Dwildfly.deploy.dir="D:/path/to/wildfly/standalone/deployments" package
   ```

   When you build with `-Pwildfly` the build will also create a `.dodeploy` marker next to the copied WAR (for example `real-estate-portal.war.dodeploy`) so the WildFly standalone server will detect and deploy the WAR immediately.

Or run with Jetty plugin (for quick local testing):

   mvn -DskipTests org.eclipse.jetty:jetty-maven-plugin:9.4.51.v20230217:run

Demo video checklist (5 minutes)
- Show the main pages and navigation (Home → Add Listing → View Listings → Contact Seller)
- Explain the JSF navigation rules in `WEB-INF/faces-config.xml` and example action outcomes (`toListings`)
- Show the converters (`CurrencyConverter`, `LocalDateConverter`, `PropertyCategoryConverter`) and where they are used in the forms
- Explain the bean scopes (`@RequestScoped`, `@ViewScoped`) and `@PostConstruct` usage in beans
- Show persistence relationships in code: `Property ↔ Agent` (`@ManyToOne` / `@OneToMany`) and `Property ↔ Inquiry ↔ Customer`
- Demonstrate adding a listing and submitting an inquiry (show DB SQL logs printed by Hibernate)

Submission
- Upload the `target/real-estate-portal.war` or push the project to GitHub and provide the link along with the demo video link.

If you'd like, I can:
- Record a short script for your 5-minute demo video with timestamps and talking points.
- Add a small sample data bootstrap (in code) so your demo starts with a few agents and listings.
## Real Estate Listing Portal (JSF + Hibernate)

Run locally:

1) Build the WAR

```bash
mvn clean package
```

2) Deploy `target/real-estate-portal.war` to Tomcat 9 (Servlet 4).

3) Open `http://localhost:8080/real-estate-portal/`.

Features:
- JSF navigation between Home, Add Listing, View Listings, Contact Seller
- JSF converters: currency (`CurrencyConverter`), date (`LocalDateConverter`), enum (`PropertyCategoryConverter`)
- JSF event handling: AJAX filters/sorting in `listings.xhtml` via `ListingBean.applyFilters/sort`
- Hibernate ORM entities with relationships:
  - `Agent` (OneToMany) → `Property`
  - `Property` (ManyToOne) → `Agent`
  - `Customer` (OneToMany) → `Inquiry`
  - `Inquiry` (ManyToOne) → `Property`, `Customer`
- Lazy loading on OneToMany collections and cascade where appropriate

Key files:
- `src/main/webapp/home.xhtml`, `add-listing.xhtml`, `listings.xhtml`, `contact-seller.xhtml`
- `src/main/java/com/example/re/model/*` entities and enum
- `src/main/java/com/example/re/jsf/converter/*`, `src/main/java/com/example/re/jsf/validator/EmailValidator.java`
- `src/main/java/com/example/re/jsf/bean/*` managed beans
- `src/main/resources/hibernate.cfg.xml`, `src/main/java/com/example/re/util/HibernateUtil.java`
- `src/main/java/com/example/re/bootstrap/StartupListener.java` seeds demo data

Demo video checklist (≈5 minutes):
- Navigate Home → Add Listing (use converters) → View Listings → Contact Seller
- Show AJAX filtering on `listings.xhtml` and explain event listeners
- Open entity classes and explain `@OneToMany`, `@ManyToOne`, `@JoinColumn`, and LAZY fetch
- Point to Hibernate config and how to switch DB from H2 to MySQL/Postgres


