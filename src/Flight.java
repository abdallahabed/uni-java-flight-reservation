import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Flight {
	static Seat[][] seats = new Seat[12][];
	static Scanner input = new Scanner(System.in);
	static File file = new File("passenger.txt");

	public static void main(String[] args) {

		for (int i = 0; i < seats.length; i++) {
			// here we set the value of columns for each row... science its a ragged array
			if (i < 3) {
				// Science first three rows have only two seat we set columns = 2
				seats[i] = new Seat[2];
			} else {
				// the rest seat rows have for seats set columns = 4
				seats[i] = new Seat[4];
			}
		}
		char ch;
		String seat;

		for (int i = 0; i < seats.length; i++) {
			ch = 'A';
			for (int j = 0; j < seats[i].length; j++) {
				if (i < 3) {
					/*
					 * in order to get A1....C1 A2....C2 use ch +""+(i+1) instead of entering the
					 * value manually so if ch = 'A' ... i = 0... it well be seatNumber A1 then
					 * increment ch +2 ....A + 2 = C and so on in order to get A4....B4....C4....D4
					 * USE THE same equation only increment ch by 1 A++ = B ... B++ = C .... C++ =
					 * D.
					 */
					seats[i][j] = new Seat(ch + "" + (i + 1));
					ch += 2;
				} else {

					seats[i][j] = new Seat(ch + "" + (i + 1));
					ch++;

				}
			}

		}

		displayMenu();
	}

	public static void displayMenu() {

		System.out.println("chose a number from menu:");
		System.out.println("1. read from file.");
		System.out.println("2. reserve a new seat.");
		System.out.println("3. delete a reserved seat.");
		System.out.println("4. delete all reserved seats.");
		System.out.println("5. update file data.");
		System.out.println("6. quit.");
		System.out.println("7. seatMap(optinal.)");

		int chose = input.nextInt();

		switch (chose) {
		case 1:
			readFromFile();
			displayMenu();

			break;
		case 2:
			reserveSeat();
			displayMenu();
			break;
		case 3:
			deleteSeat();
			displayMenu();
			break;
		case 4:
			deleteAllSeats();
			displayMenu();
			break;
		case 5:
			updateFileData();
			displayMenu();
			break;
		case 6:
			System.exit(0);
			break;
		case 7:
			displayinfo();
			displayMenu();
			break;
		default:
			System.out.println("please enter a valid number:");
			displayMenu();
			break;

		}
	}

	public static void readFromFile() {
		if (file.exists()) {
			try {

				Scanner fileScanner = new Scanner(file);
				while (fileScanner.hasNext()) {
					/*
					 * since the reservation are written in the file in SeatNumber : passengerName
					 * read the first value and save it in variable seatNumber then skip (:) mark
					 * read passengerName and save it in variable passengerName
					 */
					String seatNumber = fileScanner.next();
					// to skip (:)
					fileScanner.next();
					String passengerNmae = fileScanner.next();
					Seat seat = new Seat(seatNumber);
					int i = Seat.getRow(seatNumber);
					int j = Seat.getColumn(seatNumber);
					/*
					 * we use the get row and get cloumn method to know the index of the entered
					 * seat number(position) so we can edit on it while reading from file.
					 * 
					 */

					if (seats[i][j].isValid(seatNumber) == true) {
						if (seats[i][j].getPassengerName() == null) {
							seats[i][j].setPassengerName(passengerNmae);
						} else {
							System.out.println("the seat " + seatNumber + "is reserved.");
						}
					} else {
						System.out.println("the seat number " + seatNumber + "is invalid");
					}
				}
				fileScanner.close();
				displayMenu();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} else {
			// if file.exist == false create a new file.
			try {
				file.createNewFile();
				displayMenu();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	public static void reserveSeat() {

		System.out.println("enter seatNumber to reserve:");
		String seatNumber = input.next();
		if (Seat.isValid(seatNumber) == false) {
			System.out.println("please enter a valid seatnumber:");
			reserveSeat();
		}
		System.out.println("please enter your name to reserve the seat:");
		String passengerName = input.next();
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {

				if (seatNumber.equals(seats[i][j].getSeatNumber())) {
					// if isEmpty equal true then the seat is not reserved
					if (seats[i][j].isEmpty() == true) {

						seats[i][j].setPassengerName(passengerName);
						System.out.println("you have succfulley reserved the seat.");
						displayMenu();

					} else {
						System.out.println("this seat is reserved.");
					}

				}
			}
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
						displayMenu();
					} else {
						System.out.println("the seat is not reserved.you cant delete it.");
						deleteSeat();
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

	public static void updateFileData() {
		try {
			PrintWriter writer = new PrintWriter(file);
			for (int i = 0; i < seats.length; i++) {
				for (int j = 0; j < seats[i].length; j++) {
					if (seats[i][j].getPassengerName() != null) {
						// display it using the index position so it will arrange it befor
						// writing it in the file.
						writer.println(seats[i][j].getSeatNumber() + ": " + seats[i][j].getPassengerName());
					}

				}

			}
			writer.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void displayinfo() {
		// this to display the flight seat map
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {
				if (i < 3) {
					System.out.print("\t\t");
					System.out.print(seats[i][j].printInfo() + "  ");
				} else {
					System.out.print(seats[i][j].printInfo() + "  ");
				}
			}
			System.out.println();
		}
		displayMenu();
	}

	public static Seat[][] getSeats() {
		return seats;
	}

}
