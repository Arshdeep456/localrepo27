// import java.util.*;
// public class Arraay{

// public static void main(String arg[]) {
//         Scanner  sc = new Scanner(System.in);
//         int size = sc.nextInt();
//         int marks[]=new int[size];

//         //input
//         for(int i = 0 ; i<size;i++){
//           marks[i] = sc.nextInt();

//         }
//         //search for x value
//         if(marks[]=45)

//         // ouput
//         for(int i=0;i<size;i++){

//             System.out.println(marks[i]);
//         }

//     }}

// import java.util.Scanner;

// class Questions{

// public static void main(String arg[]){
// int number;
// String user;
// int zero=0,poistive=0,negative=0;
// Scanner sc = new Scanner(System.in);
// do{
// user = sc.next();
// if(user.equals("END")){
// break;
// }
// number = Integer.parseInt(user);
// if(number==0){
// zero++;
// }
// else if(number>0){
// poistive++;
// }
// else{
// negative++;
// }

// }while(true);

// System.out.println(zero);
// System.out.println(negative);
// System.out.println(poistive);

// }
// }

// public class reverse{
//     public static void main(String arg[]){
//         StringBuilder sb =  new StringBuilder ("MANMEE");
//         for(int i =0;i<sb.length()/2;i++){
//             int front = i ;
//             int back = sb.length()-1-i;

//             char frontchar = sb.charAt(front);
//             char backchar = sb.charAt(back);

//             sb.setCharAt(front, backchar);
//             sb.setCharAt(back, frontchar);

//     }
//     System.out.println(sb);

// }
// }
//bulle sort
// import java.util.*;

// public class CountBits {
//     public static void printArr(int arr[]){
//         for(int i =0;i<arr.length;i++){
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//        int name[] = {99,49,73,6,2};
//        for(int i = 0 ;i<name.length-1;i++){
//         int smallest = i;
//         for(int j = i+1 ;j<name.length;j++){
//         if(name[smallest]>name[j]){
//          smallest= j;
//         }
//         }
//         int temp = name[smallest];
//         name[smallest]=name[i];
//         name[i]=temp;


//        }
//        printArr(name);


// }
// }

    

// import java.util.*;

// public class CountBits {
//     public static void printNumber(int n , int i ,int sum){
//         if(i==n){
//             sum+=i;
//             System.out.println(sum);
//             return;
//         }
//         sum +=i;
//         printNumber(n,i+1,sum);
//         System.out.println(i);
        
//     }
//     public static void main(String args[]){
//        printNumber(5,1,0);
       
// }
// }

import java.util.*;    
import bank;

class shape{
    public void area(){
   System.out.print("display area");
}
}
class triangle extends shape{
public void area(int h , int l){
    System.out.print(0.5*l*h);
}
}
class circle extends shape{
    public void area(int r)
{
    System.out.println((3)*r*r);
}
}

public class ops{
public static void main(String arg[]){
    circle c1 = new circle();
    c1.area(4);
    triangle t1 = new triangle();
    t1.area(4,5);


}
}