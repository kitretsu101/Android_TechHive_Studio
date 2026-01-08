package com.techhivestudio.app.data;

import com.techhivestudio.app.R;
import com.techhivestudio.app.model.Engineer;
import com.techhivestudio.app.model.Project;
import com.techhivestudio.app.model.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Static dummy data repository.
 * Replace with SQLite/Room implementation later.
 */
public class DataRepository {

    private static DataRepository instance;
    private List<Engineer> engineers;
    private List<Project> projects;
    private List<Service> services;

    private DataRepository() {
        initializeData();
    }

    public static synchronized DataRepository getInstance() {
        if (instance == null) {
            instance = new DataRepository();
        }
        return instance;
    }

    private void initializeData() {
        initializeEngineers();
        initializeProjects();
        initializeServices();
    }

    private void initializeEngineers() {
        engineers = new ArrayList<>();

        engineers.add(new Engineer(
                1, "Alex Chen", "Senior Frontend Developer", "Frontend",
                "Alex is a passionate frontend developer with 8+ years of experience building responsive, accessible web applications. He specializes in React, Vue.js, and modern CSS frameworks. Alex has led frontend architecture decisions for enterprise-scale applications and mentors junior developers.",
                "React specialist with 8+ years building modern web apps",
                "",
                Arrays.asList("React", "TypeScript", "Vue.js", "Tailwind CSS", "Next.js"),
                Arrays.asList("Nova eCommerce", "Pulse Analytics Dashboard")));

        engineers.add(new Engineer(
                2, "Sarah Mitchell", "Backend Architect", "Backend",
                "Sarah architects robust backend systems that scale to millions of users. With expertise in distributed systems, microservices, and cloud infrastructure, she has designed solutions for Fortune 500 companies. She advocates for clean code and test-driven development.",
                "Distributed systems expert scaling to millions of users",
                "",
                Arrays.asList("Java", "Spring Boot", "Python", "PostgreSQL", "Redis", "Kubernetes"),
                Arrays.asList("Atlas Booking Platform", "Pulse Analytics")));

        engineers.add(new Engineer(
                3, "Marcus Johnson", "Full-Stack Engineer", "Fullstack",
                "Marcus bridges the gap between frontend and backend with expertise in both domains. He excels at building complete features from database to UI, ensuring seamless integration. His pragmatic approach delivers results fast without sacrificing quality.",
                "End-to-end feature development specialist",
                "",
                Arrays.asList("Node.js", "React", "MongoDB", "GraphQL", "Docker", "AWS"),
                Arrays.asList("Nova eCommerce", "Atlas Booking Platform")));

        engineers.add(new Engineer(
                4, "Emily Rodriguez", "DevOps Lead", "DevOps",
                "Emily ensures our infrastructure runs smoothly 24/7. She has implemented CI/CD pipelines, container orchestration, and monitoring solutions for high-traffic applications. Her focus on automation has reduced deployment times by 80%.",
                "CI/CD and infrastructure automation expert",
                "",
                Arrays.asList("Docker", "Kubernetes", "Terraform", "AWS", "GitHub Actions", "Prometheus"),
                Arrays.asList("All Projects - Infrastructure")));

        engineers.add(new Engineer(
                5, "David Kim", "UI/UX Designer", "Designer",
                "David creates intuitive, beautiful interfaces that users love. With a background in psychology and visual design, he conducts user research, creates prototypes, and works closely with developers to bring designs to life with pixel-perfect precision.",
                "User-centered design with psychology background",
                "",
                Arrays.asList("Figma", "Adobe XD", "Prototyping", "User Research", "Design Systems"),
                Arrays.asList("Nova eCommerce", "Pulse Analytics", "Atlas Booking")));

        engineers.add(new Engineer(
                6, "Lisa Wang", "Senior Backend Developer", "Backend",
                "Lisa specializes in building high-performance APIs and integrating complex third-party services. She has deep expertise in payment systems, authentication, and data security. Her code is known for being robust and well-documented.",
                "API development and payment systems specialist",
                "",
                Arrays.asList("Python", "Django", "FastAPI", "PostgreSQL", "Stripe", "OAuth"),
                Arrays.asList("Nova eCommerce - Payments", "Atlas Booking - APIs")));

        engineers.add(new Engineer(
                7, "James Thompson", "Frontend Developer", "Frontend",
                "James focuses on creating smooth, performant user interfaces with attention to animation and micro-interactions. He believes great UX comes from the small details that delight users. Expert in CSS animations and performance optimization.",
                "Animation and micro-interaction specialist",
                "",
                Arrays.asList("JavaScript", "CSS3", "GSAP", "Three.js", "Framer Motion", "React"),
                Arrays.asList("Pulse Analytics - Data Visualizations")));

        engineers.add(new Engineer(
                8, "Priya Patel", "Full-Stack Developer", "Fullstack",
                "Priya brings mobile-first thinking to full-stack development. With experience in both web and mobile platforms, she ensures consistent user experiences across all devices. She is also passionate about accessibility and inclusive design.",
                "Mobile-first development and accessibility advocate",
                "",
                Arrays.asList("React Native", "Node.js", "TypeScript", "Firebase", "Swift", "Kotlin"),
                Arrays.asList("Nova eCommerce - Mobile", "Atlas Booking - Apps")));
    }

