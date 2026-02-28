package JPPerceptron;


import java.util.ArrayList;
import processing.core.*;
import processing.event.*; 
import controlP5.*;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;  
import java.net.*; 
import java.util.logging.Level;
import java.util.logging.Logger;


public class Canvas2D extends PApplet{
    
    int WindowColor = color (0,0,0,255);
    int FrameRate = 60;
    PImage imgCat;
      
    float translateX = 0, translateY = 0;
    float scaleX = 1, scaleY = 1;
    
    
    PGraphics pg;
    ControlP5 cp5;
    
    ArrayList <ArrayList <PixelPoint> > PointsInCanvas = new ArrayList();
    ArrayList <PixelPoint> NewPoints = new ArrayList();
    
    final String Characters = "A Á B C D E É F G H I Í J K L M N Ñ O Ó P Q R S T U Ú Ü V W X Y Z a á b c d e é f g h i í j k l m n ñ o ó p q r s t u ú ü v w x y z 0 1 2 3 4 5 6 7 8 9 ¡ ! ¿ ? * - + / \\ ~ ‘ ’ “ ” , ; . : < > = ° \" \' ^ @ ( ) [ ] { } # $ % &";
    ArrayList <String> DataString = new ArrayList();
   
    
    PImage GlobalImg;
    float GlobalStrokeWeight = 5.0f;
    ControlEvent GlobalControlEventP5;
    
    String Prediccion = "";
    
    public void settings(){
      //1280,720 || 1920,1080 || 1820,920
      
      size (500,500,P2D);  
      smooth(8);
      
    }

 
    public void setup (){
        
        frameRate (FrameRate);
        background (WindowColor);
        colorMode(RGB,255);

        PFont font;
        font = createFont("assets\\fonts\\Inconsolata-Regular.ttf", 32); 
        textFont(font);
        textMode(SHAPE);

        imgCat = loadImage ("assets\\img\\cat2.jpg");
        
        
        for (int i = 0 ; i < Characters.length() ; i++){
    
            char c = ' ';
            //char r [] = new char [1];
            if ( Characters.charAt(i)  != c ){
               DataString.add( ""+Characters.charAt(i) );
            }
    
        }
        
        cp5 = new ControlP5(this);
        cp5.addButton("Calcular")
             .setPosition(10,20)
             .setSize(90,20);

        cp5.addButton("Borrar")
             .setPosition(15+90,20)
             .setSize(90,20);

        cp5.addButton("Reset")
             .setPosition(20+90*2,20)
             .setSize(90,20);
        
        cp5.addButton("Cerrar conexion")
             .setPosition(25+90*3,20)
             .setSize(90,20);

        cp5.addSlider("Grosor")
        .setPosition(10,60)
        .setRange(1,30)
        .setSize(120, 16)
        ;
       
        
       var myTextlabelA = cp5.addTextlabel("LabelPrediccion")
                    .setText("Prediccion: ")
                    .setPosition(20+90*4,20)
                    .setFont(createFont("Georgia",35))
                    ;
        
        
        /*
        try {
            
            iniciarServidor();
            
        } catch (IOException ex) {
            Logger.getLogger(Canvas2D.class.getName()).log(Level.SEVERE, null, ex);
        } catch (InterruptedException ex) {
            Logger.getLogger(Canvas2D.class.getName()).log(Level.SEVERE, null, ex);
        }  */
        

      return;
    }
    
    
    float t = 0.0f;

    public void draw (){

      background (0);
      
      
      pushMatrix ();
      
      
      translate (translateX , translateY);
      scale (scaleX,scaleY);
      
      //grid(40,40,50,50);
      //drawImage(imgCat,0,0);
      
      stroke(255);
      strokeWeight(GlobalStrokeWeight);
      
      for (ArrayList<PixelPoint> p : PointsInCanvas){
          
        for (int i = 0 ; i < p.size()-1 ; i++){

            line ( p.get(i).x , p.get(i).y , p.get(i+1).x , p.get(i+1).y );
          
        }
       
      }
      

      for (int i = 0 ; i < NewPoints.size()-1 ; i++){
            
        line ( NewPoints.get(i).x , NewPoints.get(i).y , NewPoints.get(i+1).x , NewPoints.get(i+1).y );
          
      }
      
      
      //gridColor( 0,0 , 20 , 20 , 10 , 10 , color(128, 159, 176, 150) , 1.0f);
      
      
      popMatrix();
      
      pushMatrix();
      
      /*
      textSize(20);
      fill(255);
      text(""+nfc(frameRate, 2)+" fps", width - 120 , 30.0f);
      
      textSize(12);
      text("Translate: ("+ translateX +","+translateY+")" +" Scale: "+scaleX, width - 240 , 48.0f); */
      
      
      popMatrix();

    }
    
