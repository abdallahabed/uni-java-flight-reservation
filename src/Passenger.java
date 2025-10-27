import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.Scanner;

public class Passenger {
	static File file = new File("C:\\Users\\ahmad\\Desktop\\test65.txt");
	static Scanner input = new Scanner(System.in);
	static Seat seat;
	private static Seat[][] seats = new Seat[4][];
	static String xString = "";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			file.createNewFile();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		seats[0] = new Seat[2];
		seats[1] = new Seat[2];
		seats[2] = new Seat[2];
		seats[3] = new Seat[4];
//		seats[4] = new Seat[4];
//		seats[5] = new Seat[4];
//		seats[6] = new Seat[4];
		seats[0][0] = new Seat("A1");
		seats[0][1] = new Seat("C1");
		seats[1][0] = new Seat("A2");
		seats[1][1] = new Seat("C2");
		seats[2][0] = new Seat("A3");
		seats[2][1] = new Seat("C3");
		seats[3][0] = new Seat("A4");
		seats[3][1] = new Seat("B4");
		seats[3][2] = new Seat("C4");
		seats[3][3] = new Seat("D4");
		menu();

	}

	public static void menu() {

		System.out.println("chose a number from menu:");
		System.out.println("1. read from file.");
		System.out.println("2. reserve a new seat.");
		System.out.println("3. delete a reserved seat.");
		System.out.println("4. delete all reserved seats.");
		System.out.println("5. update file data.");
		System.out.println("6. quit.");
		int chose = input.nextInt();
		switch (chose) {
		case 1:
			readFromFile();
			menu();
			break;
		case 2:
			reserveSeat();
			menu();
			break;
		case 3:
			deleteSeat();
			break;
		case 4:
			deleteAllSeats();
			break;
		case 5:
			UpdateReadingFile();
			break;
		case 6:
			System.exit(0);
			break;
		default:
			System.out.println("please enter a valid number:");
			break;
		}

	}

	public static void readFromFile() {

		try {
			Scanner reader = new Scanner(file);
			xString = reader.nextLine();
			while (reader.hasNextLine()) {
				xString += "\n" + reader.hasNextLine();
			}
			System.out.println(xString);
			reader.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void reserveSeat() {
		try {
			PrintWriter writer = new PrintWriter(file);
			System.out.println("enter seatNumber to reserve:");
			String seatNumber = input.next();
			if (Seat.isValid(seatNumber) == false) {
				System.out.println("please enter a valid seatnumber:");
				reserveSeat();
			}
			System.out.println("please enter your name to reserve the seat:");
			String passengerName = input.next();
			writer.print(seatNumber + " : " + passengerName + "\n");
			writer.close();
			for (int i = 0; i < seats.length; i++) {
				for (int j = 0; j < seats[i].length; j++) {

					if (seatNumber.equals(seats[i][j].getSeatNumber())) {
						// if isEmpty equal true then the seat is not reserved
						if (seats[i][j].isEmpty() == true) {

							seats[i][j].setPassengerName(passengerName);
							System.out.println("you have succfulley reserved the seat.");
							menu();

						} else {
							System.out.println("this seat is reserved.");
						}

					}
				}
			}

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void deleteSeat() {
		System.out.println("enter SeatNumber to delete");
		String seatNumber = input.next();
		for (int i = 0; i < seats.length; i++) {

			for (int j = 0; j < seats[i].length; j++) {
				if (seatNumber.equals(seats[i][j].getSeatNumber())) {
					if (seats[i][j].isEmpty() == false) {
						// make the passenger name null which mean that it is empty(deleted)
						seats[i][j].setPassengerName(null);
						System.out.println("ypu have succusfulley deleted the seat.");
						menu();
					} else {
						System.out.println("the seat is not reserved.you cant delete it.");
					}

				}

			}

		}
		if (Seat.isValid(seatNumber) == false) {
			System.out.println("please enter a valid number to delete.");
			deleteSeat();
		}

	}

	public static void deleteAllSeats() {

		for (int i = 0; i < seats.length; i++) {

			for (int j = 0; j < seats[i].length; j++) {
				seats[i][j].setPassengerName(null);

			}
		}
		System.out.println("you have succfulley deleted all the seats.");
	}

	public static void UpdateReadingFile() {

		try {
			Scanner reader = new Scanner(file);
			PrintWriter writer = new PrintWriter(file);
			System.out.println(xString);
			while (reader.hasNextLine()) {
				xString += "\n" + reader.nextLine();
			}
			writer = new PrintWriter(file);
			writer.print(xString);
			writer.close();
			reader.close();
			menu();

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static Seat[][] getSeats() {
		return seats;
	}

}
