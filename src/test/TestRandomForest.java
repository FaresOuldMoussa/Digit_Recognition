package test;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.trees.RandomForest;
import weka.classifiers.Evaluation;

import java.util.Random;

public class TestRandomForest {
    public static void main(String[] args) {
        try {
            DataSource source = new DataSource("output/train-data.arff");
            Instances data = source.getDataSet();

            data.setClassIndex(data.numAttributes() - 1);

            
            RandomForest rf = new RandomForest();

            
            rf.buildClassifier(data);

            
            Evaluation eval = new Evaluation(data);
            eval.crossValidateModel(rf, data, 10, new Random(1));

            System.out.println(eval.toSummaryString());
            System.out.println(eval.toClassDetailsString());
            System.out.println(eval.toMatrixString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}