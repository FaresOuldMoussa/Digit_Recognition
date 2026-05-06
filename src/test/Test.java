package test;

import util.Util;

public class Test {
    public static void main(String[] args) {
    	
        Util.createTextFile(5); 
        Util.imageToFile("test.png");
        Util.fileToImage("test.txt");
        Util.createExcelFile("chiffres.txt");
        Util.createARFFFile("chiffres.txt");
    }
    
}
