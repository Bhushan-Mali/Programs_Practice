package IOStream;

import java.io.File;

public class FileInfoExample {

	public static void main(String[] args) {

		String filePath = "C:/Documents/form.html";
		File file = new File(filePath);
		System.out.println("Path exists ? " + file.exists());
		
		if (file.exists()) {
			//you can perform file operations here
			System.out.println("File is present");
		} else {
			System.out.println("File not present");
		}
	}
}
