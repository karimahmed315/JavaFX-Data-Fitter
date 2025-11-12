package statutils;

import java.util.List;
import java.util.Collections;

public class HistogramNormalization {
    private List<Double> data;
    private int numberOfBins;

    // Constructor
    public HistogramNormalization(List<Double> data, int numberOfBins) {
        this.data = data;
        this.numberOfBins = numberOfBins;
    }

    // Normalize the histogram
    public double[] normalizeHistogram() {
        SampleCounter sampleCounter = new SampleCounter(data, numberOfBins);
        int[] binCounts = sampleCounter.countSamples();
        double[] normalizedCounts = new double[numberOfBins];
        double totalSamples = data.size();
        double binWidth = (Collections.max(data) - Collections.min(data)) / numberOfBins;

        for (int i = 0; i < numberOfBins; i++) {
            normalizedCounts[i] = binCounts[i] / (totalSamples * binWidth);
        }

        return normalizedCounts;
    }
}
