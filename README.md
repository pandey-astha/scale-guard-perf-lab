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
```

---

## Workload Modeling & Test Design

To avoid unrealistic flat-load bursts, the test plan models actual e-commerce traffic behavior:

1. **Stepped Concurrency Ramp-Up (`bzm - Concurrency Thread Group`):** Ramps up from `0` to **50 concurrent virtual users** over **30 seconds** (5 steps) and sustains peak concurrency for **60 seconds** (`90s` total execution).
2. **One-Time Authentication (`Once Only Controller`):** Each virtual user authenticates once (`50` total login calls) and reuses its session cookies across subsequent search and purchase iterations.
3. **Realistic Conversion Funnel (`Throughput Controller`):**
   * **100%** of user iterations browse via `Search Products` (`1,119` executions).
   * **30%** of iterations convert into `Add_to_Cart` and `Checkout` (`322` executions each, ~`28.8%` effective conversion).
4. **Data Parameterization & Think Time:** Pulls dynamic `username` and `searchItem` values from `users.csv` via `CSV Data Set Config` and injects realistic user pauses using a `Uniform Random Timer`.
5. **CLI Memory Optimization:** Visual listeners (`View Results Tree`, `Aggregate Report`) are disabled in the `.jmx` plan so Non-GUI runs consume minimal heap memory.

---

## Benchmark Results (50 Concurrent Users)

Executed in Non-GUI mode (`-n -t -l -e -o`) against the Spring Boot service with **0.00% errors** across **1,813 total requests**:

| Transaction / Label | Samples | Error % | Average (ms) | Median (ms) | 90th Pct (ms) | 95th Pct (ms) | 99th Pct (ms) | Throughput (tx/s) |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Total (Overall)** | **1,813** | **0.00%** | **75.72** | **66.00** | **97.00** | **121.00** | **587.92** | **20.41** |
| `Login` | 50 | 0.00% | 142.88 | 66.50 | 492.10 | 663.45 | 1430.00 | 1.88 |
| `Search Products` | 1,119 | 0.00% | 84.06 | 66.00 | 88.00 | 124.00 | 608.60 | 12.88 |
| `Add_to_Cart` | 322 | 0.00% | 8.55 | 3.00 | 10.00 | 18.00 | 91.10 | 3.90 |
| `Checkout` | 322 | 0.00% | 103.48 | 92.00 | 107.70 | 133.55 | 408.39 | 3.91 |
| `E2E_Purchase_Flow` | 1,119 | 0.00% | 116.30 | 69.00 | 174.00 | 216.00 | 744.20 | 12.85 |

### Statistics Dashboard
![Statistics Summary](jmeter/docs/statistics-table.png)

### Active Threads Over Time (Ramp-Up & Steady Hold)
![Active Threads Over Time](jmeter/docs/active-threads.png)

### Response Time Percentiles Over Time
![Response Time Percentiles Over Time](jmeter/docs/response-times.png)

---

## CI/CD Automated Performance Gate

Every push or pull request to `main` triggers `.github/workflows/perf-test.yml`:
* Spins up the Spring Boot application on `ubuntu-latest` and waits for port `8080`.
* Installs Apache JMeter `5.6.3` along with the `jpgc-casutg` Concurrency Thread Group plugin.
* Executes the headless load test and enforces an **SLA Quality Gate** (fails the build if the error rate exceeds **1%**).
* Uploads the generated `jmeter-html-report` as a downloadable GitHub Actions artifact.

---

## How to Run Locally

1. **Start the Spring Boot backend:**
   ```powershell
   cd app
   .\mvnw.cmd spring-boot:run
   ```

2. **Run JMeter in Non-GUI mode and generate the HTML report:**
   ```powershell
   cd jmeter
   .\apache-jmeter-5.6.3\bin\jmeter.bat -f -n -t ecommerce_load_test.jmx -l results.jtl -e -o html-report
   ```
