// 23.Object oreinted programing 
//      Note : Always give space after defining a class ex class name {...};  
//           : Class name always starts with capital letter.
//           : Function name always starts with small letter.

//Class & Object
//ex 1
class pen {                         //space is needed after pen
    String color;
    String type;
    
    public void write() {
        System.out.println("This pen's been writing!");
    }

    public void detail() {
        System.out.println("This is " + this.type + " & color is " + this.color);
    }
}

public class Main {
    public static void main(String[] args) {
        pen p1 = new pen();
        p1.color = "rose";
        p1.type = "dot pen";
        
        p1.detail();  // Outputs pen details
        p1.write();   // Optional: show writing action
    }
}

//ex2
public class pen {
    String color;
    String type;

    public void write() {
        System.out.println("This pen's been writing !");
    }

    public void detail() {
        System.out.println("This is " + this.type + " & color is " + this.color);
    }

    public static void main(String[] args) {
        pen p1 = new pen();
        p1.color = "rose";
        p1.type = "dot pen";
        p1.write();
        p1.detail();
    }
}

// Constructor :
// Types of Constructor : i)Non-Parameterised Constructor, 
//                        ii)Parameterised Constructor,
//                        iii)Copy Constuctor
//ex 1.
class student {
    String name;
    int age;
    
    public void print(){
        System.out.println("Student "+this.name+" & "+this.age);
    }
    student(){          //Non-Parameterised Constructor
        System.out.println("The Constructor is called!");
    }
}
class employee {
    String post;
    int salary;
    
    public void print(){
        System.out.println("Employee "+this.post+" & "+this.salary);
    }
    employee(String post, int salary){                  //Parameterised Constructor
        this.post=post;
        this.salary=salary;
    }
}
public class Main {
    public static void main(String[] args){
        student s = new student();
        employee e = new employee("Data Science",99999);
        
        s.name="Sujal";
        s.age=24;
        
        s.print();
        System.out.println("\n");
        e.print();
    }
}

//ex 2.
class student {
    String name;
    int age;
    
    public void print(){
        System.out.println("Student "+this.name+" & "+this.age);
    }
    student(){
        
    }
    student(student s){                     //Copy Constuctor
        this.name=s.name;
        this.age=s.age;
    }
}
public class Main {
    public static void main(String[] args){
        student s1 = new student();
        
        s1.name="Sujal";
        s1.age=24;
        s1.print();
        
        student s2 = new student(s1);
        s2.print();
    }
}

// Polymorphism : poly( many ) & morphism ( forms )
// Types of polymorphism : i)Compile Polymorphism (Static) : Method overloading
//                         ii)Runtime Polymorphism (Dynamic) :Method overriding

// ex 1.)Compile Polymorphism (Static) : Method overloading
class student {
    String name;
    int roll;
    
    public static void print(String name){
        System.out.println(name);
    }
    //Function overloading 
    public static void print(int roll){
        System.out.println(roll);
    }
    public static void print(int roll, String name){
        System.out.println(roll+" "+name);
    }
    public static void main(String[] args){
        student s1 = new student();
        s1.name="Leo";
        s1.roll=144;
        s1.print(s1.name);              //also "brad"
        s1.print(144, "Navdeep");       //also s1.roll,s1.name
    }
}

// ex 2.)Runtime Polymorphism (Dynamic) :Method overriding, Inheritance
//Types :i)Single level Inheritance.            ex. X : a
//       ii)Multi level Inheritance.            ex. X : a : b
//       iii)Hierarchical level Inheritance.    ex. X : a, b
//       iv)Hybrid level Inheritance.           ex. X : a , b : d

