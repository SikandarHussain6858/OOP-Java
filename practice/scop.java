package practice;


class Scope{
    private int x = 1;
    public void begin(){
        int x = 5;
        System.out.println("local variable begin is :"+x);
        uselocalvariable();
        usefield();
        uselocalvariable();
        usefield();
        System.out.println("local variable begin is :"+x);  
    }
    public void uselocalvariable(){
        int x = 25;
        System.out.println("local on entering method localvariable is "+ x);
        ++x;
        System.out.println("local before exixting method localvariable is "+ x);
    }
    public void usefield(){
        System.out.println("field on entering method usefield is "+ x);
        x*=10;
        System.out.println("field on before exixting method usefield is "+ x);
        
    }

}

public class scop {
    public static void main(String[] args) {
        
        Scope s = new Scope();
        s.begin();
        }
    }

