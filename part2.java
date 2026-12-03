//L 14 : Operators 
// 1.Arithmatic Operators   
// i.binary : +, -, *, / ,%         ii.Unary : ++, --
public class part2{
    public static void main(String[] args){
        int a=10;
        int b=0;
        int c=0;
        //post increment
        b=a++;
        System.out.println(a);
        System.out.println(b);
        //pre increment
        c=++a;
        System.out.println(a);
        System.out.println(c);
        
        //also pre decrement , post decrement
    }
}

// 2.Relational Opearators : ==, !=, <, >, <=, >=
// 3.Logical Operators : && , || ,!                       (logical AND , OR, NOT)

// A.Binary Number System (base 2)                  (solved by dividing by 2)
//   i. n to binary : ex. 8 = 1000    ii. binary to decimal : ex. 1000 = 8

// B.Octal  Number System (base 8)
// C.Hexadecimal N Syatem (base 16)

// 4.Bitwise Operators : &, |, , ^, ~, <<, >>   (Binary AND, OR, XOR, One's Compliment, Left Shift, Right Shift)
// 1 = True, 0 = False
public class BitExample {
    public static void main(String[] args) {
        int a = 5;  // 0101
        int b = 3;  // 0011

        System.out.println("a & b = " + (a & b)); // 0001 = 1
        System.out.println("a | b = " + (a | b)); // 0111 = 7
        System.out.println("a ^ b = " + (a ^ b)); // 0110 = 6
        System.out.println("~a = " + (~a));       // Bitwise NOT
        System.out.println("a << 1 = " + (a << 1)); // 1010 = 10
        System.out.println("a >> 1 = " + (a >> 1)); // 0010 = 2
    }
}

// 5.Assignment Operators : =, +=, -=, *=, /=

//L 15 : Bit manipulation
// Left shift , Right shift . methods : i.get , ii.set, iii.clear, iv.update
//1.Get Bit: get the 3rd bit (position =2) of a number n. (n=0101)
//  bit mask: 1<<i , Operation: AND
public class Main{
    public static void main(String[] args){
        int n =2;                               //0010
        int pos =5;                               //0101
        int bm = 1<<pos;                          //bitmask     //1010
        
        if((bm & n) == 0){                      //1010 | 0010 
            System.out.println("Zero");
        }else{
            System.out.println("Non Zero");
        }
    }
}

//2.Set Bit: Set the 2nd bit(position =1) of a number n. (n=0101)
//  bit mask: 1<<i, Operation: OR
public class main{
    public static void main(String[] args){
        int n =5;                               //0101
        int pos =1;                             //0001
        int bitmask = 1<<pos;                   //0010
        
        int no = n | bitmask;                   //0111
        System.out.println(no);
    }
}

//3.Clear Bit: Clear the 3rd bit (position =2) of a number n. (n =0101)
//  Bit Mask: 1<<i, Operator: AND with NOT
public class main{
    public static void main(String[] args){
        int n =5;                               //0101
        int pos =2;                             //0010
        int BitMask =1<<pos;                    //0100
        int NotBitMask =~(BitMask);             //1011
        
        int nn = n & NotBitMask;                //0001
        System.out.println(nn);
    }
}

//4.Update Bit: Update the 2nd bit (position =1) of a number n to 1.(n =0101)
//  For 0: Bit Mask: 1<<i, Operation: NOT with AND                 (Clear)
//  For 1: Bit Mask: 1<<i, Operation: OR                            (Set)
public class update{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        
        System.out.println("Write 0 (for Clear), 1 (for Set) :");
        int oper =sc.nextInt();
        // oper=0 -> Clear ; oper=1 -> Set
        int n =5;
        int pos =1;
        
        int bitMask =1<<pos;
        if (oper ==1){
            //set 
            int newNo =bitMask | n;
            System.out.println(newNo);
        }else{
            //clear
            int newBitMask = ~(bitMask);
            int newNo =newBitMask & n;
            System.out.println(newNo);
        }
    }
}

// Remember these 4 formulas
// GET    → (n >> i) & 1

// SET    → n | (1 << i)

// CLEAR  → n & ~(1 << i)

// UPDATE → SET if value=1
//          CLEAR if value=0

// Lecture 15: Bubble Sort, Selection Sort, Insertion sort
//Bubble sort :  j<l-i-1; , Swap
public class main{

