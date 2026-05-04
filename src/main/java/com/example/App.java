package com.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public int add(int a, int b){
	return a*b;
	}
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
	App calc = new App();
	System.out.println("Sum: "+calc.add(5,3));
    }
}
