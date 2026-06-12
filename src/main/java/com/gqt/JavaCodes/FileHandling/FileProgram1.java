package com.gqt.JavaCodes.FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileProgram1 {
	public static void main(String[] args) throws IOException {
		String p1="C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Input.txt";
		String p2="C:\\Users\\Prajw\\OneDrive\\Desktop\\Adv Java Files\\Output.txt";
		
		FileInputStream fis=new FileInputStream(p1);
		int temp;
		FileOutputStream fos =new FileOutputStream(p2);
		
		while((temp=fis.read())!=-1) {
			fos.write(temp);
		}
		fos.close();
		fis.close();	
		
	}

}