    public static void main(String[] args){
        int[] a={4, 2, 3, 8, 0};
        int l =a.length;
        
        for(int i=0; i<l; i++){
            for(int j=0; j<l-i-1; j++){
                if(a[j] > a[j+1]){
                    int c =a[j];
                    a[j] =a[j+1];
                    a[j+1] = c;
                }
            }
        }
        
        printa(a);
    }
    public static void printa(int[] a){
        System.out.println("This is the array :");
        for(int i=0; i<a.length; i++){
            System.out.print(a[i]+" ");
        }
    }
}

//Selection sort :  min=i; , j=i+1;
public class main{
    public static void main(String[] args){
        int[] a={2, 0, 1, 6, 3};
        int l = a.length;
        
        for(int i=0; i<l; i++){
            int min =i;
            for(int j=i+1; j<l; j++){
                if(a[j] < a[min]){
                    min =j;
                }
            }
            int c =a[i];
            a[i] = a[min];
            a[min] = c;
        }
        printa(a);
    }
    public static void printa(int[] a){
        System.out.println("This is an array :");
        for(int i: a){
            System.out.print(i+" ");
        }
    }
}

//Insertion sort :  i=1; , j=i-1; , key =i;
public class main{
    public static void main(String[] args){
        int[] a={8, 2, 1, 0, 5};
        int l=a.length;
        
        for(int i=1; i<l; i++){
            int j =i-1;                                                 //8
            int key =a[i];                                              //2
            while(j>=0  &&  a[j] > key){                                //8 > 2
                a[j+1] = a[j];                                          //2
                j--;
            }
            a[j+1] =key;                                                //8
        }
        printa(a);
    }
    public static void printa(int[] a){
        System.out.println("This is an array :");
        for(int i: a){
            System.out.print(i+" ");
        }
    }
}

// Lecture 16: Recursion
public class Main {
    public static void printNo(int n){          //n to 1
        if(n <=0){
            return;
        }
        System.out.print(n+" ");
        printNo(n-1);
    }
    public static void printNor(int n){         //1 to n
        if(n <=0){
            return;
        }
        printNor(n-1);
        System.out.print(n+" ");
    }
    
    static int total=0;                         //sum of n 
    public static void sum(int n){
        if(n <= 0){
            System.out.print(total);
            return ;
        }
        total+=n;
        sum(n-1);
    }
    
    static int fact=1;
    public static void facto(int n){
        if(n<=0){
            System.out.println(fact);
            return;
        }
        fact*=n;
        facto(n-1);
    }
    
    static int c=0;
    public static void fibonacci(int a, int b, int i, int stop){
        if(i == stop){
            return;
        }
        c=a+b;
        System.out.println(c);
        a=b;
        b=c;
        fibonacci(a, b, i+1, stop);
    }
    public static void main(String[] args){
        printNo(5);
        System.out.println("\n");
        printNor(5);
        System.out.println("\n");
        sum(6);
        System.out.println("\n");
        facto(6);
        System.out.println();
        System.out.println(0);
        System.out.println(1);
        fibonacci(0, 1, 1, 10);
    }
}

public class main{
    static int r=1;
    public static void pow(int a, int b){
        if(a==0) {
            System.out.println(0);
            return;
        }
        if(b ==0){
            System.out.println(r);
            return ;
        }
        r=r*a;
        pow(a, b-1);
    }
    static int res=1;
    public static int power(int a, int b){
        if(a==0){
            return 0;
        }
        if(b==0){
            return res;
        }
        res=res*a;
        return power(a, b-1);
    }
    public static int powlog(int a, int b){
        if(a==0) return 0;
        if(b==0) return 1;
        if(b%2==0){
            return powlog(a, b/2) * powlog(a, b/2);
        }else{
            return powlog(a, b/2) * powlog(a, b/2) * a;
        }
    }
    static int o =1;
    public static void powerlog(int a, int b){
        if(a==0) {
            o =1;
            return;
        }
        if(b==0){
            o=1;
            return;
        }
        powerlog(a, b/2);
        int half =o;
        if(b%2==0){
            o=half*half;
        }else{
            o=half*half*a;
        }
    }
    public static void main(String[] args){
        pow(4, 3);
        System.out.println(power(5, 3));
        System.out.println(powlog(2, 5));
        powerlog(3, 3);
        System.out.println(o);
    }
}

// Lecture 17: Recursion part 2

