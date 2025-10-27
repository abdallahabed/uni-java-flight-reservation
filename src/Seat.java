
public class Seat {
	private String seatNumber;
	private String passengerName;

	public Seat(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public static int getRow(String seatNumber) {
		/*
		 * to get the numerical value of the character int number = A1.charAt(1) would
		 * be 49 not 1 so we convert it to the int value to make it easier to find the
		 * row of the seatnumber A8 would be row (8-1) == 7 since we start from 0
		 */

		int number = Character.getNumericValue(seatNumber.charAt(1));
		if (seatNumber.length() == 2) {
			return number - 1;
		} else {
			number = Character.getNumericValue(seatNumber.charAt(2));
			// if the length is not 2 that mean the seat name have three digits
			// like A12 and since we start from zero to 11
			// get index at 2 then add it to (10 -1) which is 9 to get the column number
			return number + 9;
		}
	}

	public static int getColumn(String seatNumber) {

		// if seatNumber is A1 ...C3 in that case the row for c is 1 and not 2 because
		// there is no B Seat
		if (seatNumber.charAt(1) < 4 && seatNumber.charAt(0) == 'C') {
			return 1;

		} else {
			// if seat is A then it well return 0 ..... D well return 3 and so on.
			return seatNumber.charAt(0) - 'A';
		}
	}

	public static boolean isValid(String seatNumber) {
		Seat seats[][] = Flight.getSeats();
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j++) {
				if (seatNumber.equals(seats[i][j].getSeatNumber())) {

					return true;
				}
			}
		}
		return false;
	}

	public String printInfo() {
		return seatNumber + " : " + getPassengerName();
	}

	public boolean isEmpty() {
		// if passenger name is null that mean that the seat is not reserved
		if (getPassengerName() == null) {
			return true;
		} else {
			return false;
		}
	}
}
