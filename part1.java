// 1)introduction

package com.sujal;                              // it is possible

public class Main{                              // or it can also be "class name".
    public static void main(String[] args){
        System.out.println("Hello World");
        System.out.print("Hello World");
    }
}

// 2) I/O , Variable & data type

// variables , Constant (final)
public class Main {
    public static void main(String[] args) {
        int age = 20;
        final float pi = 3.14f;
        double g = 9.8;
        char grade = 'A';
        boolean isPassed = true;
        long bigNumber = 123456789L;
        byte small = 120;
        short temperature = 300;

        String name = "Sujal";

        System.out.println("Age: " + age);
        System.out.println("Pi: " + pi);
        System.out.println("Gravity: " + g);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);
        System.out.println("Big Number: " + bigNumber);
        System.out.println("Small Byte: " + small);
        System.out.println("Temperature: " + temperature);
        System.out.println("Name: " + name);
    }
}

//input in all data types
//import java.util.*;
//import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        
        System.out.println("enter int :");
        int a= sc.nextInt();
        
        System.out.println("enter float:");
        final float b= sc.nextFloat();
        
        System.out.println("enter double:");
        double c= sc.nextDouble();
        
        System.out.println("enter boolean:");
        boolean d= sc.nextBoolean();
        
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        
        sc.close();
    }
}

// input in array

//import java.util.*;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter the size of the array :");
        int n = sc.nextInt();
        
        int[] a = new int[n];
        
        System.out.println("enter "+n+" elements");
        for(int i=0; i<n ; i++){
            a[i] = sc.nextInt();
        }
        
        System.out.println("The entered elemets are :");
        for(int i=0; i< n; i++){
            System.out.println(a[i]);
        }
    }
}

// 3) lecture 3

// if-else
//import java.util.*;
public class prog{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a :");
        int a = sc.nextInt();
        
        System.out.println("Enter b :");
        int b = sc.nextInt();
        
        if(a == b){                                 //even = a % 2 ==0, 
            System.out.println("same");
        }else if(a > b) {
            System.out.println("a is greater");
        }else {
            System.out.println("b is greater");
        }
        sc.close();
    }
}

//button
public class main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        
        System.out.println("Enter button :");
        int b = sc.nextInt();
        
        if(b == 1){
            System.out.println("Bonjour ");
        }else if(b == 2){
            System.out.println("Guten Tag ");
        }else if(b == 3){
            System.out.println("Como estas");
        }else {
            System.out.println("Hello");
        }
    }
}

// switch
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter button :");
        int button = sc.nextInt();
        
        switch(button){
            case 1:
                System.out.print("Bonjour, Monseur");
                break;
            case 2:
                System.out.print("Guten Tag, Herr");
                break;
            case 3:
                System.out.print("Buen Dia, Senor");
                break;
                
            case 4:System.out.print("Good morning, sir");
                break;
            default:
                System.out.print("Don't you speak ");
                
        }
    }
}

// Lecture 4. Loops         i.For Loop , ii. While Loop, iii. Do While Loop

// i.For Loop
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("What to print :");
        //char v = sc.next().charAt(0);     // for char
        String v = sc.next();
        
        System.out.println("How many times :");
        int n =sc.nextInt();
        
        for(int i=0; i< n; i++){                            // also i=i+1
            System.out.println(i+1+" : "+v);
        }
        for(int i=n; i>0; i--){
            System.out.println(i+" : "+v);
        }
        sc.close();
    }
}

// ii. While Loop
public class Main{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        
        System.out.println("What to print : ");
        String v = sc.next();
        
        System.out.println("How many print : ");
        int n =sc.nextInt();
        
        int i=1;
        while (i <= n) {
            System.out.println(i+". This is "+v +" "+ n+ " times");
            i++;
        }
        int j=n;
        while (j >= 1){
            System.out.println(j+". work "+ v);
            j=j-1;
        }
        int k=1;
        while (k < n){
            System.out.println(k+". This is "+v +" "+ n+ " times");
            k=k*2;
        }
        int l=n;
        while (l >0 ){
            System.out.println(l);
            l= l/ 2;
        }
        
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Outer loop to repeat the whole process
        String choice = "yes";
        while (choice.equalsIgnoreCase("yes")) {

            System.out.println("What to print: ");
            String v = sc.next();

            System.out.println("How many times to print: ");
            int n = sc.nextInt();

            int i = 1;
            while (i <= n) {
                System.out.println(i + ". This is " + v + " " + n + " times");
                i++;
            }

            int j = n;
            while (j >= 1) {
                System.out.println(j + ". Work " + v);
                j--;
            }

            int k = 1;
            while (k < n) {
                System.out.println(k + ". This is " + v + " " + n + " times");
                k = k * 2;
            }

            int l = n;
            while (l > 0) {
                System.out.println(l);
                l = l / 2;
            }

            // Ask if user wants to run again
            System.out.print("Do you want to enter values again? (yes/no): ");
            choice = sc.next();
        }

        sc.close();
    }
}

