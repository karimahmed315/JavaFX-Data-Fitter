package binmethod;

import java.util.List;

public class SquareRootChoice extends BinFormulae {

    public SquareRootChoice(List<Double> data) {
        super(data); //data initialization
    }

    @Override
    public int calculateNumberOfBins() {
        int n = data.size(); //num of data points
        return (int) Math.ceil(Math.sqrt(n)); //applies sq. root choice formula
    }
}