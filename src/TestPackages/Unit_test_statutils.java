package TestPackages;

import java.util.Arrays;
import java.util.List;
import statutils.StatisticalFigures;
import statutils.SampleCounter;
import statutils.HistogramNormalization;
import binmethod.SturgesFormula;

public class Unit_test_statutils {
    public static void main(String[] args) {
        // Example data (can be replaced with any data)
        List<Double> exampleData = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 10.0, 11.0);

        // Calculate the number of bins using Sturges' formula
        SturgesFormula sturgesInstance = new SturgesFormula(exampleData);
        int numberOfBins = sturgesInstance.getNumberOfBins();

        // Test StatisticalFigures
        StatisticalFigures stats = new StatisticalFigures(exampleData);
        System.out.printf("Mean: %.2f\n", stats.calculateMean());
        System.out.printf("Variance: %.2f\n", stats.calculateVariance());
        System.out.printf("Standard Deviation: %.2f\n", stats.calculateStandardDeviation());
        System.out.printf("Median: %.2f\n", stats.calculateMedian());
        System.out.printf("Max: %.2f\n", stats.calculateMax());
        System.out.printf("Min: %.2f\n", stats.calculateMin());

        // Test SampleCounter
        SampleCounter counter = new SampleCounter(exampleData, numberOfBins);
        int[] binCounts = counter.countSamples();
        System.out.println("Sample counts in each bin:");
        for (int i = 0; i < binCounts.length; i++) {
            System.out.printf("Bin %d: %d\n", i + 1, binCounts[i]);
        }

        // Test HistogramNormalization
        HistogramNormalization normalizer = new HistogramNormalization(exampleData, numberOfBins);
        double[] normalizedCounts = normalizer.normalizeHistogram();
        System.out.println("Normalized counts in each bin:");
        for (int i = 0; i < normalizedCounts.length; i++) {
            System.out.printf("Bin %d: %.4f\n", i + 1, normalizedCounts[i]);
        }
    }
}