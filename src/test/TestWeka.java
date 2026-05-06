
package test;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class TestWeka {
    public static void main(String[] args) {
        try {
            DataSource source = new DataSource("output/train-data.arff");
            Instances data = source.getDataSet();
            System.out.println(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

