# Load Shift Trial Desk

Compare a facilities load-shift target with the result recorded in a controlled trial.

## Live demo

[Watch the walkthrough](docs/demo.webm). To try it yourself, run both services below. There is no hosted instance.

## Screenshots

![Trials queue](docs/screenshot.png)
![Load trial editor](docs/editor.png)

## Main features

- Search by title, team, reference or notes, filter by equipment group and sort by date, title or measured value.
- Create and edit a load trial with a unique reference and two checked quantities.
- Review completed records and export the evidence and both quantities as CSV.

## Technology used

Angular, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the main folder, run `npm ci` and `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) about commercial licensing.

## Business problem and users

Facilities teams need a record of which manual trials met their target before deciding what to investigate further. [Official background](https://energy.ec.europa.eu/news/commission-presents-measures-digitalise-europes-energy-system-while-ensuring-sustainable-2026-06-03_en).

## Key workflows

Open the queue, add a load trial, and return to update it after the review. Mark the target as met only when the recorded reduction reaches the agreed target. This sample does not control equipment or estimate a bill. Use Met targets to read the result or export it.

## Framework highlights

Angular uses standalone components, signals, computed state and OnPush rendering.

## Java backend highlights

`GET /api/records` lists and searches; `POST /api/records` creates; `PUT /api/records/{id}` updates. `GET /api/health` reports whether the API is up. The service checks completion rules, and the database enforces unique references.

## Architecture and state flow

The queue, editor, guide and evidence have separate hash routes. The frontend reads from Spring Boot and refreshes its displayed data with the record returned after a write. Java separates the API, validation service and JDBC data store. H2 keeps the record across reloads.

## Accessibility and responsive behaviour

Inputs are labelled. Loading and write messages are announced, and the layout stacks on narrow screens. All actions can be reached using the keyboard.

## Verification commands

- `npm test`, `npm run lint --if-present` and `npm run build`.
- In `backend/`, run `mvn verify`.

## Structure

- `src/`: pages, store and tests.
- `backend/`: Java controller, domain, service, database and tests.
- `docs/`: app screenshots and walkthrough.

## Tradeoffs

The records are fictional. This sample is one local workspace; it does not have sign-in or live integrations.

## Roadmap

Add signed baseline references and comparison across repeat trials.
