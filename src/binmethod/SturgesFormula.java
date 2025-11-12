package binmethod;

import java.util.List;

public class SturgesFormula extends BinFormulae {

    public SturgesFormula(List<Double> data) {
        super(data);
    }

    @Override
    public int calculateNumberOfBins() {
        int n = data.size(); //where n is num of data points
        return (int) Math.ceil(1 + 3.3 * Math.log10(n)); //applies Sturges' formula
    }
}