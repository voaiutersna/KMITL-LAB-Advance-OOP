/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */
import java.io.Serializable;
import java.util.ArrayList;
public class BookCollection implements Serializable {
    public static ArrayList<Book> l = new ArrayList<>();
    
    public static Book getBook(int index){
        if (index >= l.size()){
            System.out.println("Wrong index");
            return null;
        }else{
            return l.get(index);
        }
    }
    
    public static void updateBook(int index,Book b){
        if (index >= l.size()){
            System.out.println("Wrong index");
        }else{
            l.set(index, b);
        }
    }
    
    public static void deleteBook(int index){
        if (index >= l.size()){
            System.out.println("Wrong index");
        }else{
            l.remove(index);
        }
    }
    
    public static boolean checksize(int index){
        if (index > l.size() || index < 0){
            System.out.println("Wrong index");
            return false;
        }else{
            System.out.println("Correct index");
            return true;
        }
    }
    
    
}
