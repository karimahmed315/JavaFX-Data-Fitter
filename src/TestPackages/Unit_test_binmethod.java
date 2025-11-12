package TestPackages;

import java.util.List;
import java.util.Arrays;
import binmethod.SturgesFormula;
import binmethod.SquareRootChoice;
import binmethod.RiceRule;

public class Unit_test_binmethod {
    public static void main(String[] args) {
        //Create an array of data
        List<Double> exampleData = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 10.0, 11.0);

        // test SturgesFormula class
        SturgesFormula sturgesInstance = new SturgesFormula(exampleData);
        System.out.printf("By Sturges Formula: %d\n", sturgesInstance.getNumberOfBins());

        // test SquareRootChoice class
        SquareRootChoice squareRootChoiceInstance = new SquareRootChoice(exampleData);
        System.out.printf("By Square Root Formula: %d\n", squareRootChoiceInstance.getNumberOfBins());

        // test RiceRule class
        RiceRule riceRuleInstance = new RiceRule(exampleData);
        System.out.printf("By Rice Rule Formula: %d\n", riceRuleInstance.getNumberOfBins());
    }
}