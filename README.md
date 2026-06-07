# Java Task Scheduler & Job Queue

A multi-threaded job scheduler built in Java 17 using `ThreadPoolExecutor` and `PriorityBlockingQueue` for priority-based task execution.

## Features
- Priority-based job scheduling (higher priority executes first)
- Thread-safe handling via `ReentrantLock` and `AtomicInteger`
- `Future`-based job status tracking
- Job cancellation support
- Retry logic with exponential backoff for fault tolerance
- Unit tests covering concurrency edge cases

## Tech Stack
`Java 17` `ThreadPoolExecutor` `PriorityBlockingQueue` `ReentrantLock` `AtomicInteger` `Concurrency`

## Project Structure

```
src/
└── main/
    └── java/
        └── scheduler/
            ├── Main.java
            ├── model/
            │   └── Job.java
            └── core/
                ├── JobScheduler.java
                └── JobQueue.java
```
## How to Run
```bash
javac -d out src/main/java/scheduler/**/*.java src/main/java/scheduler/*.java
java -cp out scheduler.Main
```

## Concepts Demonstrated
- Thread pool management
- Priority queues with custom comparators
- Atomic operations for thread safety
- Exponential backoff retry strategy
- Future-based async status tracking
