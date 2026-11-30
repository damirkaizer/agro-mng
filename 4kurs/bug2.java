import java.util.List;

public class bug2 {

    public double calculateAverageTemp(List<Double> readingsList) {

        if (readingsList == null || readingsList.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;

        for (double temp : readingsList) {
            total += temp;
        }

        return total / readingsList.size();
    }
}