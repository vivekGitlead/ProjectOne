package methods;

public class Student5 {
	void details(String name,int rollno)   // class and object
	{
		System.out.println(name);
		System.out.println(rollno);
	}
	
	public static void main(String[] args) {

		Student5 Sai = new Student5();
        Sai.details("sai",101);
        Student5 ram = new Student5();
        ram.details("ram",102);
        Student5 sita = new Student5();
        sita.details("sita",103);
		

	}

}
