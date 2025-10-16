package methods;

public class Student1 {
	void add()         // without returntype - without parameters
	{
		int a = 10;
	    int b = 20;
	    int c = a+b;
	    System.out.println(c);
	}

	public static void main(String[] args) {

		Student1 S = new Student1();

		S.add();

	}

}
