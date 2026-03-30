package omr.green;



public class Sample {

	public void empId() {
		System.out.println("Employee id is 1");
	}
	public void empName() {
		System.out.println("Employee name is Arvind");
	}
	public void empDob() {
		System.out.println("Employee  dob is 1/12/1994");
	}
	public void empPhone() {
		System.out.println("Employee phone number is 7432322324");
	}
	public void empEmail() {
		System.out.println("Employee email id is arvind@gmail.com");
	}
	public void empAddress() {
		System.out.println("Employee Address is Bangalore");
	}
	public static void main(String[] args) {
		Sample e = new Sample();
		e.empId();
		e.empName();
		e.empDob();
		e.empPhone();
		e.empEmail();
		e.empAddress();
		

	}
}
