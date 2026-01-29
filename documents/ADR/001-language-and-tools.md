# Language and Tooling choice

## Status

Accepted

## Context

A simple program needs to be created based on the outlined [requirements](../requirements.md)

Analysis of the problem suggests that any modern programming language would be a suitable choice, and at this time no 
framework support is required, however some supporting libraries e.g. testing libraries, would be useful. As such, the 
experience and capabilities of the implementing engineer will be a primary driver in the selection of appropriate tools.

## Options

### GoLang

#### Pros

* Strict formatting rules and simple syntax make it easy to read and maintain over time
* Portability make it easy to distribute and run/test on a range of systems

#### Cons

* While I enjoy using Go in hobby projects I don't have any commercial experience with it

### Kotlin

#### Pros

* Recent development experience using Kotlin and a good understanding of the tools and libraries
* Good Null safety, catching potential null pointer issues at compile time
#### Cons

* Needs considerations for providing ability to "run your code without any crazy steps"

### Rust

#### Pros
* Red Badger have a lot of interest and investment in the Rust programming language
* It is an interesting language that is gaining a lot of traction in areas such as kernel development
#### Cons
* I have never used Rust and this probably isn't the time to learn

## Decision

Kotlin - I have recent experience with kotlin and its ecosystem of tools and libraries, as such it is best placed to 
showcase my skills and capabilities.
