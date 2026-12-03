package TheBStudio;

public abstract class UEmployee {
	private String firstName;
	private String lastName;
	private double salary;
	
	public UEmployee(String fn, String ln)
	{
		firstName = fn;
		lastName = ln;
		salary = salary;
	}
	
	public String toString()
	{
		return(firstName + " "+ lastName);
	}
	public double getSalary() {
		return salary; 
	}
	
	abstract double pay(double period);
}

