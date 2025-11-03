import java.util.ArrayList;
import java.util.HashMap;

/**
 * Write a description of class variables here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class variables
{
    private String name;
    private int age;
    
    ArrayList<String> words = new ArrayList<String>();
    
    private int year;
    public final double price = 0.0;
    
    HashMap<String, Integer> groupSizes = new HashMap<String, Integer>();
    
    private int pay;
    private double hours;
    private double wage;
    
    /**
     * Constructor for objects of class variables
     */
    public variables()
    {
        
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String newName){
        name = newName;
    }
        
    public HashMap<String, Integer> getGroupSizes(){
        return groupSizes;
    }
    
    public void canRide(int age){
        if(age > 10){
            System.out.println("You can ride :)");
        }else{
            System.out.println("You can't ride here :(");
        }
    }
    
    public double calculatePay(double hours, double wage){
        double pay = hours * wage;
        double netPay = pay * 0.7;
        return netPay;
    }
    
    public void paySalary(){
        double netPay = calculatePay(hours, wage);
        System.out.println(name + " has received " + netPay + " CAD");
    }
    }