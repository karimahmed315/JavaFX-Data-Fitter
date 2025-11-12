package statutils;

import java.util.List;
import java.util.Collections;

public class SampleCounter {
    private List<Double> data;
    private int numberOfBins;

    // Constructor
    public SampleCounter(List<Double> data, int numberOfBins) {
        this.data = data;
        this.numberOfBins = numberOfBins;
    }

    // Count the number of samples in each bin
    public int[] countSamples() {
        double min = Collections.min(data);
        double max = Collections.max(data);
        double binWidth = (max - min) / numberOfBins;
        int[] binCounts = new int[numberOfBins];

        for (double num : data) {
            int binIndex = (int) ((num - min) / binWidth);
            if (binIndex == numberOfBins) {
                binIndex--; // Include the max value in the last bin
            }
            binCounts[binIndex]++;
        }

        return binCounts;
    }
}
