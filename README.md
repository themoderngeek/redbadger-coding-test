# Martian Robots

## Problem Scope

See [requirements](documents/requirements.md) for the problem statement as provided

## Technical Decision Log

See [ARD](documents/ADR) for a record of any technical decisions

## Running the project

The project can be run either via docker with the following commands

`docker build -t kotlin-test-runner .`

`docker run --rm kotlin-test-runner`

This will run the test [ScenarioRunner](./src/test/kotlin/com/redbadger/ScenarioRunner.kt)

Or that file can be run directly from within an IDE such as Intellij

A [Scenario File](./src/test/resources/Scenario1) has been created based on the requirements documentation

This can be updated with other scenarios 