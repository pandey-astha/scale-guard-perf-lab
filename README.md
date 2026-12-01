# ScaleGuard Perf Lab — E-Commerce API Performance Engineering

[![Automated JMeter Performance Gate](https://github.com/pandey-astha/scale-guard-perf-lab/actions/workflows/perf-test.yml/badge.svg)](https://github.com/pandey-astha/scale-guard-perf-lab/actions/workflows/perf-test.yml)

End-to-end API performance testing framework built with **Apache JMeter 5.6.3** and **k6** against a **Spring Boot (Java 17)** e-commerce backend. Designed to simulate realistic production user journeys, traffic shaping, browser session caching, and automated CI/CD SLA quality gates.

---

## Tech Stack & Tools

* **Application Under Test:** Java 17, Spring Boot REST API (`localhost:8080`)
* **Load Testing Engine:** Apache JMeter 5.6.3 (`bzm - Concurrency Thread Group`), k6 (baseline scripting)
* **Workload Modeling:** `Once Only Controller`, `Throughput Controller`, `CSV Data Set Config`, `Uniform Random Timer`
* **Browser Simulation:** `HTTP Cookie Manager`, `HTTP Cache Manager`
* **CI/CD & Reporting:** GitHub Actions Automated Quality Gate, JMeter Non-GUI CLI HTML Dashboard

---

## Repository Structure

```text
scale-guard-perf-lab/
├── .github/
│   └── workflows/
│       └── perf-test.yml            # GitHub Actions CI pipeline & 1% error SLA gate
├── app/                             # Spring Boot REST API backend
├── jmeter/
│   ├── ecommerce_load_test.jmx      # Parameterized JMeter test plan
│   ├── users.csv                    # Virtual user credentials & search dataset
│   └── docs/                        # Benchmark dashboard charts
├── k6/
│   └── baseline.js                  # k6 baseline load script
├── .gitignore
└── README.md
