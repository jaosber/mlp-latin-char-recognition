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

public class Canvas3DMultiView extends PApplet {
    
    
    PeasyCam cam;
    int WindowColor = color (0,0,0,255);
    int FrameRate = 60;
    PImage imgCat;
    
    final int NX = 2;
    final int NY = 1;
    PeasyCam[] cameras = new PeasyCam[NX * NY];

    
    
    public void settings(){
      //1280,720 || 1920,1080 || 1820,920
      
      size (1280,720  ,P2D); //...  
      smooth(8); 
      
      //this.surface.setTitle( "JavaPython Red Neuronal" );
      
      
    }

    
    public void setup (){
        
      frameRate (FrameRate);
      background (WindowColor);

      colorMode(RGB,255);

      //cam = new PeasyCam (this,240);
      //cam.lookAt(0,0,0);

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
      
      
        /*
        // create new viewport for each camera
        for(int y = 0; y < NY; y++){
          for(int x = 0; x < NX; x++){
            
            int id = y * NX + x;
            int cx = offx + x * tilex;
            int cy = offy + y * tiley;
            
            PGraphics pg = createGraphics(420 , 352, P3D);
            cameras[id] = new PeasyCam(this, pg, 400);
            cameras[id].setViewport(cx, cy, 420, 352); // this is the key of this whole demo
            
          }
        } */
        
        
        PGraphics pg = createGraphics(420 , 352, P3D);
        cameras[0] = new PeasyCam(this, pg, 400);
        cameras[0].setViewport(width-420, 0, 420, 352); // this is the key of this whole demo
        
        pg = createGraphics(420 , 352, P3D);
        cameras[1] = new PeasyCam(this, pg, 400);
        cameras[1].setViewport(width-420,352+5, 420, 352); // this is the key of this whole demo
            
      
      //Statue.resize( int (Statue.width*0.80) , int (Statue.height*0.80)   ); 
      //try { Statue   = loadImage("Statue_3.jpg");     }catch (Exception e){ Statue = loadImage("Diana.jpg");}
      //Statue.resize( int (Statue.width*0.09) , int (Statue.height*0.09)   ); 
      
      
      return;
    }


    public void draw (){

      background (0);
      
      // render scene once per camera/viewport
      for(int i = 0; i < cameras.length; i++){
        displaySceneMatrix (cameras[i], i);
      }
      
      
      background(0);
      for(int i = 0; i < cameras.length; i++){
        int[] viewport =  cameras[i].getViewport();
        image(cameras[i].getCanvas(), viewport[0], viewport[1], viewport[2], viewport[3]);
      }
      
      //Box(0,0,0,  100 , color (0) , 1.0f );

      //grid(40,40,50,50);
      
      //drawAxis(100,100,100);
      //drawImage(imgCat,0,0);
      
      
      /*
      cam.beginHUD();
        textSize(20);
        fill(255);
        text(""+nfc(frameRate, 2)+" fps", width - 120 , 30.0f);
      cam.endHUD(); */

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
    
    public void displaySceneMatrix (PeasyCam cam, int ID){
        
        
        PGraphics pg = cam.getCanvas();

        int[] viewport = cam.getViewport();
        int w = viewport[2];
        int h = viewport[3];

        pg.beginDraw();
        pg.resetMatrix();

        // modelview - using camera state
        cam.feed();

        // projection - using camera viewport
        pg.perspective(60 * PI/180, w/(float)h, 1, 5000);

        // clear background (scissors makes sure we only clear the region we own)
        pg.background(24);
        pg.stroke(0);
        pg.strokeWeight(0.3f);
        
        // scene objects
        
        float c = 10 , r = 10;
        float w_ = 10 , h_ = 10; 
        
        float x=0, y=0; 
        float Wpix = c*w_ , Hpix = r*h_ , wpix = w_ , hpix = h_;
        
        //0,0, w*c,h*r, w,h
        
        
        for (float ih = -Hpix/2.0f ; ih < Hpix/2.0f ; ih += hpix ){

         for (float iw = -Wpix/2.0f ; iw < Wpix/2.0f ; iw += wpix ){

            pg.noFill();
            pg.stroke (255,255,255,100);
            pg.strokeWeight(1.0f);
            pg.rect (iw+x,ih+y, wpix , hpix );

        }

      }
        
        
        
        // screen-aligned 2D HUD
        cam.beginHUD();
        pg.rectMode(CORNER);
        pg.fill(0);
        pg.rect(0, 0, 60, 23);
        pg.fill(255,128,0);
        pg.text("cam "+ID, 10, 15);
        cam.endHUD();
        
        pg.endDraw();
        
        
        
        
        return;
    }
    
    public void displayScene(PeasyCam cam, int ID){
  
        PGraphics pg = cam.getCanvas();

        int[] viewport = cam.getViewport();
        int w = viewport[2];
        int h = viewport[3];

        pg.beginDraw();
        pg.resetMatrix();

        // modelview - using camera state
        cam.feed();

        // projection - using camera viewport
        pg.perspective(60 * PI/180, w/(float)h, 1, 5000);

        // clear background (scissors makes sure we only clear the region we own)
        pg.background(24);
        pg.stroke(0);
        pg.strokeWeight(0.3f);

        // scene objects
        pg.pushMatrix();
        pg.translate(-100, 0, 0);
        pg.fill(0,96,255);
        pg.box(100);
        pg.popMatrix();
        
        pg.pushMatrix();
        pg.translate(100, 0, 0);
        pg.rotateX(PI/2);
        float c = 255 * ID/(float) (cameras.length-1);
        pg.fill(255, 255-c/2, 255-c);
        pg.sphere(80);
        pg.popMatrix();

        // screen-aligned 2D HUD
        cam.beginHUD();
        pg.rectMode(CORNER);
        pg.fill(0);
        pg.rect(0, 0, 60, 23);
        pg.fill(255,128,0);
        pg.text("cam "+ID, 10, 15);
        cam.endHUD();

        pg.endDraw();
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

