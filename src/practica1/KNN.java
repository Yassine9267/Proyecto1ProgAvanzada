package practica1;
import java.util.List;

public class KNN {

    private TableWithLabels data;

    public void train(TableWithLabels data) {
        this.data = data;
    }

    public Integer estimate(List<Double> sample) {

        double minDistance = Double.MAX_VALUE;
        String nearestLabel = "";

        for (Row row : data.rows) {

            RowWithLabel current = (RowWithLabel) row;

            double distance = 0;

            for (int i = 0; i < sample.size(); i++) {
                double diff = sample.get(i) - current.getData().get(i);
                distance += diff * diff;
            }

            distance = Math.sqrt(distance);

            if (distance < minDistance) {
                minDistance = distance;
                nearestLabel = current.getLabel();
            }
        }

        return data.getLabelAsInteger(nearestLabel);
    }
}