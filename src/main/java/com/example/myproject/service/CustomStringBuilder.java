package main.java.com.example.myproject.service;

import java.util.ArrayDeque;
import java.util.Deque;

public class CustomStringBuilder {

    private final StringBuilder delegate = new StringBuilder();
    private final Deque<Snapshot> snapshots = new ArrayDeque<>();

    private void snapshot() {
        snapshots.push(new StateSnapshot(delegate.toString()));
    }

    public void undo() {
        Snapshot snap = snapshots.poll();
        if (snap instanceof StateSnapshot(String state)) {
            delegate.setLength(0);
            delegate.append(state);
        }
    }

    public CustomStringBuilder append(String str) {
        snapshot();
        delegate.append(str);
        return this;
    }

    public void insert(int offset, String str) {
        snapshot();
        delegate.insert(offset, str);
    }

    public void delete(int start, int end) {
        snapshot();
        delegate.delete(start, end);
    }

    public CustomStringBuilder replace(int start, int end, String str) {
        snapshot();
        delegate.replace(start, end, str);
        return this;
    }

    @Override
    public String toString() {
        return delegate.toString();
    }

}