    private void initializeProjects() {
        projects = new ArrayList<>();

        projects.add(new Project(
                1, "Nova eCommerce",
                "A next-generation e-commerce platform with AI-powered recommendations",
                "The client's existing platform was slow, had poor conversion rates, and couldn't handle peak traffic during sales events. Mobile users faced a frustrating experience with long load times.",
                "We rebuilt the platform from the ground up with a headless commerce architecture, implemented smart caching, and created a progressive web app for mobile users. AI-powered recommendations increased average order value.",
                "300% increase in mobile conversions, 2-second average page load time, 99.99% uptime during Black Friday with 10x normal traffic.",
                "",
                Arrays.asList("React", "Node.js", "PostgreSQL", "Redis", "Elasticsearch", "AWS"),
                "E-Commerce"));

        projects.add(new Project(
                2, "Pulse Analytics",
                "Real-time business intelligence dashboard for enterprise clients",
                "Enterprise clients needed to consolidate data from 50+ sources into actionable insights. Existing BI tools were too slow for real-time decision making and required technical expertise to use.",
                "Built a real-time data pipeline that processes millions of events per second. Created an intuitive dashboard with drag-and-drop customization and natural language querying capabilities.",
                "Reduced decision-making time from days to minutes. 95% user adoption rate within first month. Processing 10M+ events per second with sub-second latency.",
                "",
                Arrays.asList("Python", "Apache Kafka", "ClickHouse", "React", "D3.js", "Kubernetes"),
                "Analytics"));

        projects.add(new Project(
                3, "Atlas Booking Platform",
                "Multi-tenant booking system for hotels and vacation rentals",
                "Property managers struggled with managing bookings across multiple channels, leading to double-bookings and revenue loss. No unified view of availability across properties.",
                "Developed a centralized booking engine with real-time channel synchronization, dynamic pricing based on demand, and a mobile app for on-the-go management.",
                "Zero double-bookings since launch. 40% increase in direct bookings. Managing 50,000+ properties across 30 countries.",
                "",
                Arrays.asList("Java", "Spring Boot", "React", "MongoDB", "RabbitMQ", "Docker"),
                "Travel & Hospitality"));

        projects.add(new Project(
                4, "HealthSync",
                "HIPAA-compliant patient management system for healthcare providers",
                "Healthcare providers were using fragmented systems that didn't communicate, leading to delays in patient care and administrative overhead. Security and compliance were major concerns.",
                "Created a unified platform with secure data exchange, appointment scheduling, telehealth integration, and automated insurance verification. All data encrypted at rest and in transit.",
                "50% reduction in administrative time. Full HIPAA compliance achieved. Serving 200+ healthcare providers and 2M+ patients.",
                "",
                Arrays.asList("Python", "Django", "PostgreSQL", "React", "WebRTC", "AWS GovCloud"),
                "Healthcare"));

        projects.add(new Project(
                5, "FinFlow",
                "Personal finance management app with smart budgeting",
                "Users found existing finance apps either too complex or lacking features. They wanted insights without manual data entry and help reaching savings goals.",
                "Built a mobile-first app with automatic transaction categorization using ML, personalized savings recommendations, and gamified goal tracking to keep users engaged.",
                "500K+ downloads in first 6 months. Users save an average of 23% more monthly. 4.8 star rating on app stores.",
                "",
                Arrays.asList("React Native", "Python", "TensorFlow", "PostgreSQL", "Plaid API", "Firebase"),
                "FinTech"));
    }

    private void initializeServices() {
        services = new ArrayList<>();

        services.add(new Service(1, "UI/UX Design",
                "Beautiful, intuitive interfaces that users love", R.drawable.ic_design));
        services.add(new Service(2, "Full-Stack Development",
                "End-to-end web and mobile solutions", R.drawable.ic_code));
        services.add(new Service(3, "Database Architecture",
                "Scalable, optimized data solutions", R.drawable.ic_database));
        services.add(new Service(4, "Tech Consulting",
                "Strategic guidance for digital transformation", R.drawable.ic_consulting));
        services.add(new Service(5, "24/7 Support",
                "Round-the-clock technical assistance", R.drawable.ic_support));
    }

    // Getters
    public List<Engineer> getAllEngineers() {
        return new ArrayList<>(engineers);
    }

    public List<Engineer> getEngineersByCategory(String category) {
        if (category == null || category.equals("All")) {
            return getAllEngineers();
        }
        List<Engineer> filtered = new ArrayList<>();
        for (Engineer engineer : engineers) {
            if (engineer.getCategory().equalsIgnoreCase(category)) {
                filtered.add(engineer);
            }
        }
        return filtered;
    }

    public Engineer getEngineerById(int id) {
        for (Engineer engineer : engineers) {
            if (engineer.getId() == id) {
                return engineer;
            }
        }
        return null;
    }

    public List<Project> getAllProjects() {
        return new ArrayList<>(projects);
    }

    public Project getProjectById(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }

    public List<Service> getAllServices() {
        return new ArrayList<>(services);
    }
}
