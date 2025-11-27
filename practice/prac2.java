package practice;

class employee{
    int salary;
    String name;
    public int getsalary(){
        return salary;
    }
    public String getname(){
        return name;
    }
    public void setname(String n){
        name = n;
    }
}
class cellphone{
    public void status(){
        System.out.println("Cell phone is ringing........");
    }
}
class square{
    public void calculation(int n){
        int area= n*n;
        int perimeter=4*n;
        System.out.println("Area of square is "+area);
        System.out.println("perimeter of square is "+perimeter);
    }
}
class rectangle{
    public void rectcal(int len,int width){
        int area = len*width;
        int peritmeter= 2*len*width;
        System.out.println("area is "+ area);
        System.out.println("perimeter is "+ peritmeter);
    }
}
public class prac2 {
    public static void main(String[] args) {
        employee harry = new employee();
        harry.setname("sikandar");
        harry.salary=225;
        System.out.println(harry.getname());
        System.out.println(harry.getsalary());
        cellphone check = new cellphone();
        check.status();
        square cal = new square();
        cal.calculation(5);
        rectangle rect = new rectangle();
        rect.rectcal(4, 5);
    }
    
}
