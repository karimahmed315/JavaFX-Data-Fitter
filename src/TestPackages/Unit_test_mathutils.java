package TestPackages;

import mathutils.DataFitting;

public class Unit_test_mathutils {
    public static void main(String[] args) {
        //random example data points (x, y)
        double[] x = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        double[] y = {2.5, 3.6, 4.1, 5.0, 6.8, 7.5, 8.0, 8.5, 9.0, 9.5};

        //fitting data to gaussian curve
        double[] parameters = DataFitting.fitGaussian(x, y);

        //printing the output fitting parameters
        System.out.printf("Norm: %.4f\n", parameters[0]);
        System.out.printf("Mean: %.4f\n", parameters[1]);
        System.out.printf("Sigma: %.4f\n", parameters[2]);
    }
}