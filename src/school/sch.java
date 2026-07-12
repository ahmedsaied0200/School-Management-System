/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package school;

/**
 *
 * @author 2B
 */
public class sch {
    String name;
    String id;
    String classs;
    String email;
    String bdate;
    String darabic;
    String denglish;
    String dmath;
    String dhistory;
    public sch()
    {
        name="no name";
        id="00";
        classs="0";
        email="no email";
        bdate="0-0-0";
        darabic="0";
        denglish="0";
        dmath="0";
        dhistory="0";
    }
    String sum()
    {
        double xda=Double.parseDouble(darabic);
        double xde=Double.parseDouble(denglish);
        double xdm=Double.parseDouble(dmath);
        double xdh=Double.parseDouble(dhistory);
        
        double x=xda+xde+xdh+xdm;
        double summ=(x/400)*100;
        String m=String.valueOf(summ);
        return m;
    }
    String passornot()
    {
        double xda=Double.parseDouble(darabic);
        double xde=Double.parseDouble(denglish);
        double xdm=Double.parseDouble(dmath);
        double xdh=Double.parseDouble(dhistory);
        String t;
        if(xda>=50&&xde>=50&&xdh>=50&&xdm>=50)
        {
            t="pass";
        }
        else
        {
             t="faill";
        }
        return  t;
    }
    String get()
    {
        String m="";
         m =m+"name "+name+"  "+"id "+id+"  "+"class "+classs+"\n";
        return m;
    }
}
