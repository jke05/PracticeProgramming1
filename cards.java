
/**
 * Write a description of class cards here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class cards
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class cards
     */
    public cards()
    {

    }
    
    public void checkJoe(){
        for (int i = 0; i < 52; i++){
        if (i == 32){
          System.out.println("An incorrect card was found in " + i);
        }else{
            System.out.println("Card " + i);
        }
       }
    }
}