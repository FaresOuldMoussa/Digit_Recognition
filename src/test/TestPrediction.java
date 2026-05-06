package test;

import weka.core.*;
import weka.core.converters.ConverterUtils.DataSource;
import weka.classifiers.Classifier;
import weka.classifiers.trees.RandomForest;
import weka.classifiers.bayes.NaiveBayes;

import java.io.BufferedReader;
import java.io.FileReader;

public class TestPrediction {

    public static void main(String[] args) {
        try {

            
            DataSource source = new DataSource("output/train-data.arff");
            Instances data = source.getDataSet();
            data.setClassIndex(data.numAttributes() - 1);

           
            RandomForest rfModel = new RandomForest();
            rfModel.buildClassifier(data);

            NaiveBayes nbModel = new NaiveBayes();
            nbModel.buildClassifier(data);

            
            BufferedReader reader = new BufferedReader(new FileReader("output/test.txt"));
            String line = reader.readLine();
            reader.close();

            String[] values = line.split(",");

            
            Instance instance = new DenseInstance(data.numAttributes());
            instance.setDataset(data);

            for (int i = 0; i < values.length; i++) {
                instance.setValue(i, Double.parseDouble(values[i]));
            }

            instance.setMissing(data.classIndex());

            
            double rfResult = rfModel.classifyInstance(instance);
            double nbResult = nbModel.classifyInstance(instance);

            String rfLabel = data.classAttribute().value((int) rfResult);
            String nbLabel = data.classAttribute().value((int) nbResult);

            
            System.out.println("Random Forest : " + rfLabel);
            System.out.println("Naive Bayes   : " + nbLabel);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
