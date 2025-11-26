package com.example.loginapp;

public class AttemptManager {
    private int failedAttempts = 0;
    private boolean isBlocked = false;
    private long blockUntil = 0;

    public synchronized void recordFailsThread()
    {
        failedAttempts++;
        if (failedAttempts >= HelloApplication.maxAttemptsRecord)
        {
            isBlocked = true;
            blockUntil = System.currentTimeMillis() + (HelloApplication.blockTime * 1000L);
        }
    }

    public synchronized boolean isBlocked() {
        if (!isBlocked) return false;

        if (System.currentTimeMillis() >= blockUntil) {
            // חסימה נגמרה — מאפסים
            isBlocked = false;
            failedAttempts = 0;
            return false;
        }
        return true;
    }
    public synchronized void resetThread()
    {
        failedAttempts = 0;
        isBlocked = false;
    }
}
