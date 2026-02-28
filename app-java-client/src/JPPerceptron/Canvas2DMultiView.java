
package JPPerceptron;


import processing.core.*;
import processing.core.PFont.Glyph;
import processing.event.*; 
import controlP5.*;
import peasy.*; 

import java.io.IOException;
import java.util.ArrayList;
import java.io.*;  
import java.net.*; 

import java.util.Timer;
import java.util.TimerTask;

import com.fathzer.soft.javaluator.DoubleEvaluator; 
import com.fathzer.soft.javaluator.StaticVariableSet;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.MatrixUtils;


public class Canvas2DMultiView extends PApplet{
    
    
    
    int WindowColor = color (0,0,0,255);
    int FrameRate = 120;
    PImage imgCat;
      
    float translateX = 0, translateY = 0;
    float scaleX = 1, scaleY = 1;
    
    
    PGraphics _pg;
    ControlP5 cp5;
    Accordion accordion;
    
    ArrayList <ArrayList <PixelPoint> > PointsInCanvas = new ArrayList();
    ArrayList <PixelPoint> NewPoints = new ArrayList();
    
    final String Characters = "A Á B C D E É F G H I Í J K L M N Ñ O Ó P Q R S T U Ú Ü V W X Y Z a á b c d e é f g h i í j k l m n ñ o ó p q r s t u ú ü v w x y z 0 1 2 3 4 5 6 7 8 9 ¡ ! ¿ ? * - + / \\ ~ ‘ ’ “ ” , ; . : < > = ° \" \' ^ @ ( ) [ ] { } # $ % &";
    ArrayList <String> DataString = new ArrayList();
   
    
    PImage GlobalImg;
    PFont pfont;
    
    float GlobalStrokeWeight = 5.0f;
    ControlEvent GlobalControlEventP5;
    String Prediccion = "";
    
    final int NX = 2;
    final int NY = 1;
    PeasyCam[] cameras = new PeasyCam[NX * NY];
    float drawLimit [];
    
    char Globalchar = 'Á';
    int iGlobal = 0;
    int indexDataString = 0;
    boolean hasChanged = false;
    
    Timer timer;
    TimerTask timertask = new TimerTask (){
    @Override
    public void run (){
        
        int min = 0;  
        int max = 111;        
        indexDataString = (int) (Math.random()*(max-min+1)+min);
        
        hasChanged = true;
    }
    };
    
    DoubleEvaluator eval = new DoubleEvaluator();
    
    
    int mili = 0;

