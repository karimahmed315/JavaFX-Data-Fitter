package mathutils;

import org.apache.commons.math3.fitting.GaussianCurveFitter;
import org.apache.commons.math3.fitting.WeightedObservedPoints;

public class DataFitting {
    //method to fit data to a gaussian curve and return parameters
    public static double[] fitGaussian(double[] x, double[] y) {
        WeightedObservedPoints points = new WeightedObservedPoints();
        for (int i = 0; i < x.length; i++) {
            points.add(x[i], y[i]);
        }

        //creating gaussian fitter with marquardt optimizer
        GaussianCurveFitter fitter = GaussianCurveFitter.create();
        //fit data and return the parameters (norm, mean, sigma)
        return fitter.fit(points.toList());
    }
}