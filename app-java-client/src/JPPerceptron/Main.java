package JPPerceptron;

/**
 @author JaimeBV
 */


import processing.core.PApplet;

public class Main {
    
    
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
      
      /*
      String[] processingArgs = {"Canvas3D"};
      Canvas3D canvas3D = new Canvas3D();
      PApplet.runSketch(processingArgs, canvas3D);  */
      
      
      String[] processingArgs = {"Canvas3DMultiView"};
      Canvas2DMultiView canvas2D = new Canvas2DMultiView();
       
      PApplet.runSketch(processingArgs, canvas2D); 
      canvas2D.frame.setTitle("JavaPython Red Neuronal");
      
      
      /*
      String[] processingArgs = {"Canvas2D"};
      Canvas2D canvas2D = new Canvas2D();
      PApplet.runSketch(processingArgs, canvas2D); */
      
      
      
      
      //MainJFrame jframe = new MainJFrame ();
      
      //jframe.add(  );
      
      //jframe.show(true);
      
      
      //canvas2D.cerrarConexion();
      
      
      return;
    }
    

    
    
    
    
}//End-ClsMain



/*
    
 class ProcessingTest extends PApplet{

    public void settings(){
        size(200, 200);
    }

    public void draw(){
        background(0);
        ellipse(mouseX, mouseY, 20, 20);
    }

    public void init(){
        
        
    }
    
}

*/