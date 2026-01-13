import java.util.Scanner;

public class UserInterface {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// Fill the code

		System.out.println("Enter Student Id");
		int sId = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Student Name");
		String sName = sc.nextLine();

		System.out.println("Enter Department name");
		String dName = sc.nextLine();

		System.out.println("Enter gender");
		String gender = sc.nextLine();

		System.out.println("Enter category");
		String category = sc.nextLine();

		if (!category.equalsIgnoreCase("Hosteller") && !category.equalsIgnoreCase("DayScholar")) {
//			System.out.println(category + " is an invalid endowment type");
			return;
		}

		System.out.println("Enter College fee");
		double collegeFee = sc.nextDouble();
		sc.nextLine();

		Student student;
		if (category.equalsIgnoreCase("DayScholar")) {
			System.out.println("Enter Bus number");
			int busNumber = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the distance");
			float distance = sc.nextFloat();
			sc.nextLine();

			student = new DayScholar(sId, sName, dName, gender, category, collegeFee, busNumber, distance);
		} else {
			System.out.println("Enter the room number");
			int roomNumber = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the Block name");
			char blockName = sc.next().charAt(0);
			sc.nextLine();

			System.out.println("Enter the room type");
			String roomType = sc.nextLine();

			student = new Hosteller(sId, sName, dName, gender, category, collegeFee, roomNumber, blockName, roomType);
		}

		System.out.printf("Total College fee is %.1f", student.calculateTotalFee());

	}

}
