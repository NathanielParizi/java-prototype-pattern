# Prototype in Java

**Pattern type:** Creational (GoF).

Create a document by copying a populated template. Each copy owns its section list and shares immutable section strings.

## Design tradeoff

Copying preserves a configured starting point. Mutable nested objects need explicit ownership decisions.

## Big O complexity

Copying n section references takes O(n) time and space.

## Run the example and tests

```sh
javac PrototypeExample.java PatternTest.java
java PrototypeExample
java -ea PatternTest
```

Example output

```text
Introduction, Budget
```
