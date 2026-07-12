/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package school;

import javax.print.DocFlavor;

/**
 *
 * @author 2B
 */
public class pass {
    String user;
    String password;
    String name;
    String phone;
    String id;
    String classs;
    String email;
    String admin;
    String adminpass;
     String get()
    {
        String m="";
         m =m+"name "+name+"  "+"id "+id+"  "+"class"+classs+" "+phone+"\n";
        return m;
    }
     public pass()
     {
         admin="admin";
         adminpass="admin";
     }
}