    //--------------- Events -----------------
    
    public void mouseDragged (){
        
        if ( !GlobalControlEventP5.getController().isMouseOver() ){
            
           //GlobalControlEventP5.getController().getName().equals( "Slider" )
           
            if (mouseButton == LEFT){
            
              NewPoints.add( new PixelPoint (mouseX , mouseY)  );
            }
           
        }//End if
        
     
  
        if (mouseButton == RIGHT){
            float dx = mouseX - pmouseX;
            float dy = mouseY - pmouseY;
            translateX += dx;
            translateY += dy;
        }
        
        
        return;
    }
    
    public void mouseReleased(){
        
        PointsInCanvas.add( (ArrayList<PixelPoint>)NewPoints.clone() );
        NewPoints.clear();
    }
    
    public void mouseWheel (MouseEvent event){
        
        float e = event.getCount();
        float factor = 0.1f;
        
        
        if ( e < 0){
           scaleX += factor;
           scaleY += factor;
        }else if ( e > 0){
           scaleX -= factor;
           scaleY -= factor;
        }
        
      return;
    }
    
    public void controlEvent(ControlEvent theEvent) {
        
        GlobalControlEventP5 = theEvent;
        
        if ( theEvent.getController().getName().equals( "Calcular" )  ){
           
            //printPixels( getImageCanvas(28, 28) );
            
            System.out.println("\n");
            //System.out.println( getPixelsString(  getImageCanvas(28, 28)  ) );
            
            //String caracter = getPixelsString( getImageCanvas(28, 28)   );
            //System.out.println(caracter);
            System.out.println("-----------------------------------------------------------------------------------------------------");
            
            Prediccion = enviarDatosString( getPixelsListString( getImageCanvas(28, 28)  ) );
            
            
            try {
                System.out.println("\nMensaje Servidor: "+ DataString.get( Integer.parseInt( Prediccion ) ) );
            }catch (NumberFormatException e){
                
                System.out.println("\nMensaje Servidor: "+ Prediccion );
            }

        }//End if
        
        if ( theEvent.getController().getName().equals( "Borrar" )  ){
           
            PointsInCanvas = new ArrayList();
            NewPoints = new ArrayList();
            
            scaleX = 1; scaleY = 1;
            translateX = 0; translateY = 0;
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Reset" )  ){
           
            scaleX = 1; scaleY = 1;
            translateX = 0; translateY = 0;
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Cerrar conexion" )  ){
            
            
            cerrarConexion();
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Grosor" )  ){
            
            GlobalStrokeWeight = theEvent.getController().getValue();
            
        }//End if
        
        
    }
    
    
    //----------------------------------------
    
    
    public PImage getImageCanvas (){
    
        return this.get();
    }
    
    public PImage getImageCanvas (int resizeW , int resizeH){
        
        PImage img = this.get();
        
        img.resize(resizeW, resizeH);
        
        return img;
    }
    
    public void printPixels (PImage img){
        
        for (int i = 0 ; i < img.pixels.length ; i++){
            
            float c = red(img.pixels[i]);
            
            System.out.print(""+c/255.0f+",");
            
            if (i != 0 && (i+1) % img.width == 0){ System.out.println(""); }
        } 
        
        System.out.println("*******************************************************************");
        
        return;
    }
    
    public String getPixelsString (PImage img){
      
        String str = "";
        
        for (int i = 0 ; i < img.pixels.length ; i++){
            
            float c = red(img.pixels[i]);
            
            if (i+1 >=  img.pixels.length){
                
                if (c == 0.0f){   str += "0";  }else {  str += String.valueOf(c/255.0f) ;  }
                
            }else {
                //str += ""+c/255.0f+",";
                
                if (c == 0.0f){   str += "0"+" ";  }else {  str += c/255.0f+" ";  }
                
                
            }
            

        } 
        
      
      return str;  
    }
    
    public ArrayList <String> getPixelsListString (PImage img){
        
        ArrayList <String> arr = new ArrayList ();
        
        
         for (int i = 0 ; i < img.pixels.length ; i++){
            
            float c = red(img.pixels[i]);
            
            /*
            if (i+1 >=  img.pixels.length){
                
                if (c == 0.0f){   arr.add("0");  }else {  arr.add( String.valueOf(c/255.0f) ); }
                
            }else {
                //str += ""+c/255.0f+",";
                
                if (c == 0.0f){   arr.add("0");  }else {  arr.add( String.valueOf(c/255.0f) ); }
                
                
            } */
            
            arr.add( String.valueOf(c/255.0f) );
            

        } 
        
        return arr;
    }
    
