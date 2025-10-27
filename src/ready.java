import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ready {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		String string;
		File file = new File("C:\\Users\\ahmad\\eclipse-workspace\\Phase3\\Passenger.txt");
		try {
			PrintWriter writer = new PrintWriter(file);
			Scanner reader = new Scanner(file);
			string = input.nextLine();
			writer.println(string);
			writer.close();
			writer = new PrintWriter(file);
			string += "\n" + input.nextLine();
			writer.println(string);
			writer.close();
			String xString = reader.nextLine();
			while (reader.hasNextLine()) {
				xString += "\n" + reader.nextLine();
//				System.out.println(reader.nextLine());
			}

			reader.close();
			System.out.println(xString);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
