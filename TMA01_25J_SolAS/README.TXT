------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------
PROJECT TITLE:
PURPOSE OF PROJECT:
VERSION or DATE:
HOW TO START THIS PROJECT:
AUTHORS:
USER INSTRUCTIONS:

Complete this README file for own project and delete the advice below, which is to help you get started.

// Notes on this project from the M250 Module Team to help you get started: //

1. This project requires you to use library classes. 

The idea of library classes is described in Chapter 4 of the module. 
Note in particular the discussion in Section 4.4.1.

Remember that to use library classes you have to use import statements at the top of your solution class. 

Java also uses the word "package" to describe how library classes are organised.

The Point and Color classes are part of the java.awt package, which is a standard Java library package.

The OurPolygon class is in the oudraw package. It was written by the M250 module team for this TMA
and is included in your TMA01Download project. 

You will need to add import statements to your solution class to use the Point, Color and OurPolygon classes
as well as any other library classes you need to use.

Import statements can also be used in the Code Pad. See the Software Guide Section 7.5.

2. To learn how to use library classes, you need to read their documentation.

Documentation for standard library classes is available online. Be sure to access the correct version,
for Java 8. If you haven't yet worked through the Software Guide, now would be a good time. Don't miss Section 9.

Documentation for the OurPolygon class is in the TMA01Download project under the oudocs folder. 
Open the index.html file.

Remember that in BlueJ while you are editing a class you can use CTRL+space after an object reference to display 
documentation about methods you can invoke on that object.  See the Software Guide Section 6.2.  

In the HTML documentation you will see some extra methods that OurPolygon "inherits" under the heading 
"Methods inherited from class java.lang.Object". Don't worry about these methods - they are not needed for this TMA.

Static methods (see the provided HTML documentation under "Static Methods") can be called using the name of their
class, e.g. OurPolygon.delay(200); 

3. The concept of a canvas drawing area is described in Chapter Companion 3, Section 3.12.
In this project a canvas is created for you when you make objects of type OurPolygon visible.

You might also need to make the canvas visible.  

4. In this project, colours can be set using java.awt.Color objects such as Color.BLACK, 
or they may be represented as three integer values in the range 0-255, which are components of 
red, green and blue colour (usually referred to as RGB). E.g. new Color(0,0,0) is also a black Color object. 
There is also a Color constructor that takes a single integer as an argument.

It is possible to create transparent colours - see the Color class documentation.

5. A Point has x and y coordinates, which are integers. 

Take care if you are doing arithmetic using integers that you don't discard important decimal places.
One way to ensure floating point arithmetic takes place with some operators is to make one of your operands a double.

E.g.

double dbX = x; // where x is an integer

will allow you to use dbX in place of x and do floating point operations with its value.

Note also that using the Point getter methods getX and getY returns a double value, rather than an int.

You can also use (int) in front of a double type expression to turn it into an integer.

E.g. (try it in BlueJ's Code Pad)

(int) 2.6

6. DON'T try to reinvent code that the module team has provided for you. This will lose you marks.
Use the provided libraries.

7. Stick to techniques in the core part of the module. You should not need to use material taught beyond Chapter 4 
to answer this TMA. Using code that is not core to M250 will lose you marks.