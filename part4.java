// 28 : Stack
//1. stack with linkedlist
public class Main {
    static class node {
        int data;
        node next;
        
        public node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class stack {
        public static node head;
        
        public static boolean isempty(){
            return head==null;
        }
        public static void push(int data){
            node nn = new node(data);
            if(isempty()){
                head=nn;
                return;
            }
            nn.next=head;
            head=nn;
        }
        public static int pop(){
            if(isempty())return -1;
            
            int top = head.data;
            head=head.next;
            return top;
        }
        public static int peek(){
            if(isempty())return -1;
            
            return head.data;
        }
        //it is done by me
        public void print(){            //it is not covered in the lecture
            if(isempty()) return;       
            
            node top = head;
            while(top!=null){
                System.out.print(top.data+"->");
                top=top.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String[] args){
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        
        s.print();
        
        while(!s.isempty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}

//2. stack with ArrayList from stratch
public class Main {
    public static class stack {
        static ArrayList<Integer> list = new ArrayList<Integer>();
        
        public static boolean isempty(){
            return list.size()==0;
        }
        public static void push(int data){
            list.add(data);
        }
        public static int pop(){
            if(isempty())return -1;
            
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        public static int peek(){
            if(isempty())return -1;
            
            return list.get(list.size()-1);
        }
    }
    public static void main(String[] args){
        stack s = new stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        
        while(!s.isempty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}

//3. stack with collection Framework
public class Main {
    public static void pushBottom(int n, Stack<Integer> s){//Q.1
        if(s.isEmpty()){
            s.push(n);
            return;
        }
        int top = s.pop();
        pushBottom(n, s);
        s.push(top);
    }
    public static void reverse(Stack<Integer> s){//Q.2
        if(s.isEmpty())return;
        
        int top = s.pop();
        reverse(s);
        pushBottom(top, s);
    }
    public static void main(String[] args){
        Stack<Integer> s = new Stack<Integer>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        
        pushBottom(5, s);
        
        reverse(s);
        
        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}

// 29 : Queue
// 1. queue using array
public class Main {
    public static class queue {
        public static int[] a;
        public static int size;
        public static int rear;
        
        queue(int n){
            a = new int [n];
            this.size = n;
            rear=-1;
        }
        public static boolean isempty(){
            return rear==-1;
        }
        public static boolean isfull(){
            return rear==size-1;
        }
        public static int peek(){
            if(isempty()) return -1;
            
            return a[0];
        }
        public static void enqueue(int data){
            if(isfull()){
                System.out.println("Queue is full");
                return;
            }
            
            rear++;
            a[rear] = data;
        }
        public static int dequeue(){
            if(isempty()) return -1;
            
            int front =a[0];
            for(int i=0; i<rear; i++){
                a[i]=a[i+1];
            }
            rear--;
            return front;
        }
        public static void print(){
            for(int i=0; i<=rear; i++){
                System.out.print(a[i]+"<-");
            }
            System.out.print("null");
        }
    }
    public static void main(String[] args)  {
        queue q = new queue(10);
        q.enqueue(1);
        q.enqueue(2);
        q.dequeue();
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);
        
        q.print();
        System.out.println("\nQueue isempty ? :"+q.isempty());
        System.out.println("Queue isfull ? :"+q.isfull());
        System.out.println("Peek : "+q.peek());
        
        while(!q.isempty()){
            System.out.println(q.peek());
            q.dequeue();
        }
    }
}

// 2. CircularQueue usibg array
public class Main {
    static class CircularQueue {
        public int[] a;
        public int size;
        public int rear=-1;
        public int front=-1;
        
        CircularQueue(int n){
            a = new int[n];
            this.size=n;
        }
        public boolean isempty(){
            return (rear==-1 && front==-1);
        }
        public boolean isfull(){
            return (rear+1) % size == front;
        }
        public int peek(){
            if(isempty()) return -1;
            
            return a[front];
        }
        public void enqueue(int data){
            if(isfull()) return;
            
            if(isempty()){
                front=0;
            }
            rear=(rear+1) % size;
            a[rear] = data;
        }
        public int dequeue(){
            if(isempty())return -1;
            
            int x = a[front];
            if(front==rear){        //if it has only one element
                front=rear=-1;
            }else{
                front=(front+1)%size;
            }
            return x;
        }
        public void print(){
            if(isempty()){
                System.out.println("The queue is empty");
                return;
            }
            int count = (rear-front+size) % size +1;
            System.out.println("The elements of queue :");
            for(int i=0; i<count; i++){
                int idx = (front+i) % size;
                System.out.print(a[idx]+"->");
            }
            System.out.print("null");
        }
    }
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue(6);
        cq.enqueue(1);
        cq.enqueue(2);
        cq.enqueue(3);
        cq.enqueue(4);
        cq.enqueue(5);
        
        System.out.println("CircularQueue is empty : "+cq.isempty());
        System.out.println("CircularQueue is full : "+cq.isfull());
        System.out.println("CircularQueue has peek :"+cq.peek());
        
        cq.print();
        System.out.println("\nDeueue : "+cq.dequeue());
        System.out.println("Deueue : "+cq.dequeue());
        while(!cq.isempty()){
            int z = cq.dequeue();
            System.out.println("Deueue : "+z);
        }
        System.out.println("CircularQueue is empty : "+cq.isempty());
    }
}

// 3. Queue using linkedlist
public class Main {
    static class node {
        int data;
        node next;
        
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class queue {
        static node front=null;
        static node rear=null;
        
        public static boolean isempty(){
            return (front==null && rear==null);
        }
        public static void peek(){
            if(isempty())return;
            
            System.out.println("front :"+front.data);
        }
        public static void enqueue(int data){
            node nn = new node(data);
            if(isempty()){
                front=rear=nn;
                return;
            }
            rear.next=nn;
            rear=nn;
        }
        public static int dequeue(){
            if(isempty())return -1;
            
            int x=front.data;
            
            if(front==rear){
                front=rear=null;
            }else{
                front=front.next;
            }
            return x;
        }
        public static void print(){
            node cn = front;
            while(cn!=null){
                System.out.print(cn.data+"->");
                cn=cn.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String[] args) {
        queue q = new queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.dequeue();
        q.enqueue(4);
        q.enqueue(5);
        
        q.print();
        q.peek();
        
        while(!q.isempty()){
            q.peek();
            q.dequeue();
        }
        System.out.println("Q is empty :"+q.isempty());
    }
}

// 4. Queue using Collection FrameWork
public class Main {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();      //1
        
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        
        while(!q.isEmpty()){
            System.out.println("peek : "+q.peek());
            q.remove();
        }
        System.out.println("empty : "+q.isEmpty());
        
        System.out.println("\n-------------------------\n");
        
        Queue<Integer> qu = new ArrayDeque<>();     //2
        
        qu.add(1);
        qu.add(2);
        qu.add(3);
        qu.add(4);
        
        System.out.println("empty :"+qu.isEmpty());
        while(!qu.isEmpty()){
            System.out.println(qu.peek());
            qu.remove();
        }
    }
}

// 5. Queue using Stack ( two stacks )
public class Main {
    public static class queue {
        Stack<Integer> s1 = new Stack<Integer>();
        Stack<Integer> s2 = new Stack<Integer>();
        
        public boolean isEmpty(){
            return s1.isEmpty();
        }
        public void enqueue(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);
            
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
        public void peek(){
            if(s1.isEmpty()){
                System.out.println("empty");
                return;
            }
            System.out.println("peek :"+s1.peek());
        }
        public void dequeue(){
            if(s1.isEmpty()){
                return;
            }
            s1.pop();
        }
    }
    public static void main(String[] args) {
        queue q = new queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        
        while(!q.isEmpty()){
            q.peek();
            q.dequeue();
        }
    }
}

// 30. 1.Binary Tree , 2.Deepth first search(DFS) : i.preorder, ii.inorder, iii.postorder
public class Main {
    public static class node {
        int data;
        node left;
        node right;
        
        node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static class binarytree {
        static int i=-1;
        public static node built_tree(int[] nodes){
            i++;
            if(i>= nodes.length || nodes[i]==-1){
                return null;
            }
            
            node nn = new node(nodes[i]);
            nn.left = built_tree(nodes);
            nn.right = built_tree(nodes);
            
            return nn;
        }
    }
    public static void preorder(node root){
        if(root==null){
            System.out.print(-1+" ");
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String[] args) {
        int[] nodes ={1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        
        binarytree tree = new binarytree();
        node root = tree.built_tree(nodes);
        
        System.out.println(root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.right.data);
        
        System.out.print("Preorder :");
        preorder(root);
    }
}

// 3.Breadth first search(BFS) : Level order traversal
import java.util.*;
public class Main {
    public static class node {
        int data;
        node left,right;
        
        node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static class binarytree {
        static int i=-1;
        public static node built_tree(int[] nodes){
            i++;
            
            if(i>=nodes.length || nodes[i]==-1){
                return null;
            }
            
            node nn = new node(nodes[i]);
            nn.left=built_tree(nodes);
            nn.right=built_tree(nodes);
            return nn;
        }
    }
    public static void levelorder(node root){
        if(root==null)return;
        
        Queue<node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        
        while(!q.isEmpty()){
            node cn = q.remove();
            
            if(cn!=null){
                System.out.print(cn.data+" ");
                if(cn.left!=null){
                    q.add(cn.left);
                }
                if(cn.right!=null){
                    q.add(cn.right);
                }
            }else if(cn==null){
                System.out.println();
                if(!q.isEmpty()){
                    q.add(null);
                }
            }
        }
    }
    public static int count_Nodes(node root){
        if(root==null){
            return 0;
        }
        int left = count_Nodes(root.left);
        int right = count_Nodes(root.right);
        
        return left + right + 1;
    }
    public static int count_sum(node root){
        if(root==null){
            return 0;
        }
        int left = count_sum(root.left);
        int right = count_sum(root.right);
        
        return left+right+root.data;
    }
    public static int height(node root){
        if(root==null)return 0;
        
        int left = height(root.left);
        int right = height(root.right);
        
        return Math.max(left,right)+1;
    }
    public static int diameter(node root){
        if(root==null)return 0;
        
        int D1 = diameter(root.left);
        int D2 = diameter(root.right);
        int D3 = height(root.left) + height(root.right) + 1;
        
        return Math.max(D3, Math.max(D1, D2));
    }
    public static class treeinfo {
        int h,d;
        
        treeinfo(int h, int d){
            this.h=h;
            this.d=d;
        }
    }
    public static treeinfo fast_diameter(node root){
        if(root==null)return new treeinfo(0, 0);
        
        treeinfo left = fast_diameter(root.left);
        treeinfo right = fast_diameter(root.right);
        
        int height = Math.max(left.h, right.h) + 1;
        
        int d1 = left.d;
        int d2 = right.d;
        int d3 = left.h + right.h +1;
        
        int diameter = Math.max(d3, Math.max(d1, d2));
        
        treeinfo info = new treeinfo(height ,diameter);
        return info;
    }
    public static boolean isidentical(node root, node subtree){
        if(root==null && subtree==null)return true;
        if(root==null || subtree==null)return false;
        
        if(root.data!=subtree.data)return false;
        
        return isidentical(root.left ,subtree.left) && 
               isidentical(root.right, subtree.right);
    }
    public static boolean issubtree(node root, node subtree){
        if(subtree==null)return true;
        if(root==null)return false;
        
        if(isidentical(root, subtree))return true;
        
        return issubtree(root, subtree) || issubtree(root, subtree);
    }
    public static void main(String[] args){
        int[] nodes ={1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        binarytree tree = new binarytree();
        
        node root = tree.built_tree(nodes);
        System.out.println("root : "+root.right.data);
        
        levelorder(root);

        System.out.println("Total nodes are : "+count_Nodes(root));
        System.out.println("Total of all nodes is : "+count_sum(root));
        System.out.println("Height of the tree is : "+height(root));
        System.out.println("Diameter of the tree is : "+diameter(root));//O(n^2)
        System.out.println("Diamerter : "+fast_diameter(root).d);//O(n)
    }
}

// 31. Binary Search Tree
public class Main {
    public static class node {
        int data;
        node left,right;
        
        node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static node insertnode(node root, int val) {
        if(root==null){
            root = new node(val);
            return root;
        }
        if(val<root.data){
            root.left = insertnode(root.left, val);
        }else{
            root.right = insertnode(root.right, val);
        }
        return root;
    }
    public static void inorder(node root){
        if(root==null)return;
        
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static boolean search(node root, int val){
        if(root==null){
            return false;
        }
        if(root.data==val){
            return true;
        }
        if(root.data<val){
            return search(root.right, val);
        }else{
            return search(root.left, val);
        }
    }
    public static node delete(node root, int val){
        if(root==null)return null;
        
        if(val > root.data){
            root.right = delete(root.right, val);
        }else if(val < root.data){
            root.left = delete(root.left, val);
        }
        else{
            //cases 
            //case 1        // No child (Leaf Node)
            if(root.left==null && root.right==null){
                return null;
            }
            //case 2        // One child
            if(root.left==null){
                return root.right;
            }else if(root.right==null){
                return root.left;
            }
            //case 3        // Two Children
            node is = inordersuccessor(root.right);
            root.data = is.data;
            root.right = delete(root.right, is.data);
        }
        return root;
    }
    public static node inordersuccessor(node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }
    public static void printinrange(node root, int x, int y){
        if(root==null)return;
        
        if(x <= root.data && y >= root.data){
            printinrange(root.left, x, y);
            System.out.print(root.data+" ");
            printinrange(root.right, x, y);
        }
        else if(y < root.data){
            printinrange(root.left, x, y);
        }else{
            printinrange(root.right, x, y);
        }
    }
    public static void printpath(ArrayList<Integer> path){
        for(int i=0; i<path.size(); i++){
            System.out.print(path.get(i) + " ");
        }
        System.out.println();
    }
    public static void printroot2leaf(node root, ArrayList<Integer> path){
        if(root==null)return;
        
        path.add(root.data);
        
        if(root.left==null && root.right==null){
            printpath(path);
        }else{
            printroot2leaf(root.left, path);
            printroot2leaf(root.right, path);
        }
        path.remove(path.size()-1);
    }
    public static void main(String[] args) {
        int[] values = {5, 1, 3, 4, 2, 7};
        node root = null;
        
        for(int i=0; i<values.length; i++){//1
            root = insertnode(root, values[i]);
        }
        inorder(root);
        
        System.out.print("\nSearch for an element :");
        if(search(root, 3)){//2
            System.out.println("<found>");
        }else{
            System.out.println("<not found>");
        }
        
        root=delete(root, 4);
        inorder(root);
        
        System.out.println("\ndeleting 10");
        root=delete(root, 10);
        inorder(root);
        
        System.out.println("\n range 2-5:");
        printinrange(root, 2, 5);
        
        System.out.println("\nroot 2 leaf :");
        printroot2leaf(root, new ArrayList<>());
    }
}

// 32. HashSet
import java.util.HashSet;
import java.util.Iterator;
public class Main {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        
        System.out.println("The size of the set is : "+set.size());
        System.out.println("The size of the set zero : "+set.isEmpty());
        if(set.contains(1)){
            System.out.println("set contains 1");
        }
        if(!set.contains(6)){
            System.out.println("set does not 6");
        }
        
        set.remove(1);
        set.add(4);
        System.out.println(set);
        
        Iterator<Integer> i = set.iterator();
        while(i.hasNext()){
            System.out.print(i.next()+", ");
        }
    }
}

// 33. HashMap
import java.util.*;
public class Main {
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();
        
        map.put("UK", 1);
        map.put("USA", 28);
        map.put("Canada", 2);
        map.put("india", 5);
        
        map.put("UK", 4);
        map.remove("india");
        
        System.out.println("1 : "+map);
        System.out.println("2 : "+map.keySet());
        
        if(map.containsKey("india")){
            System.out.println("yess");
        }else{
            System.out.println("NO, it doesn't");
        }
        
        System.out.println("The USA GDP : "+map.get("USA"));
        
        System.out.println("\niteration 1");
        for(Map.Entry<String, Integer> e : map.entrySet()){
            System.out.println("key "+e.getKey()+" : val "+e.getValue());
        }
        
        System.out.println("\niteration 2");
        for(String key : map.keySet()){
            System.out.println("key " + key + " : val " + map.get(key));
        }
    }
}

// 34. HashMap building from Scratch
import java.util.*;
public class Main {
    static class hashmap<k,v>{  //generics
        private class node{
            k key;
            v value;
            public node(k key, v value){
            this.key = key;
            this.value = value;
            }
        }
        private static int n;          //no of nodes
        private static int N;          //no of buckets
        private static LinkedList<node> buckets[];  //N = buckets.length
        
        @SuppressWarnings("unchecked")
        public hashmap(){
            this.N = 4;
            this.buckets = new LinkedList[4];
            for(int i=0; i<4; i++){
                this.buckets[i] = new LinkedList<>();
            }
        }
        
        private int hashfunction(k key){
            int bi = key.hashCode();        //bucket index
            return Math.abs(bi) % N;
        }
        public int searchInLL(k key, int bi){
            LinkedList<node> ll = buckets[bi];
            
            for(int i=0; i<ll.size(); i++){
                if(ll.get(i).key.equals(key)){
                    return i;
                }
            }
            return -1;
        }
        @SuppressWarnings("unchecked")
        public void rehash(){
            LinkedList<node> oldbucket[] = buckets;
            buckets = new LinkedList[N * 2];
            
            for(int i=0; i<N*2; i++){
                buckets[i] = new LinkedList<>();
            }
            
            for(int i=0; i<oldbucket.length; i++){
                LinkedList<node> ll = oldbucket[i];
                for(int j=0; j<ll.size(); j++){
                    node n = ll.get(i);
                    put(n.key, n.value);
                }
            }
        }
        private static void put(k key, v value){
            int bi = hashfunction(key);
            int di = searchInLL(key, bi);        //data index
            
            if(di==-1){     //if key doesn't exist
                buckets[bi].add(new node(key, value));
                n++;
            }else{          //if exists
                node nn = buckets[bi].get(di);
                nn.value = value;
            }
            
            double lambda = (double) n/N;
            if(lambda > 2.0){
                rehash();
            }
        }
        public boolean constains(k key){
            int bi = hashfunction(key);
            int di = searchInLL(key ,bi);
            
            if(di==-1){
                return false;
            }else{
                return true;
            }
        }
        public v remove(k key){
            int bi = hashfunction(key);
            int di = searchInLL(key, bi);
            
            if(di==-1){
                return null;
            }else{
                node n = buckets[bi].remove(di);
                this.n--;
                return n.value;
            }
        }
        public v get(k key){
            int bi = hashfunction(key);
            int di = searchInLL(key, bi);
            
            if(di==-1){
                return null;
            }else{
                node n = buckets[bi].get(di);
                return n.value;
            }
        }
        public boolean isempty(){
            return n==0;
        }
        public ArrayList<k> keyset(){
            ArrayList<k> keys = new ArrayList<>();
            
            for(int i=0; i<buckets.length; i++){
                LinkedList ll = buckets[i];
                for(int j=0; j<ll.size(); j++){
                    node n = ll.get(i);
                    keys.add(n);
                }
            }
            return keys;
        }
    }
    public static void main(String[] args){
        hashmap<String, Integer> map = new hashmap<>();
        map.put("us", 34);
        map.put("germany",5);
        map.put("france", 4);
        map.put("china", 19);
        
        ArrayList<String> keys = map.keyset();
        for(int i=0; i<keys.size(); i++){
            System.out.println(keys.get(i)+" : "+map.get(keys.get(i)));
        }
        map.get(key: "china");
        System.out.println(map.get(key:"china"));
    }
}

// 35. HashMap Questions
// Q.1 Given an integer array of size n, find all elements that appear more than [n/3] times.

// ex. nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};        // 1
// ex. numbs[] = {1, 2}                             // 1, 2
public class Main {
    public static void majority(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        
        for(int i=0; i<n; i++){
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], 1);
            }else{
                map.put(nums[i], map.get(nums[i])+1);
            }
        }
        
        for(int key : map.keySet()){
            if(map.get(key) >= n/3){
                System.out.println(key +"->"+ map.get(key));
            }
        }
        System.out.println();
    }
    public static void main(String[] args){
        int[] nums ={1, 3, 2, 5, 1, 3, 1, 5, 1};
        majority(nums);
        
        int[] numbs ={1, 2};
        majority(numbs);
    }
}

// Q.2 Unions of 2 arrays
// arr1 ={7, 3, 9};  arr2={6, 3, 9, 2, 9, 4}; 
// union ={7, 3, 9, 6, 2, 4};
public class Main {
    public static void union(int[] a1, int[] a2){
        HashSet<Integer> set = new HashSet<Integer>();
        
        for(int i=0; i<a1.length; i++){
            set.add(a1[i]);
        }
        for(int i=0; i<a2.length; i++){
            set.add(a2[i]);
        }
        System.out.println(set.size());
    }
    public static void main(String[] args){
        int[] a1 = {7, 3, 9};
        int[] a2 = {6, 3, 9, 2, 9, 4};
        
        union(a1, a2);
    }
}

// Q.3 Intersection of 2 arrays
// arr1 ={7, 3, 9};  arr2={6, 3, 9, 2, 9, 4}; 
// Intersection ={3, 9};
public class Main {
    public static void intersection(int[] a1, int[] a2){
        HashSet<Integer> set = new HashSet<>();
        int count=0;
        
        for(int i=0; i<a1.length; i++){
            set.add(a1[i]);
        }
        for(int i=0; i<a2.length; i++){
            if(set.contains(a2[i])){
                count++;
                set.remove(a2[i]);
            }
        }
        System.out.println(count);
    }
    public static void main(String[] args){
        int[] a1 = {7, 3, 9};
        int[] a2 = {6, 3, 9, 2, 9, 4};
        
        intersection(a1, a2);
    }
}

// Q.4 Find iteinary from tickets
// 1."Chennai" -> "Bengaluru"
// 2."Mumbai" -> "Delhi"
// 3."Goa" -> "Chennai"
// 4."Delhi" -> "Goa"

// "Mumbai" -> "Delhi" -> "Goa" -> "Chennai" -> "Bengaluru"
public class Main {
    public static String Start(HashMap<String, String> tickets){
        HashMap<String, String> revmap = new HashMap<String, String>();
        
        for(String key : tickets.keySet()){
            revmap.put(tickets.get(key), key);
        }
        
        for(String key : tickets.keySet()){
            if(!revmap.containsKey(key)){
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args){
        HashMap<String, String> tickets = new HashMap<String,String>();
        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");
        
        String start = Start(tickets);
        while(tickets.containsKey(start)){
            System.out.print(start+"->");
            start = tickets.get(start);
        }
        System.out.print(start);
    }
}

// Q.5 Subarray sum equal to K
// arr = {10, 2, -2, -20, 10} k=-10
public class Main {
    public static void main(String[] args){
        int[] arr={10, 2, -2, -20, 10}; //ans =3;
        int k=-10;
        
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum=0, ans=0;
        
        for(int i=0; i<arr.length; i++){
            sum+=arr[i];
            
            if(map.containsKey(sum-k)){
                ans+=map.get(sum-k);
            }
            
            if(!map.containsKey(sum)){
                map.put(sum ,1);
            }else{
                map.put(sum , map.get(sum)+1);
            }
        }
        System.out.println(ans);
    }
}

// 36 TRIE Data Structure
// What is a TRIE?
// words[] = "the", "a", "there", "their", "any"
// class node{
//     node[] children; //26
//     boolean endOFword;
// }
public class Main {
    public static class node{
        node[] children;
        boolean eow;
        
        node(){
            children = new node[26];
            for(int i=0; i<26; i++){
                children[i] =null;
            }
            eow=false;
        }
    }
    public static node root = new node();
    public static void insert(String word){
        node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) -'a';
            
            if(curr.children[idx]==null){
                curr.children[idx]= new node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow=true;
            }
            curr = curr.children[idx];
        }
        System.out.println(word+" is inserted");
    }
    public static boolean search(String word){
        node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            
            if(curr.children[idx]==null){
                return false;
            }
            if(i==word.length()-1 && curr.children[idx].eow==false){
                return false;
            }
            curr=curr.children[idx];
        }
        return true;
    }
    public static void main(String[] args){
        String[] words={"the", "a", "there","their","any"};
        for(int i=0; i<words.length; i++){
            insert(words[i]);
        }
        System.out.println(search("a"));
        System.out.println(search("ther"));
    }
}

// Questions 
public class Main {
    public static class node{
        node[] children;
        boolean eow;
        
        node(){
            children = new node[26];
            for(int i=0; i<26; i++){
                children[i] =null;
            }
            eow=false;
        }
    }
    public static node root = new node();
    
    public static void insert(String word){ // 0
        node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) -'a';
            
            if(curr.children[idx]==null){
                curr.children[idx]= new node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow=true;
            }
            curr = curr.children[idx];
        }
        // System.out.println(word+" is inserted");
    }
    public static boolean search(String word){  // 0
        node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            
            if(curr.children[idx]==null){
                return false;
            }
            if(i==word.length()-1 && curr.children[idx].eow==false){
                return false;
            }
            curr=curr.children[idx];
        }
        return true;
    }
    public static boolean wordbreak(String key){  // 1
        if(key.length()==0){
            return true;
        }
        for(int i=1; i<=key.length(); i++){
            String first = key.substring(0, i);
            String second = key.substring(i);
            if(search(first) && wordbreak(second)){
                return true;
            }
        }
        return false;
    }
    public static boolean startswith(String key){
        node curr = root;
        for(int i=0; i<key.length(); i++){
            int idx = key.charAt(i) -'a';
            
            if(curr.children[idx]==null){
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }
    public static int countnode(node root){
        if(root==null){
            return 0;
        }
        int count =0;
        for(int i=0; i<26; i++){
            if(root.children[i]!=null){
                count+=countnode(root.children[i]);
            }
        }
        return count+1;
    }
    public static void main(String[] args){
        String[] words={"the", "a", "there","their","any"};
        for(int i=0; i<words.length; i++){
            insert(words[i]);
        }
        System.out.println(search("a"));
        System.out.println(search("ther"));
        
        // 1
        String[] box ={"i", "like", "samsung", "sam", "ice"};
        String key ="ilikesamsung";
        for(int i=0; i<box.length; i++){
            insert(box[i]);
        }
        System.out.println(wordbreak(key));
        
        // 2
        String[] strings ={"apple", "app", "mango", "man", "woman"};
        for(int i=0; i<strings.length; i++){
            insert(strings[i]);
        }
        System.out.println(startswith("app"));
        System.out.println(startswith("maggie"));
        
        // 3
        String str ="ababa";    `           // it should be executed sepeately
        for(int i=0; i<str.length(); i++){  // then ans is 10
            String suffix=str.substring(i);
            insert(suffix);
        }
        System.out.println(countnode(root));// only non repeated
    }
}

// Longest word
public class Main{
    public static class node{
        node[] children;
        boolean eow;
        
        node(){
            children = new node[26];
            for(int i=0; i<26; i++){
                children[i]=null;
            }
            eow=false;
        }
    }
    public static node root = new node();
    
    public static void insert(String word){
        node curr = root;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i)-'a';
            
            if(curr.children[idx]==null){
                curr.children[idx]=new node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow=true;
            }
            curr=curr.children[idx];
        }
    }
    public static String ans="";
    
    public static void longestword(node root, StringBuilder temp){
        if(root==null){
            return;
        }
        for(int i=0; i<26; i++){
            if(root.children[i]!=null && root.children[i].eow==true){
                temp.append((char) ('a'+i));
                if(temp.length() > ans.length()){
                    ans = temp.toString();
                }
                longestword(root.children[i], temp);
                
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }
    public static void main(String[] args){
        String[] words ={"a", "ap", "app", "appl", "apple", "apple", "apply"};
        for(int i=0; i<words.length; i++){
            insert(words[i]);
        }
        longestword(root, new StringBuilder());
        System.out.println(ans);
    }
}

// 37 : graph
// 1
public class Main {
    public static class edge{
        int src;
        int des;
        
        edge(int s, int d){
            this.src=s;
            this.des=d;
        }
    }
    public static void creategraph(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0,2));
        graph[1].add(new edge(1,2));
        graph[1].add(new edge(1,3));
        graph[2].add(new edge(2,0));
        graph[2].add(new edge(2,1));
        graph[2].add(new edge(2,3));
        graph[3].add(new edge(3,1));
        graph[3].add(new edge(3,2));
    }
    public static void main(String[] args){
        int v=4;
        ArrayList<edge> graph[] = new ArrayList[v];
        creategraph(graph);
        
        for(int i=0; i<graph[2].size(); i++){
            edge e = graph[2].get(i);
            System.out.print(e.des+" ");
        }
    }
}

// 1.2
@SuppressWarnings("unchecked")
public class Main {
    public static class edge{
        int src;
        int des;
        int wgt;
        
        edge(int s, int d, int w){
            this.src=s;
            this.des=d;
            this.wgt=w;
        }
    }
    public static void creategraph(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 2, 2));
        graph[1].add(new edge(1, 2, 10));
        graph[1].add(new edge(1, 3, 0));
        graph[2].add(new edge(2, 0, 2));
        graph[2].add(new edge(2, 1, 10));
        graph[2].add(new edge(2, 3, -1));
        graph[3].add(new edge(3, 1, 0));
        graph[3].add(new edge(3, 2, -1));
    }
    public static void main(String[] args){
        int v=4;
        ArrayList<edge> graph[] = new ArrayList[v];
        creategraph(graph);
        
        for(int i=0; i<graph[2].size(); i++){
            edge e = graph[2].get(i);
            System.out.println(e.des+" , "+e.wgt);
        }
    }
}

// 2 BFS (Breadth First Search)
public class Main {
    public static class edge{
        int src;
        int dst;
        
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void create(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 3));
        
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 4));
        
        graph[3].add(new edge(3, 1));
        graph[3].add(new edge(3, 4));
        graph[3].add(new edge(3, 5));
        
        graph[4].add(new edge(4, 2));
        graph[4].add(new edge(4, 3));
        graph[4].add(new edge(4, 5));
        
        graph[5].add(new edge(5, 3));
        graph[5].add(new edge(5, 4));
        graph[5].add(new edge(5, 6));
        
        graph[6].add(new edge(6, 5));
    }
    public static void bfs(ArrayList<edge>[] graph, int v){
        Queue<Integer> q = new LinkedList<>();
        boolean[] visite = new boolean[v];
        q.add(0);
        
        while(!q.isEmpty()){
            int curr = q.remove();
            if(visite[curr]==false){
                System.out.print(curr+" ");
                visite[curr]=true;
                for(int i=0; i<graph[curr].size(); i++){
                    edge e = graph[curr].get(i);
                    q.add(e.dst);
                }
            }
        }
    }
    public static void main(String[] args){
        int v=8;
        ArrayList<edge> graph[] = new ArrayList[v];
        create(graph);
        bfs(graph, v);
    }
}

// 2.1
public class Main {
    public static class edge{
        int src;
        int dst;
        
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void create(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 3));
        
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 4));
        
        graph[3].add(new edge(3, 1));
        graph[3].add(new edge(3, 4));
        graph[3].add(new edge(3, 5));
        
        graph[4].add(new edge(4, 2));
        graph[4].add(new edge(4, 3));
        graph[4].add(new edge(4, 5));
        
        graph[5].add(new edge(5, 3));
        graph[5].add(new edge(5, 4));
        graph[5].add(new edge(5, 6));
        
        graph[6].add(new edge(6, 5));
    }
    public static void bfs(ArrayList<edge>[] graph, boolean[] visite, int start){
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        
        while(!q.isEmpty()){
            int curr = q.remove();
            if(visite[curr]==false){
                System.out.print(curr+" ");
                visite[curr]=true;
                for(int i=0; i<graph[curr].size(); i++){
                    edge e = graph[curr].get(i);
                    q.add(e.dst);
                }
            }
        }
    }
    public static void main(String[] args){
        int v=8;
        ArrayList<edge> graph[] = new ArrayList[v];
        create(graph);
        
        boolean visite[] = new boolean[v];
        for(int i=0; i<v; i++){
            if(visite[i]==false){
                bfs(graph, visite, i);
            }
        }
    }
}

// DFS (Depth First Search)
public class Main {
    public static class edge{
        int src;
        int dst;
        
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void create(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 3));
        
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 4));
        
        graph[3].add(new edge(3, 1));
        graph[3].add(new edge(3, 4));
        graph[3].add(new edge(3, 5));
        
        graph[4].add(new edge(4, 2));
        graph[4].add(new edge(4, 3));
        graph[4].add(new edge(4, 5));
        
        graph[5].add(new edge(5, 3));
        graph[5].add(new edge(5, 4));
        graph[5].add(new edge(5, 6));
        
        graph[6].add(new edge(6, 5));
    }
    public static void dfs(ArrayList<edge>[] graph, int curr, boolean[] visited){
        System.out.print(curr+" ");
        visited[curr]=true;
        
        for(int i=0; i<graph[curr].size(); i++){
            edge e = graph[curr].get(i);
            if(visited[e.dst]==false){
                dfs(graph, e.dst, visited);
            }
        }
    }
    public static void main(String[] args){
        int v=8;
        ArrayList<edge> graph[] = new ArrayList[v];
        create(graph);
        
        // 1
        boolean[] visited = new boolean[v];
        dfs(graph, 0, visited);
        
        // 2
        // boolean[] visited = new boolean[v];
        // for(int i=0; i<v; i++){
        //     if(visited[i]==false){
        //         dfs(graph, i, visited);
        //     }
        // }
    }
}

// All paths from source to target
public class Main {
    public static class edge{
        int src;
        int dst;
        
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void create(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 3));
        
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 4));
        
        graph[3].add(new edge(3, 1));
        graph[3].add(new edge(3, 4));
        graph[3].add(new edge(3, 5));
        
        graph[4].add(new edge(4, 2));
        graph[4].add(new edge(4, 3));
        graph[4].add(new edge(4, 5));
        
        graph[5].add(new edge(5, 3));
        graph[5].add(new edge(5, 4));
        graph[5].add(new edge(5, 6));
        
        graph[6].add(new edge(6, 5));
    }
    public static void Allpaths(ArrayList<edge>[] graph, boolean[] visited, int curr, int target, String path){
        if(curr==target){
            System.out.println(path);
            return;
        }
        for(int i=0; i<graph[curr].size(); i++){
            edge e = graph[curr].get(i);
            if(!visited[e.dst]){
                visited[e.dst]=true;
                Allpaths(graph, visited, e.dst, target, path + e.dst);
                visited[e.dst]=false;
            }
        }
    }
    public static void main(String[] args){
        int v=7;
        ArrayList<edge>[] graph = new ArrayList[v];
        create(graph);
        
        boolean[] visited = new boolean[v];
        visited[0] = true;
        Allpaths(graph, visited, 0, 5, "0");
    }
}

// Assugnment 1

// Cycle Detection ( Directed Graph)
public class Main{
    public static class edge{
        int src;
        int dst;
        
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void createGraph(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]= new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 2));
        graph[1].add(new edge(1, 0));
        graph[2].add(new edge(2, 3));
        graph[3].add(new edge(3, 0));
    }
    public static boolean iscycle(ArrayList<edge>[] graph, boolean[] visited, boolean[] rec, int cur){
        visited[cur]=true;
        rec[cur]=true;
        
        for(int i=0; i<graph[cur].size(); i++){
            edge e= graph[cur].get(i);
            if(rec[e.dst]){//cycle
                return true;
            }else if(!visited[e.dst]){
                if(iscycle(graph, visited, rec, e.dst)){
                    return true;
                }
            }
        }
        rec[cur]=false;
        return false;
    }
    public static void main(String[] args){
        int v=4;
        
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        
        createGraph(graph);
        System.out.println(iscycle(graph, new boolean[v], new boolean[v], 0));
        
        //2
        boolean[] vis = new boolean[v];
        boolean[] rec = new boolean[v];
        for(int i=0; i<v; i++){
            if(!vis[i]){
                boolean cycle = iscycle(graph, vis, rec, 0);
                if(cycle){
                    System.out.println(cycle);
                    break;
                }
            }
        }
    }
}

// Topological Sorting
public class Main{
    public static class edge{
        int src;
        int dst;
        
        public edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void creategraph(ArrayList<edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[2].add(new edge(2, 3));
        graph[3].add(new edge(3, 1));
        graph[4].add(new edge(4, 1));
        graph[4].add(new edge(4, 0));
        graph[5].add(new edge(5, 2));
        graph[5].add(new edge(5, 0));
    }
    public static void topologyUtil(ArrayList<edge> graph[], boolean[] vis, int cur, Stack<Integer> stack){
        vis[cur]=true;
        
        for(int i=0; i<graph[cur].size(); i++){
            edge e = graph[cur].get(i);
            if(!vis[e.dst]){
                topologyUtil(graph, vis, e.dst, stack);
            }
        }
        stack.push(cur);
    }
    public static void topology(ArrayList<edge> graph[], int v){
        Stack<Integer> s = new Stack<>();
        boolean[] vis = new boolean[v];
        
        for(int i=0; i<v; i++){
            if(!vis[i]){
                topologyUtil(graph, vis, i, s);
            }
        }
        while(!s.isEmpty()){
            System.out.print(s.pop()+" ");
        }
    }
    public static void main(String[] args){
        int v=6;
        @SuppressWarnings("unchecked")
        ArrayList<edge> graph[] = new ArrayList[v];
        creategraph(graph);
        topology(graph, v);
    }
}
// Cycle Detection ( unDirected Graph)
public class main{
    public static class edge{
        int src;
        int dst;
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void creategraph(ArrayList<edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 4));
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 4));
        graph[1].add(new edge(1, 2));
        graph[2].add(new edge(2, 1));
        graph[2].add(new edge(2, 3));
        graph[3].add(new edge(3, 2));
        graph[4].add(new edge(4, 1));
        graph[4].add(new edge(4, 0));
        graph[4].add(new edge(4, 5));
        graph[5].add(new edge(5, 4));
    }
    public static boolean iscycle(ArrayList<edge>[] graph, boolean[] vis, int cur, int parent){
        vis[cur]=true;
        
        for(int i=0; i<graph[cur].size(); i++){
            edge e = graph[cur].get(i);
            
            if(vis[e.dst] && parent!=e.dst){
                return true;
            }else if(!vis[e.dst]){
                if(iscycle(graph, vis, e.dst, parent)){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int v=6;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        creategraph(graph);
        System.out.println(iscycle(graph, new boolean[v], 0, -1));
    }
}

// Dijkstra Algorithm
public class Main {
    public static class edge {
        int src;
        int dst;
        int wht;
        edge(int s, int d, int w){
            this.src=s;
            this.dst=d;
            this.wht=w;
        }
    }
    public static void creategraph(ArrayList<edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1, 2));
        graph[0].add(new edge(0, 2, 4));
        graph[1].add(new edge(1, 2, 1));
        graph[1].add(new edge(1, 3, 7));
        graph[2].add(new edge(2, 4, 3));
        graph[3].add(new edge(3, 5, 1));
        graph[4].add(new edge(4, 3, 2));
        graph[4].add(new edge(4, 5, 5));
    }
    public static class Pair implements Comparable<Pair> {
        int node;
        int dist;
        
        Pair(int n, int d){
            this.node = n;
            this.dist = d;
        }
        
        @Override
        public int compareTo(Pair p2){
            return this.dist-p2.dist;
        }
    }
    public static void dijkstra(ArrayList<edge>[] graph, int v, int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int[] dist = new int[v];
        boolean[] vis = new boolean[v];
        
        for(int i=0; i<v; i++){
            if(i!=src){
                dist[i]= Integer.MAX_VALUE;
            }
        }
        
        pq.add(new Pair(src, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.node]){
                vis[curr.node]=true;
                
                for(int i=0; i<graph[curr.node].size(); i++){
                    edge e = graph[curr.node].get(i);
                    int u = e.src;
                    int dest = e.dst;
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + e.wht < dist[dest]){
                        dist[dest] = dist[u] + e.wht;
                        pq.add(new Pair(dest, dist[dest]));
                    }
                }
            }
        }
        for(int i=0; i<v; i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        int v=6;
        ArrayList<edge>[] graph = new ArrayList[v];
        creategraph(graph);
        dijkstra(graph, v, 0);
    }
}

// Bellman Ford Algorithm
public class Main {
    public static class edge {
        int src;
        int dst;
        int wht;
        
        edge(int s, int d, int w){
            this.src=s;
            this.dst=d;
            this.wht=w;
        }
    }
    public static void creategraph(ArrayList<edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1, 2));
        graph[0].add(new edge(0, 2, 4));
        graph[1].add(new edge(1, 2, -4));
        graph[2].add(new edge(2, 3, 2));
        graph[3].add(new edge(3, 4, 4));
        graph[4].add(new edge(4, 1, -1));
    }
    public static void bellman(ArrayList<edge>[] graph, int src, int V){
        int[] dist = new int[V];
        for(int i=0; i<V; i++){
            if(i!=src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        for(int k=0; k<V-1; k++){//O(V)
        //O(E)
            for(int i=0; i<V; i++){
                for(int j=0; j<graph[i].size(); j++){
                    edge e = graph[i].get(j);
                    int u = e.src;
                    int v = e.dst;
                    if(dist[u]!=Integer.MAX_VALUE && dist[u]+e.wht<dist[v]){
                        dist[v]=dist[u]+e.wht;
                    }
                }
            }
        }
        for(int i=0; i<dist.length; i++){
            System.out.print(dist[i]+" ");
        }
    }
    
    public static void main(String[] args){
        int V=5;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[V];
        creategraph(graph);
        bellman(graph, 0, V);
    }
}

// Prim's Algorithm
public class Main {
    public static class edge{
        int src;
        int dst;
        int wht;
        
        edge(int s, int d, int w){
            this.src=s;
            this.dst=d;
            this.wht=w;
        }
    }
    public static void creategraph(ArrayList<edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1, 10));
        graph[0].add(new edge(0, 2, 15));
        graph[0].add(new edge(0, 3, 30));
        graph[1].add(new edge(1, 0, 10));
        graph[1].add(new edge(1, 3, 40));
        graph[2].add(new edge(2, 0, 15));
        graph[2].add(new edge(2, 3, 50));
        graph[3].add(new edge(3, 0, 30));
        graph[3].add(new edge(3, 1, 40));
        graph[3].add(new edge(3, 2, 50));
    }
    public static class Pair implements Comparable<Pair>{
        int node;
        int cost;
        Pair(int n, int c){
            this.node=n;
            this.cost=c;
        }
        @Override
        public int compareTo(Pair p2){
            return this.cost-p2.cost;
        }
    }
    public static void prim(ArrayList<edge>[] graph, int v){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        boolean[] vis = new boolean[v];
        int mstcost=0;
        pq.add(new Pair(0, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if(!vis[curr.node]){
                vis[curr.node]=true;
                mstcost+=curr.cost;
                
                for(int i=0; i<graph[curr.node].size(); i++){
                    edge e = graph[curr.node].get(i);
                    if(!vis[e.dst]){
                        pq.add(new Pair(e.dst, e.wht));
                    }
                }
            }
        }
        System.out.println(mstcost);
    }
    public static void main(String[] args){
        int v=4;
        @SuppressWarnings("unchecked")
        ArrayList<edge>[] graph = new ArrayList[v];
        creategraph(graph);
        prim(graph, v);
    }
}

// Rajukosa Algorithm
public class Main {
    public static class edge {
        int src;
        int dst;
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void creategraph(ArrayList<edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 2));
        graph[1].add(new edge(1, 0));
        graph[2].add(new edge(2, 1));
        graph[0].add(new edge(0, 3));
        graph[3].add(new edge(3, 4));
    }
    public static void dfs(ArrayList<edge>[] graph, boolean[] vis, int curr){
        vis[curr]=true;
        System.out.print(curr+" ");
        for(int i=0; i<graph[curr].size(); i++){
            edge e = graph[curr].get(i);
            if(!vis[e.dst]){
                dfs(graph, vis, e.dst);
            }
        }
    }
    public static void toposort(ArrayList<edge>[] graph, boolean[] vis, int curr, Stack<Integer> s){
        vis[curr]=true;
        for(int i=0; i<graph[curr].size(); i++){
            edge e = graph[curr].get(i);
            if(!vis[e.dst]){
                toposort(graph, vis, e.dst, s);
            }
        }
        s.add(curr);
    }
    public static void kosaraju(ArrayList<edge>[] graph, int v){
        boolean[] vis = new boolean[v];
        Stack<Integer> s = new Stack<>();
        // step 1
        for(int i=0; i<v; i++){
            if(!vis[i]){
                toposort(graph, vis, i, s);
            }
        }
        // step 2
        ArrayList<edge>[] transpose = new ArrayList[v];
        for(int i=0; i<graph.length; i++){
            vis[i]=false;
            transpose[i] = new ArrayList<edge>();
        }
        for(int i=0; i<graph.length; i++){
            for(int j=0; j<graph[i].size(); j++){
                edge e = graph[i].get(j);
                transpose[e.dst].add(new edge(e.dst, e.src));
            }
        }
        // step 3
        while(!s.isEmpty()){
            int curr = s.pop();
            if(!vis[curr]){
                dfs(transpose, vis, curr);
            }
        }
    }
    public static void main(String[] args){
        int v=5;
        ArrayList<edge>[] graph = new ArrayList[v];
        creategraph(graph);
        kosaraju(graph, v);
    }
}

// Bridge
public class Main {
    public static class edge {
        int src;
        int dst;
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void creategraph(ArrayList<edge> []graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        graph[0].add(new edge(0, 3));
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 2));
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 1));
        graph[3].add(new edge(3, 0));
        graph[3].add(new edge(3, 4));
        graph[3].add(new edge(3, 5));
        graph[4].add(new edge(4, 3));
        graph[4].add(new edge(4, 5));
        graph[5].add(new edge(5, 3));
        graph[5].add(new edge(5, 4));
    }
    public static void dfs(ArrayList<edge> []graph, boolean[] vis, int[] dt, int[] low, int time, int curr, int par){
        vis[curr]=true;
        dt[curr]=low[curr]=++time;
        for(int i=0; i<graph[curr].size(); i++){
            edge e =  graph[curr].get(i);
            if(e.dst==par){
                continue;
            }else if(!vis[e.dst]){
                dfs(graph, vis, dt, low, time, e.dst, curr);
                low[curr] = Math.min(low[curr], low[e.dst]);
                if(low[e.dst] > dt[curr]){
                    System.out.println("The bridge is "+curr+"-----"+e.dst);
                }
            }else{
                low[curr] = Math.min(low[curr], dt[e.dst]);
            }
        }
    }
    public static void bridge(ArrayList<edge> []graph, int v){
        boolean[] vis = new boolean[v];
        int[] dt = new int[v];
        int[] low = new int[v];
        int time=0;
        for(int i=0; i<v; i++){
            if(!vis[i]){
                dfs(graph, vis, dt, low, time, i, -1);
            }
        }
    }
    public static void main(String[] args){
        int v=6;
        ArrayList<edge> []graph = new ArrayList[v];
        creategraph(graph);
        bridge(graph, v);
    }
}

// Tarjan's Algorithm
public class Main {
    public static class edge {
        int src;
        int dst;
        edge(int s, int d){
            this.src=s;
            this.dst=d;
        }
    }
    public static void creategraph(ArrayList<edge> []graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<edge>();
        }
        graph[0].add(new edge(0, 1));
        graph[0].add(new edge(0, 2));
        graph[0].add(new edge(0, 3));
        graph[1].add(new edge(1, 0));
        graph[1].add(new edge(1, 2));
        graph[2].add(new edge(2, 0));
        graph[2].add(new edge(2, 1));
        graph[3].add(new edge(3, 0));
        graph[3].add(new edge(3, 4));
        graph[4].add(new edge(4, 3));
    }
    static int time=0;
    public static void dfs(ArrayList<edge>[] graph, boolean[] vis, boolean[] ap, int[] dt, int[] low, int curr, int par){
        vis[curr]=true;
        dt[curr]=low[curr]=++time;
        int children = 0;
        
        for(int i=0; i<graph[curr].size(); i++){
            edge e = graph[curr].get(i);
            if(par==e.dst)continue;
            else if(vis[e.dst]){
                low[curr] = Math.min(low[curr], dt[e.dst]);
            }else{
                dfs(graph, vis, ap, dt, low, e.dst, curr);
                low[curr] = Math.min(low[curr], low[e.dst]);
                if(dt[curr] <= low[e.dst] && par!=-1){
                    ap[curr]=true;
                }
                children++;
            }
        }
        if(par ==-1 && children>1){
            ap[curr]=true;
        }
    }
    public static void tarzan(ArrayList<edge>[] graph, int v){
        boolean[] vis = new boolean[v];
        boolean[] ap = new boolean[v];
        int[] dt = new int[v];
        int[] low = new int[v];
        for(int i=0; i<v; i++){
            if(!vis[i]){
                dfs(graph, vis, ap ,dt, low, i, -1);
            }
        }
        for(int i=0; i<v; i++){
            if(ap[i]){
                System.out.println("AP : "+i);
            }
        }
    }
    public static void main(String[] args){
        int v=5;
        ArrayList<edge>[] graph = new ArrayList[v];
        creategraph(graph);
        tarzan(graph, v);
    }
}