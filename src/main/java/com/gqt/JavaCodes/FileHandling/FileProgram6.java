package com.gqt.JavaCodes.FileHandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileProgram6 {
	public static void main(String[] args) throws IOException {
		
		//vedio 
		String p1="D:\\AdvJava\\16-23-06.mp4";
		String p2="D:\\AdvJava\\16-23-06duplicate.mp4";
		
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
