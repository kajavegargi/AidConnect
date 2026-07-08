# AidConnect

**AidConnect** is a console-based Java application for managing humanitarian aid distribution efficiently and fairly.

## Overview

AidConnect helps aid organizations prioritize and distribute resources to beneficiaries based on urgency, while tracking donations and inventory in real time.

## Features

- **Smart Beneficiary Prioritization** – Uses a max-heap (priority queue) to automatically rank beneficiaries by a computed priority score based on severity, days since last aid, and number of dependents.
- **Donor Management** – Records donor contributions and donation types.
- **Inventory Tracking** – Automatically updates available resources as donations come in and aid is distributed.
- **Aid Distribution** – Serves the highest-priority beneficiary first, deducting from inventory and logging the transaction.
- **Aid History Logging** – Maintains a complete record of all aid distributed, including type and date.
- **Simple CLI Menu** – Easy-to-use console interface for all operations.

## How Priority is Calculated

```
priorityScore = (severity × 3) + (daysSinceLastAid × 2) − dependents
```

Beneficiaries with higher severity and longer wait times are served first.

## Tech Stack

- Java (Core Java, Collections Framework)
- Data structures: `PriorityQueue`, `HashMap`, `ArrayList`

## Getting Started

```bash
javac AidConnect.java
java AidConnect
```

Follow the on-screen menu to add beneficiaries, register donors, manage inventory, and distribute aid.

---

Want me to also draft a more polished version with badges, a table of contents, sample menu screenshots, or a "Future Improvements" section for the repo?
