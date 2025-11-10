# Topic 6: Virtual Threads ⚡

## Overview
Virtual Threads (Project Loom, finalized in Java 21) are lightweight threads managed by the JVM rather than the OS. They enable writing high-throughput concurrent applications using simple thread-per-request style code without the resource constraints of platform threads.

## Key Features
1. **Lightweight** - Millions of virtual threads possible
2. **Cheap to create** - Fast creation and destruction
3. **Simple programming model** - Same API as platform threads
4. **No pooling needed** - Create threads on demand
5. **Automatic scaling** - JVM manages scheduling
6. **Blocking-friendly** - Can block without wasting resources

## Core Concepts
```java
// Create virtual thread
Thread vThread = Thread.startVirtualThread(() -> {
    System.out.println("Running in virtual thread");
});

// Using ExecutorService
try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
    executor.submit(() -> {
        // Task runs in virtual thread
    });
}
```

## Important Classes/Methods
- `Thread.startVirtualThread()` - Start a virtual thread
- `Thread.ofVirtual()` - Builder for virtual threads
- `Executors.newVirtualThreadPerTaskExecutor()` - Executor for virtual threads
- `Thread.isVirtual()` - Check if thread is virtual

## When to Use Virtual Threads
✅ **Use for:**
- I/O-bound operations
- High concurrency requirements  
- Blocking operations (network, file I/O)
- Thousands/millions of concurrent tasks

❌ **Avoid for:**
- CPU-intensive operations
- Tasks that rarely block
- When you need thread pinning control

## Learning Path
- **Easy (1-10)**: Basic creation, execution, comparison with platform threads
- **Medium (11-20)**: Thread pooling, blocking I/O, structured concurrency basics
- **Hard (21-30)**: Advanced patterns, performance optimization, real-world applications

## Tips
1. Don't pool virtual threads - create on demand
2. Virtual threads are cheap but not free
3. Avoid synchronized blocks (can pin threads)
4. Use ReentrantLock instead of synchronized when possible
5. Great for I/O-bound tasks, not CPU-bound

---
**Total Exercises**: 30 (Easy: 10, Medium: 10, Hard: 10)