class shape {                                       //Base Class
    public static void area(){
        System.out.println("Area of the shape");
    }
}
class triangle extends shape {          //Derived Class, i)Single level Inheritance.
    public static void area(int l, int h){
        System.out.println("Area is "+0.5*l*h);     
    }
}
class ETriangle extends triangle {      //Derived Class,ii) Multi level Inheritance.
    public static void area(int l, int h){      
        System.out.println("Area is "+0.5*l*h);
    }
}
class circle extends shape {            //Derived class, iii)Hierarchical Inheritance.
    public static void area(int r){
        System.out.println(Math.PI*Math.pow(r,2));
    }
}
public class Main {
    public static void main(String[] args){
        shape s = new shape();
        s.area();
        
        triangle t = new triangle();
        t.area(4,5);
        
        ETriangle e = new ETriangle();      //equilateralTriangle
        e.area(5,6);
        
        circle c = new circle();
        c.area(5);
    }
}

//Encapsulation, Package                   
//Access Modifiers :public , private, protected,
//package bank;               //import it in another file 

class account {
    public String name;             
    protected String email;            //only subclass can access
    private int id;                    //it can only be accessed inside the class
    
    public void get(){                 //getters & setters 
        System.out.println("ID :"+this.id);
    }
    public void set(int i){
        this.id=i;
    }
}
public class Main {
    public static void main(String[] args) {
        account acc = new account();
        acc.name="name";
        System.out.println(acc.name);
        
        acc.email="name@gmail.com";
        System.out.println(acc.email);
        
        acc.set(999);
        acc.get();
    }
}

//What if set is private;
class account {
    public String name;
    protected String email;
    private int id;
    
    private void set(int i){
        this.id=i;
    }
    public void createAcc(String n, String e, int i){
        this.name=n;
        this.email=e;
        set(i);
    }
    public void get(){
        System.out.println("Name :"+this.name+"\nEmail :"+this.email+"\nID :"+this.id);
    }
}
public class Main {
    public static void main(String[] args) {
        account acc1 = new account();
        acc1.createAcc("Leo","Leonardo@gmail.com",111);
        acc1.get();
    }
}

//Abstraction 
abstract class animal {
    abstract public void speak();
    
    public void eat() {
        System.out.println("Animal eats");
    }
    animal(){
        System.out.println("You've created a new animal!");
    }
    public String name;
    
    public void naming(String name){            //also by : animal(String name){same}
        this.name=name;
        System.out.println("Name : "+this.name);
    }
}
class chicken extends animal {
    public void speak() {
        System.out.println("Cock Cock!");
    }
}
class horse extends animal {
    public void speak(){
        System.out.println("He He");
    }
    horse(){
        System.out.println("You have created a new horse!");
    }
}
public class Main {
    public static void main(String[] args) {
        chicken c = new chicken();
        c.speak();
        horse h = new horse();
        h.speak();
        h.eat();
        h.naming("horsey");
    }
}

//Interfaces
//infaces can't have constructors, methods
interface animal {
    int eyes=2;                             //fixed : can't be changed.
    void walk();
}
interface herbivore {
    
}
class horse implements animal,herbivore {       //v) multiple inheritance
    public void walk() {
        System.out.println("Horse walks at the speed of at least 45 km/hr");
    }
}
public class Main {
    public static void main(String[] args) {
        horse h = new horse();
        h.walk();
    }
}

//static Keyword
class student {
    String name;
    static String school;
    
    public static void changeSchool(String sch) {
        student.school=sch;
        System.out.println(school);
    }
}
public class Main {
    public static void main(String[] args){
        student s = new student();
        s.name="Shinchan";
        s.school="Kasukabe School";
        System.out.println(s.name+" : "+s.school);
        
        s.changeSchool("Kinder garden");
    }
}

// 24.ArrayList<>
// import java.util.ArrayList;
// import java.util.Collections;
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        ArrayList<Float> list2 = new ArrayList<Float>();
        ArrayList<Boolean> list3 = new ArrayList<Boolean>();
        ArrayList<String> list4 = new ArrayList<String>();
        
        list.add(1);
        list.add(3);
        list.add(2);
        list.add(4);
        list.add(5);
        list.add(5,6);      //index, element
        list.set(0, 10);    //index, element

        for(int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }
        System.out.println("Size : "+list.size()+" get 0 element :"+list.get(0));
        
        list.remove(4);   //index
        Collections.sort(list);
        System.out.println(list);
    }
}