//1.Tower of hanoi
public class main{
    public static void towerOfHanoi(int n,String src, String helper, String des){
        if(n==1){
            System.out.println("Transfered "+n+" disks from "+src+" to destination "+des);
            return;
        }
        towerOfHanoi(n-1, src, des, helper);
        System.out.println("Transfered disk "+n+" from "+src+" to "+des);
        towerOfHanoi(n-1, helper, src, des);
    }
    public static void main(String[] args){
        int n=4;
        towerOfHanoi(n, "A", "B", "C");
    }
}

//2.reverse a string 
public class main{
    public static void reverse(String s, int l){
        if(l<0){
            return ;
        }
        System.out.print(s.charAt(l)+" ");
        reverse(s, l-1);
    }
    public static void main(String[] args){
        String str="abcd";
        reverse(str, str.length()-1);
    }
}

//3. First and Last occerence of a char in a string
public class main{
    static int first=-1;
    static int last=-1;
    public static void count(String s, int i, char c){
        if(i==s.length()){
            System.out.println("The first and last index of "+c+" is "+first+" & "+last);
            return;
        }
        int current=s.charAt(i);
        if(current == c){
            if(first==-1){
                first=i;
            }else{
                last=i;
            }
        }
        count(s, i+1, c);
    }
    public static void main(String[] args){
        String str="an animal is a species";
        count(str,0, 'a');
    }
}

//4. Check if the array is sorted 
public class main{
    public static boolean checksort(int[] a, int i){
        if(i==a.length-1){
            return true;
        }
        if(a[i]<a[i+1]){
            return checksort(a,i+1);
        }else{
            return false;
        }
    }
    public static void main(String[] args){
        int[] a={3, 1, 4, 5, 5, 6};
        int[] b={1, 2, 3, 4};
        System.out.print(checksort(b,0));
    }
}

//5. put any char at last 
public class main{
    public static void putlast(String str, int i, int count, char c, String ns){
        if(i==str.length()){
            for(int x=0; x<count; x++){
                ns+=c;
            }
            System.out.println(ns);
            return;
        }
        char cu=str.charAt(i);
        if(cu==c){
            count++;
            putlast(str, i+1, count, c, ns);
        }else{
            ns+=cu;
            putlast(str, i+1, count, c, ns);
        }
        
    }
    public static void main(String[] args){
        String s="Hexllxxo";
        putlast(s,0,0,'x',"");
    }
}

//6. Remove duplicates in string
public class Main{
    public static boolean[] map= new boolean[26];
    public static void remDup(String s, int i, String s2){
        if(i==s.length()){
            System.out.println(s2);
            return;
        }
        char cc=s.charAt(i);
        if(map[cc - 'a']){
            remDup(s, i+1, s2);
        }else{
            s2+=cc;
            map[cc - 'a']=true;
            remDup(s, i+1, s2);
        }
    }
    public static void main(String[] args){
        String str="aabcabd";
        remDup(str, 0, " ");
    }
}

//7. subsequences
public class main{
    public static void subsequences(String s, int i, String ns){
        if(i==s.length()){
            System.out.println(ns);
            return;
        }
        char c=s.charAt(i);
        subsequences(s, i+1, ns+c);
        subsequences(s, i+1, ns);
    }
    public static void main(String[] args){
        String str="abc";
        subsequences(str, 0, "");
    }
}

//8. Unique Subsequences
public class main{
    public static void unqSubSeq(String s, int i, String ns, HashSet<String> set){
        if(i==s.length()){
            if (!set.contains(ns)) {
                System.out.println(ns);
                set.add(ns);
            }
            return;
        }
        char c=s.charAt(i);
        unqSubSeq(s, i+1, ns+c, set);
        unqSubSeq(s, i+1, ns, set);
    }
    public static void main(String[] args){
        HashSet<String> set = new HashSet<String>();
        String str="aaa";
        
        unqSubSeq(str, 0, "", set);
    }
}  

//9. Combination
public class Main{
    public static String[] keypad={".:;", "!$#", "abc", "def", "ghi", "jkl", "mno", "pqr", "stu", "vw", "xyz"};
    public static void combination(String s, int i, String ns){
        if(i==s.length()){
            System.out.println(ns);
            return;
        }
        char cc=s.charAt(i);
        String map=keypad[cc-'0'];
        for(int x=0; x<map.length(); x++){
            combination(s, i+1, ns+map.charAt(x));
        }
    }
    public static void main(String[] args){
        String str="23";
        combination(str, 0, "");
    }
}

