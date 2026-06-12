package com.gqt.JavaCodes.FileHandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileProgram7 {
	
	public static void main(String[] args) throws IOException {
		//pdfs 
		String p1="D:\\AdvJava\\Amazon Web Page Testing.pdf";
		String p2="D:\\AdvJava\\Duplicatepdf.pdf";
		
		FileInputStream fis=new FileInputStream(p1);
		BufferedInputStream bis=new BufferedInputStream(fis);
		
		int temp;
		FileOutputStream fos =new FileOutputStream(p2);
		BufferedOutputStream bos=new BufferedOutputStream(fos);
		
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bos.close();
		bis.close();
		fos.close();
		fis.close();	
		
	}
	
}
