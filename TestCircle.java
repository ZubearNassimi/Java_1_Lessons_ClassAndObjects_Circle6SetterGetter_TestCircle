package Lessons.ClassAndObjects.Circle6SetterGetter;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle();
        myCircle.setRadius(5); // calling setter method and setting radius to 5
        System.out.println("Radius of myCircleObject = "+ myCircle.getRadius()); //returns value of radius
        System.out.println(myCircle.toString()+"\n"); // no need to write .toString()

        Circle yourCircle = new Circle();
        System.out.println(yourCircle);
        yourCircle.setRadius(100);
        System.out.println("Radius of yourCircleObject = "+ yourCircle.getRadius());
    }
}
//when creating an object. the default value is 0. with setter getter method you can set values
