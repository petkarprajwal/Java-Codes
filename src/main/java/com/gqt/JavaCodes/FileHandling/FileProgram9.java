package com.gqt.JavaCodes.FileHandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{
	String name;
	String country;
	int runs;
	int wickets;
	int catches;
	public Cricketer(String name, String country, int runs, int wickets, int catches) {
		super();
		this.name = name;
		this.country = country;
		this.runs = runs;
		this.wickets = wickets;
		this.catches = catches;
	}
	void display(){
		System.out.println(name);
		System.out.println(country);
		System.out.println(runs);
		System.out.println(wickets);
		System.out.println(catches);
	}
	
}
public class FileProgram9 {
	public static void main(String[] args) throws IOException {
		Cricketer c1=new Cricketer("Virat", "IND", 19000, 20, 300);
		c1.display();
		
		FileOutputStream fos=new FileOutputStream("D:\\AdvJava\\ObjectOutput.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(c1);
		
	}

}
