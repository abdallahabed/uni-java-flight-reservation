import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class test {
	static File file = new File("C:\\Users\\ahmad\\eclipse-workspace\\Phase3\\Passenger.txt");
	static PrintWriter writer;

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// TODO Auto-generated method stub
		try {
			file.createNewFile();
			writer = new PrintWriter(file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int chose = input.nextInt();
		while (chose != 0) {
			switch (chose) {
			case 1:
				write();
				break;
			case 2:
				read();
				break;

			}
			System.out.println("enter number:");
			chose = input.nextInt();

		}
		writer.close();
	}

	public static void write() {
		Scanner input = new Scanner(System.in);

		System.out.println("enter seatnumber");
		String seatnumber = input.nextLine();
		writer.write(seatnumber);
		System.out.println("enter your name:");
		String name = input.nextLine();
		
		writer.println(":" + name);

	}

	public static void read() {
		try {
			Scanner read = new Scanner(file);
			while (read.hasNext()) {
				System.out.println(read.nextLine());
			}
			read.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
