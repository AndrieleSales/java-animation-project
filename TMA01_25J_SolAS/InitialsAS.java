import oudraw.OurPolygon;
import java.awt.Color;
import java.util.ArrayList;
import java.awt.Point;

/**
 * This class represents a simple animation of the letter 'A' and 'S'. 
 * The constructor is overloaded so you can choose to create the initials with the colour blue by default and animate it
 * or you can write your name and surname to set your personalized colour and animate it.
 * 
 * @author (Andriele Sales)
 * @version (21/11/2025)
 * 
 * Q1 (b)
 */
public class InitialsAS
{
    //A field that will display the outer polygon letter A. Q1 (d)(i).
    private OurPolygon letterA;
    //A field that will display the inner polygon of the letter A. Q1 (d)(i).
    private OurPolygon innerLetterA;
    //A field that will display the letter S. Q1 (d)(i).
    private OurPolygon letterS;
    //A field that will display the first name used to colour the polygon for the letter A. Q1 (e)(i).
    private String name;
    //A field that will display the last name used to colour the polygon for the letter S. Q1 (e)(i).
    private String lastName;
    //A field that will display the colour being used by the polygon letterA. Q3 (a)
    private Color colorA;
    //A field that will display the colour being used by the polygon letterS. Q3 (a)
    private Color colorS;
    //An ArrayList for storing the points created by the circlePath method. Q3 (a)
    private ArrayList<Point> points;

    /** 
     *Initialises the letter "A" and "S" with the .txt file points coloured blue, 
     * make them visible on canvas and store their colour on colorA and colorS fields.
     * 
     * Q1 (d)(ii)
     */
    public InitialsAS ()
    {
        letterA = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_letter.txt", Color.BLUE);
        innerLetterA = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_inner_letter.txt", Color.WHITE);
        letterS = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/Second_letter.txt", Color.BLUE);
        letterA.makeCanvasVisible();
        letterA.makeVisible();
        innerLetterA.makeVisible();
        letterS.makeVisible();
        colorA= Color.BLUE;
        colorS= Color.BLUE;
    }

    /** 
     * Initialises the letter "A" and "S" with the .txt file points coloured with name and last name Strings,
     * make them visible on canvas and store their colours on colorA and colorS fields.
     * @param aName The name used to create a colour for letter A.
     * @param aLastName The last name used to create a colour for letter S.
     * 
     * Q1 (e)(ii)
     */
    public InitialsAS (String aName, String aLastName)
    {
        name= aName;
        lastName= aLastName;
        int aNameHashCode= aName.hashCode();
        int aLastNameHashCode= aLastName.hashCode();
        letterA = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_letter.txt", new Color(aNameHashCode));
        innerLetterA = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_inner_letter.txt", Color.WHITE);
        letterS = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/Second_letter.txt", new Color(aLastNameHashCode));
        letterA.makeCanvasVisible();
        letterA.makeVisible();
        innerLetterA.makeVisible();
        letterS.makeVisible();
        colorA= letterA.getColor();
        colorS= letterS.getColor();
    }

    /** 
     * Create a new ArrayList to store the circlePath points.
     * The points are clockwise if boolean parameter is true, otherwise is anticlockwise.
     * @param h The centre of the circle (x,y) of the x coordinate.
     * @param k The centre of the circle (x,y) of the y coordinate.
     * @param r The radius of the circle.
     * @param numOfPoints The number of points evenly spaced on the circuference circle.
     * @param clockwise The direction of the points.
     * @return the ArrayList points.
     * 
     * Q2 (a)
     */
    public ArrayList<Point> circlePath(int h, int k, int r, int numOfPoints, boolean clockwise)
    {
        points = new ArrayList<>();
        // A way to ensure floating point arithmetic operations. 
        double pathDistance= 360.0/numOfPoints;

        if (clockwise)
        {
            double alpha= 0;
            while (alpha < 360){
                double cosX= OurPolygon.cosine(alpha);
                double sinY= OurPolygon.sine(alpha);
                double x= (r*cosX)+h;
                double y= (r*sinY)+k;
                Point point= new Point(((int)x), ((int)y));
                points.add(point);
                alpha= alpha + pathDistance;
        }
    }

        
        else{
            double alpha= 360;
            while (alpha > 0){
                double cosX= OurPolygon.cosine(alpha);
                double sinY= OurPolygon.sine(alpha);
                double x= (r*cosX)+h;
                double y= (r*sinY)+k;
                Point point= new Point(((int)x), ((int)y));
                points.add(point);
                alpha= alpha - pathDistance;
            }
        }
        
        return points;
    }

