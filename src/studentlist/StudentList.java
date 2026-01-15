/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package studentlist;

/** 
 * @author Sivagama
 */
public class StudentList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       //print 3 student infor name , sid using array
       Student s1 = new Student(); //s1 object name , sid
       s1.setName("peter");
       s1.setSid(1);
       Student s2 = new Student(); //s1 object name , sid
       s2.setName("peterking");
       s2.setSid(2);
       Student s3 = new Student(); //s1 object name , sid
       s3.setName("petercharles");
       s3.setSid(3);
       //s1,s2,s3 are objects save in []
      Student[] list = new Student[3]; //array of object of Student class
      list[0]=s1;
      list[1]=s2;
      //list[2]=s3; //saved objects in array
      for(int i=0;i<list.length;i++)
      {
          System.out.println(list[i].getName()+ " "+ list[i].getSid());
      }
    }

}
