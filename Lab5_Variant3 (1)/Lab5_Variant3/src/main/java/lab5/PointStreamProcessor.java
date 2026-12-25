package lab5;

import java.util.List;

public class PointStreamProcessor {
    private final List<Point> sourcePoints;

    public PointStreamProcessor(List<Point> sourcePoints) { this.sourcePoints = List.copyOf(sourcePoints); }

    public Polyline createPolyline() {
        List<Point> result = sourcePoints.stream()
                .distinct()
                .sorted((first, second) -> Double.compare(first.getX(), second.getX()))
                .map(point -> new Point(point.getX(), Math.abs(point.getY())))
                .toList();
        return new Polyline(result);
    }

    @Override
    public String toString() { return "Обработка набора точек: " + sourcePoints; }
}
