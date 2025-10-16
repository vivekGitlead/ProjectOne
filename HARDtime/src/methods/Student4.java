package methods;

public class Student4 {
	int add(int a, int b)         // with returntype - with parameters
	{
	    int c = a+b;
	    return c;
	}

	public static void main(String[] args) {

		Student4 S = new Student4();

		int result = S.add(10,20);
		System.out.println(result);

	}

}
