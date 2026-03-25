/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author puttipong
 */

//test calling self attribute
//java use this for calling self

class Test{
    public String name;
    public void showInfo(){
        System.out.println(this.name);
    }
}

public class OopTest {
    public static void main(String[] args) {
        Test T1 = new Test();
        T1.name = "skibidop";
        T1.showInfo();
    }
}
