package com.gqt.JavaCodes.FileHandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileProgram11 {
	public static void main(String[] args) {
		try {
			String p1="D:\\AdvJava\\FileBuitIn.txt";
			FileWriter fw=new FileWriter(p1);
			fw.write("Hello welcome to GQT");
			fw.close();
			
			System.out.println("Reading the data from the file ");
			FileReader fr=new FileReader(p1);
			Scanner sc=new Scanner(fr);
			
			while(sc.hasNextLine()) {
				String temp=sc.next();
				System.out.print(temp);
			}
			sc.close();
			fr.close();
		}
		catch(IOException e) {
			e.printStackTrace();
		}
	}

}