// ex.1 :Take an ArrayList of names as input from the user & printhem on the screen.
// import java.util.ArrayList;
// import java.util.Collections;
// import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<String>();
        int s;
        String n;
        
        System.out.println("Enter the size of the list :");
        s=sc.nextInt();
        sc.nextLine();          //clears newLine
        for(int i=0; i<s; i++){
            System.out.println(i+1+" Enter the name : ");
            n=sc.nextLine();
            names.add(n);
        }
        int get=-1;
        while(get<0 || get>names.size()){
            System.out.println("Which name do you like name :");
            get = sc.nextInt();             //same with remove;
            get=get-1;
            System.out.println(names.get(get)); 
        }
        
        Collections.sort(names);
        System.out.println(names);
        
        for(int i=0; i<names.size(); i++){
            System.out.println((i+1)+" : "+names.get(i));
        }
    }
}

// ex.2 Find the max, min no in an ArrayList<>  of Integer.
// import java.util.Scanner;
// import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> nos = new ArrayList<Integer>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size :");
        int s=sc.nextInt();
        int n,min,max;
        
        for(int i=0; i<s; i++){
            System.out.println("Enter "+(1+i)+" :");
            n=sc.nextInt();
            nos.add(n);
        }
        min=nos.get(0);
        max=nos.get(0);
        for(int i=0; i<nos.size(); i++){
            if(nos.get(i)<min){
                min=nos.get(i);
            }else if(nos.get(i)>max){
                max=nos.get(i);
            }
        }
        System.out.println("min :"+min+" max :"+max);
    }
}

// ex.3 Take an array of nos as input & check if it is an array sorted in ascending order.
// import java.util.ArrayList;
// import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> nos = new ArrayList<Integer>();
        
        System.out.println("Enter size :");                     //1
        int s = sc.nextInt();
        
        for(int i=0; i<s; i++){
            System.out.println("Enter "+(i+1)+" E : ");
            int n=sc.nextInt();
            nos.add(n);
        }
        
        System.out.println("Ascending or not :");               //2
        boolean asc=false;
        for(int i=0; i<s-1; i++){
            if( nos.get(i) <nos.get((i+1)) ){
                asc=true;
            }
        }
        System.out.println("is it ascending or not : "+asc);
        
        System.out.println("Arrange it Ascending");             //3
        for(int i=0; i<s; i++){
            for(int j=i+1; j<s; j++){
                if(nos.get(i) >nos.get(j)){
                    int c=nos.get(i);
                    nos.set(i,nos.get(j));
                    nos.set(j,c);
                }
            }
        }
        System.out.println(nos);
    }
}

// ArrayList from scratch
class MyArrayList {
    private int[] arr;      // internal array
    private int size;       // number of elements

    // constructor
    public MyArrayList() {
        arr = new int[5];   // initial capacity
        size = 0;
    }

    // add element at end
    public void add(int value) {
        if (size == arr.length) {
            grow();
        }
        arr[size++] = value;
    }

