package May;

public class Encapsulation {
	
	int rollno;
	String employee;
	
	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getEmployee() {
		return employee;
	}

	public void setEmployee(String employee) {
		this.employee = employee;
	}


	public static void main(String[] args) {
		Encapsulation ep = new Encapsulation();
		
		ep.setEmployee("Mohan");
		System.out.println("Employee name:"+ep.getEmployee());
		ep.setRollno(45);
		System.out.println("Rollno:"+ep.getRollno());
	}

}
