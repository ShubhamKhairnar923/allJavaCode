package iopk;

import java.io.File;

public class FileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File f = new File("demo7.text");
		System.out.println("Name of file= "+f.getName());//String getName()
		System.out.println("Parent= "+f.getParent());//String getparent()
		System.out.println("Path= "+f.getPath());//String getPath()
		System.out.println("Can read= "+f.canRead());//Boolean canRead()
		System.out.println("Can write= "+f.canWrite());//Boolean canWrite()
		System.out.println("Is file= "+f.isFile());//Boolean isFile()
		System.out.println("Is Directory= "+f.isDirectory());//Boolean isDirectory()
		System.out.println("lenght= "+f.length());
		System.out.println("exists= "+f.exists());
//		System.out.println("Last Modified= "+new Date(f.lastModified()));//long lastModified() juian no
	}

}