    public void settings(){
      //1280,720 || 1920,1080 || 1820,920
      size (1280,720,P2D);  
      smooth(8);
      
    }

 
    public void setup (){
        
        frameRate (FrameRate);
        background (WindowColor);
        colorMode(RGB,255);
        
        
        for (int i = 0 ; i < Characters.length() ; i++){
    
            char c = ' ';
            //char r [] = new char [1];
            if ( Characters.charAt(i)  != c ){
               DataString.add( ""+Characters.charAt(i) );
            }
    
        }
        
        initFonts();
        initGraphics();
        initGUI();
        
        noFill ();
        stroke (255);
        strokeWeight( 2.0f );
        rect( 250 , 120 , 500 , 500);
        
        drawLimit = new float [4];
        drawLimit[0] = 250;      //x1
        drawLimit[1] = 250 + 500;//x2
        drawLimit[2] = 120;      //y1
        drawLimit[3] = 120 + 500;//y2
        
        
        timer = new Timer();
        timer.schedule(timertask ,0,450);
        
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
    
    
    public void initFonts (){
        
        PFont font;
        font = createFont("assets\\fonts\\latinmodernMath.otf", 360); //latinmodernMath.otf  Inconsolata-Regular.ttf Roboto-Regular.ttf  RobotoMono-Regular.ttf
        textFont(font);
        pfont = font;
        textMode(SHAPE);
        imgCat = loadImage ("assets\\img\\cat2.jpg");
        
        return;
    }
    
    public void initGraphics (){
        
        PGraphics pg_ = createGraphics(420 , 352, P3D);
        cameras[0] = new PeasyCam(this, pg_, 400);
        cameras[0].setViewport(width-420, 0, 420, 352); // this is the key of this whole demo
        
        pg_ = createGraphics(420 , 352, P3D);
        cameras[1] = new PeasyCam(this, pg_, 400);
        cameras[1].setViewport(width-420,352+5, 420, 352); // this is the key of this whole demo
             
        
    
        return;
    }
    
    public void initGUI (){
        
        cp5 = new ControlP5(this);
        //ControlP5 _cp5 = new ControlP5(this);
        
        
        /*
        cp5.addTextfield("textValue")
        .setPosition(20,170)
        .setSize(200,40)
        .setFont(createFont("arial",16))
        .setAutoClear(false)
        .moveTo(g1)
        ; */
        
        /*
        
                //Ingresar texto
        Group g1 = cp5.addGroup("Texto")
                      .setBackgroundColor(color(0, 64))
                      .setBackgroundHeight(150)
                      ;
        
        cp5.addTextfield("default")
        .setPosition(5,5)
        .moveTo(g1)
        .setSize(100,20)
        .setAutoClear(false)
        ;
        
     
       
        cp5.addAccordion("acc")
                 .setPosition(10,120)
                 .setWidth(200)
                 .addItem(g1)
            ; */
        
        //cp5.addAccordion( accordion , "acc");
        
        
       
        
        //accordion.open(0);

        // use Accordion.MULTI to allow multiple group 
        // to be open at a time.
        //accordion.setCollapseMode(Accordion.MULTI);
        
        
        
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
        
        
        
        cp5.addTextfield("Letra")
        .setPosition(10,120)
        .setSize(90,30)
        .setAutoClear(false)
        .setFocus(true)
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 20) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12)   )
        
        ;
        
        /*
        cp5.addTextlabel("label")
           .setText("Matriz de transformación")
           .setPosition(10,180)
           .setColorBackground( 180 )
           .setColorValue( color (255) )
                    
           .setFont(createFont("assets\\fonts\\RobotoMono-Regular.ttf",13))
                    ; */
        
        
        cp5.addSlider("tSlider")
        .setPosition(10,200)
        .setRange(-2*PI,2*PI)
        .setSize(120, 20)
        .setValue(0)
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12)   )
        .set("t")
        ;
        
        cp5.addButton("Play")
             .setPosition(120+30,200)
             .setSize(40,20);
        
        cp5.addTextfield("AnimationVelocity")
        .setPosition(200,200)
        .setSize(40,20)
        .setAutoClear(false)
        .setValue("1.0")
        .getCaptionLabel().set("+-")
        
        ;
        
        /*
        cp5.addButton("AnimationVelocity")
            .setPosition(200,200)
            .setSize(38,16)
            .getCaptionLabel().set("1.0")  
            ;*/
        
        
        cp5.addTextfield("n00")
        .setPosition(10,240)
        .setSize(90,28)
        .setAutoClear(false)
        .setValue("1")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;
        
        cp5.addTextfield("n01")
        .setPosition(120,240)
        .setSize(90,28)
        .setAutoClear(false)
        .setValue("-sin(t)")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;
        
        /*
        cp5.addTextfield("n02")
        .setPosition(150,240)
        .setSize(60,28)
        .setAutoClear(false)
        .setValue("0")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;*/
        
        cp5.addTextfield("n10")
        .setPosition(10,290)
        .setSize(90,28)
        .setAutoClear(false)
        .setValue("0")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;
        
        cp5.addTextfield("n11")
        .setPosition(120,290)
        .setSize(90,28)
        .setAutoClear(false)
        .setValue("1")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;
        
        /*
        cp5.addTextfield("n12")
        .setPosition(150,290)
        .setSize(60,28)
        .setAutoClear(false)
        .setValue("0")
        .setFont(  createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 12) )
        .getCaptionLabel().setFont( createFont( "assets\\fonts\\RobotoMono-Regular.ttf" , 10)   )
        
        ;*/
        
        
        /*
        
        var myTextlabelA = cp5.addTextlabel("LabelPrediccion")
                     .setText("Prediccion: ")
                     .setPosition(20+90*4,20)
                     .setFont(createFont("Georgia",35))
                     ; */
        
        
        
        
        
        return;
    }
    

    
    public void draw (){

        background (0);

         /* // render scene once per camera/viewport
        for(int i = 0; i < cameras.length; i++){
          displaySceneMatrix (cameras[i], i);
        }*/
        
        mili = millis();
         
        for(int i = 0; i < cameras.length; i++){
          int[] viewport =  cameras[i].getViewport();
          image(cameras[i].getCanvas(), viewport[0], viewport[1], viewport[2], viewport[3]);
        }

        pushMatrix ();

        translate (translateX , translateY);
        scale (scaleX,scaleY);
        
        
        
        fill (255);      
        //textCenter (250+250 , 120+250 ,  DataString.get(indexDataString).charAt(0) );
        
       
        
        pushMatrix ();
            
            translate (250+250 , 120+250);
            
            setTransformation ();
            
            //println ( cp5.getController("n00").getStringValue() );
            
            //String expression = "(2^3-1)*sin(pi/4)/ln(pi^2)";
            // Evaluate an expression
            //Double result = evaluator.evaluate(expression);
            
            drawHandWriting();
            
            //textCenter (0,0 ,  Globalchar );
            try{
            textCenter (0,0 ,   cp5.get(Textfield.class,"Letra").getText().charAt(0)  );
            }catch (Exception e) { textCenter (0,0 ,  '?'  );   }
            
        popMatrix ();
        
        
        
        
        /*
        if (hasChanged){

            calculate();
            //print ("Is change...\n");
            
        }hasChanged = false; */
        
        
        
        
        
        //gridColor( 0,0 , 20 , 20 , 10 , 10 , color(128, 159, 176, 150) , 1.0f);
        
        popMatrix();
        
        
        drawGridMatrix( imgToMatrixPixelPoints( getImageCanvas( 250 , 120 , 500, 500 , 28, 28)  )  , color (182, 222, 224)  , cameras[0] ); 
        //drawImage(getImageCanvas(180, 120 , 500, 500 , 28, 28) , 0, 0, cameras[0]);
        
        textCenter(0, 0, Prediccion , cameras[1]);

        noFill ();
        stroke (255);
        strokeWeight( 2.0f );
        rect( 250 , 120 , 500 , 500);
        
        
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
            
            if ( drawLimit[0] <= mouseX  && mouseX <= drawLimit[1] &&  drawLimit[2] <= mouseY  && mouseY <= drawLimit[3]   ){
            
                if (mouseButton == LEFT){

                  NewPoints.add( new PixelPoint (mouseX , mouseY)  );
                  
                }
            
            }
           
        }//End if
        
     
  
        if (mouseButton == RIGHT){
            
            if (  drawLimit[0] <= mouseX  && mouseX <= drawLimit[1] &&  drawLimit[2] <= mouseY  && mouseY <= drawLimit[3]    ){
            
            float dx = mouseX - pmouseX;
            float dy = mouseY - pmouseY;
            translateX += dx;
            translateY += dy;
            

            }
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
        
        
        if ( 120 <= mouseX  && mouseX <= 720 && 120 <= mouseY  && mouseY <= 620   ){
            
            if ( e < 0){
               scaleX += factor;
               scaleY += factor;
            }else if ( e > 0){
               scaleX -= factor;
               scaleY -= factor;
            }
           
        }
        
      return;
    }
    
    public void keyPressed (){
    
        
        try {
            
            /*
            if (keyCode  != SHIFT && keyCode != ENTER  && keyCode != ALT) {
                Globalchar =   key;       
            }*/
            
            Globalchar =  key;    
            
        }catch (Exception e){
            
            Globalchar = ' '; 
        }
        
        //println( ""+keyCode );
        
        return;
    }
  
    public void controlEvent(ControlEvent theEvent) {
        
        GlobalControlEventP5 = theEvent;
        

        if ( theEvent.getController().getName().equals( "Calcular" )  ){
           
            calculate();
            

        }//End if
        
        if ( theEvent.getController().getName().equals( "Borrar" )  ){
           
            PointsInCanvas = new ArrayList();
            NewPoints = new ArrayList();
            
            Prediccion = "";
            
            cp5.get(Textfield.class ,"Letra").setValue(" ");
            
            scaleX = 1; scaleY = 1;
            translateX = 0; translateY = 0;
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Reset" )  ){
           
            scaleX = 1; scaleY = 1;
            translateX = 0; translateY = 0;
            
           
            cp5.get(Textfield.class ,"n00").setValue("1");  cp5.get(Textfield.class ,"n01").setValue("0");
            cp5.get(Textfield.class ,"n10").setValue("0");  cp5.get(Textfield.class ,"n11").setValue("1");
            
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Cerrar conexion" )  ){
            
            
            cerrarConexion();
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Grosor" )  ){
            
            GlobalStrokeWeight = theEvent.getController().getValue();
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Play" )  ){
            
            if ( theEvent.getController().getLabel().equals( "Play" )  ){
                
                theEvent.getController().setLabel("Stop");
                
            }else{
                
                theEvent.getController().setLabel("Play");
                
            }
            
            
            //GlobalStrokeWeight = theEvent.getController().getValue();
            
            
        }//End if
        
        
        
        
    }
  
    
    public void setTransformation (){
        
        try {
        
        setSliderAnimation ();
        float t = cp5.getController("tSlider").getValue();
       
        StaticVariableSet <Double> variables = new StaticVariableSet<>();
        variables.set( "t"  , (double)t );
        
        float _n00 =  eval.evaluate( cp5.get(Textfield.class,"n00").getText() , variables).floatValue();
        float _n01 =  eval.evaluate( cp5.get(Textfield.class,"n01").getText() , variables).floatValue();
        //float _n02 =  eval.evaluate( cp5.get(Textfield.class,"n02").getText() , variables).floatValue();
        
        float _n10 =  eval.evaluate( cp5.get(Textfield.class,"n10").getText() , variables).floatValue();
        float _n11 =  eval.evaluate( cp5.get(Textfield.class,"n11").getText() , variables).floatValue();
        //float _n12 =  eval.evaluate( cp5.get(Textfield.class,"n12").getText() , variables).floatValue();
        
        /*applyMatrix(_n00 , _n01 , _n02, 
                    _n10 , _n11 , _n12); */
        
        applyMatrix(_n00 , _n01 , 0, 
                    _n10 , _n11 , 0);
        
        
        } catch (Exception e){
            
             applyMatrix(1 , 0 , 0, 
                         0 , 1 , 0);
            
        }
        
        return;
    }
    
    float phi = 1;
    public void setSliderAnimation (){
        
        
        if ( "Stop".equals(cp5.get(Button.class ,"Play").getLabel()) ){
            
            
            float theta = cp5.get(Slider.class ,"tSlider").getValue();
            float maxTheta = 2*PI;
            float minTheta = -2*PI;
            
            float mfactor = 1.0f;
            
            try {
                
                mfactor = Float.parseFloat( cp5.get(Textfield.class ,"AnimationVelocity").getText() ) ;
            
            }catch (Exception e) {
                mfactor = 1.0f;
                
            }
            
            if (  minTheta <= theta && theta <= maxTheta  && phi == 1) { theta += 0.05f*mfactor;  if ( theta >  maxTheta )  {theta  = 0.0000001f; phi = -1; theta = maxTheta ; }  }
            if (  minTheta <= theta && theta <= maxTheta  && phi == -1){ theta -= 0.05f*mfactor; if ( theta <  minTheta )  {theta = 0.000001f; phi = 1; theta =  minTheta; } }

            cp5.get(Slider.class ,"tSlider").setValue(theta);
            
        }
        
        
        
        return;
    }
    
    public void calculate (){
        
        //System.out.println("-----------------------------------------------------------------------------------------------------");
            
        Prediccion = enviarDatosString( getPixelsListString( getImageCanvas( 250 , 120  , 500, 500 , 28, 28)  ) );
        
        
        try {
            //System.out.println("\nMensaje Servidor: "+ DataString.get( Integer.parseInt( Prediccion ) ) );
            Prediccion =  DataString.get( Integer.parseInt( Prediccion ) );
                
        }catch (NumberFormatException e){
                
            System.out.println("\nMensaje Servidor: "+ Prediccion );
        }
        
        
        return;
    }
    
    //----------------- TIME ------------------
    
    
    public int _getInteger ( int n , int delete){

      String sn = n+"";
      String newn = "";

      if (n > (Math.pow(10,delete)) ){

         for (int i = 0 ; i < sn.length() && i < (sn.length() - delete) ; i++){
           newn += sn.charAt(i);
         }
         n = Integer.parseInt(newn);

      }


      return n;
    }

    public int getSeconds (){

      //int miliseconds = 0;
      int seconds = 0;  

      //m_ = mili;

      if (mili < 1000){
           seconds = 0;
           //miliseconds = mili;
        }else {
           seconds = _getInteger (mili, 3);
           //miliseconds = mili - seconds*1000;
      }

      //if (seconds == 5 &&  miliseconds >= 245 && miliseconds <= 255){  show = false; }
      //if (m_ == 5772){  show = false; }

      return seconds;
    }

    public int getMiliseconds (){

      int miliseconds = 0;
      int seconds = 0;  

      //m_ = mili;

      if (mili < 1000){
           seconds = 0;
           miliseconds = mili;
        }else {
           seconds = _getInteger (mili, 3);
           miliseconds = mili - seconds*1000;
      }

      //if (seconds == 5 &&  miliseconds >= 245 && miliseconds <= 255){  show = false; }
      //if (m_ == 5772){  show = false; }

      return miliseconds;
    }
    
    
    //----------------------------------------
    
    public void drawHandWriting(){
        
        stroke(255);
        strokeWeight(GlobalStrokeWeight);
        
        for (ArrayList<PixelPoint> p : PointsInCanvas){

          for (int i = 0 ; i < p.size()-1 ; i++){
              
              
            // Create a real matrix with two rows and three columns, using a factory
            // method that selects the implementation class for us.
            double[][] matrixTranslate = { {1.0 , 0.0 , -500.0}, 
                                           {0.0 , 1.0 , -370.0},
                                           {0.0 , 0.0 , 1.0}
                                         };
            RealMatrix m = MatrixUtils.createRealMatrix(matrixTranslate);
            
            double[][] v1_ = {    {p.get(i).x} , 
                                  {p.get(i).y} ,
                                  {   1.0    }
                                };
            
            double[][] v2_ = {  {p.get(i+1).x} , 
                                {p.get(i+1).y} ,
                                {   1.0    }
                             };
            
            RealMatrix v1 = MatrixUtils.createRealMatrix(v1_);
            RealMatrix v2 = MatrixUtils.createRealMatrix(v2_);
            
            RealMatrix r1 = m.multiply(v1);
            RealMatrix r2 = m.multiply(v2);
            
            v1_ = r1.getData();  v2_ = r2.getData();
            line ( (float)v1_[0][0] , (float) v1_[1][0] , (float)v2_[0][0] , (float)v2_[1][0] );
            
            //line ( p.get(i).x , p.get(i).y , p.get(i+1).x , p.get(i+1).y );

          }

        }


        for (int i = 0 ; i < NewPoints.size()-1 ; i++){
            
            // Create a real matrix with two rows and three columns, using a factory
            // method that selects the implementation class for us.
            double[][] matrixTranslate = { {1.0 , 0.0 , -500.0}, 
                                           {0.0 , 1.0 , -370.0},
                                           {0.0 , 0.0 , 1.0}
                                         };
            RealMatrix m = MatrixUtils.createRealMatrix(matrixTranslate);
            
            double[][] v1_ = {    {NewPoints.get(i).x } , 
                                  {NewPoints.get(i).y } ,
                                  {   1.0    }
                                };
            
            double[][] v2_ = {  {NewPoints.get(i+1).x } , 
                                {NewPoints.get(i+1).y } ,
                                {   1.0    }
                             };
            
            RealMatrix v1 = MatrixUtils.createRealMatrix(v1_);
            RealMatrix v2 = MatrixUtils.createRealMatrix(v2_);
            
            RealMatrix r1 = m.multiply(v1);
            RealMatrix r2 = m.multiply(v2);
            
            v1_ = r1.getData();  v2_ = r2.getData();
            line ( (float)v1_[0][0] , (float) v1_[1][0] , (float)v2_[0][0] , (float)v2_[1][0] );
            
            
          //line ( NewPoints.get(i).x , NewPoints.get(i).y , NewPoints.get(i+1).x , NewPoints.get(i+1).y );
          
        }
        
        return;
    }
    
    public PImage getImageCanvas (){
    
        return this.get();
    }
    
    public PImage getImageCanvas (int resizeW , int resizeH){
        
        PImage img = this.get();
        
        img.resize(resizeW, resizeH);
        
        return img;
    }
    
    public PImage getImageCanvas (int x , int y , int w , int h ,  int resizeW , int resizeH){
        
        PImage img = this.get(x, y, w, h);
        img.resize(resizeW, resizeH);
        
        return img;
    }
    
    public void drawImage (PImage img , float xc , float yc){

      float w = img.width , h = img.height;

      image (img, xc-w/2.0f , yc-h/2.0f);

      return;
    }
    
    public void drawImage (PImage img , float xc , float yc , PeasyCam cam){

      float w_ = img.width , h_ = img.height;
      //image (img, xc-w_/2.0f , yc-h_/2.0f);
      
      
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
        
        pg.image (img, xc-w_/2.0f , yc-h_/2.0f);
        
        // screen-aligned 2D HUD
        cam.beginHUD();
        pg.rectMode(CORNER);
        pg.fill(0);
        pg.rect(0, 0, 60, 23);
        pg.fill(255,128,0);
        pg.text("IMG", 10, 15);
        cam.endHUD();

        pg.endDraw();
      

      return;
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
        
        int [] pixels_ = img.pixels;
        
        for (int i = 0 ; i < img.pixels.length ; i++){
            
            
            
            pixels_[i] = (int) red(img.pixels[i]);
            

        } 
        
        return pixels_ ;
    }
    
    
    public void textCenter (float xc , float yc , char t){
        
        try {
            
            Glyph glyph = pfont.getGlyph(t);
            float w = glyph.width;
            float h = glyph.height;
            
            //float x = xc - w/2.0f;
            //float y = yc + h/2.0f;
            
            //PShape pshape = pfont.getShape(t);
            //shape ( pfont.getShape(t) ,xc,yc);
            
            pushStyle();
            
            //textAlign(LEFT);
            //text ( t , xc,yc);
            image(glyph.image  , xc - w/2.0f , yc - h/2.0f);
            
            /*
            noFill ();
            stroke (252, 177, 208);
            strokeWeight(2.0f);
            rect (xc - w/2.0f , yc - h/2.0f, w,h); */
            
            popStyle ();
            
        }catch (Exception e){
            
            text ( t , xc,yc);
        }
        
        
        return;
    }
    
    public void textCenter(float xc , float yc , String text_){
        
        textAlign(CENTER);
        text(text_,xc,yc);
        
        return;
    }
    
    public void textCenter(float xc , float yc , String text_ , PeasyCam cam){
        
        PGraphics pg = cam.getCanvas();

        int[] viewport = cam.getViewport();
        int w_ = viewport[2];
        int h_ = viewport[3];

        pg.beginDraw();
        pg.resetMatrix();

        // modelview - using camera state
        cam.feed();

        // projection - using camera viewport
        pg.perspective(60 * PI/180, w_/(float)h_, 1, 5000);

        // clear background (scissors makes sure we only clear the region we own)
        pg.background(24);
        pg.stroke(0);
        pg.strokeWeight(0.3f);
        
        // scene objects
        
        //pg.textureMode (SHAPE);
        
        pg.textAlign(CENTER);
        pg.textSize(126);
        pg.fill (color (255) );
        pg.text(text_,xc,yc);
        pg.textAlign (LEFT);
        
        
        // screen-aligned 2D HUD
        cam.beginHUD();
        pg.rectMode(CORNER);
        pg.fill(0);
        pg.rect(0, 0, 160, 32);
        pg.fill(165, 230, 208);
        
        pg.textSize(16);
        pg.text("Predicción: "+text_, 10, 22);
        cam.endHUD();
        
        pg.endDraw();
        
    
        
        
        return;
    }
    
    public void textCenter(float xc , float yc , String text_ , float size){
        
        textAlign(CENTER);
        textSize(size);
        text(text_,xc,yc);
        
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
    
    
    public void drawGridMatrix (PixelPoint Matrix[][] , int colorStroke){

      //float W = 784 , H = 784;
      float w = 28  , h = 28;
      float x = 0 , y = 0;  

      for (int r = 0 ; r < Matrix.length ; r++ ){

        for (int c = 0 ; c < Matrix[0].length ; c++){

            fill ( Matrix[r][c].Color   );
            stroke (colorStroke);  strokeWeight(0.4f);

            rect (x,y, w,h);

            x+= w; 

        }

        y+=h;
        x = 0;
      }



      return;
    }
    
    
    public void drawGridMatrix (PixelPoint Matrix[][] , int colorStroke , PeasyCam cam){

     
      
        PGraphics pg = cam.getCanvas();

        int[] viewport = cam.getViewport();
        int w_ = viewport[2];
        int h_ = viewport[3];

        pg.beginDraw();
        pg.resetMatrix();

        // modelview - using camera state
        cam.feed();

        // projection - using camera viewport
        pg.perspective(60 * PI/180, w_/(float)h_, 1, 5000);

        // clear background (scissors makes sure we only clear the region we own)
        pg.background(24);
        pg.stroke(0);
        pg.strokeWeight(0.3f);
        
        // scene objects
        
        //float W = 784 , H = 784;
        float w = 16  , h = 16;
        float x = 0 , y = 0;  
        
        float W = w*Matrix[0].length;
        float H = h*Matrix.length;
        
        /*
        for (int r = 0 ; r < Matrix.length ; r++ ){

          for (int c = 0 ; c < Matrix[0].length ; c++){

              pg.fill ( Matrix[r][c].Color   );
              pg.stroke (colorStroke);  strokeWeight(0.4f);

              pg.rect (x,y, w,h);

              x+= w; 

          }

          y+=h;
          x = 0;
        } */
        
        x = -W/2.0f;
        y = -H/2.0f;
        
        for (int r = 0 ; r < Matrix.length ; r++ ){

          for (int c = 0 ; c < Matrix[0].length ; c++){

              pg.fill ( Matrix[r][c].Color   );
              pg.stroke (colorStroke);  strokeWeight(0.4f);

              pg.rect (x,y, w,h);

              x+= w; 

          }

          y+=h;
          x = -W/2.0f;
        }
        
        
        // screen-aligned 2D HUD
        cam.beginHUD();
        pg.rectMode(CORNER);
        pg.fill(0);
        pg.rect(0, 0, 120, 23);
        pg.fill(222, 47, 143);
        pg.text("Matriz de píxeles ", 10, 15);
        cam.endHUD();
        
        pg.endDraw();
        
        

      return;
    }

    
    public PixelPoint [][] imgToMatrixPixelPoints (PImage img){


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
    
    
    public void drawGridMatrix (PixelPoint Matrix[][] , int colorStroke , float xc , float yc ){
  
        //float W = 784 , H = 784;
        float w = 28  , h = 28;
        float x = 0 , y = 0;  

        for (int r = 0 ; r < Matrix.length ; r++ ){

          for (int c = 0 ; c < Matrix[0].length ; c++){

              fill ( Matrix[r][c].Color   );
              stroke (colorStroke);  strokeWeight(0.4f);

              rect (x+xc,y+yc, w,h);

              x+= w; 

          }

          y+=h;
          x = 0;
        }
  
  
  
  return;
}
    
    public void drawGridMatrix (PixelPoint Matrix[][] , float w , float h){

      //float W = 784 , H = 784;
      float x = 0 , y = 0;  

      for (int r = 0 ; r < Matrix.length ; r++ ){

        for (int c = 0 ; c < Matrix[0].length ; c++){
            
            //red( Matrix[r][c].Color ) , green (Matrix[r][c].Color ) ,  blue (Matrix[r][c].Color ) 
            fill ( color (Matrix[r][c].Color) );
            stroke (color(255));  strokeWeight(0.85f);

            rect (x,y, w,h);

            x+= w; 
        }

        y+=h;
        x = 0;
      }



      return;
    }
    
    public void drawGridMatrix (float x , float y , PixelPoint Matrix[][] , float w , float h){

      //float W = 784 , H = 784;
      
      float x_ = x , y_ = y;
      
      for (int r = 0 ; r < Matrix.length ; r++ ){

        for (int c = 0 ; c < Matrix[0].length ; c++){
            
            //red( Matrix[r][c].Color ) , green (Matrix[r][c].Color ) ,  blue (Matrix[r][c].Color ) 
            fill ( color (Matrix[r][c].Color) );
            stroke (color(131, 150, 143, 150) );  strokeWeight(0.85f);

            rect (x_,y_, w,h);

            x_ += w; 
        }

        y_ += h;
        x_  = x;
      }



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
            
            //System.out.println("Conexión establecida con el servidor.");
            
            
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
