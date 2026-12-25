package lab5;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CircularQueueChecker {
    private final Queue<Integer> queue;

    public CircularQueueChecker(Queue<Integer> queue) {
        if (queue == null) throw new IllegalArgumentException("Очередь не должна быть null.");
        this.queue = new java.util.ArrayDeque<>(queue);
    }

    public boolean hasEqualNeighbours() {
        if (queue.size() < 2) return false;
        List<Integer> items = new ArrayList<>(queue);
        for (int i = 0; i < items.size(); i++) {
            int next = (i + 1) % items.size();
            if (items.get(i).equals(items.get(next))) return true;
        }
        return false;
    }

    @Override
    public String toString() { return "Очередь: " + queue; }
}
