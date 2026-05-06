package test;

import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.bayes.NaiveBayes;
import weka.classifiers.Evaluation;

import java.util.Random;

public class TestNaiveBayes {
    public static void main(String[] args) {
        try {
            DataSource source = new DataSource("output/train-data.arff");
            Instances data = source.getDataSet();

            data.setClassIndex(data.numAttributes() - 1);

            // modèle
            NaiveBayes nb = new NaiveBayes();

            // entraînement
            nb.buildClassifier(data);

            // évaluation
            Evaluation eval = new Evaluation(data);
            eval.crossValidateModel(nb, data, 10, new Random(1));

            System.out.println(eval.toSummaryString());
            System.out.println(eval.toClassDetailsString());
            System.out.println(eval.toMatrixString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
