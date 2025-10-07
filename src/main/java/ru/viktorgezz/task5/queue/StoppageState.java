package ru.viktorgezz.task5.queue;

public class StoppageState {

    private final Object lock = new Object();
    private volatile boolean isPaused = false;

    public Object getLock() {
        return lock;
    }

    public boolean isPaused() {
        return isPaused;
    }

    public void setPaused(boolean paused) {
        this.isPaused = paused;
    }

}
