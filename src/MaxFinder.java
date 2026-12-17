import java.util.List;
public class MaxFinder {
    public static double findMax(List<Box<? extends Number>> boxes) {
        double max = Double.NEGATIVE_INFINITY;
        for (Box<? extends Number> box : boxes) {
            if (!box.isEmpty()) {
                double val = box.get().doubleValue();
                if (val>max) max = val;
            }
        }
        return max;
    }
}