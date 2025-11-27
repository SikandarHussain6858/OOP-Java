package lab5;
class DataClass{
    public int month;
    public int date;
    public int year;

public DataClass(int month,int date,int year){
    if (month>0 && month<13) {
        this.month=month;
    }
    if(date>0 && date<32){
    this.date=date;
    }
    this.year=year;
    }
    public int getmonth(){
        return month;
    }
    public void setmonth(int month){
        this.month=month;
    }
    public int getdate(){
        return date;
    }
    public void setdate(int date){
        this.date=date;
    }
    public int getyear(){
        return year;
    }
    public void setyear(int year){
        this.year=year;
    }

    public void displayresult(){
        System.out.println(month+"/"+date+"/"+year);
    }
}
public class task2 {
    public static void main(String[] args) {
        DataClass mydate = new DataClass(12, 24, 2024);
        System.out.println("Initial Date Before update");
        mydate.displayresult();
        System.out.println("Updated date after changes");
        mydate.setdate(25);
        mydate.setmonth(2);
        mydate.setyear(2025);
        mydate.displayresult();
    }
    
}
