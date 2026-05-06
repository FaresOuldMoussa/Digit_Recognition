package util;

import java.io.*;
import java.util.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Util {

    public static void createTextFile(int n) {
        String imagesPath = "data/train-images.idx3-ubyte";
        String labelsPath = "data/train-labels.idx1-ubyte";
        String outputPath = "output/chiffres.txt";

        try (
            DataInputStream images = new DataInputStream(new FileInputStream(imagesPath));
            DataInputStream labels = new DataInputStream(new FileInputStream(labelsPath));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))
        ) {

            
            images.skipBytes(16);
            labels.skipBytes(8);

            int count3 = 0;
            int count5 = 0;

            while ((count3 < n || count5 < n)) {

                int label = labels.readUnsignedByte();

                byte[] image = new byte[784];
                images.readFully(image);

                if ((label == 3 && count3 < n) || (label == 5 && count5 < n)) {

                    StringBuilder line = new StringBuilder();

                    for (int i = 0; i < 784; i++) {
                        int pixel = image[i] & 0xFF;
                        line.append(pixel).append(",");
                    }

                    if (label == 3) {
                        line.append("trois");
                        count3++;
                    } else {
                        line.append("cinq");
                        count5++;
                    }

                    writer.write(line.toString());
                    writer.newLine();
                }
            }

            System.out.println("Fichier créé avec succès !");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void imageToFile(String nomImage) {
        try {
            File inputFile = new File("images/" + nomImage);
            BufferedImage image = ImageIO.read(inputFile);

            int width = image.getWidth();
            int height = image.getHeight();

            if (width != 28 || height != 28) {
                System.out.println("Erreur : l'image doit être 28x28 !");
                return;
            }

            
            String outputName = nomImage.replace(".png", ".txt");
            File outputFile = new File("output/" + outputName);
            outputFile.getParentFile().mkdirs();

            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            StringBuilder line = new StringBuilder();

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {

                    int pixel = image.getRGB(x, y);

                    
                    int r = (pixel >> 16) & 0xFF;
                    int g = (pixel >> 8) & 0xFF;
                    int b = pixel & 0xFF;

                    
                    int gray = (r + g + b) / 3;

                    line.append(gray).append(",");
                }
            }

            
            line.deleteCharAt(line.length() - 1);

            writer.write(line.toString());
            writer.close();

            System.out.println("Fichier créé : " + outputFile.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void fileToImage(String nomFichier) {
        try {
            File inputFile = new File("output/" + nomFichier);
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));

            String line = reader.readLine();
            reader.close();

            String[] values = line.split(",");

            if (values.length != 784) {
                System.out.println("Erreur : le fichier doit contenir 784 valeurs !");
                return;
            }

            BufferedImage image = new BufferedImage(28, 28, BufferedImage.TYPE_BYTE_GRAY);

            int index = 0;

            for (int y = 0; y < 28; y++) {
                for (int x = 0; x < 28; x++) {

                    int gray = Integer.parseInt(values[index]);

                    int rgb = (gray << 16) | (gray << 8) | gray;

                    image.setRGB(x, y, rgb);

                    index++;
                }
            }

            File outputImage = new File("output/result.png");
            ImageIO.write(image, "png", outputImage);

            System.out.println("Image créée : " + outputImage.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void createExcelFile(String nomFichier) {
        try {
            File inputFile = new File("output/" + nomFichier);
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("MNIST");

            String line;
            int rowIndex = 0;

            while ((line = reader.readLine()) != null) {

                Row row = sheet.createRow(rowIndex++);
                String[] values = line.split(",");

                for (int i = 0; i < values.length; i++) {
                    Cell cell = row.createCell(i);

                   
                    if (i == values.length - 1) {
                        cell.setCellValue(values[i]);
                    } else {
                        cell.setCellValue(Integer.parseInt(values[i]));
                    }
                }
            }

            reader.close();

            FileOutputStream fileOut = new FileOutputStream("output/data.xlsx");
            workbook.write(fileOut);

            fileOut.close();
            workbook.close();

            System.out.println("Fichier Excel créé avec succès !");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void createARFFFile(String nomFichier) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("output/" + nomFichier));
            BufferedWriter writer = new BufferedWriter(new FileWriter("output/train-data.arff"));

            
            writer.write("@relation mnist\n\n");

            for (int i = 1; i <= 784; i++) {
                writer.write("@attribute pixel" + i + " numeric\n");
            }

            writer.write("@attribute class {trois,cinq}\n\n");

            writer.write("@data\n");

            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line + "\n");
            }

            reader.close();
            writer.close();

            System.out.println("Fichier ARFF créé avec succès !");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}