    // get element
    public int get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return -1;
        }
        return arr[index];
    }

    // set element
    public void set(int index, int value) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return;
        }
        arr[index] = value;
    }

    // remove element by index
    public void remove(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of bounds");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
    }

    // current size
    public int size() {
        return size;
    }

    // internal resize
    private void grow() {
        int[] newArr = new int[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    // print list
    public void print() {
        System.out.print("[ ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }
}
public class Main {
    public static void main(String[] args) {

        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60); // triggers grow()

        list.print();     // [ 10 20 30 40 50 60 ]

        list.remove(2);   // remove 30
        list.print();     // [ 10 20 40 50 60 ]

        list.set(1, 99);
        list.print();     // [ 10 99 40 50 60 ]

        System.out.println(list.get(3)); // 50
        System.out.println(list.size()); // 5
    }
}

// 25.Linkedlist implementation (Collection Framework)
import java.util.*;
public class Main {
    public static void main(String[] args){
        LinkedList<String> list = new LinkedList<String>();
        
        list.add("This");
        list.add("is");
        list.add("a");
        list.add("LinkedList");
        
        list.addFirst("Topic :");
        list.addLast(": The End");
        list.add(4, "new");
        
        System.out.println(list);
        System.out.println(list.size() +" & " + list.get(2));
        
        list.removeFirst();
        list.remove(2);
        list.removeLast();
        
        System.out.println(list);
    }
}

// Linked list Operations
public class Main {
    static class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
    
    public static void traverse(node n1){
        node cn=n1;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.print("null");
    }
    
    public static void min(node n1){
        int data = n1.data;
        node cn = n1.next;
        while(cn!=null){
            if(data>cn.data){
                data=cn.data;
            }
            cn=cn.next;
        }
        System.out.println("\nMIN node is "+data);
    }
    public static node delete(node n1, node del){
        if(n1 == del){
            return n1.next;
        }
        node cn = n1;
        while(cn.next!=null && cn.next!=del){
            cn=cn.next;
        }
        
        if(cn.next == null){
            return n1;
        }
        cn.next=cn.next.next;
        return n1;
    }
    public static void main(String[] args) {
        node n1 = new node(1);
        node n2 = new node(2);
        node n3 = new node(3);
        node n4 = new node(4);
        
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        
        traverse(n1);
        min(n1);
        delete(n1, n3);
        traverse(n1);
    }
}
//or
public class Main {
    public static class node{
        int data;
        node next;
        
        public node(int data){
            this.data=data;
            this.next=null;
        }
        
        public static void traverse(node n1){
            node cn=n1;
            while(cn!=null){
                System.out.print(cn.data+"->");
                cn=cn.next;
            }
            System.out.println("null");
        }
        public static void min(node n1){
            if(n1==null)return;
            
            node cn=n1.next;;
            int min=n1.data;
            while(cn!=null){
                if(cn.data<min){
                    min=cn.data;
                }
                cn=cn.next;
            }
            System.out.println(min);
        }
        public static node delete(node n1, node d){
            if(n1==null)return null;
            
            if(n1==d)return n1.next;
            
            node cn=n1;
            while(cn.next!=null && cn.next!=d){
                cn=cn.next;
            }
            
            if(cn.next!=null){
                cn.next=cn.next.next;
            }
            return n1;
        }
        public static node insert(node n1, node nn, int pos){
            if(pos==1){
                nn.next=n1;
                return nn;
            }
            node cn=n1;
            for(int i=1; i<pos-1 && cn!=null; i++){
                cn=cn.next;
            }
            if(cn!=null){
                nn.next=cn.next;
                cn.next=nn;
            }
            return n1;
        }
    }
    public static void main(String[] args){
        node n1=new node(1);
        node n2=new node(2);
        node n3=new node(3);
        node n4=new node(4);
        
        n1.next=n2;
        n2.next=n3;
        
        node.traverse(n1);
        node.insert(n1,n4,4);
        node.min(n1);
        node.delete(n1, n3);
        node.traverse(n1);
    }
}

// Q :Write Code of LinkedList from scratch
class LL {
    node head;
    int size;
    
    LL() {
        this.size=0;
    }
    
    public class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    //print function
    public void print(){
        node cn=head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    //addfirst
    public void addfirst(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }else{
            nn.next=head;
            head=nn;
        }
    }
    //add last
    public void addlast(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        node cn=head;
        while(cn.next!=null){
            cn=cn.next;
        }
        cn.next=nn;
    }
    //delete first
    public void delfirst(){
        if(head==null){
            System.out.println("Linkedlist is empty");
            return;
        }
        size-=1;
        head=head.next;
    }
    //delete last
    public void dellast(){
        //case 1 : is list is empty
        if(head==null){
            System.out.println("The LinkedList is empty");
            return;
        }
        //case 2 : if list has only one element
        size-=1;
        if(head.next==null){
            head=null;
            return;
        }
        //case 3 : if list has multiple elemets
        node cn=head;
        while(cn.next.next!=null){
            cn=cn.next;
        }
        cn.next=null;
    }
    public void size() {
        System.out.println(size);
        return;
    }
}
public class Main {
    public static void main(String[] args) {
        LL linkedlist = new LL();
        linkedlist.addfirst(4);
        linkedlist.addfirst(3);
        linkedlist.addfirst(2);
        linkedlist.addfirst(1);
        linkedlist.print();
        
        linkedlist.addlast(5);
        linkedlist.print();
        
        linkedlist.delfirst();
        linkedlist.print();
        
        linkedlist.dellast();
        linkedlist.print();
        
        linkedlist.size();
    }
}

// Q1 :insert in the middle ,insert at a given location, delete at a given location.
class ll {
    node head;
    int size=0;
    
    class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void print(){
        node cn = head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    public void addf(int data) {
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    // add at the middle of the linkedlist
    public void addm(int data){
        node nn = new node(data);
        if(head==null){
            addf(data);
            return;
        }
        int i=0;
        int mid=size/2;
        node cn = head;
        node prev =null;
        while(i<mid){
            prev=cn;
            cn=cn.next;
            i++;
        }
        prev.next=nn;
        nn.next=cn;
    }
    // add at the given location
    public void addl(int loc, int data){
        if(loc<0 || loc>size){
            System.out.println("Location is invalid!");
            return;
        }
        node nn = new node(data);
        if(loc==0){
            nn.next=head;
            head=nn;
            return;
        }
        int i=0;
        node cn = head;
        node prev =null;
        while(i<loc){
            prev=cn;
            cn=cn.next;
            i++;
        }
        prev.next=nn;
        nn.next=cn;
    }
    //delete at a given location
    public void dell(int loc){
        if(head==null){
            System.out.println("LinkedList is empty!");
            return;
        }
        if(loc==0){
            head=head.next;
            return;
        }
        int i=0;
        node prev =null;
        node cn = head;
        while(i<loc){
            prev=cn;
            cn=cn.next;
            i++;
        }
        cn=cn.next;
        prev.next=cn;
    }
}
public class Main {
    public static void main(String[] args){
        ll LL = new ll();
        LL.addf(1);
        LL.addf(2);
        LL.addf(3);
        LL.addf(4);
        LL.print();
        System.out.println(LL.size);
        LL.addm(5);
        LL.print();
        LL.addl(3,6);
        LL.print();
        LL.addl(1,7);
        LL.print();
        LL.addl(0,8);
        LL.print();
        LL.dell(2);
        LL.print();
    }
}

// Q2 :Find the node's data , delete the nodes which have lesser value than 4.
class LL {
    node head;
    int size=0;
    
    public class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void print(){
        if(head==null){
            return;
        }
        node cn=head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    public void addf(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    public void search(int data){
        if(head==null){
            return;
        }
        node cn = head;
        int i=0;
        boolean found = false;
        while(cn!=null){
            if(cn.data==data){
                System.out.println(data+" is found at "+i);
                found=true;
            }
            cn=cn.next;
            i++;
        }
        if(found==false){
            System.out.println("It does have that data");
        }
    }
    public void del(int data){
        if(head==null)return;
        //step 1
        while(head.data<=data && head.next!=null){
            head=head.next;
        }
        //step 2
        node cn = head;
        while(cn!=null && cn.next!=null){
            if(cn.next.data>=data){
                cn=cn.next;
            }else {
                cn.next=cn.next.next;
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.addf(1);
        ll.addf(5);
        ll.addf(7);
        ll.addf(3);
        ll.addf(8);
        ll.addf(2);
        ll.addf(3);
        ll.print();
        
        ll.search(7);
        ll.search(4);
        ll.search(3);
        
        ll.del(4);
        ll.print();
    }
}

// 26 : Reverse linkedlist
class LL {
    node head;
    int size=0;
    
    public class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void print(){
        if(head==null){
            return;
        }
        node cn=head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    public void addf(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    public void reverse(){                      //1
        if(head==null || head.next==null){
            return;
        }
        node cn = head;
        node prev = null;
        while(cn!=null){
            node next = cn.next;
            cn.next=prev;
            prev=cn;
            cn=next;
        }
        head=prev;
    }
    public node rreverse(node head) {           //2
        if(head==null || head.next==null){
            return head;
        }
        node nhead = rreverse(head.next);
        head.next.next=head;
        head.next=null;
        
        return nhead;
    }
    public void reverse2(){
        head=rreverse(head);
    }
}
public class Main {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.addf(1);
        ll.addf(2);
        ll.addf(3);
        ll.addf(4);
        ll.print();
        
        ll.reverse();
        ll.print();
        
        ll.reverse2();
        ll.print();
    }
}

// 27 : 3 imp questions
class LL {
    node head;
    int size=0;
    
    public class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void print(){
        if(head==null){
            return;
        }
        node cn=head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    public void addf(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    //Q 1. Find the Nth node & delete it.
    public void RemoveNthNodeFromEnd(int n){
        if(head==null)return;
        
        if(n==size){
            head=head.next;
            size--;
            return;
        }
        
        node cn = head;
        int index = size-n;
        for(int i=1; i<index; i++){
            cn=cn.next;
        }
        cn.next=cn.next.next;
        size--;
    }
    //Q 2. Check if a Linked List is a palindrom
    public node reverse(node head){
        
        node prev = null;
        node cn = head;
        while(cn!=null){
            node next =cn.next;
            cn.next=prev;
            prev = cn;
            cn = next;
        }
        return prev;
    }
    public node middle(node head){
        node slow = head;
        node fast = head;
        
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean palindrom(){
        if(head==null || head.next==null){
            return true;
        }
        node middle = middle(head);
        node secondpart = reverse(middle.next);
        node firstpart = head;
        
        while(secondpart!=null){
            if(firstpart.data!=secondpart.data){
                return false;
            }
            firstpart=firstpart.next;
            secondpart=secondpart.next;
        }
        return true;
    }
    //Q 3. Detecting loop in a linked list.
    public boolean hasCycle(){
        node slow = head;
        node fast = head;
        
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
}
public class Main {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.addf(1);
        ll.addf(2);
        ll.addf(3);
        ll.addf(4);
        ll.addf(5);
        ll.print();
        
        System.out.println("Qestion 1.");
        ll.RemoveNthNodeFromEnd(2);             //Q.1
        ll.print();
        
        LL llt = new LL();
        llt.addf(1);
        llt.addf(2);
        llt.addf(1);
        System.out.println("Q2. palindrom : "+ll.palindrom());      //Q.2
        System.out.println("Q2. palindrom : "+llt.palindrom());  
        
        System.out.println("Q 3.Linkedlist has loop or not : "+ll.hasCycle());  //Q.3
    }
}

// Q 4. Remove loop in linkedlist.
class LL {
    node head;
    int size=0;
    
    public class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
            size++;
        }
    }
    public void print(){
        if(head==null){
            return;
        }
        node cn=head;
        while(cn!=null){
            System.out.print(cn.data+"->");
            cn=cn.next;
        }
        System.out.println("null");
    }
    public void addf(int data){
        node nn = new node(data);
        if(head==null){
            head=nn;
            return;
        }
        nn.next=head;
        head=nn;
    }
    // Remove loop in a linked list.
    public void removeloop(){
        node slow = head;
        node fast = head;
        
        // 1. detect loop
        boolean loopexit = false;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            
            if(slow==fast){
                loopexit = true;
                break;
            }
        }
        if(!loopexit)return;
        
        // 2. find start of the loop
        slow = head;
        node prev = null;
        while(slow!=fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        prev.next=null;
    }
    public boolean hascycle(){
        node slow = head;
        node fast = head;
        
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
}
public class Main {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.addf(1);
        ll.addf(2);
        ll.addf(3);
        ll.addf(4);
        ll.addf(5);
        ll.print();
        
        System.out.println(ll.head.data);
        ll.head.next.next.next.next = ll.head.next;
        
        System.out.println("ll has a cycle or not : "+ll.hascycle());
        
        ll.removeloop();
        System.out.println("ll has a cycle or not : "+ll.hascycle());
        
        ll.print();
    }
}