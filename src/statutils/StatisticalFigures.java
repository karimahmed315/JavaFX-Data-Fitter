package statutils;

import java.util.List;
import java.util.Collections;

public class StatisticalFigures {
    private List<Double> data; //dataset for statistical calculations

    public StatisticalFigures(List<Double> data) {
        this.data = data; //initialization of dataset
    }

    public double calculateMean() {
        double sum = 0.0;
        for (double num : data) { //summing all data points
            sum += num;
        }
        return sum / data.size(); //returning mean value
    }

    public double calculateVariance() {
        double mean = calculateMean(); //calculate the mean
        double temp = 0;
        for (double num : data) { //compute the sq. differences from mean
            temp += (num - mean) * (num - mean);
        }
        return temp / data.size(); //returning variance
    }

    public double calculateStandardDeviation() {
        return Math.sqrt(calculateVariance()); //returning sq. root of variance aka standard deviation
    }

    public double calculateMedian() {
        Collections.sort(data); //sorts data
        int middle = data.size() / 2; //obtains mid value
        if (data.size() % 2 == 0) { // if even, return avg. of 2 middle values
            return (data.get(middle - 1) + data.get(middle)) / 2.0;
        } else { //if odd, return middle value
            return data.get(middle);
        }
    }

    public double calculateMax() {
        return Collections.max(data); //returning max
    }

    public double calculateMin() {
        return Collections.min(data); //returning minimum value
    }
}
