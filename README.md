\# ScaleGuard Perf Lab — E-Commerce Load Testing



End-to-end API performance testing framework built with \*\*Apache JMeter\*\* against a \*\*Spring Boot\*\* e-commerce backend. Designed to simulate realistic production user journeys, traffic distribution, and browser session behavior.



\## Project Structure



```text

scale-guard-perf-lab/

├── app/                          # Spring Boot REST API backend

├── jmeter/

│   ├── ecommerce\_load\_test.jmx   # Parameterized JMeter test plan

│   ├── users.csv                 # Test user credentials dataset

│   └── docs/                     # HTML dashboard report visuals

└── README.md

