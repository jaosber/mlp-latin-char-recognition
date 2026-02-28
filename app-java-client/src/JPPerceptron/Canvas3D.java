package JPPerceptron;

import processing.core.*;
import peasy.*; 

/*
import processing.data.*; 
import processing.event.*; 
import processing.opengl.*;

import java.util.HashMap; 
import java.util.ArrayList; 
import java.io.File; 
import java.io.BufferedReader; 
import java.io.PrintWriter; 
import java.io.InputStream; 
import java.io.OutputStream; 
import java.io.IOException; */

public class Canvas3D extends PApplet {
    
    
    PeasyCam cam;
    int WindowColor = color (0,0,0,255);
    int FrameRate = 60;
    PImage imgCat;
    
    public void settings(){
      //1280,720 || 1920,1080 || 1820,920
      
      size (500,500   ,P3D);  
      smooth(8); 
      
    }

    
    public void setup (){
        
      frameRate (FrameRate);
      background (WindowColor);

      colorMode(RGB,255);

      cam = new PeasyCam (this,240);
      cam.lookAt(0,0,0);

      //cam.rotateX(PI/2.0);
      //cam.rotateY(PI/4.0);

      //float cameraZ = ((height/2.0) / tan(PI*60.0/360.0));
      //float k = 38;  perspective(PI/2.0 , 16.0/9.0 , cameraZ/k, cameraZ*k);
      //cam.rotateZ(PI/3.0);

      
      PFont font;
      font = createFont("assets\\fonts\\Inconsolata-Regular.ttf", 32); 
      textFont(font);
      textMode(SHAPE);

      imgCat = loadImage ("assets\\img\\cat2.jpg");

      //Statue.resize( int (Statue.width*0.80) , int (Statue.height*0.80)   ); 
      //try { Statue   = loadImage("Statue_3.jpg");     }catch (Exception e){ Statue = loadImage("Diana.jpg");}
      //Statue.resize( int (Statue.width*0.09) , int (Statue.height*0.09)   ); 


      return;
    }


    public void draw (){

      background (0);


      //Box(0,0,0,  100 , color (0) , 1.0f );

      //grid(40,40,50,50);
      
      drawAxis(100,100,100);

      drawImage(imgCat,0,0);


      cam.beginHUD();
        textSize(20);
        fill(255);
        text(""+nfc(frameRate, 2)+" fps", width - 120 , 30.0f);
      cam.endHUD();

    }
    
    
    public void drawImage (PImage img , float xc , float yc){

      float w = img.width , h = img.height;

      image (img, xc-w/2.0f , yc-h/2.0f);

      return;
    }


    public void Box (float xl , float yl , float zl , float size , int Stroke , float w){

        zl *= -1;

        pushMatrix ();

          noFill();
          fill( color (0xffDED7E0) );
          translate (xl,yl,zl);
          stroke(Stroke);
          strokeWeight(w);

          box (size);

        popMatrix();

      return;
    }//End

    public void Sphere (float xl , float yl , float zl , float radius , int fillColor , int strokeColor , float w){


      zl *= -1;

        pushMatrix ();

          noFill();
          fill( fillColor );
          translate (xl,yl,zl);
          stroke(strokeColor);
          strokeWeight(w);


          sphere(radius*2.0f);

        popMatrix();

      return;
    }
    
    public void drawAxis (float lx , float ly , float lz){
        
        
        strokeWeight(1.0f);
        
        //X axis
        stroke ( color (255,0,0) );
        line(0,0,0 ,lx,0,0);
        
        //Y axis
        stroke ( color (0,255,0) );
        line(0,0,0 ,0,ly,0);
        
        //Z axis
        stroke ( color (0,0,255) );
        line(0,0,0 ,0,0,lz);
        
        return;
    }
    
    public void grid(float x, float y, float Wpix , float Hpix , float wpix , float hpix){

      for (float ih = -Hpix/2 ; ih < Hpix/2 ; ih += hpix ){

         for (float iw = -Wpix/2 ; iw < Wpix/2 ; iw += wpix ){

            noFill();
            stroke (255,255,255,100);
            strokeWeight(1.0f);
            rect (iw+x,ih+y, wpix , hpix );

        }

      }

      return;
    }

    public void grid (float c, float r, float w, float h){

      grid(0,0, w*c,h*r, w,h);

      return;
    }


    public void Rectangle (float xc , float yc , float zc , float b , float h){

        beginShape();

        //TOP-LEFT
        vertex (xc - b/2.0f , yc - h/2.0f , zc);   //vertex (xc + b/2.0 , yc - h/2.0 , zc); 

        //TOP-RIGTH 
        vertex (xc + b/2.0f , yc - h/2.0f , zc);   //vertex (xc + b/2.0 , yc + h/2.0 , zc); 

        //DOWN-RIGTH
        vertex (xc + b/2.0f , yc + h/2.0f , zc);   //vertex (xc + b/2.0 , yc + h/2.0 , zc); 

        //DOWN-LEFT
        vertex (xc - b/2.0f , yc + h/2.0f , zc);   //vertex (xc + b/2.0 , yc - h/2.0 , zc); 

      endShape(CLOSE);

      return;
    }


    public PixelPoint [][] MatrixPixelPoints (PImage img){


      int dimension = img.width * img.height; 
      PixelPoint matrix [][] = new PixelPoint [img.height][img.width] ;

      float r = -img.height/2.0f;
      float c = -img.width/2.0f;

      int r_ = 0;
      int c_ = 0;

      img.loadPixels();

      for (int i = 0; i < dimension; i += 1) { 

        float a = red(img.pixels[i]) + green(img.pixels[i]) + blue(img.pixels[i]) ;

        if ( i % img.width == 0 && i != 0){  r++; c = -img.width/2.0f;  r_++; c_ = 0; }

        //matrix [i] = new PixelPoint ( new PVector (c,r, random (-7,7) ) , img.pixels[i]);

        if ( r_ < matrix.length  && c_ < matrix[0].length ){
          matrix [r_][c_] = new PixelPoint ( new PVector (c,r, a*(20.0f/765.0f) ) , img.pixels[i]);
        }

        c++;
        c_++;

      }//End-For


      return matrix;

    }


    //---------------------------------------------------------------------------------------------------------

    class PixelPoint{
        
        PVector Point;
        int   Color;

        PixelPoint (PVector p , int c){

          Point = p;
          Color = c;

          return;
        }

        PixelPoint (){

          Point = new PVector (0,0,0);
          Color = color (255,255,255,255);

          return;
        }


        public void Draw (){

        stroke (Color);
        point  (Point.x , Point.y , Point.z);

        return;
      }

    }//End-Class
    
 
    
    
    
}//End-Cls



/*

   public static void main(String[] args) {
       
      //String[] appletArgs = new String[] { "EasyTest" };
      //if (args != null){ PApplet.main(concat(appletArgs, args)); }else{ PApplet.main(appletArgs); }
      
      String[] processingArgs = {"Main"};
      Main mySketch = new Main();
      PApplet.runSketch(processingArgs, mySketch);
      
    }//End-Main


*/