// Lecture 18) Recursion part 3

//1. Permutations
public class Main{
    public static void permutation(String s, String ns){
        if(s.length()==0){
            System.out.println(ns);
            return;
        }
        for(int i=0; i<s.length(); i++){
            char cc=s.charAt(i);
            String x=s.substring(0,i)+s.substring(i+1);
            permutation(x, ns+cc);
        }
    }
    public static void main(String[] args){
        String str="abc";
        permutation(str,"");
    }
}

//2. Count total paths in maze to move from (0,0) to (n,m)
public class Main{
    public static int countpaths(int i, int j, int n, int m){
        if(i==n || j==m){
            return 0;
        }
        if(i==n-1 && j==m-1){
            return 1;
        }
        int x=countpaths(i+1, j, n, m);
        int y=countpaths(i, j+1, n, m);
        return x+y;
    }
    public static void main(String[] args){
        int n=3, m=4;
        int z=countpaths(0,0,n,m);
        System.out.println(z);
    }
}

// 3. place tiles of size 1xm in a floor of size nxm
public class Main{
    public static int placeTiles(int n, int m){
        if(n==m){
            return 2;
        }
        if(n<m){
            return 1;
        }
        int horizontal=placeTiles(n-m, m);
        int vertical =placeTiles(n-1, m);
        return horizontal + vertical;
    }
    public static void main(String[] args){
        int n=30, m=15;
        int r=placeTiles(n, m);
        System.out.println(r);
    }
}

//4. Find the number of ways in which you can invite n people to your party, single or in patis.
public class main{
    public static int ways(int n){
        if(n<1){
            return 1;
        }
        int way1=ways(n-1);
        int way2=(n-1)*ways(n-2);
        return way1+way2;
    }
    public static void main(String[] args){
        int n=4;
        int r=ways(n);
        System.out.println(r);
    }
}

//5. Print all the subsets of a set of first n natural numbers
//import java.util.*;
public class main{
    public static void printSubset(ArrayList<Integer> set){
        for(int i=0; i<set.size(); i++){
             System.out.println(set.get(i));
        }
        System.out.println();
    }
    public static void FindSubset(int n, ArrayList<Integer> set){
        if(n==0){
            System.out.println(set);
            return;
        }
        //add 
        set.add(n);
        FindSubset(n-1, set);
        
        //remove
        set.remove(set.size()-1);
        FindSubset(n-1, set);
    }
    public static void main(String[] args){
        ArrayList<Integer> subset = new ArrayList<Integer>();
        int n=3;
        FindSubset(n, subset);
    }
}

//19) Backtracking
// Question 1 : Permutation
public class main{
    public static void permutation(String s, String perm){
        if(s.length()==0){
            System.out.println(perm);
            return;
        }
        for(int i=0; i<s.length(); i++){
            char cc=s.charAt(i);
            String str=s.substring(0, i)+s.substring(i+1);
            permutation(str, perm+cc);
        }
    }
    public static void main(String[] args){
        String str="ABC";
        permutation(str, "");
    }
}
// Question 2: 
//import java.util.*;
public class Main {

    public static boolean issafe(int row, int col, char[][] board) {
        // Check vertical
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == 'Q') return false;
        }
        // Check horizontal
        for (int j = 0; j < board.length; j++) {
            if (board[row][j] == 'Q') return false;
        }
        // Check upper left
        for (int r = row, c = col; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') return false;
        }
        // Check upper right
        for (int r = row, c = col; r >= 0 && c < board.length; r--, c++) {
            if (board[r][c] == 'Q') return false;
        }
        // Check lower left
        for (int r = row, c = col; r < board.length && c >= 0; r++, c--) {
            if (board[r][c] == 'Q') return false;
        }
        // Check lower right
        for (int r = row, c = col; r < board.length && c < board.length; r++, c++) {
            if (board[r][c] == 'Q') return false;
        }
        return true;
    }

    public static void saveboard(List<List<String>> allBoards, char[][] board) {
        List<String> nboard = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            String row = "";
            for (int j = 0; j < board.length; j++) {
                row += (board[i][j] == 'Q') ? "Q" : ".";
            }
            nboard.add(row);
        }
        allBoards.add(nboard);
    }

    public static void helper(List<List<String>> allBoards, char[][] board, int col) {
        if (col == board.length) {
            saveboard(allBoards, board);
            return;
        }
        for (int row = 0; row < board.length; row++) {
            if (issafe(row, col, board)) {
                board[row][col] = 'Q';
                helper(allBoards, board, col + 1);
                board[row][col] = '.';
            }
        }
    }

    public static List<List<String>> solveQueens(int n) {
        List<List<String>> boards = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        helper(boards, board, 0);
        return boards;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> result = solveQueens(n);
        for (List<String> board : result) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
    }
}

