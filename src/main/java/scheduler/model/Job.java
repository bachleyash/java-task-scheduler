package scheduler.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Job implements Comparable<Job> {

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(0);

    private final int id;
    private final String name;
    private final int priority;
    private final Runnable task;
    private volatile String status; // PENDING, RUNNING, DONE, FAILED, CANCELLED
    private int retryCount;
    private final int maxRetries;

    public Job(String name, int priority, Runnable task, int maxRetries) {
        this.id = ID_COUNTER.incrementAndGet();
        this.name = name;
        this.priority = priority;
        this.task = task;
        this.maxRetries = maxRetries;
        this.status = "PENDING";
        this.retryCount = 0;
    }

    @Override
    public int compareTo(Job other) {
        return Integer.compare(other.priority, this.priority); // higher priority first
    }

    public void run() {
        task.run();
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getPriority() { return priority; }
    public String getStatus() { return status; }
    public int getRetryCount() { return retryCount; }
    public int getMaxRetries() { return maxRetries; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void incrementRetry() { this.retryCount++; }
}