    /**
     *  This method illustrates the circle path points created and prints the points on the terminal for testing
     *  if the parameters where provide on circlePath method, otherwise it prints a message 
     *  telling the user to enter circlePath first.
     *  
     *  Q2(b)
     */
    public void drawCirclePath(){
        if (points == null){
            System.out.println("You need to create a circlePath first");
        }
        else 
        {
            OurPolygon.illustratePath(points, 10, Color.RED, 50);
            OurPolygon circle= new OurPolygon (points, Color.GREEN);
            circle.makeVisible();
            System.out.println("The circle centre is " + circle.centroid() + ". The " + circle.toString()); 
        }
    }

    /** 
     * Animates the initials using private methods defined in this class and, at the same time, using OurPolygon class methods.
     * 
     * Q3 (a)
     */
    public void animate(){
        rotate();
        move();
        changeSize();
        circle();
    }

    /** 
     * A private method used to rotate the initials 14 times.
     * The animation is done by using OurPolygon class methods.
     * After rotation, the polygons are set back to original angles.
     * 
     * Q3 (a)
     */
    private void rotate(){
        int index=0;
        double angleA= 0.0;
        double angleS= 360.0;
        while (index<14){
            innerLetterA.setIsHole(true);
            letterA.rotateAbout(letterA.centroid(), angleA +24 );
            innerLetterA.rotateAbout(letterA.centroid(), angleA +24 );
            letterS.rotateAbout(letterS.centroid(), angleS - 24);
            angleA= angleA + 24 ;
            angleS= angleS -24;
            index++;
            OurPolygon.delay(200);
        }

        //Back to original
        original();
    }

    /** 
     * A private method used to move the letter A horizontally and letter S vertically.
     * The animation is done by using OurPolygon class methods.
     * After move animation, the polygons are set back to original positions.
     *   
     * Q3 (a)
     */
    private void move(){
        int index=0;
        while(index<25){
            innerLetterA.setIsHole(true);
            letterA.moveHorizontalBy(20);
            innerLetterA.moveHorizontalBy(20);
            letterS.moveVerticalBy(20);
            OurPolygon.delay(50);
            index++;
        }

        //Back to original
        original();

    }

    /** 
     * A private method used to grow the letter A and shrink the letter S and then grow the letter S occuppying al the canvas.
     * The animation is done by using OurPolygon class methods.
     * After change size animation, the polygons are set back to original sizes.
     * 
     * Q3 (a)
     */
    private void changeSize(){
        int a= 0;
        int s= 0;
        double sizeA= 0.1;
        double sizeS= 0.2;
        while (a<3){
            letterA.changeSize(1+sizeA, 1+sizeA);
            innerLetterA.changeSize(0.9+sizeA, 0.9+sizeA);
            letterS.changeSize(1-sizeA, 1-sizeA);
            OurPolygon.delay(150);
            sizeA= sizeA+sizeA;
            a++;
        }

        while(s<7){
            letterA.changeSize(1-sizeS, 1-sizeS);
            innerLetterA.changeSize(1-sizeS, 1-sizeS);
            letterS.changeSize(1+sizeS, 1+sizeS);
            OurPolygon.delay(150);
            sizeS= sizeS+sizeS;
            s++;
        }

        //Back to original
        original();
    }

    /** 
     * A private method that creates an imaginary circle, clockwise for the letter A and anticlockwise for the letter S, and makes the letters follow them.
     * The animation is done by using OurPolygon class methods.
     * After each letter's animation, the polygons are set back to original positions.
     * 
     * Q3 (a)
     */
    private void circle(){
        ArrayList<Point> pointsA = circlePath(20,40,100,50,true);
        ArrayList<Point> pointsS = circlePath(280,40,100,50,false);
        for (Point pointA:pointsA){
            innerLetterA.setIsHole(true);
            double x= pointA.getX();
            double y= pointA.getY();
            letterA.moveTo((int)x, (int)y);
            innerLetterA.moveTo((int)x+70, (int)y+30);
            OurPolygon.delay(60);
        }
        original();
        OurPolygon.delay(50);
        for (Point pointS:pointsS){
            double x= pointS.getX();
            double y= pointS.getY();
            letterS.moveTo((int)x, (int)y);
            OurPolygon.delay(60);
        }
        original();
    }

    /**
     * Erases any object from canvas and draws the original polygons again.
     * 
     * Q3 (a)
     */
    private void original(){
        OurPolygon.resetCanvasImage(); 
        letterA = new OurPolygon ("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_letter.txt", colorA);
        innerLetterA = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/First_inner_letter.txt", Color.WHITE);
        letterS = new OurPolygon("D:/M250/TMA01/TMA01Download/TMA01_25J_SolAS/Second_letter.txt", colorS);
        letterA.makeVisible();
        innerLetterA.makeVisible();
        letterS.makeVisible();
    }

}