//20) sudoku
public class Solution { 
   public boolean isSafe(char[][] board, int row, int col, int number) { 
       //column 
       for(int i=0; i<board.length; i++) { 
           if(board[i][col] == (char)(number+'0')) { 
               return false; 
           } 
       } 
       
       //row 
       for(int j=0; j<board.length; j++) { 
           if(board[row][j] == (char)(number+'0')) { 
               return false; 
           } 
       } 
       
       //grid 
       int sr = 3 * (row/3); 
       int sc = 3 * (col/3); 
       
       for(int i=sr; i<sr+3; i++) { 
           for(int j=sc; j<sc+3; j++) { 
               if(board[i][j] == (char)(number+'0')) { 
                   return false; 
               } 
           } 
       } 
       return true; 
   } 
   
   public boolean helper(char[][] board, int row, int col) { 
       if(row == board.length) { 
           return true; 
       } 
       
       int nrow = 0; 
       int ncol = 0; 
       
       if(col == board.length-1) { 
           nrow = row + 1; 
           ncol = 0; 
       } else { 
           nrow = row; 
           ncol = col + 1; 
       } 
       
       if(board[row][col] != '.') { 
           if(helper(board, nrow, ncol)) { 
               return true; 
           } 
       } else { 
           for(int i=1; i<=9; i++) { 
               if(isSafe(board, row, col, i)) { 
                   board[row][col] = (char)(i+'0'); 
                   if(helper(board, nrow, ncol)) 
                       return true; 
                   else 
                        board[row][col] = '.'; 
               } 
           } 
       } 
                      
       return false; 
   } 
   
   public void solveSudoku(char[][] board) { 
       helper(board, 0, 0); 
   } 
   public static void main(String[] args) {
        char[][] board = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };

        Solution s = new Solution();
        s.solveSudoku(board);

        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}

//21) Merge sort
public class main{
    public static void conquer(int[] a, int s, int m, int e){
        int[] merge = new int[e-s+1];
        int idx1=s;
        int idx2=m+1;
        int x=0;
        
        while(idx1<=m && idx2<=e){
            if(a[idx1]<a[idx2]){
                merge[x++]=a[idx1++];
            }else{
                merge[x++]=a[idx2++];
            }
        }
        while(idx1<=m){
            merge[x++]=a[idx1++];
        }
        while(idx2<=e){
            merge[x++]=a[idx2++];
        }
        for(int i=0, j=s; i<merge.length; i++, j++){
            a[j]=merge[i];
        }
    }
    public static void merge(int[] a, int s, int e){
        int m=(e+s)/2;
        if(s>=e){
            return;
        }
        merge(a, s, m);
        merge(a, m+1, e);
        conquer(a, s, m, e);
    }
    public static void main(String[] args){
        int[] a={4, 2, 1, 6, 8, 12};
        int e=a.length -1;
        merge(a, 0, e);
        for(int i=0; i<=e; i++){
            System.out.println(a[i]);
        }
    }
}

//22) Quick sort
public class main{
    public static int compare(int[] a, int l, int h){
        int pivot=a[h];
        int i=l-1;
        
        for(int j=l; j<h; j++){
            if(a[j]<pivot){
                i++;
                int c = a[i];
                a[i] = a[j];
                a[j] = c;
            }
        }
        i++;
        int c=a[i];
        a[i]=a[h];
        a[h]=c;
        return i;
    }
    public static void quicksort(int[] a, int l, int h){
        if(l<h){
            int pivIdx=compare(a, l, h);
            quicksort(a, l, pivIdx-1);
            quicksort(a, pivIdx+1, h);
        }
    }
    public static void main(String[] args){
        int[] a={4, 2, 1, 6, 12, 8};
        int h=a.length;
        quicksort(a, 0, h-1);
        for(int i:a){
            System.out.println(i);
        }
    }
}