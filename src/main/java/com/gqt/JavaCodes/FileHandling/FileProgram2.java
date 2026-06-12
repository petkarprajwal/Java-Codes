package com.gqt.JavaCodes.FileHandling;


import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram2 {
	public static void main(String[] args) throws IOException {
		String p1="C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Input1.txt";
		String p2="C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Output1.txt";
		
		FileReader fr=new FileReader(p1);
		int temp;
		FileWriter fw =new FileWriter(p2);
		
		while((temp=fr.read())!=-1) {
			fw.write(temp);
		}
		fr.close();
		fw.close();	
		
	}

}
