package methods;

public class Student2 {
	int add()         // with returntype - without parameters
	{
		int a = 10;
	    int b = 20;
	    int c = a+b;
	    return c;
	}

	public static void main(String[] args) {

		Student2 S = new Student2();

		int result = S.add();
		System.out.println(result);

	}

}
