package binmethod;

import java.util.List;

public class RiceRule extends BinFormulae {

    public RiceRule(List<Double> data) {
        super(data); //calling the parent constructor to initialize data
    }

    @Override
    public int calculateNumberOfBins() {
        int n = data.size(); //get the num of data points
        return (int) Math.ceil(2 * Math.cbrt(n)); //rice rule formula (2*cube root of data size)
    }
}