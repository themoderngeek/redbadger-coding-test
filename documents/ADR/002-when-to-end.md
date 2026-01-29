# Definition of Done

## Status

Accepted

## Context

There is always a balance to be struck between the long term maintainability of an application and delivering that application to unlock the value and start learning from it. Where that balance is stuck can be a difficult decision to make.

## Options

### Keep Going

The following areas are spaces that I would work on:

* Refactor location considerations out of the robot, e.g a new Location class holding the coordinates and orientation that both the robot and Mars use as a common language. I started this but sunk a bit too much time into it and reverted those changes
* Test cases, Managing test data is important and with time I could have created several more test scenarios
* A control mechanism outside the tests, while it is useful to have the controller within the test, the command sequences should really be part of the core domain
* Mocking Mars as part of the robot test was probably a mistake and caused some testing headaches (which were a big cause of the difficulty in the refactor mentioned above)

### Push to github

Overall, The problem was interesting, and while there are improvements to be made, I would let future requirements drive and collect the value of what has been delivered today.

## Decision

Push to Github
