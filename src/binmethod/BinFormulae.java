package binmethod;

import java.util.List;

public abstract class BinFormulae {
    protected List<Double> data; //list holding dataset for binning purposes

    public BinFormulae(List<Double> data) {
        this.data = data; //initializes dataset
    }

    public abstract int calculateNumberOfBins(); //abstract method which computs number of bins

    public int getNumberOfBins() {
        return calculateNumberOfBins(); //returns computed number of bins
    }
}
