package methods;

public class PrintStatements {

	public static void main(String[] args) {

		// print, printf, println

		System.out.println("hello world");
		//		will go to next line after print text

		System.out.print("hello world");
		//		stay in the same line after printing text

		System.out.printf("the current year is %d and the month is %s", 2025, "july");

		System.err.printf("the current year is %d and the month is %s", 2025, "july");
		//		will print text in red colours

		//	%b  boolean
		//	%c  character
		//	%d  integer
		//	%e  scientific notation
		//	%f  floating point
		//	%s  string
		//	%tc complete date and time
		//	%n  a newline on this platform
		//	%%  the character %

	}
}