    public ArrayList <Float> getPixelsListFloat (PImage img){
        
        ArrayList <Float> arr = new ArrayList ();
        
        
        for (int i = 0 ; i < img.pixels.length ; i++){
            
            float c = red(img.pixels[i]);
            
            /*
            if (i+1 >=  img.pixels.length){
                
                if (c == 0.0f){   arr.add("0");  }else {  arr.add( String.valueOf(c/255.0f) ); }
                
            }else {
                //str += ""+c/255.0f+",";
                
                if (c == 0.0f){   arr.add("0");  }else {  arr.add( String.valueOf(c/255.0f) ); }
                
                
            } */
            
            arr.add( c/255.0f );
            

        } 
        
        return arr;
    }
    
    public int [] getPixels (PImage img){
        
        int [] pixels = img.pixels;
        
        for (int i = 0 ; i < img.pixels.length ; i++){
            
            
            
            pixels[i] = (int) red(img.pixels[i]);
            

        } 
        
        return pixels ;
    }
    
    public void textCenter(float xc , float yc , String text_){
        
        textAlign(CENTER);
        text(text_,xc,yc);
        
        return;
    }
    
    public void textCenter(float xc , float yc , String text_ , float size){
        
        textAlign(CENTER);
        textSize(size);
        text(text_,xc,yc);
        
        return;
    }
    
    public void drawImage (PImage img , float xc , float yc){

      float w = img.width , h = img.height;
      image (img, xc-w/2.0f , yc-h/2.0f);

      return;
    }
    
    public void grid(float x, float y, float Wpix , float Hpix , float wpix , float hpix){

      for (float ih = -Hpix/2 ; ih < Hpix/2 ; ih += hpix ){

         for (float iw = -Wpix/2 ; iw < Wpix/2 ; iw += wpix ){

             
            rect (iw+x,ih+y, wpix , hpix );

        }

      }

      return;
    }
    
    public void grid (float c, float r, float w, float h){
        
      noFill();
      stroke (255,255,255,100);
      strokeWeight(1.0f);  
      
      grid(0,0, w*c,h*r, w,h);

      return;
    }
    
    public void gridColor (float c, float r, float w, float h, int colorStroke , float weight){
        
      noFill();
      stroke ( colorStroke );
      strokeWeight(weight);  
      
      grid(0,0, w*c,h*r, w,h);

      return;
    }

