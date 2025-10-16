package methods;

public class Student3 {
	void add(int a , int b)         // without returntype - with parameters
	{
	
	    int c = a+b;
	    System.out.println(c);
	}

	public static void main(String[] args) {

		Student3 S = new Student3();

		S.add(10,20);

	}

}
