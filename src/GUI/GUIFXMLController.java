package GUI;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.scene.image.WritableImage;
import javafx.embed.swing.SwingFXUtils;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import binmethod.*;
import statutils.*;
import mathutils.*;

public class GUIFXMLController implements Initializable {
    @FXML private Button loadButton; // button for loading data from a file
    @FXML private Button plotButton; // button for plotting histogram and pdf
    @FXML private Button saveButton; // button for saving the chart as png
    @FXML private ComboBox<String> binMethodComboBox; // dropdown for selecting binning method
    @FXML private TextArea statsArea; // area to display statistical results
    @FXML private LineChart<Number, Number> lineChart; // chart for histogram and pdf
    @FXML private BarChart<String, Number> barChart; // chart for histogram

    private List<Double> data; // list to hold the data from the file

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // populate dropdown options for binning methods
        binMethodComboBox.getItems().addAll("Square Root Choice", "Sturges' Formula", "Rice Rule");
        binMethodComboBox.setValue("Square Root Choice"); // default method

        // set button actions
        loadButton.setOnAction(e -> loadData());
        plotButton.setOnAction(e -> plotData());
        saveButton.setOnAction(e -> saveChartAsPNG());
    }

    private void loadData() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Data File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            try {
                // read and parse data from the file
                data = Files.lines(file.toPath())
                            .map(String::trim)
                            .map(Double::parseDouble)
                            .collect(Collectors.toList());

                if (data.isEmpty()) {
                    statsArea.setText("The file contains no valid numerical data.");
                } else {
                    calculateAndDisplayStatistics(); // display stats if data is valid
                }
            } catch (IOException ex) {
                statsArea.setText("Error loading file: " + ex.getMessage());
            }
        }
    }

    private void calculateAndDisplayStatistics() {
        if (data == null || data.isEmpty()) {
            statsArea.setText("No data loaded.");
            return;
        }

        // use statutils package to calculate statistics
        StatisticalFigures stats = new StatisticalFigures(data);
        statsArea.setText(String.format(
                "Mean: %.4f\nVariance: %.4f\nStandard Deviation: %.4f\nMedian: %.4f\nMax: %.4f\nMin: %.4f",
                stats.calculateMean(), stats.calculateVariance(), stats.calculateStandardDeviation(),
                stats.calculateMedian(), stats.calculateMax(), stats.calculateMin()));
    }

    private void plotData() {
        if (data == null || data.isEmpty()) {
            statsArea.setText("No data available for plotting.");
            return;
        }

        lineChart.getData().clear();
        barChart.getData().clear();

        int numberOfBins;
        switch (binMethodComboBox.getValue()) {
            case "Sturges' Formula":
                numberOfBins = new SturgesFormula(data).getNumberOfBins();
                break;
            case "Rice Rule":
                numberOfBins = new RiceRule(data).getNumberOfBins();
                break;
            default:
                numberOfBins = new SquareRootChoice(data).getNumberOfBins();
        }

        SampleCounter counter = new SampleCounter(data, numberOfBins);
        double[] normalizedCounts = new HistogramNormalization(data, numberOfBins).normalizeHistogram();

        double min = data.stream().min(Double::compareTo).orElse(0.0);
        double max = data.stream().max(Double::compareTo).orElse(0.0);
        double binWidth = (max - min) / numberOfBins;

        // Line Chart for Histogram
        XYChart.Series<Number, Number> histogramSeries = new XYChart.Series<>();
        for (int i = 0; i < numberOfBins; i++) {
            double binCenter = min + (i + 0.5) * binWidth;
            histogramSeries.getData().add(new XYChart.Data<>(binCenter, normalizedCounts[i]));
        }

        // Bar Chart for Histogram
        XYChart.Series<String, Number> barSeries = new XYChart.Series<>();
        for (int i = 0; i < numberOfBins; i++) {
            double binCenter = min + i * binWidth + binWidth / 2;
            barSeries.getData().add(new XYChart.Data<>(String.valueOf(binCenter), normalizedCounts[i])); // string labels for x-axis
        }

        lineChart.getData().addAll(histogramSeries);
        barChart.getData().addAll(barSeries);

        double[] x = new double[numberOfBins];
        for (int i = 0; i < numberOfBins; i++) {
            x[i] = min + i * binWidth + binWidth / 2;
        }
        double[] parameters = DataFitting.fitGaussian(x, normalizedCounts);
        
         // Extract Gaussian parameters
        double norm = parameters[0];
        double mean = parameters[1];
        double sigma = parameters[2];
        
        //printing out the 3 fitting parameters
        statsArea.setText("Norm: " + norm + "\nMean: " + mean + "\nSigma: " + sigma);
        


        XYChart.Series<Number, Number> pdfSeries = new XYChart.Series<>();
        for (double binCenter : x) {
            double pdfValue = parameters[0] * Math.exp(-Math.pow(binCenter - parameters[1], 2) / (2 * Math.pow(parameters[2], 2)));
            pdfSeries.getData().add(new XYChart.Data<>(binCenter, pdfValue));
        }

        lineChart.getData().add(pdfSeries);
    }
    //saving chart as an image
    private void saveChartAsPNG() {
        WritableImage image = lineChart.snapshot(null, null);
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Chart As PNG");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PNG Files", "*.png"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try {
                ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
            } catch (IOException ex) {
                statsArea.setText("Error saving the chart as PNG."); //error handling
            }
        }
    }
}