// iii. Do-While Loop 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean play = true;

        do {
            System.out.println("What to print:");
            String what = sc.next();

            System.out.println("How many times do you want to print:");
            int n = sc.nextInt();

            int i = 1;
            do {
                System.out.println(i + ". " + what);
                i++;
            } while (i <= n);

            // Ask if user wants to continue
            System.out.print("Do you want to print again? (yes/no): ");
            String response = sc.next();
            play = response.equalsIgnoreCase("yes");

        } while (play);

        sc.close();
    }
}

// lecture 5
// 1-5
public class Main {
    public static void main(String[] args){
        int n=5;
        int m=6;

        System.out.println("This is the simplest pattern :");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\nThis is second :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if(i==1 || i==n || j==1 || j==m){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        
        System.out.println("\nThis is third :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.println("\nThis is fourth :");
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("Fifth :");
        for (int i=1; i<=n; i++) {
            for (int j=i; j<n; j++) {
                System.out.print(" "); 
            }
            for (int j=1; j<=i; j++) {
                System.out.print("*"); 
            }
            System.out.println();
        }
    }
}

// 6-9
public class Main {
    public static void main(String[] args){
        int n=5;
        
        System.out.println("Sixth :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        
        System.out.println("\nSeventh :");
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        
        System.out.println("\nEIgth :");
        int no=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(no+" ");
                no++;
            }
            System.out.println();
        }
        
        System.out.println("\nNinth :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if((i+j) %2 ==0){
                    System.out.print(1+" ");
                }else{
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
        
    }
}

// Lecture 6
// 10
public class Main{
    public static void main(String[] args){
        int n=4;
        
        System.out.println("Tenth :\n");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            
            int s= 2 * (n-i);
            for(int j=1; j<=s; j++){
                System.out.print(0);
            }
            
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            
            int s= 2 * (n-i);
            for(int j=1; j<=s; j++){
                System.out.print(0);
            }
            
            for(int j=0; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
            
        }
    }
}

// 11), 12)
public class main{
    public static void main(String[] args){
        int n=4;
        
        System.out.println("Eleven :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            
            for(int j=0; j<=n; j++){
                System.out.print("$");
            }
            System.out.println();
        }
        
        System.out.println("\nTwelve :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            
            for(int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}

//13), 14)
//import java.util.*; 
public class Solutions { 
   public static void main(String args[]) { 
       int n = 5; 
       
       System.out.println("Thirteen :");
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=i; j>=1; j--){
                System.out.print(" "+j);
            }
            for(int j=2; j<=i; j++){
                System.out.print(" "+j);
            }
            System.out.println();
        }
        
        System.out.println("Fourteen :");
        for(int i=1; i<=n; i++) { 
           for(int j=1; j<=n-i; j++) { 
               System.out.print(" "); 
           } 
           for(int j=1; j<=2*i-1; j++) { 
               System.out.print("*"); 
           } 
           System.out.println(); 
        } 
 
        for(int i=n; i>=1; i--) { 
           for(int j=1; j<=n-i; j++) { 
               System.out.print(" "); 
           } 
           for(int j=1; j<=2*i-1; j++) { 
               System.out.print("*"); 
           } 
           System.out.println(); 
        } 
   }    
} 

// Lecture 7. Functions

//returnType functionName(type arg1, type arg2,.... type argn){          also called (parameter1, parameter2, .... parametern)
//      operations
//}
public class function{
    public static void main(String[] args){
        String name="Tanush";
        System.out.println(printname(name)); // two times   //string
        printname(name);                                    //void
        
        int a =add(3, 8);
        float b=add2(2.0f,5.5f);
        System.out.println(a);
        System.out.println(b);
        
        factorial(11);                                  //void
        System.out.println(factorial2(11));             //int
    }
    public static String printname(String n){
        System.out.println(n);
        return n;   
    }
    public static void printname2(String n){
        System.out.println(n);
        return;
    }
    public static int add(int a, int b){
        return a*b;
    }
    public static float add2(float a, float b){
        return a*b;
    }
    public static void factorial(int f){
        if(f<=1){
            System.out.println(1);
            return;
        }else{
            int fact=1;
            for(int i=1; i<=f; i++){
                fact = fact*i;
            }
            System.out.println(fact);
        }
        return;
    }
    public static int factorial2(int f){
        if(f<=1){
            return 1;
        }else{
            int fact=1;
            for(int i=1; i<=f; i++){
                fact=fact*i;
            }
            return fact;
        }
    }
}

//HM question
public class Main{
    public static void main(String[] args){
        int a=3;
        
        checkprime(a);
        evenodd(a);
        table(a);
    }
    public static void checkprime(int p){
        if(p<=1){
            System.out.println("This is not a prime no");
            return;
        }
        for(int i=2; i<=Math.sqrt(p); i++){
            if((p%i)==0){
                System.out.println("This is not a prime no");
                return;
            }
        }
        System.out.println("This is a prime no");
        return;
    }
    public static int evenodd(int n){
        if((n%2)==0){
            System.out.println("This is an even no");
            return 0;
        }else{
            System.out.println("This is an odd no");
            return 1;
        }
    }
    public static void table(int n){
        if(n<=0){
            System.out.println("This is not possible");
            return;
        }else{                              // it is possible to skip it and directly use for
            for(int i=1; i<=10; i++){
                int res=n*i;
                System.out.println(String.format("%d X %d = %d",n,i,res));
            }
        }
    }
}

// Lecture 8. Questions    &&   // Lecture 9. Time complexity

// Lecture 10 Arrays
//import java.util.*;

public class array{
    public static void main(String[] args){
        System.out.println("This is first method :");
        int size=3;
        int[] a = new int[size];
        a[0] = 1;
        a[1] = 2;
        a[2] = 3;
        a[0] = 4;
        for(int i=0; i<3; i++){
            System.out.print(a[i]+" ");
        }
        
        System.out.println("\n\nThis is second method :");
        float[] b ={5.6f, 7.4f, 8.12f};         //f is always necessary
        for(int i=0; i<3; i++){
            System.out.print(b[i]+" ");
        }
        
        System.out.println("\n\nThis is second method :");
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter size of array : ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter element"+(i+1)+" :");
            int el = sc.nextInt();              //or arr[i] = sc.nextInt();
            arr[i] = el;
        }
        for(int i:arr){
            System.out.print(i+" ");
        }
    
    }
}

// Lecture 11 :    2D Arrays
public class main{
    public static void main(String[] args){
        int[][] a={
            {1,2,3},
            {4,5,6},
            {8,9,0},
            {11,23}
        };
        
        a[2][2]=10;
        
        for(int[] i:a){
            for(int j:i){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
        
        for(int i=0; i<a.length; i++){
            for(int j=0; j<a[i].length; j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}

public class main{
    public static void main(String[] args){
        int[] a= new int[3];
        int[][] b = new int[3][4];
        
        System.out.println(a.length);
        System.out.println(b.length);
        System.out.println(b[0].length);
        System.out.println(b[1].length);
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of row :");
        int r = sc.nextInt();
        System.out.println("Enter the size of column :");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                System.out.println("Enter number at position (" + i + "," + j + "): ");
                arr[i][j]=sc.nextInt();
            }
        }
        
        for(int[] i: arr){
            for(int j: i){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        
    }
}

public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of row :");
        int r = sc.nextInt();
        System.out.println("Enter the size of column :");
        int c = sc.nextInt();
        int[][] a = new int[r][c];
        
        for(int i=0; i<r; i++){              //r = a.length
            for(int j=0; j<c; j++){       //c = a[0].length
                System.out.println("Enter number at position (" + i + "," + j + "): ");
                a[i][j]=sc.nextInt();
            }
        }
        
        int s = sc.nextInt();
        
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(s==a[i][j]){
                    System.out.println("Target is found in idx ("+i+","+j+") :");
                }else{
                    System.out.println("Unavailable");
                }
            }
        }
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        // for(int[] i: a){
        //     for(int j: i){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }
    }
}

// Lecture 12 : String
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = "Tanush";                         //declare
        
        System.out.println("Enter name2 : ");
        String name2 = sc.next();                       //input
        
        String name3 = name+" "+name2;                  //concatenate 
        System.out.println(name3.length());
        
        for(int i=0; i<name2.length(); i++){
            System.out.println(name2.charAt(i));        //charAt
        }
    }
}

public class main{
    public static void main(String[] args){
        String a = "Rick";
        String b = "rick";
        String c = "Rick";
        
        if( a.compareTo(c) ==0){
            System.out.println("Yes");
        }else{
            System.out.println("no");
        }
        //2
        if( a.equals(c)){
            System.out.println("Yes");
        }else{
            System.out.println("no");
        }
        //3
        if( a == c ){
            System.out.println("Yes");
        }else{
            System.out.println("no");
        }
        //4
        if( new String("Rick") == new String("Rick")){          // can also use .equals instead of ==
            System.out.println("Yes");
        }else{
            System.out.println("no");
        }
        
        //5
        String essay ="Netflix is fun";
        //String name =essay.substring(11, essay.length());
        //String name = essay.substring(11);
        String name = essay.substring(0,7);
        
        System.out.println(name);
        
        //6
        String alpha = "1234";
        int n = Integer.parseInt(alpha);
        System.out.println(n);
        
        String s = Integer.toString(n);
        System.out.println(s);
        
    }
}

public class main{
    public static void main(String[] args){
        String a ="hello";
        String b ="HELLO";
        String c = new String("hello");
        
        System.out.println(a.equals(b));
        System.out.println(a.equalsIgnoreCase(b));
        System.out.println(a==b);
        System.out.println(a==c);
    }
}

// Lecture 13 StringBuilder
public class main{
    public static void main(String[] args){
        StringBuilder string = new StringBuilder("c'est moi");
        
        System.out.println(string);
        System.out.println(string.charAt(0));
        
        string.setCharAt(6, 't');
        System.out.println(string);
        
        string.insert(9, " et moi");
        System.out.println(string);
        
        string.delete(9, 12);
        System.out.println(string);
        
        //2
        StringBuilder sb = new StringBuilder("A");
        sb.append("BCD");
        sb.append("Z");
        
        System.out.println(sb);
        System.out.println(sb.length());
    }
}