package com.gqt.JavaCodes.FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram3 {

    public static void main(String[] args) throws IOException {

        String p1 = "C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Input2.txt";
        String p2 = "C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Output2.txt";

        FileReader fr = new FileReader(p1);
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = new FileWriter(p2);
        BufferedWriter bw = new BufferedWriter(fw);

        int temp;

        while ((temp = br.read()) != -1) {
            bw.write(temp);
        }

        bw.close();
        br.close();
        fw.close();
        fr.close();

        System.out.println("File copied successfully!");
    }
}