    public void gridColor (float x , float y , float c, float r, float w, float h, int colorStroke , float weight){
        
      noFill();
      stroke ( colorStroke );
      strokeWeight(weight);  
      
      grid(x,y, w*c,h*r, w,h);

      return;
    }

    
    public void rectangle (float xc , float yc , float zc , float b , float h){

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
    
    
    //--------------- Conexión red neuroanl python --------------- 
    
    public String  enviarString (String mensaje){
          
          
          String msg = "null";
          //String isExit = "exit";
          
          
          try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            System.out.println("Conexión establecida con el servidor.");
            
            
            
             try {
                    dout.writeUTF( mensaje );  
                    System.out.println("Mensaje enviado correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }
            
            
            try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
            }
            
            
            dout.flush();
            dout.close();
            soc.close();
            
            
        }
        catch(IOException e){
            System.out.println("\nError en la conexión con el servidor.");
            e.printStackTrace(); 
        }
        
        
        return msg;
    }
    
    
    public String  enviarDatosString (String mensaje){
          
          
          String msg = "null";
          //String isExit = "exit";
          
          
          try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            System.out.println("Conexión establecida con el servidor.");
            
            for (int i = 0 ; i < mensaje.length() ; i++){
            
                try {
                    dout.writeUTF( String.valueOf(mensaje.charAt(i)) );  
                    System.out.println("Datos enviados correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }

                
                try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
                }
                
            }
            
             try {
                    dout.writeUTF(String.valueOf( "done" ));  
                    System.out.println("Datos enviados correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }
            
            
            try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
            }
            
            
            dout.flush();
            dout.close();
            soc.close();
            
            
        }
        catch(IOException e){
            System.out.println("\nError en la conexión con el servidor.");
            e.printStackTrace(); 
        }
        
        
        return msg;
    }
    
    public String  enviarDatosString (ArrayList <String> datos){
          
          
          String msg = "null";
          //String isExit = "exit";
          
          
          try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            System.out.println("Conexión establecida con el servidor.");
            
            
            for (String text : datos){
                
                /*
                try {
                    dout.writeUTF(text);  
                    System.out.println("Datos enviados correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }
                 
                try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
                } */
                
                dout.writeUTF(text);
                msg =(String)in.readUTF();
                
            }
            
           
            dout.writeUTF("done");
            msg =(String)in.readUTF();
            
            
            dout.flush();
            dout.close();
            soc.close();
            
            
        }
        catch(IOException e){
            System.out.println("\nError en la conexión con el servidor.");
            e.printStackTrace(); 
        }
        
        
        return msg;
    }
    
    public String  enviarDatosFloat (ArrayList <Float> datos){
          
         
        String msg = "null";
        //String isExit = "exit";
          
        
        try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            System.out.println("Conexión establecida con el servidor.");
            
            
            for (Float data : datos){
                
                try {
                    dout.writeFloat (data);
                    System.out.println("Dato: "+data +" Dato enviado correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }
                
                dout.flush();
            }
            
           
            try {
                    dout.writeUTF(String.valueOf( "done" ));  
                    System.out.println("Datos enviados correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
            }
            
            
            try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
            }
            
            
            dout.flush();
            dout.close();
            soc.close();
            
            
        }
        catch(IOException e){
            System.out.println("\nError en la conexión con el servidor.");
            e.printStackTrace(); 
        }
        
        
        return msg;
    }
    
    public String  enviarDatosInt (int [] datos){
        
        String msg = "null";
        //String isExit = "exit";
          
        
        try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            System.out.println("Conexión establecida con el servidor.");
            
            
            for (Integer data : datos){
                
                try {
                    dout.writeUTF(data.toString());
                    System.out.println("Dato: "+data +" Dato enviado correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
                }
                
                dout.flush();
            }
            
           
            try {
                    dout.writeUTF(String.valueOf( "done" ));  
                    System.out.println("Datos enviados correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al enviar los datos. "+ex.getMessage());
            }
            
            
            try {
                    msg =(String)in.readUTF();
                    System.out.println("Datos leidos correctamente. ");
                }catch (IOException ex) {
                    System.out.println("Error al leer los datos. "+ex.getMessage());
            }
            
            
            dout.flush();
            dout.close();
            soc.close();
            
            
        }
        catch(IOException e){
            System.out.println("\nError en la conexión con el servidor.");
            e.printStackTrace(); 
        }
        
        
        return msg;
    
    }
    
    public void cerrarConexion (){
        
        /*
        try {
            enviarString("exit");
            System.out.println("El servidor ha sido cerrado.");
            
        }catch (Exception e){
            
            System.out.println("Error al cerrar servidor, conexión no establecida");
            System.out.println(""+e.getMessage());
        } */
        
        
        String msg = "null";
        //String isExit = "exit";
        
          
        try{    
            
            Socket soc = new Socket("localhost",12345);  
            DataOutputStream dout=new DataOutputStream(soc.getOutputStream()); 
            DataInputStream in = new DataInputStream(soc.getInputStream());
            
            //System.out.println("Conexión establecida con el servidor.");
            
            dout.writeUTF( "exit");  
            msg =(String)in.readUTF();
            
            dout.flush();
            dout.close();
            soc.close();
            
            System.out.println("El servidor ha sido cerrado.");
            
        }
        catch(IOException e){
            System.out.println("Error al cerrar servidor, conexión no establecida");
            System.out.println(""+e.getMessage());
        }
        
        
        
        return;
    }
    
    public void iniciarServidor ()throws IOException, InterruptedException{
        
        
        try {
        ProcessBuilder processBuilder = new ProcessBuilder();
        
        /*
        List<String> listCommands = new ArrayList<>();
        listCommands.add("python");
        listCommands.add("C:\\Users\\JaimeBV\\Desktop\\ConexionRN\\RedNeuronal.py"); */
        processBuilder.command("python","C:\\Users\\JaimeBV\\Desktop\\ConexionRN\\RedNeuronal.py");
        
        Process process = processBuilder.start();
        
        
        //var ret = process.waitFor();
        
        System.out.println("Servidor iniciado, a la espera de conexión con cliente.");
        
        }catch(IOException e){
           
            System.out.println("Error al iniciar el servidor.");
            System.out.println(""+e.getMessage());
            
        }
        
        
        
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
        float x,y,z;
     
        PixelPoint (){

          Point = new PVector (0,0,0);
          Color = color (255,255,255,255);

          return;
        }
        
        PixelPoint (int _color){

          Point = new PVector (0,0,0);
          Color = _color;
          return;
        }
         
        PixelPoint (float x , float y){
          this.x = x;
          this.y = y;
          this.z = 0;
          
          Point = new PVector (x,y,0);
          Color = color (255);
          return;
        }
        
        PixelPoint (float x , float y , float z){
          
          this.x = x;
          this.y = y;
          this.z = z;
          
          Point = new PVector (x,y,z);
          Color = color (255);
          return;
        }
        
        PixelPoint (PVector p){
          
          Point = p;

          return;
        }
        
        PixelPoint (PVector p , int _color){

          Point = p;
          Color = _color;

          return;
        }

        
        public void Draw (){

        stroke (Color);
        point  (Point.x , Point.y , Point.z);

        return;
      }

    }//End-Class
    
 
    
}//End-Class







