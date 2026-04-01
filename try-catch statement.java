class Ex{
	public static void main(String args[]){
		try{
			int a=80,b=0,c;
			c=a/b;
			System.out.println("division of 2 digits"+c);
		}
		catch(ArithmeticException m){
			System.out.println("Exception generated =Arithmetic  ");
		}
		System.out.println("program executed using try-catch method");
	}
}
			