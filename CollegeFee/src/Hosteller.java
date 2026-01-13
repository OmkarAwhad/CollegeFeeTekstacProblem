
public class Hosteller extends Student {

	// Fill the code
	private int roomNumber;
	private char blockName;
	private String roomType;

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public char getBlockName() {
		return blockName;
	}

	public void setBlockName(char blockName) {
		this.blockName = blockName;
	}

	public String getRoomType() {
		return roomType;
	}

	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	public Hosteller(int studentId, String studentName, String department, String gender, String category,
			double collegeFee, int roomNumber, char blockName, String roomType) {
		super(studentId, studentName, department, gender, category, collegeFee);
		this.roomNumber = roomNumber;
		this.blockName = blockName;
		this.roomType = roomType;
	}

	public double calculateTotalFee() {
		int hostelFee = 0;
		int roomFee = 0;
		if ((blockName == 'A' || blockName == 'a') && roomType.equalsIgnoreCase("AC")) {
			hostelFee = 60000;
			roomFee = 8000;
		} else if ((blockName == 'B' || blockName == 'b') && roomType.equalsIgnoreCase("AC")) {
			hostelFee = 50000;
			roomFee = 5000;
		} else if ((blockName == 'C' || blockName == 'c') && roomType.equalsIgnoreCase("AC")) {
			hostelFee = 40000;
			roomFee = 2500;
		} else if ((blockName == 'A' || blockName == 'a') && roomType.equalsIgnoreCase("Non-AC")) {
			hostelFee = 60000;
		} else if ((blockName == 'B' || blockName == 'b') && roomType.equalsIgnoreCase("Non-AC")) {
			hostelFee = 50000;
		} else if ((blockName == 'C' || blockName == 'c') && roomType.equalsIgnoreCase("Non-AC")) {
			hostelFee = 40000;
		}

		return roomType.equalsIgnoreCase("AC") ? collegeFee + hostelFee + roomFee : collegeFee + hostelFee;
	}
}
