package iopk;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Path path = Paths.get("sample.text");//this is vertual path whitch means sample.text
//		
//		try
//		{
//			Files.createFile(path);//create file sample.text in Directory it will not creat directory
//			
//		}catch(IOException e)
//		{
//			System.out.println(e);
//		}
		
		
		
		//copy method
		
//        Path path = Paths.get("sample.text");//this is vertual path whitch means sample1.text
//		
//		try
//		{
//			Files.copy(path,Paths.get("sample1.text"));//create file sample.text in Directory it will not creat directory
//			
//		}catch(IOException e)
//		{
//			System.out.println(e);
//		}
		
		
		
		//move method == it will replace to the original file
		
//		 Path path = Paths.get("sample.text");//this is vertual path whitch means sample1.text doesnot exixt in core java
//			
//			try
//			{
//				Files.move(path,Paths.get("samplenew.text"));//it will be moved from source to destination
//				
//			}catch(IOException e)
//			{
//				System.out.println(e);
//			}
		
		
		//delete method
		

			
			try
			{
				Files.delete(Paths.get("samplenew.text"));//it will be moved from source to destination
				
			}catch(IOException e)
			{
				System.out.println(e);
			}
		
		

	}

}
