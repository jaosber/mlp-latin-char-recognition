package PGenerator;

import processing.core.*; 
import processing.core.PFont.Glyph;
import processing.data.*; 
import processing.event.*; 
import processing.opengl.*; 

import peasy.*;
import controlP5.*;
import java.awt.HeadlessException;

import java.util.HashMap; 
import java.util.ArrayList; 
import java.io.File; 
import java.io.BufferedReader; 
import java.io.PrintWriter; 
import java.io.InputStream; 
import java.io.OutputStream; 
import java.io.IOException; 

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;


public class Generator extends PApplet{

    
    PeasyCam cam;
    ControlP5 cp5;
    PImage imgCat;
    
    int WindowColor = color (0,0,0,255);
    int FrameRate = 60;
    float translateX = 0, translateY = 0;
    float scaleX = 1, scaleY = 1;
   
    
    
    PFont font;
    PImage img_;
    PixelPoint [][] MatrixImage;
    
    final String Characters = "A Á B C D E É F G H I Í J K L M N Ñ O Ó P Q R S T U Ú Ü V W X Y Z a á b c d e é f g h i í j k l m n ñ o ó p q r s t u ú ü v w x y z 0 1 2 3 4 5 6 7 8 9 ¡ ! ¿ ? * - + / \\ ~ ‘ ’ “ ” , ; . : < > = ° \" \' ^ @ ( ) [ ] { } # $ % &";
    ArrayList <String> DataString = new ArrayList();
   
    char Globalchar = 'p';
    
    public void settings(){
      
      //1280,720 || 1920,1080
      //1820,920  1080,720
      //int n = 30;
      size (920,600,P2D);  
      smooth(8); 
    }
    
    
    public void setup (){

      frameRate (FrameRate);
      background (WindowColor);
      colorMode(RGB,255);
      
      font = createFont("assets\\fonts\\latinmodernMath.otf", 164); // Inconsolata-Regular.ttf
      //font = createFont("assets\\fonts\\"+NameFonts[ 1937 ] , 32); //
      textFont(font);
      textAlign(CENTER);
      textMode(SHAPE);

      //imgCat = loadImage ("assets\\img\\cat.jpg");
      //Config lista de caracteres
      
      for (int i = 0 ; i < Characters.length() ; i++){
    
        char c = ' ';
        //char r [] = new char [1];
        if ( Characters.charAt(i)  != c ){
           DataString.add( ""+Characters.charAt(i) );
        }
    
       }
       
      
       cp5 = new ControlP5(this);
       cp5.addButton("Print")
           .setPosition(10,20)
           .setSize(150,30);
       
        
      return;
    }
    

    boolean generate = false;    
    int indexFont = 1;
    
    float t = PI/8.2f;
    
    public void draw (){

      background (0);
      
      /*
      if (generate){  

        generateCSVData ();
        //generateDataSymbols ();
        
      } generate = false; */
      
         
      MatrixImage = getPixelBlockChar(  "latinmodernMath.otf"  , String.valueOf(Globalchar) );
      
      pushMatrix();
      
      translate(translateX , translateY);
      scale(scaleX, scaleY);
      
      
   
      drawGridMatrix( width/2.0f , height/2.0f , MatrixImage , 10 , 10);
      
      //drawText (width/2.0f , height/2.0f , "Count: "+NameFonts.length);
      //drawGridFont( indexFont , 36,36);
      //drawGridFont();
      
      popMatrix();
      
      
      
      pushMatrix ();
       //drawText ( width - 190 , 18 , NameFonts[indexFont]+""+" n: "+indexFont , 20);
       
       textSize(20.0f);
       fill (255);
       text(""+nfc(frameRate, 2)+" fps", width - 90 , 30.0f);
       
      popMatrix();
      
      
    }//End-Draw
    
    
     
    //----------- EVENTS --------------------------------
    
    public void mouseDragged (){
        
        if (mouseButton == RIGHT){
            float dx = mouseX - pmouseX;
            float dy = mouseY - pmouseY;
            translateX += dx;
            translateY += dy;
        }
        
        
        return;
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
    
    public void keyPressed (){
        
        try {
            
            if (keyCode  != SHIFT && keyCode != ENTER  && keyCode != ALT) {
                Globalchar =   String.valueOf(key).charAt(0) ;
            }
            
        }catch (Exception e){
            
        }
        
        if (key == 'a'){
            indexFont -= 1;
            if (indexFont < 0){
               indexFont = 0;
            }
            
        }else if (key == 'd' ) { indexFont += 1;  if (indexFont >= NameFonts.length ){ indexFont = NameFonts.length-1;  }  }
        
        int id = (int)random( 10 ,  800);
        String nameFile = "ImgData"+id;
        //nameFile += ".tif";
        nameFile += ".tif";
        
        if (keyCode == ENTER){  save("assets\\img\\"+nameFile);  System.out.println("La imagen ha sido guardada correctamente"); } 
        
    }
    
    public void controlEvent(ControlEvent theEvent) {
            
        if ( theEvent.getController().getName().equals( "Print" )  ){
           
            printMatrix(MatrixImage);
           
        }//End if
        
    }
        
    
    //---------------------- CSV -------------------------
    
    public void generateCSV (){
  
 
        PImage imgSymbol;

        ArrayList <String [] > arrayListPixels  = new ArrayList();
        ArrayList <String [] > arrayListLabels  = new ArrayList();
        ArrayList <String [] > arrayListLabels2 = new ArrayList();
  
        String [] label = new String [1];
  
        //String [] listPixels = new String [28*28];

        for (int i = 0 ; i <= 2500  ; i++){ //NameFonts.length - 380

          font = createFont("assets\\fonts\\"+NameFonts[i] , 32);  
          textFont(font);


          for (int j = 0 ; j < DataString.size() ; j++){

              String sc = ""+DataString.get(j); 

              background (0);
              BlockText(0,0, sc); 
              imgSymbol = get (0,0,28,28);

              MatrixImage = imgToMatrixPixelPoints(imgSymbol);
              MatrixImage = centerImage( MatrixImage );

              label = new String [1];
              label[0] = "" + sc;

              //label[0] = sc;

              arrayListPixels.add( matrixToString(MatrixImage) );
              arrayListLabels.add( labelToVector( sc , DataString) );

              if (";".equals(label[0])){ label[0] = ".,"; } //59
              arrayListLabels2.add( label );

              background (0);

          }

           println ("Fuentes entrenamiento: "+(i+1)+"/"+2500);

        }

        CSVFile nuevoArchivoDataPixels  = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\X_Train.csv"   , ";" , arrayListPixels );
        CSVFile nuevoArchivoDataLabels  = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Y_Train.csv"   , ";" , arrayListLabels );
        CSVFile nuevoArchivoDataLabels2 = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Y2_Train.csv" , ";" , arrayListLabels2 );

        arrayListPixels  = new ArrayList ();
        arrayListLabels  = new ArrayList ();
        arrayListLabels2 = new ArrayList ();

        label = new String [1];

        //String [] listPixels = new String [28*28];

        for (int i = 2501 ; i < NameFonts.length - 380  ; i++){ //NameFonts.length - 380

          font = createFont("font/"+NameFonts[i] , 32);  
          textFont(font);

          for (int j = 0 ; j < DataString.size() ; j++){

              String sc = ""+DataString.get(j); 

              background (0);
              BlockText(0,0,sc); 
              imgSymbol = get (0,0,28,28);
              
              MatrixImage = imgToMatrixPixelPoints(imgSymbol);
              MatrixImage = centerImage( MatrixImage );

              label = new String [1];
              label[0] = "" + sc;

              //label[0] = sc;

              arrayListPixels.add( matrixToString(MatrixImage) );
              arrayListLabels.add( labelToVector(sc , DataString) );

              if ( ";".equals(label[0]) ){ label[0] = ".,"; }
              arrayListLabels2.add( label );

              background (0);

          }

          println ("Fuentes pruebas: "+(i+1)+"/"+481);

        }

        CSVFile archivo = new CSVFile ();
        
        
        CSVFile nuevoArchivoDataPixels_ = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\X_Test.csv"   , ";" , arrayListPixels );
        CSVFile nuevoArchivoDataLabels_ = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Y_Test.csv"   , ";" , arrayListLabels );
        CSVFile nuevoArchivoDataLabels2_ = new CSVFile( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Y2_Test.csv" , ";" , arrayListLabels2 ); 


        //nuevoArchivoDataLabels.printCSV( arrayListLabels );
  
  
        return;
    }
    
    
    public void generateCSVData (){
        
        
        PImage imgSymbol;

        ArrayList <String [] > arrayListPixels    = new ArrayList();
        ArrayList <String [] > arrayListLabels    = new ArrayList();
        ArrayList <String [] > arrayListCharLabel = new ArrayList();
        
        String [] label = new String [1];
        
        //img_ = getImgCharPixels(  NameFonts[indexFont]  ,  String.valueOf('@') , 36,36,36,36);
        //MatrixImage =  copyPixelInMatrix( getSectionPixels( imgToMatrixPixelPoints(img_) ) , 28,28);
        
        int nTrainData = 2604; //2604
        int nTestData  =  NameFonts.length - nTrainData;
        int nLote = 200;
        
        String path = "C:\\Users\\JaimeBV\\Desktop\\Datos\\";
        String nameTrainData   = "X_Train.csv";
        String nameTrainLabel  = "Y_Train.csv";
        String nameTrainLabel2 = "Y2_Train.csv";
        
        CSVFile fichero = new CSVFile ();
        
        /*
        fichero.createNewCSV(path+nameTrainData);
        fichero.createNewCSV(path+nameTrainLabel);
        fichero.createNewCSV(path+nameTrainLabel2); */
        
        /*
        
        for (int iFont = 2201 ; iFont <  nTrainData ; iFont++){
            
            for (int iChar = 0 ; iChar < DataString.size() ; iChar++){
                
                String sChar = DataString.get(iChar);
                label = new String[1];
                label[0] = setEscapeDataCSV(sChar);
                
                
                imgSymbol = getImgCharPixels(  NameFonts[iFont]  , sChar , 36,36,36,36);
                MatrixImage =  copyPixelInMatrix( getSectionPixels(imgToMatrixPixelPoints(imgSymbol)),  28,28);
                
                arrayListPixels.add( matrixToString(MatrixImage)  );
                arrayListLabels.add( labelToVector( sChar , DataString) );
                arrayListCharLabel.add(label); 
                
            }//End-For2
            
            
            System.out.println("Fuentes de entrenamiento: "+(iFont+1)+"/"+nTrainData);
            
            if ( (iFont != 0 && iFont % nLote == 0 ) || iFont+1 >= nTrainData ){
                
                fichero.appendCSV( path+nameTrainData   , ";" , arrayListPixels);
                fichero.appendCSV( path+nameTrainLabel  , ";" , arrayListLabels);
                fichero.appendCSV( path+nameTrainLabel2 , ";" , arrayListCharLabel);
                
                arrayListPixels.clear();
                arrayListLabels.clear();
                arrayListCharLabel.clear();
                
                //arrayListPixels    = new ArrayList();
                //arrayListLabels    = new ArrayList();
                //arrayListCharLabel = new ArrayList();
                
                System.out.println("------------------------ Lote "+(iFont/nLote) + " Guardado ------------------------");
                
            }
            
        }//End-For1
       
        
        System.out.println("------------------------ Datos de entrenamiento guardado ------------------------");
        
        */
        
        
        String nameTestData   = "X_Test.csv";
        String nameTestLabel  = "Y_Test.csv";
        String nameTestLabel2 = "Y2_Test.csv";
        
        
        fichero.createNewCSV(path+nameTestData);
        fichero.createNewCSV(path+nameTestLabel);
        fichero.createNewCSV(path+nameTestLabel2);
        
       
        arrayListPixels.clear();
        arrayListLabels.clear();
        arrayListCharLabel.clear();
        
        for (int iFont = nTrainData ; iFont < NameFonts.length   ; iFont++){
            
            for (int iChar = 0 ; iChar < DataString.size() ; iChar++){
                
                String sChar = DataString.get(iChar);
                label = new String[1];
                label[0] = setEscapeDataCSV(sChar);
                
                imgSymbol = new PImage();
                imgSymbol = getImgCharPixels(  NameFonts[iFont]  , sChar , 36,36,36,36);
                MatrixImage =  copyPixelInMatrix( getSectionPixels(imgToMatrixPixelPoints(imgSymbol)),  28,28);
                
                arrayListPixels.add( matrixToString(MatrixImage).clone()  );
                arrayListLabels.add( labelToVector( sChar , DataString).clone() );
                arrayListCharLabel.add(label);
                
            }//End-For2
            
            System.out.println("Fuentes de prueba: "+ (iFont-nTrainData) +"/"+nTestData );
            
            if (iFont % nLote == 0 || iFont+1 >= NameFonts.length){
                
                fichero.appendCSV( path+nameTestData   , ";" , arrayListPixels);
                fichero.appendCSV( path+nameTestLabel  , ";" , arrayListLabels);
                fichero.appendCSV( path+nameTestLabel2 , ";" , arrayListCharLabel);
                
                arrayListPixels.clear();
                arrayListLabels.clear();
                arrayListCharLabel.clear();
                
                System.out.println("------------------------ Lote "+(iFont/nLote) + " Guardado ------------------------");
                
            }
            
        }//End-For1
        
        
        System.out.println("------------------------ Datos de prueba guardado ------------------------");
        
        
        
        return;
    }
    
    
    public void generateDataSymbols (){

      ArrayList <String [] >  arrayListLabels  = new ArrayList ();
      String [] array = setEscapeDataCSV(DataString);
      
      arrayListLabels.add (  array  );
      
      CSVFile fichero = new CSVFile ();
      fichero.createNewCSV( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Data.csv"   , ";" , arrayListLabels);
      
      return;
    }
    
    public ArrayList <String> getValidCharacters (String nameFont , ArrayList <String> characters ){
        
        ArrayList <String> validChars = new ArrayList ();
        char c;
        
        try{
            PFont pfont = createFont("assets\\fonts\\"+nameFont,16);
            //textFont(font);
            Glyph glyph;
            
            for (String s : characters){
            
                c = s.charAt(0);
            
                try{
                    glyph = pfont.getGlyph(c);
                    int i = glyph.value;

                    validChars.add( String.valueOf(c) );

                }catch (Exception e){ 
                     validChars.add( "null" );
                }
            
            }//End-For
            
        
        }catch(Exception e){
            
            System.out.println("Error, nombre de la fuente no encontrado.");
            
        }
        
       
        return validChars;
    } 
    
    public ArrayList <String> getValidFontNames ( String [] fontsNames , ArrayList <String> characters ){
        
        ArrayList <String> validFonts = new ArrayList ();

        for (int i = 0 ; i < fontsNames.length ; i++){
            
            
            if (isValidFont( fontsNames[i] , characters) ){
                
                validFonts.add(fontsNames[i]);
                
                System.out.println("valid: "+(i+1)+ "/" + fontsNames.length );
                
            }else {
                
                System.out.println("invalid: "+(i+1)+ "/" + fontsNames.length );
            
            }
            
            
                
        
        }//End-For2
        
        
        return validFonts;
    }
    
    public ArrayList <String> getInvalidFontNames ( String [] fontsNames , ArrayList <String> characters ){
        
        ArrayList <String> invalidFonts = new ArrayList ();

        for (int i = 0 ; i < fontsNames.length ; i++){
            
            
            if ( !isValidFont( fontsNames[i] , characters) ){
                
                invalidFonts.add(fontsNames[i]);
                System.out.println("invalid: "+(i+1)+ "/" + fontsNames.length );
                
            }else {
            
                System.out.println("valid: "+(i+1)+ "/" + fontsNames.length );
                
            }
            
           
            
        }//End-For2
        
        
        
        return invalidFonts;
    }
    
    public boolean isValidFont ( String fontName  ,  ArrayList <String> characters){
        
        char c;
        int i = 0;
        try{
            PFont pfont = createFont("assets\\fonts\\"+fontName,16);
            //textFont(font);
            Glyph glyph;
            
            for (String s : characters){
            
                c = s.charAt(0);
            
                try{
                    glyph = pfont.getGlyph(c);
                    i = glyph.value;
                        
                }catch (Exception e){ 
                     
                    return false;
                }
            
            }//End-For
            
        
        }catch(Exception e){
            
            System.out.println("Error, nombre de la fuente no encontrado.");
            return false;
            
        }
        
        
        
        return true;
    }
    
    
    public String [] setEscapeDataCSV ( ArrayList <String> data){
        
        String [] arr = new String [data.size()];
        
        for (int i = 0 ; i < arr.length ; i++){
            
            switch (data.get(i)){
                
                case "\\" -> arr[i] = "\\\\";
                case ","  -> arr[i] = "\",\"";
                case ";"  -> arr[i] = "\";\"";
                case "\"" -> arr[i] = "\\\"";
                case "\'" -> arr[i] = "\\\'";
                
                default  ->  arr[i] = data.get(i); 
            }
            
        }
         
        return arr;
    }
    
    public String setEscapeDataCSV (String str){
        
        return switch (str) {
            case "\\" -> "\\\\";
            case ","  -> "\",\"";
            case ";"  -> "\";\"";
            case "\"" -> "\\\"";
            case "\'" -> "\\\'";
            default -> str;
        };
        
        
    }
    
    //--------------------- CAPTURE DATA -----------------
    
    public PImage getImgCharPixels (String fontName , String c){
        
        push();
        
        translate (0,0);
        scale(1,1);
        
        font = createFont("assets\\fonts\\"+fontName ,  24 ); //findIdealSize ( fontName , c , 24 , 28,28) 
        textFont(font);
        
        PImage imgChar = new PImage();
        
        background(0);
        fill(255);
        noStroke();
        
        BlockText(0,0, c , 28,28 ); 
        imgChar = get (0,0,28,28);
        
        background(0);
        
        pop();
        
        return imgChar;
    }
    
    public PImage getImgCharPixels (String fontName , String c , int W, int H, int w, int h){
        
        push();
        
        translate (0,0);
        scale(1,1);
        
        font = createFont("assets\\fonts\\"+fontName ,  findIdealSize ( fontName , c , 24 , 28,28)  );
        textFont(font);
        
        PImage imgChar = new PImage();
        
        background(0);
        fill(255);
        noStroke();
        
        BlockText(0,0, c , w,h ); 
        imgChar = get (0,0,W,H);
        
        background(0);
        
        pop();
        
        return imgChar;
    }
    
    public PImage getImageGlyhpChar (String fontName , String c){
         
        try {
            
            font  = createFont("assets\\fonts\\"+fontName , 24);
            Glyph glyph = font.getGlyph( c.charAt(0) );
            
            return glyph.image;
            
        }catch (Exception e){
            
            System.out.println("Error, en la captura de imagen del glifo para: "+c);
        }
        
        return null;
    }
    
    public PixelPoint[][] getMatrixGlyph (String fontName , String c){
        
        try {
            
            font  = createFont("assets\\fonts\\"+fontName , 24);
            Glyph glyph = font.getGlyph( c.charAt(0) );
            
            return imgToMatrixPixelPoints(glyph.image);
            
        }catch (Exception e){
            
            System.out.println("Error, en la captura de imagen del glifo para: "+c);
        }
        
        
        
        return null;
    }
    
    public float findIdealSize (String fontName , String c , float defaultSize , float wMax , float hMax ){
        
        wMax -= 5.0f;
        hMax -= 5.0f;
        
        PFont pfont  = createFont("assets\\fonts\\"+fontName , defaultSize );
        Glyph glyph = pfont.getGlyph( c.charAt(0) );
        
        if ( (float)glyph.image.width < wMax && (float)glyph.image.height < hMax  ){
            
                return defaultSize;
        }
        
        
        float random_ = (float) (Math.random() * (defaultSize  - (defaultSize/2.5) + 1) + (defaultSize/2.5));
        
        pfont  = createFont("assets\\fonts\\"+fontName , random_ );
        glyph = pfont.getGlyph( c.charAt(0) );
        
        if ( (float)glyph.image.width < wMax && (float)glyph.image.height < hMax  ){
            
                return random_;
        }
        
        float i = 0;
        
        for (i = defaultSize  ; i >= defaultSize/3.0f ; i -= 0.65f ){
            
            if ( (float)glyph.image.width < wMax && (float)glyph.image.height < hMax  ){
            
                return i;
            }
            
            pfont  = createFont("assets\\fonts\\"+fontName , i);
            glyph = pfont.getGlyph( c.charAt(0) );
        }
        
        return i;
    }
    
    
    //----------------------------------------------------
    
    public void drawImage (PImage img , float xc , float yc){

      float w = img.width , h = img.height;

      image (img, xc-w/2.0f , yc-h/2.0f);

      return;
    }
    
    public void drawText (float x , float y , String text){
  
        font = createFont ("assets\\fonts\\Inconsolata-Regular.ttf",32); //Inconsolata-Regular.ttf Inconsolata-Regular.ttf
        textFont(font);
        textAlign(CENTER);
        fill(255);
        noStroke();
        text (text,x,y);
        
        textAlign(LEFT);
        
        return;
    }
    
    public void drawText (float x , float y , String text , float size){
  
        font = createFont ("assets\\fonts\\Inconsolata-Regular.ttf",size); //Inconsolata-Regular.ttf Inconsolata-Regular.ttf
        textFont(font);
        textAlign(CENTER);
        fill(255);
        noStroke();
        text (text,x,y);
        
        textAlign(LEFT);
        
        return;
    }
   
    public void drawDefaultText (float x , float y , String text , float size){
        
        PFont pfont = new PFont();
        
        
        
        textSize(size);
        textAlign(CENTER);
        fill(255);
        noStroke();
        text (text,x,y);
        
        textAlign(LEFT);
        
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

    public void grid(float x, float y, float Wpix , float Hpix , float wpix , float hpix){

      for (float ih = -Hpix/2 ; ih < Hpix/2 ; ih += hpix ){

         for (float iw = -Wpix/2 ; iw < Wpix/2 ; iw += wpix ){

            noFill();
            stroke (255,255,255,255);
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
    
    public void rectangle (float xc , float yc , float w , float h){
        
        rect (xc - w/2.0f,yc - h/2.0f, w,h) ;
        
        return;
    }
    
    public void drawGrid (ArrayList <String> arr){
        
        int len = arr.size();
        int C  = (int)sqrt(len)+2;
        int R  = C+2;
        
        int w  = 32;
        int h  = 32;
        
        int i = 0;
        
        for (float ih = -R*h/2.0f ; ih < R*h/2.0f ; ih += h ){
            
            for (float iw = -C*w/2.0f ; iw < C*w/2.0f ; iw += w ){
                
                if ( i < arr.size() ){
                    
                    if ( arr.get(i).equals( "null" ) ){
                        
                         rectBlockText(iw , ih , "�" );
                        
                    }else {  rectBlockText(iw , ih , arr.get(i) );  }
                    
                }else { break; }
                
                i++;
            
            }
            
        }
        
        
        return;
    }
    
    public int  getPosElement (String [] arr , String target){
        
        for (int i = 0 ; i < arr.length ; i++){
            
            if (arr[i].equals( target ) ){ return i; }
        
        }
        
        
        return -1;
    }
    
    public void drawGridFont (){
  
        int i = 0;
        float y_ = 0.0f;
        float _y = 0.0f;
        float x_ = 0.0f;
        float _x = 0.0f;

        for (int j = 35 ; j < 46  ; j++){ //NameFonts.length
            
            //getPosElement(NameFonts , "NanumPenScript-Regular.ttf" )
            font = createFont("assets\\fonts\\"+NameFonts[ j ] , 24); //
            textFont(font);
            //textMode(MODEL);

            for (float y = y_ ; y <= y_ + 28*(12) ; y += 28.0 + 3.0 ){  
               for (float x = x_ ; x <= x_ + 28*(48) ; x += 28.0 + 3.0 ){ 

                 if ( i < DataString.size() ){ String sdt = DataString.get(i);  rectBlockText (x , y , sdt);  _y = y; _x = x; }
                 i++;
                 x_ = 0.0f;
               }
               //y_ = 0.0;
             }

             x_ = _x + 28.0f + 3.0f ;
             y_ = _y;
             i = 0;

        }
  
  
  return;
}
    
    public void drawGridFont (int indexFontsNames){
  
        int i = 0;
        float y_ = 0.0f;
        float _y = 0.0f;
        float x_ = 0.0f;
        float _x = 0.0f;
        
        //getPosElement(NameFonts , "NanumPenScript-Regular.ttf" )
        
        for (int j = 0 ; j < 1   ; j++){ //NameFonts.length

            font = createFont("assets\\fonts\\"+NameFonts[ indexFontsNames ] , 24); //
            textFont(font);
            //textMode(MODEL);

            for (float y = y_ ; y <= y_ + 28*(12) ; y += 28.0 + 3.0 ){  
               for (float x = x_ ; x <= x_ + 28*(12) ; x += 28.0 + 3.0 ){ 

                 if ( i < DataString.size() ){ String sdt = DataString.get(i);  rectBlockText (x , y , sdt,28,28);  _y = y; _x = x; }
                 i++;
                 x_ = 0.0f;
               }
               //y_ = 0.0;
             }

             x_ = _x + 28.0f + 3.0f ;
             y_ = _y;
             i = 0;

        }
  
  
  return;
}

    public void drawGridFont (int index , int w , int h){
  
        int i = 0;
        float y_ = 0.0f;
        float _y = 0.0f;
        float x_ = 0.0f;
        float _x = 0.0f;
        
        //getPosElement(NameFonts , "NanumPenScript-Regular.ttf" )
        
        for (int j = 0 ; j < 1   ; j++){ //NameFonts.length

            font = createFont("assets\\fonts\\"+NameFonts[ index ] , 24); //
            textFont(font);
            //textMode(MODEL);

            for (float y = y_ ; y <= y_ + h*(12) ; y += h + 3.0 ){  
               for (float x = x_ ; x <= x_ + w*(12) ; x += w + 3.0 ){ 

                 if ( i < DataString.size() ){ String sdt = DataString.get(i);  rectBlockText (x , y , sdt , w , h);  _y = y; _x = x; }
                 i++;
                 x_ = 0.0f;
               }
               //y_ = 0.0;
             }

             x_ = _x + 28.0f + 3.0f ;
             y_ = _y;
             i = 0;

        }
  
  
  return;
}
    
    public void drawGridFont (String fontName , int w , int h){
  
        int i = 0;
        float y_ = 0.0f;
        float _y = 0.0f;
        float x_ = 0.0f;
        float _x = 0.0f;
        
        //getPosElement(NameFonts , "NanumPenScript-Regular.ttf" )
        
        for (int j = 0 ; j < 1   ; j++){ //NameFonts.length

            font = createFont("assets\\fonts\\"+fontName, 24); //
            textFont(font);
            //textMode(MODEL);

            for (float y = y_ ; y <= y_ + h*(12) ; y += h + 3.0 ){  
               for (float x = x_ ; x <= x_ + w*(12) ; x += w + 3.0 ){ 

                 if ( i < DataString.size() ){ String sdt = DataString.get(i);  rectBlockText (x , y , sdt , w , h);  _y = y; _x = x; }
                 i++;
                 x_ = 0.0f;
               }
               //y_ = 0.0;
             }

             x_ = _x + 28.0f + 3.0f ;
             y_ = _y;
             i = 0;

        }
  
  
  return;
}
    
    
    
    
    public String[] arrayListToVector (ArrayList <String> arr){

      String [] s_ = new String [arr.size()];

      for ( int i = 0 ; i < arr.size() ; i++){

         s_[i] = arr.get(i);

      }

      return s_;
    }

    public String [] matrixToString ( PixelPoint matrix [][] ){

      String [] vectorString = new String [matrix.length * matrix[0].length ];

      int i = 0;

      for (int r = 0 ; r < matrix.length ; r++){

        for (int c = 0 ; c < matrix[0].length ; c++){

           if ( i < vectorString.length ){

              vectorString [i] = ""+red(matrix[r][c].Color);

           }

           i++;
        }

      }


      return vectorString;
    }
    
    public String [] labelToVector (String label_){

      String [] vector = new String [DataString.size()];

      for ( int i = 0 ; i < DataString.size() ; i++){

         if (label_.equals(DataString.get(i))){
            vector [i] = "1";
         }else { vector [i] = "0"; }

      }


      return vector;
    }
    
    public String [] labelToVector (String _label , ArrayList <String> data){

      String [] vector = new String [data.size()];

      for ( int i = 0 ; i < data.size() ; i++){

         if ( _label.equals(data.get(i)) ){
            vector [i] = "1";
         }else { vector [i] = "0"; }

      }

      return vector;
    }
    
    
    public void BlockText (float x , float y , String c){

        //Dibuja Texto
        textSize(23.0f);
        fill(255,255,255,255);
        float w = textWidth (c);
        //float h = textAscent();
        float xt = 14.0f - w/2.0f + x; 
        float yt = 21.8f          + y;
        text ( c , xt , yt );

      return;
    }
    
    public void BlockChar (float x , float y , char c , int w_ , float h_){
        
        //Dibuja Texto
        //textSize(23.0f);
        fill(255,255,255,255);
        textAlign(LEFT);
        //float w = textWidth (c);
        //float h = textAscent();
        
        Glyph glyph = font.getGlyph( c );
        
        float w = glyph.image.width;
        float h = glyph.image.height;
        
        float xc = x + w_/2.0f;
        float yc = y + h_/2.0f;
        
        float xt =  xc - w/2.0f;
        float yt =  yc + h/2.0f;  
        text (c , xt , yt );
        
        return;
    }
    
    public void BlockText (float x , float y , String c , int w_ , float h_){
        
        //Dibuja Texto
        //textSize(23.0f);
        fill(255,255,255,255);
        textAlign(LEFT);
        //float w = textWidth (c);
        //float h = textAscent();
        
        Glyph glyph = font.getGlyph( c.charAt(0) );
        
        float w = glyph.image.width;
        float h = glyph.image.height;
        
        float xc = x + w_/2.0f;
        float yc = y + h_/2.0f;
        
        float xt =  xc - w/2.0f; //xc - w/2.0f
        float yt =  yc + h/2.0f;  
        text (c , xt , yt );
        
        return;
    }
    
    
    public void rectBlockText (float x , float y , String c){
    
        //Dibuja Rectangulo
        fill (0); //#023146
        stroke (255); strokeWeight(0.56f);
        rect (x, y , 28 , 28 );

        //Dibuja Texto
        textSize(23.0f);
        fill(255,255,255,255);
        float w = textWidth (c);
        //float h = textAscent();
        float xt = 14.0f - w/2.0f + x; 
        float yt = 21.8f          + y;
        text ( c , xt , yt );
        
      return;
    }
    
    public void rectBlockText (float x , float y , String c , int w_ , int h_){
        
        /*
        //Dibuja Rectangulo
        fill (0); //#023146
        stroke (255); strokeWeight(0.56f);
        rect (x, y , w_ , h_ );

        //Dibuja Texto
        textSize(23.0f);
        fill(255,255,255,255);
        float w = textWidth (c);
        float h = textAscent();
        float xt = w_/2.0f - w/2.0f + x; 
        float yt = (21.8f*h_)/28.0f + y; //(21.8f*h_)/28.0f
        text ( c , xt , yt ); */
        
        
         //Dibuja Rectangulo
        fill (0); //#023146
        stroke (255); strokeWeight(0.56f);
        rect (x, y , w_ , h_ );
            
        //Dibuja Texto
        //textSize(23.0f);
        fill(255,255,255,255);
        textAlign(LEFT);
        //float w = textWidth (c);
        //float h = textAscent();
        
        Glyph glyph = font.getGlyph( c.charAt(0) );
        
        float w = glyph.image.width;
        float h = glyph.image.height;
        
        float xc = x + w_/2.0f;
        float yc = y + h_/2.0f;
        
        float xt =  xc - w/2.0f;  // xc1 = x + w/2.0f
        float yt =  yc + h/2.0f;  // yc1 = y - h/2.0f
        text (c , xt , yt  );
        
        /*
        stroke(222, 181, 232);
        strokeWeight(1.5f);
        point (xc,yc);
        
        noFill();
        stroke(212, 140, 177);
        strokeWeight(0.5f);
        rectangle (xc,yc, w,h); */
        
      return;
    }
    
    public void rectBlockChar (float x , float y , char c , int w_ , int h_){
    
        //Dibuja Rectangulo
        fill (0); //#023146
        stroke (255); strokeWeight(0.56f);
        rect (x, y , w_ , h_ );
            
        //Dibuja Texto
        //textSize(23.0f);
        fill(255,255,255,255);
        textAlign(LEFT);
        //float w = textWidth (c);
        //float h = textAscent();
        
        Glyph glyph = font.getGlyph( c );
        
        float w = glyph.image.width;
        float h = glyph.image.height;
        
        float xc = x + w_/2.0f;
        float yc = y + h_/2.0f;
        
        float xt =  xc - w/2.0f;  // xc1 = x + w/2.0f
        float yt =  yc + h/2.0f;  // yc1 = y - h/2.0f
        text (c , xt , yt );
        
        /*
        stroke(222, 181, 232);
        strokeWeight(1.5f);
        point (xc,yc);
        
        noFill();
        stroke(212, 140, 177);
        strokeWeight(0.5f);
        rectangle (xc,yc, w,h); */
        
        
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
    
    
    public PixelPoint [][] centerImage (PixelPoint [][] matrix){
  
        PixelPoint M [][] = new PixelPoint [matrix.length ][matrix[0].length];
        PixelPoint N [][];

        int w_l = 255;
        int h_l = 255;

        int w_t = 0;
        int h_t = 0;

        float Color = 0;

        //Escaneado
        for (int r = 0 ; r < matrix.length ; r++ ){

          for (int c = 0 ; c < matrix[0].length ; c++){

              Color = red ( matrix[r][c].Color );

              M[r][c] = new PixelPoint ( color (0.0f) );

              //println (":: "+red (matrix[11][11].Color) + " ::");

              if ( 0.0 < Color ){

                 if (c < w_l) { w_l = c; }
                 if (c > w_t) { w_t = c; }

                 if (r < h_l) { h_l = r; }
                 if (r > h_t) { h_t = r; }

              }

          }

        }


        //println ( w_t + " , " + w_l  );


        N = new PixelPoint [ abs (h_t - h_l + 1) ][  abs (w_t - w_l + 1) ];


        for (int r = 0 ; r < N.length ; r++ ){
            for (int c = 0 ; c < N[0].length ; c++){
              N[r][c] = new PixelPoint ( color (0) );
            }
        }

        int c_ = -1;
        int r_ = -1;

        for (int r = h_l ; r <= h_t ; r++ ){

          r_++;   

          for (int c = w_l ; c <= w_t ; c++){

               c_++;
               if (0 <= r_ && r_ < N.length  && 0 <= c_  && c_ < N[0].length ){ 

                   //println ("r: "+ r_  + " < " + N.length);
                  N[r_][c_] = new PixelPoint ( matrix[r][c].Color ); //matrix[r][c].Color

                  double x = ( M[0].length/2.0 ) - N[0].length/2.0;
                  double y = ( M.length/2.0    ) - N.length/2.0;

                  int posX = (int)x + c_;
                  int posY = (int)y + r_;

                  if ( posX < M[0].length && posY < M.length){

                    M[posY][posX] = new PixelPoint (matrix[r][c].Color);

                  }

                }

          }//End-c

          c_ = -1;

        }//End-r
  
  
  
        return M;
      }

    
    public PixelPoint [][] getSectionPixels ( PixelPoint [][] matrix ){
        
        
        PixelPoint N [][];

        int w_l = 255;
        int h_l = 255;

        int w_t = 0;
        int h_t = 0;

        float Color = 0;

        //Escaneado
        for (int r = 0 ; r < matrix.length ; r++ ){

          for (int c = 0 ; c < matrix[0].length ; c++){

               Color = red ( matrix[r][c].Color );
              //println (":: "+red (matrix[11][11].Color) + " ::");

              if ( 0.0 < Color ){

                 if (c < w_l) { w_l = c; }
                 if (c > w_t) { w_t = c; }

                 if (r < h_l) { h_l = r; }
                 if (r > h_t) { h_t = r; }

              }

          }

        }

        //println ( w_t + " , " + w_l  );

        N = new PixelPoint [ abs (h_t - h_l + 1) ][  abs (w_t - w_l + 1) ];

        for (int r = 0 ; r < N.length ; r++ ){
            for (int c = 0 ; c < N[0].length ; c++){
              N[r][c] = new PixelPoint ( color (0) );
            }
        }

        int c_ = -1;
        int r_ = -1;

        for (int r = h_l ; r <= h_t ; r++ ){

          r_++;   

          for (int c = w_l ; c <= w_t ; c++){

               c_++;
               if (0 <= r_ && r_ < N.length  && 0 <= c_  && c_ < N[0].length ){ 

                   //println ("r: "+ r_  + " < " + N.length);
                  N[r_][c_] = new PixelPoint ( matrix[r][c].Color ); //matrix[r][c].Color

    
               }

          }//End-c

          c_ = -1;

        }//End-r
  
  
        return N;
        
    }
    
    
    public PixelPoint [][] copyPixelInMatrix (PixelPoint [][] matrixPaste , int W , int H ){
        
        PixelPoint [][] Matrix = new PixelPoint [abs(W)][abs(H)];
        
        for (int r = 0 ; r < Matrix.length ; r++ ){
            for (int c = 0 ; c < Matrix[0].length ; c++){
              Matrix[r][c] = new PixelPoint ( 0 );
            }
        }
        
        
        //Una posibilidad de que la Matrix sea mayor
        if (matrixPaste[0].length < Matrix[0].length  && matrixPaste.length < Matrix.length ){
            
           //Buscar el centro
           int xc = 0;
           int yc = 0;
           
           int xc1 = (int)(W/2.0f);
           int yc1 = (int)(H/2.0f);
           
           if (matrixPaste[0].length % 2 != 0){  xc = (int)(matrixPaste[0].length/2.0f + 0.5f); } else {   xc = (int)(matrixPaste[0].length/2.0f );  }
           if (matrixPaste.length % 2 != 0){  yc = (int)(matrixPaste.length/2.0f + 0.5f); }else {  yc = (int)(matrixPaste.length/2.0f );   }
           
           int posX = xc1 - xc;
           int posY = yc1 - yc;
           
            for (int r = 0 ; r < matrixPaste.length ; r++ ){
                for (int c = 0 ; c < matrixPaste[0].length ; c++){
                  Matrix[posY+r][posX+c] = new PixelPoint ( matrixPaste[r][c].Color );
                }
            }   
           
           
        }else if ( matrixPaste[0].length >= Matrix[0].length  && matrixPaste.length >= Matrix.length ){
            
           //Buscar el centro
           int xc = 0;
           int yc = 0;
           
           int xc1 = (int)(W/2.0f);
           int yc1 = (int)(H/2.0f);
           
           if (matrixPaste[0].length % 2 != 0){  xc = (int)(matrixPaste[0].length/2.0f + 0.5f); } else {   xc = (int)(matrixPaste[0].length/2.0f );  }
           if (matrixPaste.length % 2 != 0){  yc = (int)(matrixPaste.length/2.0f + 0.5f); }else {  yc = (int)(matrixPaste.length/2.0f );   }
           
           int posX = xc - xc1;
           int posY = yc - yc1;
           
           
           for (int r = 0 ; r < Matrix.length ; r++ ){
                for (int c = 0 ; c < Matrix[0].length ; c++){
                  Matrix[r][c] = new PixelPoint ( matrixPaste[posY+r][posX+c].Color );
                }
           }   
            
        }else if ( matrixPaste[0].length >= Matrix[0].length  || matrixPaste.length >= Matrix.length  ){
            
            
     
            for (int r = 0 ; r < Matrix.length ; r++ ){
                for (int c = 0 ; c < Matrix[0].length ; c++){
                 
                  if ( c < matrixPaste[0].length && r < matrixPaste.length  ){
                       Matrix[r][c] = new PixelPoint ( matrixPaste[r][c].Color );
                  }
                  
                 
                }//For-1
                
            }//For-2   
            
            
        }
            
    
        return Matrix;
    }
    
    
    public void printMatrix (PixelPoint[][] matrix){
        
        
        for (int r = 0 ; r < matrix.length ; r++){
            
            for (int c = 0 ; c < matrix[0].length ; c++){
                
                
                float q = red( matrix[r][c].Color );
                
                System.out.print(""+  q/255.0f + ",");
            }
            
            System.out.println("");
        }
        
        System.out.println("\n---------------------------------------------------------------\n");
        
        return;
    }
    
    public PixelPoint[][] getPixelBlockChar (String fontName , String character){
        
        //PixelPoint[][] matrix = new PixelPoint [h][w];
        
        //getImgCharPixels(fontName, character , 28,28,28,28)
        
        //copyPixelInMatrix( imgToMatrixPixelPoints(getImageGlyhpChar(fontName, character)) ,28,28 )
        
        
        
        return imgToMatrixPixelPoints( getImgCharPixels(fontName, character) );
    }
    
    
    //--------------------------------------------------------------------------
    
    class PixelPoint{
        
        PVector Point;
        int Color;
        
         
        PixelPoint (){

          Point = new PVector (0,0,0);
          Color = color (255,255,255,255);

          return;
        }
        
        PixelPoint (int color_){

          Point = new PVector (0,0,0);
          Color = color_;

          return;
        }
        
        PixelPoint (PVector p , int color_){

          Point = p;
          Color = color_;

          return;
        }

        
        public void Draw (){

        stroke (Color);
        point  (Point.x , Point.y , Point.z);

        return;
      }

    }//End-Class
    
    
    public static void main(String[] args) {
        
      String[] processingArgs = {"Generator"};
      Generator mySketch = new Generator();
      PApplet.runSketch(processingArgs, mySketch);
      
      
    }//End Mtd-Main
    
    
    
    //----------------------------- FUENTES ------------------------------------
    public String [] NameFonts = {  
            
            "ABeeZee-Italic.ttf",
            "ABeeZee-Regular.ttf",
            "Abel-Regular.ttf",
            "AbhayaLibre-Bold.ttf",
            "AbhayaLibre-ExtraBold.ttf",
            "AbhayaLibre-Medium.ttf",
            "AbhayaLibre-Regular.ttf",
            "AbhayaLibre-SemiBold.ttf",
            "AbrilFatface-Regular.ttf",
            "AbyssinicaSIL-Regular.ttf",
            "Aclonica-Regular.ttf",
            "Acme-Regular.ttf",
            "Actor-Regular.ttf",
            "Adamina-Regular.ttf",
            "AdventPro-Bold.ttf",
            "AdventPro-ExtraLight.ttf",
            "AdventPro-Light.ttf",
            "AdventPro-Medium.ttf",
            "AdventPro-Regular.ttf",
            "AdventPro-SemiBold.ttf",
            "AdventPro-Thin.ttf",
            "AguafinaScript-Regular.ttf",
            "Aileron-Black.otf",
            "Aileron-BlackItalic.otf",
            "Aileron-Bold.otf",
            "Aileron-BoldItalic.otf",
            "Aileron-Heavy.otf",
            "Aileron-HeavyItalic.otf",
            "Aileron-Italic.otf",
            "Aileron-Light.otf",
            "Aileron-LightItalic.otf",
            "Aileron-Regular.otf",
            "Aileron-SemiBold.otf",
            "Aileron-SemiBoldItalic.otf",
            "Aladin-Regular.ttf",
            "Aldrich-Regular.ttf",
            "Alef-Bold.ttf",
            "Alef-Regular.ttf",
            "Alegreya-Black.ttf",
            "Alegreya-BlackItalic.ttf",
            "Alegreya-Bold.ttf",
            "Alegreya-BoldItalic.ttf",
            "Alegreya-ExtraBold.ttf",
            "Alegreya-ExtraBoldItalic.ttf",
            "Alegreya-Italic.ttf",
            "Alegreya-Medium.ttf",
            "Alegreya-MediumItalic.ttf",
            "Alegreya-Regular.ttf",
            "AlegreyaSans-Black.ttf",
            "AlegreyaSans-BlackItalic.ttf",
            "AlegreyaSans-Bold.ttf",
            "AlegreyaSans-BoldItalic.ttf",
            "AlegreyaSans-ExtraBold.ttf",
            "AlegreyaSans-ExtraBoldItalic.ttf",
            "AlegreyaSans-Italic.ttf",
            "AlegreyaSans-Light.ttf",
            "AlegreyaSans-LightItalic.ttf",
            "AlegreyaSans-Medium.ttf",
            "AlegreyaSans-MediumItalic.ttf",
            "AlegreyaSans-Regular.ttf",
            "AlegreyaSans-Thin.ttf",
            "AlegreyaSans-ThinItalic.ttf",
            "AlegreyaSansSC-Black.ttf",
            "AlegreyaSansSC-BlackItalic.ttf",
            "AlegreyaSansSC-Bold.ttf",
            "AlegreyaSansSC-BoldItalic.ttf",
            "AlegreyaSansSC-ExtraBold.ttf",
            "AlegreyaSansSC-ExtraBoldItalic.ttf",
            "AlegreyaSansSC-Italic.ttf",
            "AlegreyaSansSC-Light.ttf",
            "AlegreyaSansSC-LightItalic.ttf",
            "AlegreyaSansSC-Medium.ttf",
            "AlegreyaSansSC-MediumItalic.ttf",
            "AlegreyaSansSC-Regular.ttf",
            "AlegreyaSansSC-Thin.ttf",
            "AlegreyaSansSC-ThinItalic.ttf",
            "AlegreyaSC-Black.ttf",
            "AlegreyaSC-BlackItalic.ttf",
            "AlegreyaSC-Bold.ttf",
            "AlegreyaSC-BoldItalic.ttf",
            "AlegreyaSC-ExtraBold.ttf",
            "AlegreyaSC-ExtraBoldItalic.ttf",
            "AlegreyaSC-Italic.ttf",
            "AlegreyaSC-Medium.ttf",
            "AlegreyaSC-MediumItalic.ttf",
            "AlegreyaSC-Regular.ttf",
            "Aleo-Bold.ttf",
            "Aleo-BoldItalic.ttf",
            "Aleo-Italic.ttf",
            "Aleo-Light.ttf",
            "Aleo-LightItalic.ttf",
            "Aleo-Regular.ttf",
            "AlexBrush-Regular.ttf",
            "AlfaSlabOne-Regular.ttf",
            "Alice-Regular.ttf",
            "Alike-Regular.ttf",
            "AlikeAngular-Regular.ttf",
            "Allan-Bold.ttf",
            "Allura-Regular.ttf",
            "Almendra-Bold.ttf",
            "Almendra-BoldItalic.ttf",
            "Almendra-Italic.ttf",
            "Almendra-Regular.ttf",
            "AlmendraDisplay-Regular.ttf",
            "AlmendraSC-Regular.ttf",
            "Amarante-Regular.ttf",
            "Amaranth-Bold.ttf",
            "Amaranth-BoldItalic.ttf",
            "Amaranth-Italic.ttf",
            "Amaranth-Regular.ttf",
            "AmaticSC-Bold.ttf",
            "AmaticSC-Regular.ttf",
            "Amethysta-Regular.ttf",
            "Amiko-Bold.ttf",
            "Amiko-Regular.ttf",
            "Amiko-SemiBold.ttf",
            "Amiri-Bold.ttf",
            "Amiri-BoldItalic.ttf",
            "Amiri-Italic.ttf",
            "Amiri-Regular.ttf",
            "Amita-Bold.ttf",
            "Amita-Regular.ttf",
            "Anaheim-Regular.ttf",
            "AndadaSC-Bold.ttf",
            "AndadaSC-BoldItalic.ttf",
            "AndadaSC-Italic.ttf",
            "AndadaSC-Regular.ttf",
            "Andika-Regular.ttf",
            "AnnieUseYourTelescope-Regular.ttf",
            "AnonymousPro-Bold.ttf",
            "AnonymousPro-BoldItalic.ttf",
            "AnonymousPro-Italic.ttf",
            "AnonymousPro-Regular.ttf",
            "Antic-Regular.ttf",
            "AnticDidone-Regular.ttf",
            "AnticSlab-Regular.ttf",
            "Anton-Regular.ttf",
            "Antonio-Bold.ttf",
            "Antonio-Light.ttf",
            "Antonio-Regular.ttf",
            "Arapey-Italic.ttf",
            "Arapey-Regular.ttf",
            "Arbutus-Regular.ttf",
            "ArbutusSlab-Regular.ttf",
            "ArchitectsDaughter-Regular.ttf",
            "Archivo-Bold.ttf",
            "Archivo-BoldItalic.ttf",
            "Archivo-Italic.ttf",
            "Archivo-Medium.ttf",
            "Archivo-MediumItalic.ttf",
            "Archivo-Regular.ttf",
            "Archivo-SemiBold.ttf",
            "Archivo-SemiBoldItalic.ttf",
            "ArchivoBlack-Regular.ttf",
            "ArchivoNarrow-Bold.ttf",
            "ArchivoNarrow-BoldItalic.ttf",
            "ArchivoNarrow-Italic.ttf",
            "ArchivoNarrow-Medium.ttf",
            "ArchivoNarrow-MediumItalic.ttf",
            "ArchivoNarrow-Regular.ttf",
            "ArchivoNarrow-SemiBold.ttf",
            "ArchivoNarrow-SemiBoldItalic.ttf",
            "ArchivoVFBeta-Italic.ttf",
            "ArchivoVFBeta.ttf",
            "ArefRuqaa-Bold.ttf",
            "ArefRuqaa-Regular.ttf",
            "arial.ttf",
            "arialbd.ttf",
            "arialbi.ttf",
            "ariali.ttf",
            "ariblk.ttf",
            "ArimaMadurai-Black.ttf",
            "ArimaMadurai-Bold.ttf",
            "ArimaMadurai-ExtraBold.ttf",
            "ArimaMadurai-ExtraLight.ttf",
            "ArimaMadurai-Light.ttf",
            "ArimaMadurai-Medium.ttf",
            "ArimaMadurai-Regular.ttf",
            "ArimaMadurai-Thin.ttf",
            "Arimo-Bold.ttf",
            "Arimo-BoldItalic.ttf",
            "Arimo-Italic.ttf",
            "Arimo-Regular.ttf",
            "Arizonia-Regular.ttf",
            "Armata-Regular.ttf",
            "Arsenal-Bold.ttf",
            "Arsenal-BoldItalic.ttf",
            "Arsenal-Italic.ttf",
            "Arsenal-Regular.ttf",
            "Artifika-Regular.ttf",
            "Arvo-Bold.ttf",
            "Arvo-BoldItalic.ttf",
            "Arvo-Italic.ttf",
            "Arvo-Regular.ttf",
            "Arya-Bold.ttf",
            "Arya-Regular.ttf",
            "Asap-Bold.ttf",
            "Asap-BoldItalic.ttf",
            "Asap-Italic.ttf",
            "Asap-Medium.ttf",
            "Asap-MediumItalic.ttf",
            "Asap-Regular.ttf",
            "Asap-SemiBold.ttf",
            "Asap-SemiBoldItalic.ttf",
            "Asap-VF.ttf",
            "AsapCondensed-Bold.ttf",
            "AsapCondensed-BoldItalic.ttf",
            "AsapCondensed-Italic.ttf",
            "AsapCondensed-Medium.ttf",
            "AsapCondensed-MediumItalic.ttf",
            "AsapCondensed-Regular.ttf",
            "AsapCondensed-SemiBold.ttf",
            "AsapCondensed-SemiBoldItalic.ttf",
            "AsapVFBeta-Condensed.ttf",
            "AsapVFBeta-Italic.ttf",
            "AsapVFBeta.ttf",
            "Asar-Regular.ttf",
            "ASENINE_.ttf",
            "Asset-Regular.ttf",
            "Assistant-Bold.ttf",
            "Assistant-ExtraBold.ttf",
            "Assistant-ExtraLight.ttf",
            "Assistant-Light.ttf",
            "Assistant-Regular.ttf",
            "Assistant-SemiBold.ttf",
            "Astloch-Bold.ttf",
            "Astloch-Regular.ttf",
            "Asul-Bold.ttf",
            "Asul-Regular.ttf",
            "Athiti-Bold.ttf",
            "Athiti-ExtraLight.ttf",
            "Athiti-Light.ttf",
            "Athiti-Medium.ttf",
            "Athiti-Regular.ttf",
            "Athiti-SemiBold.ttf",
            "Atma-Bold.ttf",
            "Atma-Light.ttf",
            "Atma-Medium.ttf",
            "Atma-Regular.ttf",
            "Atma-SemiBold.ttf",
            "AtomicAge-Regular.ttf",
            "Aubrey-Regular.ttf",
            "Audiowide-Regular.ttf",
            "AutourOne-Regular.ttf",
            "Average-Regular.ttf",
            "AverageSans-Regular.ttf",
            "AveriaGruesaLibre-Regular.ttf",
            "AveriaLibre-Bold.ttf",
            "AveriaLibre-BoldItalic.ttf",
            "AveriaLibre-Italic.ttf",
            "AveriaLibre-Light.ttf",
            "AveriaLibre-LightItalic.ttf",
            "AveriaLibre-Regular.ttf",
            "AveriaSansLibre-Bold.ttf",
            "AveriaSansLibre-BoldItalic.ttf",
            "AveriaSansLibre-Italic.ttf",
            "AveriaSansLibre-Light.ttf",
            "AveriaSansLibre-LightItalic.ttf",
            "AveriaSansLibre-Regular.ttf",
            "AveriaSerifLibre-Bold.ttf",
            "AveriaSerifLibre-BoldItalic.ttf",
            "AveriaSerifLibre-Italic.ttf",
            "AveriaSerifLibre-Light.ttf",
            "AveriaSerifLibre-LightItalic.ttf",
            "AveriaSerifLibre-Regular.ttf",
            "Avgardd.ttf",
            "Avgarddo.ttf",
            "Avgardm.ttf",
            "Avgardn.ttf",
            "Avgardni.ttf",
            "B612-Bold.ttf",
            "B612-BoldItalic.ttf",
            "B612-Italic.ttf",
            "B612-Regular.ttf",
            "B612Mono-Bold.ttf",
            "B612Mono-BoldItalic.ttf",
            "B612Mono-Italic.ttf",
            "B612Mono-Regular.ttf",
            "BadScript-Regular.ttf",
            "Bahiana-Regular.ttf",
            "Bahianita-Regular.ttf",
            "BaiJamjuree-Bold.ttf",
            "BaiJamjuree-BoldItalic.ttf",
            "BaiJamjuree-ExtraLight.ttf",
            "BaiJamjuree-ExtraLightItalic.ttf",
            "BaiJamjuree-Italic.ttf",
            "BaiJamjuree-Light.ttf",
            "BaiJamjuree-LightItalic.ttf",
            "BaiJamjuree-Medium.ttf",
            "BaiJamjuree-MediumItalic.ttf",
            "BaiJamjuree-Regular.ttf",
            "BaiJamjuree-SemiBold.ttf",
            "BaiJamjuree-SemiBoldItalic.ttf",
            "Baloo-Regular.ttf",
            "Balthazar-Regular.ttf",
            "Bangers-Regular.ttf",
            "Barlow-Black.ttf",
            "Barlow-BlackItalic.ttf",
            "Barlow-Bold.ttf",
            "Barlow-BoldItalic.ttf",
            "Barlow-ExtraBold.ttf",
            "Barlow-ExtraBoldItalic.ttf",
            "Barlow-ExtraLight.ttf",
            "Barlow-ExtraLightItalic.ttf",
            "Barlow-Italic.ttf",
            "Barlow-Light.ttf",
            "Barlow-LightItalic.ttf",
            "Barlow-Medium.ttf",
            "Barlow-MediumItalic.ttf",
            "Barlow-Regular.ttf",
            "Barlow-SemiBold.ttf",
            "Barlow-SemiBoldItalic.ttf",
            "Barlow-Thin.ttf",
            "Barlow-ThinItalic.ttf",
            "BarlowCondensed-Black.ttf",
            "BarlowCondensed-BlackItalic.ttf",
            "BarlowCondensed-Bold.ttf",
            "BarlowCondensed-BoldItalic.ttf",
            "BarlowCondensed-ExtraBold.ttf",
            "BarlowCondensed-ExtraBoldItalic.ttf",
            "BarlowCondensed-ExtraLight.ttf",
            "BarlowCondensed-ExtraLightItalic.ttf",
            "BarlowCondensed-Italic.ttf",
            "BarlowCondensed-Light.ttf",
            "BarlowCondensed-LightItalic.ttf",
            "BarlowCondensed-Medium.ttf",
            "BarlowCondensed-MediumItalic.ttf",
            "BarlowCondensed-Regular.ttf",
            "BarlowCondensed-SemiBold.ttf",
            "BarlowCondensed-SemiBoldItalic.ttf",
            "BarlowCondensed-Thin.ttf",
            "BarlowCondensed-ThinItalic.ttf",
            "BarlowSemiCondensed-Black.ttf",
            "BarlowSemiCondensed-BlackItalic.ttf",
            "BarlowSemiCondensed-Bold.ttf",
            "BarlowSemiCondensed-BoldItalic.ttf",
            "BarlowSemiCondensed-ExtraBold.ttf",
            "BarlowSemiCondensed-ExtraBoldItalic.ttf",
            "BarlowSemiCondensed-ExtraLight.ttf",
            "BarlowSemiCondensed-ExtraLightItalic.ttf",
            "BarlowSemiCondensed-Italic.ttf",
            "BarlowSemiCondensed-Light.ttf",
            "BarlowSemiCondensed-LightItalic.ttf",
            "BarlowSemiCondensed-Medium.ttf",
            "BarlowSemiCondensed-MediumItalic.ttf",
            "BarlowSemiCondensed-Regular.ttf",
            "BarlowSemiCondensed-SemiBold.ttf",
            "BarlowSemiCondensed-SemiBoldItalic.ttf",
            "BarlowSemiCondensed-Thin.ttf",
            "BarlowSemiCondensed-ThinItalic.ttf",
            "Barriecito-Regular.ttf",
            "Basic-Regular.ttf",
            "Baumans-Regular.ttf",
            "BebasNeue Bold.otf",
            "BebasNeue Book.otf",
            "BebasNeue Book.ttf",
            "BebasNeue Light.otf",
            "BebasNeue Light.ttf",
            "BebasNeue Regular.otf",
            "BebasNeue Regular.ttf",
            "Belgrano-Regular.ttf",
            "Bellefair-Regular.ttf",
            "Belleza-Regular.ttf",
            "BenchNine-Bold.ttf",
            "BenchNine-Light.ttf",
            "BenchNine-Regular.ttf",
            "Benguiab.ttf",
            "BerkshireSwash-Regular.ttf",
            "Bevan-Regular.ttf",
            "Bhavuka-Regular.ttf",
            "BigelowRules-Regular.ttf",
            "BigshotOne-Regular.ttf",
            "Bilbo-Regular.ttf",
            "BilboSwashCaps-Regular.ttf",
            "BioRhyme-Bold.ttf",
            "BioRhyme-ExtraBold.ttf",
            "BioRhyme-ExtraLight.ttf",
            "BioRhyme-Light.ttf",
            "BioRhyme-Regular.ttf",
            "BioRhymeExpanded-Bold.ttf",
            "BioRhymeExpanded-ExtraBold.ttf",
            "BioRhymeExpanded-ExtraLight.ttf",
            "BioRhymeExpanded-Light.ttf",
            "BioRhymeExpanded-Regular.ttf",
            "Biryani-Black.ttf",
            "Biryani-Bold.ttf",
            "Biryani-ExtraBold.ttf",
            "Biryani-ExtraLight.ttf",
            "Biryani-Light.ttf",
            "Biryani-Regular.ttf",
            "Biryani-SemiBold.ttf",
            "Bitter-Bold.ttf",
            "Bitter-Italic.ttf",
            "Bitter-Regular.ttf",
            "BlackOpsOne-Regular.ttf",
            "Bonbon-Regular.ttf",
            "Boogaloo-Regular.ttf",
            "BowlbyOne-Regular.ttf",
            "Brawler-Regular.ttf",
            "BreeSerif-Regular.ttf",
            "BrunoAce-Regular.ttf",
            "BrunoAceSC-Regular.ttf",
            "BubblegumSans-Regular.ttf",
            "BubblerOne-Regular.ttf",
            "Buda-Light.ttf",
            "Buenard-Bold.ttf",
            "Buenard-Regular.ttf",
            "ButterflyKids-Regular.ttf",
            "Cabin-Bold.ttf",
            "Cabin-BoldItalic.ttf",
            "Cabin-Italic.ttf",
            "Cabin-Medium.ttf",
            "Cabin-MediumItalic.ttf",
            "Cabin-Regular.ttf",
            "Cabin-SemiBold.ttf",
            "Cabin-SemiBoldItalic.ttf",
            "CabinCondensed-Bold.ttf",
            "CabinCondensed-Medium.ttf",
            "CabinCondensed-Regular.ttf",
            "CabinCondensed-SemiBold.ttf",
            "CabinSketch-Bold.ttf",
            "CabinSketch-Regular.ttf",
            "CabinVFBeta-Italic.ttf",
            "CabinVFBeta.ttf",
            "Cagliostro-Regular.ttf",
            "Cairo-Black.ttf",
            "Cairo-Bold.ttf",
            "Cairo-ExtraLight.ttf",
            "Cairo-Light.ttf",
            "Cairo-Regular.ttf",
            "Cairo-SemiBold.ttf",
            "calibri.ttf",
            "calibrib.ttf",
            "calibrii.ttf",
            "calibril.ttf",
            "calibrili.ttf",
            "calibriz.ttf",
            "CALIST.TTF",
            "Calligraffitti-Regular.ttf",
            "Cambay-Bold.ttf",
            "Cambay-BoldItalic.ttf",
            "Cambay-Italic.ttf",
            "Cambay-Regular.ttf",
            "Cambo-Regular.ttf",
            "cambriab.ttf",
            "cambriai.ttf",
            "cambriaz.ttf",
            "Candal.ttf",
            "Candara.ttf",
            "Candarab.ttf",
            "Candarai.ttf",
            "Candaraz.ttf",
            "Cantarell-Bold.ttf",
            "Cantarell-BoldOblique.ttf",
            "Cantarell-Oblique.ttf",
            "Cantarell-Regular.ttf",
            "CantataOne-Regular.ttf",
            "CantoraOne-Regular.ttf",
            "Capriola-Regular.ttf",
            "Cardo-Bold.ttf",
            "Cardo-Italic.ttf",
            "Cardo-Regular.ttf",
            "CarroisGothic-Regular.ttf",
            "CarroisGothicSC-Regular.ttf",
            "CarterOne.ttf",
            "Catamaran-Black.ttf",
            "Catamaran-Bold.ttf",
            "Catamaran-ExtraBold.ttf",
            "Catamaran-ExtraLight.ttf",
            "Catamaran-Light.ttf",
            "Catamaran-Medium.ttf",
            "Catamaran-Regular.ttf",
            "Catamaran-SemiBold.ttf",
            "Catamaran-Thin.ttf",
            "Catamaran-VariableFont_wght.ttf",
            "Caudex-Bold.ttf",
            "Caudex-BoldItalic.ttf",
            "Caudex-Italic.ttf",
            "Caudex-Regular.ttf",
            "Caveat-Bold.ttf",
            "Caveat-Regular.ttf",
            "CaveatBrush-Regular.ttf",
            "Cedarville-Cursive.ttf",
            "CevicheOne-Regular.ttf",
            "ChakraPetch-Bold.ttf",
            "ChakraPetch-BoldItalic.ttf",
            "ChakraPetch-ExtraLight.ttf",
            "ChakraPetch-ExtraLightItalic.ttf",
            "ChakraPetch-Italic.ttf",
            "ChakraPetch-Light.ttf",
            "ChakraPetch-LightItalic.ttf",
            "ChakraPetch-Medium.ttf",
            "ChakraPetch-MediumItalic.ttf",
            "ChakraPetch-Regular.ttf",
            "ChakraPetch-SemiBold.ttf",
            "ChakraPetch-SemiBoldItalic.ttf",
            "Changa-Bold.ttf",
            "Changa-ExtraBold.ttf",
            "Changa-ExtraLight.ttf",
            "Changa-Light.ttf",
            "Changa-Medium.ttf",
            "Changa-Regular.ttf",
            "Changa-SemiBold.ttf",
            "ChangaOne-Italic.ttf",
            "ChangaOne-Regular.ttf",
            "Chango-Regular.ttf",
            "Charm-Bold.ttf",
            "Charm-Regular.ttf",
            "Charmonman-Bold.ttf",
            "Charmonman-Regular.ttf",
            "ChauPhilomeneOne-Italic.ttf",
            "ChauPhilomeneOne-Regular.ttf",
            "ChelaOne-Regular.ttf",
            "ChelseaMarket-Regular.ttf",
            "CherryCreamSoda-Regular.ttf",
            "CherrySwash-Bold.ttf",
            "CherrySwash-Regular.ttf",
            "Chewy-Regular.ttf",
            "Chicle-Regular.ttf",
            "Chilanka-Regular.ttf",
            "Chivo-Black.ttf",
            "Chivo-BlackItalic.ttf",
            "Chivo-Bold.ttf",
            "Chivo-BoldItalic.ttf",
            "Chivo-Italic.ttf",
            "Chivo-Light.ttf",
            "Chivo-LightItalic.ttf",
            "Chivo-Regular.ttf",
            "Chonburi-Regular.ttf",
            "Cinzel-Black.ttf",
            "Cinzel-Bold.ttf",
            "Cinzel-Regular.ttf",
            "CinzelDecorative-Black.ttf",
            "CinzelDecorative-Bold.ttf",
            "CinzelDecorative-Regular.ttf",
            "ClickerScript-Regular.ttf",
            "Coda-ExtraBold.ttf",
            "Coda-Regular.ttf",
            "CodaCaption-ExtraBold.ttf",
            "Codystar-Light.ttf",
            "Coiny-Regular.ttf",
            "Combo-Regular.ttf",
            "Comfortaa-Bold.ttf",
            "Comfortaa-Light.ttf",
            "Comfortaa-Regular.ttf",
            "comic.ttf",
            "comicbd.ttf",
            "comici.ttf",
            "comicz.ttf",
            "ComingSoon-Regular.ttf",
            "ConcertOne-Regular.ttf",
            "Condiment-Regular.ttf",
            "consola.ttf",
            "consolab.ttf",
            "consolai.ttf",
            "consolaz.ttf",
            "constan.ttf",
            "constanb.ttf",
            "constani.ttf",
            "constanz.ttf",
            "ContrailOne-Regular.ttf",
            "Convergence-Regular.ttf",
            "Cookie-Regular.ttf",
            "Copse-Regular.ttf",
            "corbel.ttf",
            "corbelb.ttf",
            "corbeli.ttf",
            "corbelz.ttf",
            "Corben-Bold.ttf",
            "Corben-Regular.ttf",
            "Cormorant-Bold.ttf",
            "Cormorant-BoldItalic.ttf",
            "Cormorant-Italic.ttf",
            "Cormorant-Light.ttf",
            "Cormorant-LightItalic.ttf",
            "Cormorant-Medium.ttf",
            "Cormorant-MediumItalic.ttf",
            "Cormorant-Regular.ttf",
            "Cormorant-SemiBold.ttf",
            "Cormorant-SemiBoldItalic.ttf",
            "CormorantGaramond-Bold.ttf",
            "CormorantGaramond-BoldItalic.ttf",
            "CormorantGaramond-Italic.ttf",
            "CormorantGaramond-Light.ttf",
            "CormorantGaramond-LightItalic.ttf",
            "CormorantGaramond-Medium.ttf",
            "CormorantGaramond-MediumItalic.ttf",
            "CormorantGaramond-Regular.ttf",
            "CormorantGaramond-SemiBold.ttf",
            "CormorantGaramond-SemiBoldItalic.ttf",
            "CormorantInfant-Bold.ttf",
            "CormorantInfant-BoldItalic.ttf",
            "CormorantInfant-Italic.ttf",
            "CormorantInfant-Light.ttf",
            "CormorantInfant-LightItalic.ttf",
            "CormorantInfant-Medium.ttf",
            "CormorantInfant-MediumItalic.ttf",
            "CormorantInfant-Regular.ttf",
            "CormorantInfant-SemiBold.ttf",
            "CormorantInfant-SemiBoldItalic.ttf",
            "CormorantSC-Bold.ttf",
            "CormorantSC-Light.ttf",
            "CormorantSC-Medium.ttf",
            "CormorantSC-Regular.ttf",
            "CormorantSC-SemiBold.ttf",
            "CormorantUnicase-Bold.ttf",
            "CormorantUnicase-Light.ttf",
            "CormorantUnicase-Medium.ttf",
            "CormorantUnicase-Regular.ttf",
            "CormorantUnicase-SemiBold.ttf",
            "CormorantUpright-Bold.ttf",
            "CormorantUpright-Light.ttf",
            "CormorantUpright-Medium.ttf",
            "CormorantUpright-Regular.ttf",
            "CormorantUpright-SemiBold.ttf",
            "cour.ttf",
            "courbd.ttf",
            "courbi.ttf",
            "Courgette-Regular.ttf",
            "couri.ttf",
            "Cousine-Bold.ttf",
            "Cousine-BoldItalic.ttf",
            "Cousine-Italic.ttf",
            "Cousine-Regular.ttf",
            "Coustard-Black.ttf",
            "Coustard-Regular.ttf",
            "CraftyGirls-Regular.ttf",
            "CreepsterCaps-Regular.ttf",
            "CreteRound-Italic.ttf",
            "CreteRound-Regular.ttf",
            "CrimsonPro-ExtraLight.ttf",
            "CrimsonPro-ExtraLightItalic.ttf",
            "CrimsonText-Bold.ttf",
            "CrimsonText-BoldItalic.ttf",
            "CrimsonText-Italic.ttf",
            "CrimsonText-Regular.ttf",
            "CrimsonText-SemiBold.ttf",
            "CrimsonText-SemiBoldItalic.ttf",
            "CroissantOne-Regular.ttf",
            "Crushed-Regular.ttf",
            "Cuprum-Bold.ttf",
            "Cuprum-BoldItalic.ttf",
            "Cuprum-Italic.ttf",
            "Cuprum-Regular.ttf",
            "Cutive-Regular.ttf",
            "CutiveMono-Regular.ttf",
            "Damion-Regular.ttf",
            "DancingScript-Bold.ttf",
            "DancingScript-Regular.ttf",
            "DawningofaNewDay.ttf",
            "DaysOne-Regular.ttf",
            "Dekko-Regular.ttf",
            "Delius-Regular.ttf",
            "DeliusSwashCaps-Regular.ttf",
            "DeliusUnicase-Bold.ttf",
            "DeliusUnicase-Regular.ttf",
            "DenkOne-Regular.ttf",
            "Devonshire-Regular.ttf",
            "Dhyana-Bold.ttf",
            "Dhyana-Regular.ttf",
            "DidactGothic-Regular.ttf",
            "Diplomata-Regular.ttf",
            "DMSans-Bold.ttf",
            "DMSans-BoldItalic.ttf",
            "DMSans-Italic.ttf",
            "DMSans-Medium.ttf",
            "DMSans-MediumItalic.ttf",
            "DMSans-Regular.ttf",
            "DMSerifDisplay-Italic.ttf",
            "DMSerifDisplay-Regular.ttf",
            "DMSerifText-Italic.ttf",
            "DMSerifText-Regular.ttf",
            "Domine-Bold.ttf",
            "Domine-Regular.ttf",
            "DonegalOne-Regular.ttf",
            "DoppioOne-Regular.ttf",
            "Dorsa-Regular.ttf",
            "Dosis-Bold.ttf",
            "Dosis-ExtraBold.ttf",
            "Dosis-ExtraLight.ttf",
            "Dosis-Light.ttf",
            "Dosis-Medium.ttf",
            "Dosis-Regular.ttf",
            "Dosis-SemiBold.ttf",
            "DrSugiyama-Regular.ttf",
            "DuruSans-Regular.ttf",
            "Dynalight-Regular.ttf",
            "Dynasty.ttf",
            "EagleLake-Regular.ttf",
            "Eater-Regular.ttf",
            "EaterCaps-Regular.ttf",
            "EBGaramond-Bold.ttf",
            "EBGaramond-BoldItalic.ttf",
            "EBGaramond-ExtraBold.ttf",
            "EBGaramond-ExtraBoldItalic.ttf",
            "EBGaramond-Italic.ttf",
            "EBGaramond-Medium.ttf",
            "EBGaramond-MediumItalic.ttf",
            "EBGaramond-Regular.ttf",
            "EBGaramond-SemiBold.ttf",
            "EBGaramond-SemiBoldItalic.ttf",
            "ebrima.ttf",
            "ebrimabd.ttf",
            "Economica-Bold.ttf",
            "Economica-BoldItalic.ttf",
            "Economica-Italic.ttf",
            "Economica-Regular.ttf",
            "Eczar-Bold.ttf",
            "Eczar-ExtraBold.ttf",
            "Eczar-Medium.ttf",
            "Eczar-Regular.ttf",
            "Eczar-SemiBold.ttf",
            "EkMukta-Bold.ttf",
            "EkMukta-ExtraBold.ttf",
            "EkMukta-ExtraLight.ttf",
            "EkMukta-Light.ttf",
            "EkMukta-Medium.ttf",
            "EkMukta-Regular.ttf",
            "EkMukta-SemiBold.ttf",
            "Electrolize-Regular.ttf",
            "ElMessiri-Bold.ttf",
            "ElMessiri-Medium.ttf",
            "ElMessiri-Regular.ttf",
            "ElMessiri-SemiBold.ttf",
            "ElMessiri-VF.ttf",
            "Elsie-Black.ttf",
            "Elsie-Regular.ttf",
            "ElsieSwashCaps-Black.ttf",
            "ElsieSwashCaps-Regular.ttf",
            "EmblemaOne-Regular.ttf",
            "EmilysCandy-Regular.ttf",
            "EncodeSans-Black.ttf",
            "EncodeSans-Bold.ttf",
            "EncodeSans-ExtraBold.ttf",
            "EncodeSans-ExtraLight.ttf",
            "EncodeSans-Light.ttf",
            "EncodeSans-Medium.ttf",
            "EncodeSans-Regular.ttf",
            "EncodeSans-SemiBold.ttf",
            "EncodeSans-Thin.ttf",
            "EncodeSansCondensed-Black.ttf",
            "EncodeSansCondensed-Bold.ttf",
            "EncodeSansCondensed-ExtraBold.ttf",
            "EncodeSansCondensed-ExtraLight.ttf",
            "EncodeSansCondensed-Light.ttf",
            "EncodeSansCondensed-Medium.ttf",
            "EncodeSansCondensed-Regular.ttf",
            "EncodeSansCondensed-SemiBold.ttf",
            "EncodeSansCondensed-Thin.ttf",
            "EncodeSansExpanded-Black.ttf",
            "EncodeSansExpanded-Bold.ttf",
            "EncodeSansExpanded-ExtraBold.ttf",
            "EncodeSansExpanded-ExtraLight.ttf",
            "EncodeSansExpanded-Light.ttf",
            "EncodeSansExpanded-Medium.ttf",
            "EncodeSansExpanded-Regular.ttf",
            "EncodeSansExpanded-SemiBold.ttf",
            "EncodeSansExpanded-Thin.ttf",
            "EncodeSansSemiCondensed-Black.ttf",
            "EncodeSansSemiCondensed-Bold.ttf",
            "EncodeSansSemiCondensed-ExtraBold.ttf",
            "EncodeSansSemiCondensed-ExtraLight.ttf",
            "EncodeSansSemiCondensed-Light.ttf",
            "EncodeSansSemiCondensed-Medium.ttf",
            "EncodeSansSemiCondensed-Regular.ttf",
            "EncodeSansSemiCondensed-SemiBold.ttf",
            "EncodeSansSemiCondensed-Thin.ttf",
            "EncodeSansSemiExpanded-Black.ttf",
            "EncodeSansSemiExpanded-Bold.ttf",
            "EncodeSansSemiExpanded-ExtraBold.ttf",
            "EncodeSansSemiExpanded-ExtraLight.ttf",
            "EncodeSansSemiExpanded-Light.ttf",
            "EncodeSansSemiExpanded-Medium.ttf",
            "EncodeSansSemiExpanded-Regular.ttf",
            "EncodeSansSemiExpanded-SemiBold.ttf",
            "EncodeSansSemiExpanded-Thin.ttf",
            "Engagement-Regular.ttf",
            "Englebert-Regular.ttf",
            "Enriqueta-Bold.ttf",
            "Enriqueta-Regular.ttf",
            "Esteban-Regular.ttf",
            "EuphoriaScript-Regular.ttf",
            "eurostile.TTF",
            "Exo-Black.ttf",
            "Exo-BlackItalic.ttf",
            "Exo-Bold.ttf",
            "Exo-BoldItalic.ttf",
            "Exo-ExtraBold.ttf",
            "Exo-ExtraBoldItalic.ttf",
            "Exo-ExtraLight.ttf",
            "Exo-ExtraLightItalic.ttf",
            "Exo-Italic-VariableFont_wght.ttf",
            "Exo-Italic.ttf",
            "Exo-Light.ttf",
            "Exo-LightItalic.ttf",
            "Exo-Medium.ttf",
            "Exo-MediumItalic.ttf",
            "Exo-Regular.ttf",
            "Exo-SemiBold.ttf",
            "Exo-SemiBoldItalic.ttf",
            "Exo-Thin.ttf",
            "Exo-ThinItalic.ttf",
            "Exo-VariableFont_wght.ttf",
            "Exo2-Black.ttf",
            "Exo2-BlackItalic.ttf",
            "Exo2-Bold.ttf",
            "Exo2-BoldItalic.ttf",
            "Exo2-ExtraBold.ttf",
            "Exo2-ExtraBoldItalic.ttf",
            "Exo2-ExtraLight.ttf",
            "Exo2-ExtraLightItalic.ttf",
            "Exo2-Italic.ttf",
            "Exo2-Light.ttf",
            "Exo2-LightItalic.ttf",
            "Exo2-Medium.ttf",
            "Exo2-MediumItalic.ttf",
            "Exo2-Regular.ttf",
            "Exo2-SemiBold.ttf",
            "Exo2-SemiBoldItalic.ttf",
            "Exo2-Thin.ttf",
            "Exo2-ThinItalic.ttf",
            "ExpletusSans-Bold.ttf",
            "ExpletusSans-BoldItalic.ttf",
            "ExpletusSans-Italic.ttf",
            "ExpletusSans-Medium.ttf",
            "ExpletusSans-MediumItalic.ttf",
            "ExpletusSans-Regular.ttf",
            "ExpletusSans-SemiBold.ttf",
            "ExpletusSans-SemiBoldItalic.ttf",
            "f02.TTF",
            "f06.TTF",
            "f08.TTF",
            "Fahkwang-Bold.ttf",
            "Fahkwang-BoldItalic.ttf",
            "Fahkwang-ExtraLight.ttf",
            "Fahkwang-ExtraLightItalic.ttf",
            "Fahkwang-Italic.ttf",
            "Fahkwang-Light.ttf",
            "Fahkwang-LightItalic.ttf",
            "Fahkwang-Medium.ttf",
            "Fahkwang-MediumItalic.ttf",
            "Fahkwang-Regular.ttf",
            "Fahkwang-SemiBold.ttf",
            "Fahkwang-SemiBoldItalic.ttf",
            "FanwoodText-Italic.ttf",
            "FanwoodText-Regular.ttf",
            "Farsan-Regular.ttf",
            "Fascinate-Regular.ttf",
            "FascinateInline-Regular.ttf",
            "FaunaOne-Regular.ttf",
            "Faustina-Bold.ttf",
            "Faustina-BoldItalic.ttf",
            "Faustina-Italic.ttf",
            "Faustina-Medium.ttf",
            "Faustina-MediumItalic.ttf",
            "Faustina-Regular.ttf",
            "Faustina-SemiBold.ttf",
            "Faustina-SemiBoldItalic.ttf",
            "FaustinaVFBeta-Italic.ttf",
            "FaustinaVFBeta.ttf",
            "FE11003T.TTF",
            "FE11004T.TTF",
            "FE11006T.TTF",
            "FE11042T.TTF",
            "FE11044T.TTF",
            "FE11046T.TTF",
            "Federant-Regular.ttf",
            "Federo-Regular.ttf",
            "Felipa-Regular.ttf",
            "Fenix-Regular.ttf",
            "FingerPaint-Regular.ttf",
            "FiraMono-Bold.ttf",
            "FiraMono-Medium.ttf",
            "FiraMono-Regular.ttf",
            "FiraSans-Black.ttf",
            "FiraSans-BlackItalic.ttf",
            "FiraSans-Bold.ttf",
            "FiraSans-BoldItalic.ttf",
            "FiraSans-ExtraBold.ttf",
            "FiraSans-ExtraBoldItalic.ttf",
            "FiraSans-ExtraLight.ttf",
            "FiraSans-ExtraLightItalic.ttf",
            "FiraSans-Italic.ttf",
            "FiraSans-Light.ttf",
            "FiraSans-LightItalic.ttf",
            "FiraSans-Medium.ttf",
            "FiraSans-MediumItalic.ttf",
            "FiraSans-Regular.ttf",
            "FiraSans-SemiBold.ttf",
            "FiraSans-SemiBoldItalic.ttf",
            "FiraSans-Thin.ttf",
            "FiraSans-ThinItalic.ttf",
            "FiraSansCondensed-Black.ttf",
            "FiraSansCondensed-BlackItalic.ttf",
            "FiraSansCondensed-Bold.ttf",
            "FiraSansCondensed-BoldItalic.ttf",
            "FiraSansCondensed-ExtraBold.ttf",
            "FiraSansCondensed-ExtraBoldItalic.ttf",
            "FiraSansCondensed-ExtraLight.ttf",
            "FiraSansCondensed-ExtraLightItalic.ttf",
            "FiraSansCondensed-Italic.ttf",
            "FiraSansCondensed-Light.ttf",
            "FiraSansCondensed-LightItalic.ttf",
            "FiraSansCondensed-Medium.ttf",
            "FiraSansCondensed-MediumItalic.ttf",
            "FiraSansCondensed-Regular.ttf",
            "FiraSansCondensed-SemiBold.ttf",
            "FiraSansCondensed-SemiBoldItalic.ttf",
            "FiraSansCondensed-Thin.ttf",
            "FiraSansCondensed-ThinItalic.ttf",
            "FiraSansExtraCondensed-Black.ttf",
            "FiraSansExtraCondensed-BlackItalic.ttf",
            "FiraSansExtraCondensed-Bold.ttf",
            "FiraSansExtraCondensed-BoldItalic.ttf",
            "FiraSansExtraCondensed-ExtraBold.ttf",
            "FiraSansExtraCondensed-ExtraBoldItalic.ttf",
            "FiraSansExtraCondensed-ExtraLight.ttf",
            "FiraSansExtraCondensed-ExtraLightItalic.ttf",
            "FiraSansExtraCondensed-Italic.ttf",
            "FiraSansExtraCondensed-Light.ttf",
            "FiraSansExtraCondensed-LightItalic.ttf",
            "FiraSansExtraCondensed-Medium.ttf",
            "FiraSansExtraCondensed-MediumItalic.ttf",
            "FiraSansExtraCondensed-Regular.ttf",
            "FiraSansExtraCondensed-SemiBold.ttf",
            "FiraSansExtraCondensed-SemiBoldItalic.ttf",
            "FiraSansExtraCondensed-Thin.ttf",
            "FiraSansExtraCondensed-ThinItalic.ttf",
            "FjallaOne-Regular.ttf",
            "FjordOne-Regular.ttf",
            "Flamenco-Light.ttf",
            "Flamenco-Regular.ttf",
            "Flavors-Regular.ttf",
            "Fondamento-Italic.ttf",
            "Fondamento-Regular.ttf",
            "FontdinerSwanky-Regular.ttf",
            "Forum-Regular.ttf",
            "framd.ttf",
            "framdit.ttf",
            "FrancoisOne-Regular.ttf",
            "FrankRuhlLibre-Black.ttf",
            "FrankRuhlLibre-Bold.ttf",
            "FrankRuhlLibre-Light.ttf",
            "FrankRuhlLibre-Medium.ttf",
            "FrankRuhlLibre-Regular.ttf",
            "FreckleFace-Regular.ttf",
            "FrederickatheGreat-Regular.ttf",
            "FredokaOne-Regular.ttf",
            "Fresca-Regular.ttf",
            "Frijole-Regular.ttf",
            "Fruktur-Regular.ttf",
            "FugazOne-Regular.ttf",
            "FutuBdIt.ttf",
            "FutuBd__.ttf",
            "FutuBkIt.ttf",
            "FutuBk__.ttf",
            "FutuHvIt.ttf",
            "FutuHv__.ttf",
            "FutuLtIt.ttf",
            "FutuLt__.ttf",
            "FutuMdIt.ttf",
            "FutuMd__.ttf",
            "Futura  Book.TTF",
            "Futura 2 Ital.TTF",
            "Futura 2 Normal.TTF",
            "Futura Bold BT.ttf",
            "Futura Bold Italic BT.ttf",
            "Futura Bold Obl.TTF",
            "Futura Cnd Bold Ital.TTF",
            "Futura Cnd Bold.TTF",
            "Futura Cnd Ital.TTF",
            "Futura Extra Black BT.ttf",
            "Futura Light BT.ttf",
            "Futura Light Italic BT.ttf",
            "Futurabc.ttf",
            "Futurah.ttf",
            "Futurahi.ttf",
            "Futuralc.ttf",
            "Futuram.ttf",
            "Futuramc.ttf",
            "Futurami.ttf",
            "Futuran.ttf",
            "Futurani.ttf",
            "Futuraxk.ttf",
            "Futurbci.ttf",
            "Futurist ExtraHeavy Regular.ttf",
            "FuturistExtraHeavy Italic.ttf",
            "Futurxkc.ttf",
            "Futurxki.ttf",
            "Futuxkci.ttf",
            "Gabriela-Regular.ttf",
            "Gabriola.ttf",
            "gadugi.ttf",
            "gadugib.ttf",
            "Gafata-Regular.ttf",
            "Galada-Regular.ttf",
            "Galdeano-Regular.ttf",
            "Galindo-Regular.ttf",
            "GemunuLibre-Bold.ttf",
            "GemunuLibre-ExtraBold.ttf",
            "GemunuLibre-ExtraLight.ttf",
            "GemunuLibre-Light.ttf",
            "GemunuLibre-Medium.ttf",
            "GemunuLibre-Regular.ttf",
            "GemunuLibre-SemiBold.ttf",
            "GenBasB.ttf",
            "GenBasBI.ttf",
            "GenBasI.ttf",
            "GenBasR.ttf",
            "GenBkBasB.ttf",
            "GenBkBasBI.ttf",
            "GenBkBasI.ttf",
            "GenBkBasR.ttf",
            "georgia.ttf",
            "georgiab.ttf",
            "georgiai.ttf",
            "georgiaz.ttf",
            "Geostar-Regular.ttf",
            "GeostarFill-Regular.ttf",
            "GermaniaOne-Regular.ttf",
            "GFSDidot-Regular.ttf",
            "GFSNeohellenic.ttf",
            "GFSNeohellenicBold.ttf",
            "GFSNeohellenicBoldItalic.ttf",
            "GFSNeohellenicItalic.ttf",
            "Gidugu-Regular.ttf",
            "GildaDisplay-Regular.ttf",
            "GiveYouGlory.ttf",
            "GlassAntiqua-Regular.ttf",
            "Glegoo-Bold.ttf",
            "Glegoo-Regular.ttf",
            "GloriaHallelujah.ttf",
            "GoblinOne.ttf",
            "GochiHand-Regular.ttf",
            "Gorditas-Bold.ttf",
            "Gorditas-Regular.ttf",
            "GOTHIC.TTF",
            "GothicA1-Black.ttf",
            "GothicA1-Bold.ttf",
            "GothicA1-ExtraBold.ttf",
            "GothicA1-ExtraLight.ttf",
            "GothicA1-Light.ttf",
            "GothicA1-Medium.ttf",
            "GothicA1-Regular.ttf",
            "GothicA1-SemiBold.ttf",
            "GothicA1-Thin.ttf",
            "GOTHICB.TTF",
            "GOTHICBI.TTF",
            "GOTHICI.TTF",
            "GoudyBookletter1911.ttf",
            "GoudyHan.ttf",
            "Goudyosb.ttf",
            "Goudyosi.ttf",
            "GoudyOST.ttf",
            "GoudyOS_.ttf",
            "Graduate-Regular.ttf",
            "GrandHotel-Regular.ttf",
            "GravitasOne.ttf",
            "GreatVibes-Regular.ttf",
            "Griffy-Regular.ttf",
            "Gruppo-Regular.ttf",
            "Gudea-Bold.ttf",
            "Gudea-Italic.ttf",
            "Gudea-Regular.ttf",
            "Habibi-Regular.ttf",
            "Halant-Bold.ttf",
            "Halant-Light.ttf",
            "Halant-Medium.ttf",
            "Halant-Regular.ttf",
            "Halant-SemiBold.ttf",
            "HammersmithOne-Regular.ttf",
            "Hanalei-Regular.ttf",
            "HanaleiFill-Regular.ttf",
            "Handlee-Regular.ttf",
            "HappyMonkey-Regular.ttf",
            "Harmattan-Regular.ttf",
            "HeadlandOne-Regular.ttf",
            "Heebo-Black.ttf",
            "Heebo-Bold.ttf",
            "Heebo-ExtraBold.ttf",
            "Heebo-Light.ttf",
            "Heebo-Medium.ttf",
            "Heebo-Regular.ttf",
            "Heebo-Thin.ttf",
            "HennyPenny-Regular.ttf",
            "HermeneusOne-Regular.ttf",
            "Hind-Bold.ttf",
            "Hind-Light.ttf",
            "Hind-Medium.ttf",
            "Hind-Regular.ttf",
            "Hind-SemiBold.ttf",
            "HindColombo-Bold.ttf",
            "HindColombo-Light.ttf",
            "HindColombo-Medium.ttf",
            "HindColombo-Regular.ttf",
            "HindColombo-SemiBold.ttf",
            "HindGuntur-Bold.ttf",
            "HindGuntur-Light.ttf",
            "HindGuntur-Medium.ttf",
            "HindGuntur-Regular.ttf",
            "HindGuntur-SemiBold.ttf",
            "HindJalandhar-Bold.ttf",
            "HindJalandhar-Light.ttf",
            "HindJalandhar-Medium.ttf",
            "HindJalandhar-Regular.ttf",
            "HindJalandhar-SemiBold.ttf",
            "HindKochi-Bold.ttf",
            "HindKochi-Light.ttf",
            "HindKochi-Medium.ttf",
            "HindKochi-Regular.ttf",
            "HindKochi-SemiBold.ttf",
            "HindMadurai-Bold.ttf",
            "HindMadurai-Light.ttf",
            "HindMadurai-Medium.ttf",
            "HindMadurai-Regular.ttf",
            "HindMadurai-SemiBold.ttf",
            "HindMysuru-Bold.ttf",
            "HindMysuru-Light.ttf",
            "HindMysuru-Medium.ttf",
            "HindMysuru-Regular.ttf",
            "HindMysuru-SemiBold.ttf",
            "HindSiliguri-Bold.ttf",
            "HindSiliguri-Light.ttf",
            "HindSiliguri-Medium.ttf",
            "HindSiliguri-Regular.ttf",
            "HindSiliguri-SemiBold.ttf",
            "HindVadodara-Bold.ttf",
            "HindVadodara-Light.ttf",
            "HindVadodara-Medium.ttf",
            "HindVadodara-Regular.ttf",
            "HindVadodara-SemiBold.ttf",
            "HomemadeApple-Regular.ttf",
            "Homenaje-Regular.ttf",
            "Hum521b.ttf",
            "Hum521Bd.ttf",
            "Hum521bi.ttf",
            "Hum521i.ttf",
            "Hum521It.ttf",
            "Hum521n.ttf",
            "Hum521Rm.ttf",
            "IBMPlexMono-Bold.ttf",
            "IBMPlexMono-BoldItalic.ttf",
            "IBMPlexMono-ExtraLight.ttf",
            "IBMPlexMono-ExtraLightItalic.ttf",
            "IBMPlexMono-Italic.ttf",
            "IBMPlexMono-Light.ttf",
            "IBMPlexMono-LightItalic.ttf",
            "IBMPlexMono-Medium.ttf",
            "IBMPlexMono-MediumItalic.ttf",
            "IBMPlexMono-Regular.ttf",
            "IBMPlexMono-SemiBold.ttf",
            "IBMPlexMono-SemiBoldItalic.ttf",
            "IBMPlexMono-Thin.ttf",
            "IBMPlexMono-ThinItalic.ttf",
            "IBMPlexSans-Bold.ttf",
            "IBMPlexSans-BoldItalic.ttf",
            "IBMPlexSans-ExtraLight.ttf",
            "IBMPlexSans-ExtraLightItalic.ttf",
            "IBMPlexSans-Italic.ttf",
            "IBMPlexSans-Light.ttf",
            "IBMPlexSans-LightItalic.ttf",
            "IBMPlexSans-Medium.ttf",
            "IBMPlexSans-MediumItalic.ttf",
            "IBMPlexSans-Regular.ttf",
            "IBMPlexSans-SemiBold.ttf",
            "IBMPlexSans-SemiBoldItalic.ttf",
            "IBMPlexSans-Thin.ttf",
            "IBMPlexSans-ThinItalic.ttf",
            "IBMPlexSansCondensed-Bold.ttf",
            "IBMPlexSansCondensed-BoldItalic.ttf",
            "IBMPlexSansCondensed-ExtraLight.ttf",
            "IBMPlexSansCondensed-ExtraLightItalic.ttf",
            "IBMPlexSansCondensed-Italic.ttf",
            "IBMPlexSansCondensed-Light.ttf",
            "IBMPlexSansCondensed-LightItalic.ttf",
            "IBMPlexSansCondensed-Medium.ttf",
            "IBMPlexSansCondensed-MediumItalic.ttf",
            "IBMPlexSansCondensed-Regular.ttf",
            "IBMPlexSansCondensed-SemiBold.ttf",
            "IBMPlexSansCondensed-SemiBoldItalic.ttf",
            "IBMPlexSansCondensed-Thin.ttf",
            "IBMPlexSansCondensed-ThinItalic.ttf",
            "IBMPlexSerif-Bold.ttf",
            "IBMPlexSerif-BoldItalic.ttf",
            "IBMPlexSerif-ExtraLight.ttf",
            "IBMPlexSerif-ExtraLightItalic.ttf",
            "IBMPlexSerif-Italic.ttf",
            "IBMPlexSerif-Light.ttf",
            "IBMPlexSerif-LightItalic.ttf",
            "IBMPlexSerif-Medium.ttf",
            "IBMPlexSerif-MediumItalic.ttf",
            "IBMPlexSerif-Regular.ttf",
            "IBMPlexSerif-SemiBold.ttf",
            "IBMPlexSerif-SemiBoldItalic.ttf",
            "IBMPlexSerif-Thin.ttf",
            "IBMPlexSerif-ThinItalic.ttf",
            "Iceberg-Regular.ttf",
            "Iceland-Regular.ttf",
            "IMFeDPit28P.ttf",
            "IMFeDPrm28P.ttf",
            "IMFeDPsc28P.ttf",
            "IMFeENit28P.ttf",
            "IMFeENrm28P.ttf",
            "IMFeENsc28P.ttf",
            "IMFeFCit28P.ttf",
            "IMFeFCrm28P.ttf",
            "IMFeFCsc28P.ttf",
            "IMFeGPit28P.ttf",
            "IMFeGPrm28P.ttf",
            "IMFeGPsc28P.ttf",
            "IMFePIit28P.ttf",
            "IMFePIrm28P.ttf",
            "impact.ttf",
            "Imprima-Regular.ttf",
            "Inconsolata-Black.ttf",
            "Inconsolata-Bold.ttf",
            "Inconsolata-ExtraBold.ttf",
            "Inconsolata-ExtraLight.ttf",
            "Inconsolata-Light.ttf",
            "Inconsolata-Medium.ttf",
            "Inconsolata-Regular.ttf",
            "Inconsolata-SemiBold.ttf",
            "Inder-Regular.ttf",
            "IndieFlower-Regular.ttf",
            "Inika-Bold.ttf",
            "Inika-Regular.ttf",
            "InknutAntiqua-Black.ttf",
            "InknutAntiqua-Bold.ttf",
            "InknutAntiqua-ExtraBold.ttf",
            "InknutAntiqua-Light.ttf",
            "InknutAntiqua-Medium.ttf",
            "InknutAntiqua-Regular.ttf",
            "InknutAntiqua-SemiBold.ttf",
            "IrishGrover-Regular.ttf",
            "IstokWeb-Bold.ttf",
            "IstokWeb-BoldItalic.ttf",
            "IstokWeb-Italic.ttf",
            "IstokWeb-Regular.ttf",
            "Italiana-Regular.ttf",
            "Italianno-Regular.ttf",
            "Itim-Regular.ttf",
            "JacquesFrancois-Regular.ttf",
            "JacquesFrancoisShadow-Regular.ttf",
            "Jaldi-Bold.ttf",
            "Jaldi-Regular.ttf",
            "javatext.ttf",
            "JimNightshade-Regular.ttf",
            "JockeyOne-Regular.ttf",
            "JollyLodger-Regular.ttf",
            "Jomhuria-Regular.ttf",
            "Jomolhari-alpha3c-0605331.ttf",
            "JosefinSans-Bold.ttf",
            "JosefinSans-BoldItalic.ttf",
            "JosefinSans-Italic.ttf",
            "JosefinSans-Light.ttf",
            "JosefinSans-LightItalic.ttf",
            "JosefinSans-Regular.ttf",
            "JosefinSans-SemiBold.ttf",
            "JosefinSans-SemiBoldItalic.ttf",
            "JosefinSans-Thin.ttf",
            "JosefinSans-ThinItalic.ttf",
            "JosefinSansStd-Light.ttf",
            "JosefinSlab-Bold.ttf",
            "JosefinSlab-BoldItalic.ttf",
            "JosefinSlab-Italic.ttf",
            "JosefinSlab-Light.ttf",
            "JosefinSlab-LightItalic.ttf",
            "JosefinSlab-Regular.ttf",
            "JosefinSlab-SemiBold.ttf",
            "JosefinSlab-SemiBoldItalic.ttf",
            "JosefinSlab-Thin.ttf",
            "JosefinSlab-ThinItalic.ttf",
            "JotiOne-Regular.ttf",
            "Judson-Bold.ttf",
            "Judson-Italic.ttf",
            "Judson-Regular.ttf",
            "Julee-Regular.ttf",
            "JuliusSansOne-Regular.ttf",
            "Junge-Regular.ttf",
            "Jura-Bold.ttf",
            "Jura-Light.ttf",
            "Jura-Medium.ttf",
            "Jura-Regular.ttf",
            "Jura-SemiBold.ttf",
            "JustAnotherHand-Regular.ttf",
            "JustMeAgainDownHere.ttf",
            "JustOldFashion.ttf",
            "K2D-Bold.ttf",
            "K2D-BoldItalic.ttf",
            "K2D-ExtraBold.ttf",
            "K2D-ExtraBoldItalic.ttf",
            "K2D-ExtraLight.ttf",
            "K2D-ExtraLightItalic.ttf",
            "K2D-Italic.ttf",
            "K2D-Light.ttf",
            "K2D-LightItalic.ttf",
            "K2D-Medium.ttf",
            "K2D-MediumItalic.ttf",
            "K2D-Regular.ttf",
            "K2D-SemiBold.ttf",
            "K2D-SemiBoldItalic.ttf",
            "K2D-Thin.ttf",
            "K2D-ThinItalic.ttf",
            "Kabeln.ttf",
            "Kabelu.ttf",
            "Kadwa-Bold.ttf",
            "Kadwa-Regular.ttf",
            "Kalam-Bold.ttf",
            "Kalam-Light.ttf",
            "Kalam-Regular.ttf",
            "Kameron-Bold.ttf",
            "Kameron-Regular.ttf",
            "Kanit-Black.ttf",
            "Kanit-BlackItalic.ttf",
            "Kanit-Bold.ttf",
            "Kanit-BoldItalic.ttf",
            "Kanit-ExtraBold.ttf",
            "Kanit-ExtraBoldItalic.ttf",
            "Kanit-ExtraLight.ttf",
            "Kanit-ExtraLightItalic.ttf",
            "Kanit-Italic.ttf",
            "Kanit-Light.ttf",
            "Kanit-LightItalic.ttf",
            "Kanit-Medium.ttf",
            "Kanit-MediumItalic.ttf",
            "Kanit-Regular.ttf",
            "Kanit-SemiBold.ttf",
            "Kanit-SemiBoldItalic.ttf",
            "Kanit-Thin.ttf",
            "Kanit-ThinItalic.ttf",
            "Karma-Bold.ttf",
            "Karma-Light.ttf",
            "Karma-Medium.ttf",
            "Karma-Regular.ttf",
            "Karma-SemiBold.ttf",
            "Katibeh-Regular.ttf",
            "KaushanScript-Regular.ttf",
            "Kavivanar-Regular.ttf",
            "Kavoon-Regular.ttf",
            "KeaniaOne-Regular.ttf",
            "Khand-Bold.ttf",
            "Khand-Light.ttf",
            "Khand-Medium.ttf",
            "Khand-Regular.ttf",
            "Khand-SemiBold.ttf",
            "Khyay-Regular.ttf",
            "KiteOne-Regular.ttf",
            "Knewave-Regular.ttf",
            "Kodchasan-Bold.ttf",
            "Kodchasan-BoldItalic.ttf",
            "Kodchasan-ExtraLight.ttf",
            "Kodchasan-ExtraLightItalic.ttf",
            "Kodchasan-Italic.ttf",
            "Kodchasan-Light.ttf",
            "Kodchasan-LightItalic.ttf",
            "Kodchasan-Medium.ttf",
            "Kodchasan-MediumItalic.ttf",
            "Kodchasan-Regular.ttf",
            "Kodchasan-SemiBold.ttf",
            "Kodchasan-SemiBoldItalic.ttf",
            "KoHo-Bold.ttf",
            "KoHo-BoldItalic.ttf",
            "KoHo-ExtraLight.ttf",
            "KoHo-ExtraLightItalic.ttf",
            "KoHo-Italic.ttf",
            "KoHo-Light.ttf",
            "KoHo-LightItalic.ttf",
            "KoHo-Medium.ttf",
            "KoHo-MediumItalic.ttf",
            "KoHo-Regular.ttf",
            "KoHo-SemiBold.ttf",
            "KoHo-SemiBoldItalic.ttf",
            "KottaOne-Regular.ttf",
            "Kranky-Regular.ttf",
            "Kreon-Bold.ttf",
            "Kreon-Light.ttf",
            "Kreon-Regular.ttf",
            "Kristi-Regular.ttf",
            "KronaOne-Regular.ttf",
            "Krub-Bold.ttf",
            "Krub-BoldItalic.ttf",
            "Krub-ExtraLight.ttf",
            "Krub-ExtraLightItalic.ttf",
            "Krub-Italic.ttf",
            "Krub-Light.ttf",
            "Krub-LightItalic.ttf",
            "Krub-Medium.ttf",
            "Krub-MediumItalic.ttf",
            "Krub-Regular.ttf",
            "Krub-SemiBold.ttf",
            "Krub-SemiBoldItalic.ttf",
            "Kurale-Regular.ttf",
            "LaBelleAurore.ttf",
            "Laila-Bold.ttf",
            "Laila-Light.ttf",
            "Laila-Medium.ttf",
            "Laila-Regular.ttf",
            "Laila-SemiBold.ttf",
            "Lalezar-Regular.ttf",
            "Lancelot-Regular.ttf",
            "LateefRegOT.ttf",
            "latinmodernMath.otf",
            "Lato-Black.ttf",
            "Lato-BlackItalic.ttf",
            "Lato-Bold.ttf",
            "Lato-BoldItalic.ttf",
            "Lato-ExtraBold.ttf",
            "Lato-ExtraBoldItalic.ttf",
            "Lato-ExtraLight.ttf",
            "Lato-ExtraLightItalic.ttf",
            "Lato-Italic.ttf",
            "Lato-Light.ttf",
            "Lato-LightItalic.ttf",
            "Lato-Medium.ttf",
            "Lato-MediumItalic.ttf",
            "Lato-Regular.ttf",
            "Lato-SemiBold.ttf",
            "Lato-SemiBoldItalic.ttf",
            "Lato-Thin.ttf",
            "Lato-ThinItalic.ttf",
            "LeckerliOne-Regular.ttf",
            "Ledger-Regular.ttf",
            "LeelaUIb.ttf",
            "LeelawUI.ttf",
            "LeelUIsl.ttf",
            "Lemon-Regular.ttf",
            "Lemonada-Bold.ttf",
            "Lemonada-Light.ttf",
            "Lemonada-Regular.ttf",
            "Lemonada-SemiBold.ttf",
            "LemonadaVFBeta.ttf",
            "LiberationSans-Bold.ttf",
            "LiberationSans-BoldItalic.ttf",
            "LiberationSans-Italic.ttf",
            "LiberationSans-Regular.ttf",
            "LibreBaskerville-Bold.ttf",
            "LibreBaskerville-Italic.ttf",
            "LibreBaskerville-Regular.ttf",
            "LibreCaslonText-Bold.ttf",
            "LibreCaslonText-Italic.ttf",
            "LibreCaslonText-Regular.ttf",
            "LibreFranklin-Black.ttf",
            "LibreFranklin-BlackItalic.ttf",
            "LibreFranklin-Bold.ttf",
            "LibreFranklin-BoldItalic.ttf",
            "LibreFranklin-ExtraBold.ttf",
            "LibreFranklin-ExtraBoldItalic.ttf",
            "LibreFranklin-ExtraLight.ttf",
            "LibreFranklin-ExtraLightItalic.ttf",
            "LibreFranklin-Italic.ttf",
            "LibreFranklin-Light.ttf",
            "LibreFranklin-LightItalic.ttf",
            "LibreFranklin-Medium.ttf",
            "LibreFranklin-MediumItalic.ttf",
            "LibreFranklin-Regular.ttf",
            "LibreFranklin-SemiBold.ttf",
            "LibreFranklin-SemiBoldItalic.ttf",
            "LibreFranklin-Thin.ttf",
            "LibreFranklin-ThinItalic.ttf",
            "LifeSavers-Bold.ttf",
            "LifeSavers-ExtraBold.ttf",
            "LifeSavers-Regular.ttf",
            "LilitaOne-Regular.ttf",
            "LilyScriptOne-Regular.ttf",
            "Limelight-Regular.ttf",
            "LindenHill-Italic.ttf",
            "LindenHill-Regular.ttf",
            "Literata-Italic.ttf",
            "Literata-Regular.ttf",
            "lmroman10-bold.otf",
            "lmroman10-bolditalic.otf",
            "lmroman10-italic.otf",
            "lmroman10-regular.otf",
            "lmromancaps10-oblique.otf",
            "lmromancaps10-regular.otf",
            "lmromandemi10-oblique.otf",
            "lmromandemi10-regular.otf",
            "lmromandunh10-oblique.otf",
            "lmromandunh10-regular.otf",
            "lmromanslant10-bold.otf",
            "lmromanslant10-regular.otf",
            "Lobster-Regular.ttf",
            "LobsterTwo-Bold.ttf",
            "LobsterTwo-BoldItalic.ttf",
            "LobsterTwo-Italic.ttf",
            "LobsterTwo-Regular.ttf",
            "LondrinaOutline-Regular.ttf",
            "LondrinaShadow-Regular.ttf",
            "LondrinaSketch-Regular.ttf",
            "LondrinaSolid-Black.ttf",
            "LondrinaSolid-Light.ttf",
            "LondrinaSolid-Regular.ttf",
            "LondrinaSolid-Thin.ttf",
            "Lora-Bold.ttf",
            "Lora-BoldItalic.ttf",
            "Lora-Italic.ttf",
            "Lora-Regular.ttf",
            "LovedbytheKing.ttf",
            "LoversQuarrel-Regular.ttf",
            "LoveYaLikeASister.ttf",
            "LuckiestGuy-Regular.ttf",
            "lucon.ttf",
            "Lustria-Regular.ttf",
            "l_10646.ttf",
            "Macondo-Regular.ttf",
            "MacondoSwashCaps-Regular.ttf",
            "Mada-Black.ttf",
            "Mada-Bold.ttf",
            "Mada-ExtraLight.ttf",
            "Mada-Light.ttf",
            "Mada-Medium.ttf",
            "Mada-Regular.ttf",
            "Mada-SemiBold.ttf",
            "Magra-Bold.ttf",
            "Magra-Regular.ttf",
            "MaidenOrange-Regular.ttf",
            "Maitree-Bold.ttf",
            "Maitree-ExtraLight.ttf",
            "Maitree-Light.ttf",
            "Maitree-Medium.ttf",
            "Maitree-Regular.ttf",
            "Maitree-SemiBold.ttf",
            "MajorMonoDisplay-Regular.ttf",
            "Mako-Regular.ttf",
            "malgunsl.ttf",
            "Mali-Bold.ttf",
            "Mali-BoldItalic.ttf",
            "Mali-ExtraLight.ttf",
            "Mali-ExtraLightItalic.ttf",
            "Mali-Italic.ttf",
            "Mali-Light.ttf",
            "Mali-LightItalic.ttf",
            "Mali-Medium.ttf",
            "Mali-MediumItalic.ttf",
            "Mali-Regular.ttf",
            "Mali-SemiBold.ttf",
            "Mali-SemiBoldItalic.ttf",
            "Manuale-Bold.ttf",
            "Manuale-BoldItalic.ttf",
            "Manuale-Italic.ttf",
            "Manuale-Medium.ttf",
            "Manuale-MediumItalic.ttf",
            "Manuale-Regular.ttf",
            "Manuale-SemiBold.ttf",
            "Manuale-SemiBoldItalic.ttf",
            "Marcellus-Regular.ttf",
            "MarcellusSC-Regular.ttf",
            "MarckScript-Regular.ttf",
            "Margarine-Regular.ttf",
            "MarkaziText-Roman-VF.ttf",
            "MarkaziText-VF.ttf",
            "MarkoOne-Regular.ttf",
            "Marmelad-Regular.ttf",
            "Martel-Bold.ttf",
            "Martel-DemiBold.ttf",
            "Martel-ExtraBold.ttf",
            "Martel-Heavy.ttf",
            "Martel-Light.ttf",
            "Martel-Regular.ttf",
            "Martel-UltraLight.ttf",
            "MartelSans-Black.ttf",
            "MartelSans-Bold.ttf",
            "MartelSans-ExtraBold.ttf",
            "MartelSans-ExtraLight.ttf",
            "MartelSans-Light.ttf",
            "MartelSans-Regular.ttf",
            "MartelSans-SemiBold.ttf",
            "Mate-Italic.ttf",
            "Mate-Regular.ttf",
            "MateSC-Regular.ttf",
            "MavenPro-Regular.ttf",
            "MavenProVFBeta.ttf",
            "McLaren-Regular.ttf",
            "Meddon.ttf",
            "MedievalSharp.ttf",
            "MedulaOne-Regular.ttf",
            "MeeraInimai-Regular.ttf",
            "Megrim.ttf",
            "MeieScript-Regular.ttf",
            "meresre.ttf",
            "MergeOne-Regular.ttf",
            "Merienda-Bold.ttf",
            "Merienda-Regular.ttf",
            "MeriendaOne-Regular.ttf",
            "Merriweather-Black.ttf",
            "Merriweather-BlackItalic.ttf",
            "Merriweather-Bold.ttf",
            "Merriweather-BoldItalic.ttf",
            "Merriweather-Italic.ttf",
            "Merriweather-Light.ttf",
            "Merriweather-LightItalic.ttf",
            "Merriweather-Regular.ttf",
            "MerriweatherSans-Bold.ttf",
            "MerriweatherSans-BoldItalic.ttf",
            "MerriweatherSans-ExtraBold.ttf",
            "MerriweatherSans-ExtraBoldItalic.ttf",
            "MerriweatherSans-Italic.ttf",
            "MerriweatherSans-Light.ttf",
            "MerriweatherSans-LightItalic.ttf",
            "MerriweatherSans-Regular.ttf",
            "MervaleScript-Regular.ttf",
            "MetalMania-Regular.ttf",
            "Metamorphous-Regular.ttf",
            "Metrophobic-Regular.ttf",
            "Miama-Regular.ttf",
            "Michroma.ttf",
            "micross.ttf",
            "Milonga-Regular.ttf",
            "Miltonian-Regular.ttf",
            "MiltonianTattoo-Regular.ttf",
            "Mina-Bold.ttf",
            "Mina-Regular.ttf",
            "Miniver-Regular.ttf",
            "Mirza-Bold.ttf",
            "Mirza-Medium.ttf",
            "Mirza-Regular.ttf",
            "Mirza-SemiBold.ttf",
            "MissFajardose-Regular.ttf",
            "Mitr-Bold.ttf",
            "Mitr-ExtraLight.ttf",
            "Mitr-Light.ttf",
            "Mitr-Medium.ttf",
            "Mitr-Regular.ttf",
            "Mitr-SemiBold.ttf",
            "Modak-Regular.ttf",
            "ModernAntiqua-Regular.ttf",
            "Mogra-Regular.ttf",
            "Molle-Regular.ttf",
            "Monda-Bold.ttf",
            "Monda-Regular.ttf",
            "Monofett.ttf",
            "MonsieurLaDoulaise-Regular.ttf",
            "Montaga-Regular.ttf",
            "Montez-Regular.ttf",
            "Montserrat-Black.ttf",
            "Montserrat-BlackItalic.ttf",
            "Montserrat-Bold.ttf",
            "Montserrat-BoldItalic.ttf",
            "Montserrat-ExtraBold.ttf",
            "Montserrat-ExtraBoldItalic.ttf",
            "Montserrat-ExtraLight.ttf",
            "Montserrat-ExtraLightItalic.ttf",
            "Montserrat-Italic.ttf",
            "Montserrat-Light.ttf",
            "Montserrat-LightItalic.ttf",
            "Montserrat-Medium.ttf",
            "Montserrat-MediumItalic.ttf",
            "Montserrat-Regular.ttf",
            "Montserrat-SemiBold.ttf",
            "Montserrat-SemiBoldItalic.ttf",
            "Montserrat-Thin.ttf",
            "Montserrat-ThinItalic.ttf",
            "MontserratAlternates-Black.ttf",
            "MontserratAlternates-BlackItalic.ttf",
            "MontserratAlternates-Bold.ttf",
            "MontserratAlternates-BoldItalic.ttf",
            "MontserratAlternates-ExtraBold.ttf",
            "MontserratAlternates-ExtraBoldItalic.ttf",
            "MontserratAlternates-ExtraLight.ttf",
            "MontserratAlternates-ExtraLightItalic.ttf",
            "MontserratAlternates-Italic.ttf",
            "MontserratAlternates-Light.ttf",
            "MontserratAlternates-LightItalic.ttf",
            "MontserratAlternates-Medium.ttf",
            "MontserratAlternates-MediumItalic.ttf",
            "MontserratAlternates-Regular.ttf",
            "MontserratAlternates-SemiBold.ttf",
            "MontserratAlternates-SemiBoldItalic.ttf",
            "MontserratAlternates-Thin.ttf",
            "MontserratAlternates-ThinItalic.ttf",
            "MontserratSubrayada-Bold.ttf",
            "MountainsofChristmas-Bold.ttf",
            "MountainsofChristmas-Regular.ttf",
            "MouseMemoirs-Regular.ttf",
            "Mplus1p-Black.ttf",
            "Mplus1p-Bold.ttf",
            "Mplus1p-ExtraBold.ttf",
            "Mplus1p-Light.ttf",
            "Mplus1p-Medium.ttf",
            "Mplus1p-Regular.ttf",
            "Mplus1p-Thin.ttf",
            "MrBedfort-Regular.ttf",
            "MrDafoe-Regular.ttf",
            "MrDeHaviland-Regular.ttf",
            "MrsSaintDelafield-Regular.ttf",
            "MrsSheppards-Regular.ttf",
            "Mukta-Bold.ttf",
            "Mukta-ExtraBold.ttf",
            "Mukta-ExtraLight.ttf",
            "Mukta-Light.ttf",
            "Mukta-Medium.ttf",
            "Mukta-Regular.ttf",
            "Mukta-SemiBold.ttf",
            "MuktaMahee-Bold.ttf",
            "MuktaMahee-ExtraBold.ttf",
            "MuktaMahee-ExtraLight.ttf",
            "MuktaMahee-Light.ttf",
            "MuktaMahee-Medium.ttf",
            "MuktaMahee-Regular.ttf",
            "MuktaMahee-SemiBold.ttf",
            "MuktaMalar-Bold.ttf",
            "MuktaMalar-ExtraBold.ttf",
            "MuktaMalar-ExtraLight.ttf",
            "MuktaMalar-Light.ttf",
            "MuktaMalar-Medium.ttf",
            "MuktaMalar-Regular.ttf",
            "MuktaMalar-SemiBold.ttf",
            "MuktaVaani-Bold.ttf",
            "MuktaVaani-ExtraBold.ttf",
            "MuktaVaani-ExtraLight.ttf",
            "MuktaVaani-Light.ttf",
            "MuktaVaani-Medium.ttf",
            "MuktaVaani-Regular.ttf",
            "MuktaVaani-SemiBold.ttf",
            "Muli-Italic.ttf",
            "Muli-Regular.ttf",
            "MysteryQuest-Regular.ttf",
            "NATS-Regular.ttf",
            "Neucha.ttf",
            "Neuton-Bold.ttf",
            "Neuton-ExtraBold.ttf",
            "Neuton-ExtraLight.ttf",
            "Neuton-Italic.ttf",
            "Neuton-Light.ttf",
            "Neuton-Regular.ttf",
            "NewRocker-Regular.ttf",
            "NewsCycle-Bold.ttf",
            "NewsCycle-Regular.ttf",
            "Niconne-Regular.ttf",
            "Niramit-Bold.ttf",
            "Niramit-BoldItalic.ttf",
            "Niramit-ExtraLight.ttf",
            "Niramit-ExtraLightItalic.ttf",
            "Niramit-Italic.ttf",
            "Niramit-Light.ttf",
            "Niramit-LightItalic.ttf",
            "Niramit-Medium.ttf",
            "Niramit-MediumItalic.ttf",
            "Niramit-Regular.ttf",
            "Niramit-SemiBold.ttf",
            "Niramit-SemiBoldItalic.ttf",
            "Nirmala.ttf",
            "NirmalaB.ttf",
            "NirmalaS.ttf",
            "NixieOne-Regular.ttf",
            "Nobile-Bold.ttf",
            "Nobile-BoldItalic.ttf",
            "Nobile-Italic.ttf",
            "Nobile-Medium.ttf",
            "Nobile-MediumItalic.ttf",
            "Nobile-Regular.ttf",
            "Norican-Regular.ttf",
            "Nosifer-Regular.ttf",
            "NothingYouCouldDo.ttf",
            "NoticiaText-Bold.ttf",
            "NoticiaText-BoldItalic.ttf",
            "NoticiaText-Italic.ttf",
            "NoticiaText-Regular.ttf",
            "NotoSans-Bold.ttf",
            "NotoSans-BoldItalic.ttf",
            "NotoSans-Italic.ttf",
            "NotoSans-Regular.ttf",
            "NotoSerif-Bold.ttf",
            "NotoSerif-BoldItalic.ttf",
            "NotoSerif-Italic.ttf",
            "NotoSerif-Regular.ttf",
            "NovaCut.ttf",
            "NovaFlat.ttf",
            "NovaMono.ttf",
            "NovaOval.ttf",
            "NovaRound.ttf",
            "NovaScript-Regular.ttf",
            "NovaSlim.ttf",
            "NovaSquare.ttf",
            "Numans-Regular.ttf",
            "Nunito-Black.ttf",
            "Nunito-BlackItalic.ttf",
            "Nunito-Bold.ttf",
            "Nunito-BoldItalic.ttf",
            "Nunito-ExtraBold.ttf",
            "Nunito-ExtraBoldItalic.ttf",
            "Nunito-ExtraLight.ttf",
            "Nunito-ExtraLightItalic.ttf",
            "Nunito-Italic.ttf",
            "Nunito-Light.ttf",
            "Nunito-LightItalic.ttf",
            "Nunito-Regular.ttf",
            "Nunito-SemiBold.ttf",
            "Nunito-SemiBoldItalic.ttf",
            "NunitoSans-Black.ttf",
            "NunitoSans-BlackItalic.ttf",
            "NunitoSans-Bold.ttf",
            "NunitoSans-BoldItalic.ttf",
            "NunitoSans-ExtraBold.ttf",
            "NunitoSans-ExtraBoldItalic.ttf",
            "NunitoSans-ExtraLight.ttf",
            "NunitoSans-ExtraLightItalic.ttf",
            "NunitoSans-Italic.ttf",
            "NunitoSans-Light.ttf",
            "NunitoSans-LightItalic.ttf",
            "NunitoSans-Regular.ttf",
            "NunitoSans-SemiBold.ttf",
            "NunitoSans-SemiBoldItalic.ttf",
            "Offside-Regular.ttf",
            "OFLGoudyStMTT-Italic.ttf",
            "OFLGoudyStMTT.ttf",
            "Oldenburg-Regular.ttf",
            "OldStandard-Bold.ttf",
            "OldStandard-Italic.ttf",
            "OldStandard-Regular.ttf",
            "OleoScript-Bold.ttf",
            "OleoScript-Regular.ttf",
            "OleoScriptSwashCaps-Bold.ttf",
            "OleoScriptSwashCaps-Regular.ttf",
            "OpenSans-Bold.ttf",
            "OpenSans-BoldItalic.ttf",
            "OpenSans-ExtraBold.ttf",
            "OpenSans-ExtraBoldItalic.ttf",
            "OpenSans-Italic.ttf",
            "OpenSans-Light.ttf",
            "OpenSans-LightItalic.ttf",
            "OpenSans-Regular.ttf",
            "OpenSans-SemiBold.ttf",
            "OpenSans-SemiBoldItalic.ttf",
            "OpenSansCondensed-Bold.ttf",
            "OpenSansCondensed-Light.ttf",
            "OpenSansCondensed-LightItalic.ttf",
            "OpenSansHebrew-Bold.ttf",
            "OpenSansHebrew-BoldItalic.ttf",
            "OpenSansHebrew-ExtraBold.ttf",
            "OpenSansHebrew-ExtraBoldItalic.ttf",
            "OpenSansHebrew-Italic.ttf",
            "OpenSansHebrew-Light.ttf",
            "OpenSansHebrew-LightItalic.ttf",
            "OpenSansHebrew-Regular.ttf",
            "OpenSansHebrewCondensed-Bold.ttf",
            "OpenSansHebrewCondensed-BoldItalic.ttf",
            "OpenSansHebrewCondensed-ExtraBold.ttf",
            "OpenSansHebrewCondensed-ExtraBoldItalic.ttf",
            "OpenSansHebrewCondensed-Italic.ttf",
            "OpenSansHebrewCondensed-Light.ttf",
            "OpenSansHebrewCondensed-LightItalic.ttf",
            "OpenSansHebrewCondensed-Regular.ttf",
            "Oranienbaum-Regular.ttf",
            "Oregano-Italic.ttf",
            "Oregano-Regular.ttf",
            "Orienta-Regular.ttf",
            "OriginalSurfer-Regular.ttf",
            "Oswald-Regular.ttf",
            "Overlock-Black.ttf",
            "Overlock-BlackItalic.ttf",
            "Overlock-Bold.ttf",
            "Overlock-BoldItalic.ttf",
            "Overlock-Italic.ttf",
            "Overlock-Regular.ttf",
            "OverlockSC-Regular.ttf",
            "Overpass-Black.ttf",
            "Overpass-BlackItalic.ttf",
            "Overpass-Bold.ttf",
            "Overpass-BoldItalic.ttf",
            "Overpass-ExtraBold.ttf",
            "Overpass-ExtraBoldItalic.ttf",
            "Overpass-ExtraLight.ttf",
            "Overpass-ExtraLightItalic.ttf",
            "Overpass-Italic.ttf",
            "Overpass-Light.ttf",
            "Overpass-LightItalic.ttf",
            "Overpass-Regular.ttf",
            "Overpass-SemiBold.ttf",
            "Overpass-SemiBoldItalic.ttf",
            "Overpass-Thin.ttf",
            "Overpass-ThinItalic.ttf",
            "OverpassMono-Bold.ttf",
            "OverpassMono-Light.ttf",
            "OverpassMono-Regular.ttf",
            "OverpassMono-SemiBold.ttf",
            "OvertheRainbow.ttf",
            "Ovo-Regular.ttf",
            "Oxygen-Bold.ttf",
            "Oxygen-Regular.ttf",
            "OxygenMono-Regular.ttf",
            "pala.ttf",
            "palab.ttf",
            "palabi.ttf",
            "palai.ttf",
            "PassionOne-Black.ttf",
            "PassionOne-Bold.ttf",
            "PassionOne-Regular.ttf",
            "PathwayGothicOne-Regular.ttf",
            "PatrickHand-Regular.ttf",
            "PatrickHandSC-Regular.ttf",
            "Pattaya-Regular.ttf",
            "PatuaOne-Regular.ttf",
            "Pavanam-Regular.ttf",
            "PaytoneOne-Regular.ttf",
            "Pecita.ttf",
            "Peralta-Regular.ttf",
            "PermanentMarker-Regular.ttf",
            "PetitFormalScript-Regular.ttf",
            "Petrona-Regular.ttf",
            "Philosopher-Bold.ttf",
            "Philosopher-BoldItalic.ttf",
            "Philosopher-Italic.ttf",
            "Philosopher-Regular.ttf",
            "Piedra-Regular.ttf",
            "PinyonScript-Regular.ttf",
            "PirataOne-Regular.ttf",
            "Plaster-Regular.ttf",
            "Play-Bold.ttf",
            "Play-Regular.ttf",
            "Playball-Regular.ttf",
            "PlayfairDisplay-Black.ttf",
            "PlayfairDisplay-BlackItalic.ttf",
            "PlayfairDisplay-Bold.ttf",
            "PlayfairDisplay-BoldItalic.ttf",
            "PlayfairDisplay-Italic.ttf",
            "PlayfairDisplay-Regular.ttf",
            "PlayfairDisplaySC-Black.ttf",
            "PlayfairDisplaySC-BlackItalic.ttf",
            "PlayfairDisplaySC-Bold.ttf",
            "PlayfairDisplaySC-BoldItalic.ttf",
            "PlayfairDisplaySC-Italic.ttf",
            "PlayfairDisplaySC-Regular.ttf",
            "Podkova-Bold.ttf",
            "Podkova-ExtraBold.ttf",
            "Podkova-Medium.ttf",
            "Podkova-Regular.ttf",
            "Podkova-SemiBold.ttf",
            "PodkovaVFBeta.ttf",
            "PoetsenOne-Regular.ttf",
            "PoiretOne-Regular.ttf",
            "PollerOne.ttf",
            "Poly-Italic.ttf",
            "Poly-Regular.ttf",
            "Pompiere-Regular.ttf",
            "PontanoSans-Regular.ttf",
            "Poppins-Black.ttf",
            "Poppins-BlackItalic.ttf",
            "Poppins-Bold.ttf",
            "Poppins-BoldItalic.ttf",
            "Poppins-ExtraBold.ttf",
            "Poppins-ExtraBoldItalic.ttf",
            "Poppins-ExtraLight.ttf",
            "Poppins-ExtraLightItalic.ttf",
            "Poppins-Italic.ttf",
            "Poppins-Light.ttf",
            "Poppins-LightItalic.ttf",
            "Poppins-Medium.ttf",
            "Poppins-MediumItalic.ttf",
            "Poppins-Regular.ttf",
            "Poppins-SemiBold.ttf",
            "Poppins-SemiBoldItalic.ttf",
            "Poppins-Thin.ttf",
            "Poppins-ThinItalic.ttf",
            "PortLligatSans-Regular.ttf",
            "PortLligatSlab-Regular.ttf",
            "PosterB_.ttf",
            "PostNoBillsColombo-Bold.ttf",
            "PostNoBillsColombo-ExtraBold.ttf",
            "PostNoBillsColombo-Light.ttf",
            "PostNoBillsColombo-Medium.ttf",
            "PostNoBillsColombo-Regular.ttf",
            "PostNoBillsColombo-SemiBold.ttf",
            "PostNoBillsJaffna-Bold.ttf",
            "PostNoBillsJaffna-ExtraBold.ttf",
            "PostNoBillsJaffna-Light.ttf",
            "PostNoBillsJaffna-Medium.ttf",
            "PostNoBillsJaffna-Regular.ttf",
            "PostNoBillsJaffna-SemiBold.ttf",
            "PragatiNarrow-Bold.ttf",
            "PragatiNarrow-Regular.ttf",
            "Prata-Regular.ttf",
            "PressStart2P-Regular.ttf",
            "Pridi-Bold.ttf",
            "Pridi-ExtraLight.ttf",
            "Pridi-Light.ttf",
            "Pridi-Medium.ttf",
            "Pridi-Regular.ttf",
            "Pridi-SemiBold.ttf",
            "PrincessSofia-Regular.ttf",
            "Prociono-Regular.ttf",
            "Prompt-Black.ttf",
            "Prompt-BlackItalic.ttf",
            "Prompt-Bold.ttf",
            "Prompt-BoldItalic.ttf",
            "Prompt-ExtraBold.ttf",
            "Prompt-ExtraBoldItalic.ttf",
            "Prompt-ExtraLight.ttf",
            "Prompt-ExtraLightItalic.ttf",
            "Prompt-Italic.ttf",
            "Prompt-Light.ttf",
            "Prompt-LightItalic.ttf",
            "Prompt-Medium.ttf",
            "Prompt-MediumItalic.ttf",
            "Prompt-Regular.ttf",
            "Prompt-SemiBold.ttf",
            "Prompt-SemiBoldItalic.ttf",
            "Prompt-Thin.ttf",
            "Prompt-ThinItalic.ttf",
            "ProstoOne-Regular.ttf",
            "ProzaLibre-Bold.ttf",
            "ProzaLibre-BoldItalic.ttf",
            "ProzaLibre-ExtraBold.ttf",
            "ProzaLibre-ExtraBoldItalic.ttf",
            "ProzaLibre-Italic.ttf",
            "ProzaLibre-Medium.ttf",
            "ProzaLibre-MediumItalic.ttf",
            "ProzaLibre-Regular.ttf",
            "ProzaLibre-SemiBold.ttf",
            "ProzaLibre-SemiBoldItalic.ttf",
            "PTM55FT.ttf",
            "PT_Sans-Caption-Web-Bold.ttf",
            "PT_Sans-Caption-Web-Regular.ttf",
            "PT_Sans-Narrow-Web-Bold.ttf",
            "PT_Sans-Narrow-Web-Regular.ttf",
            "PT_Sans-Web-Bold.ttf",
            "PT_Sans-Web-BoldItalic.ttf",
            "PT_Sans-Web-Italic.ttf",
            "PT_Sans-Web-Regular.ttf",
            "PT_Serif-Caption-Web-Italic.ttf",
            "PT_Serif-Caption-Web-Regular.ttf",
            "PT_Serif-Web-Bold.ttf",
            "PT_Serif-Web-BoldItalic.ttf",
            "PT_Serif-Web-Italic.ttf",
            "PT_Serif-Web-Regular.ttf",
            "Puritan-Bold.ttf",
            "Puritan-BoldItalic.ttf",
            "Puritan-Italic.ttf",
            "Puritan-Regular.ttf",
            "PurplePurse-Regular.ttf",
            "Pushster-Regular.ttf",
            "Quando-Regular.ttf",
            "Quantico-Bold.ttf",
            "Quantico-BoldItalic.ttf",
            "Quantico-Italic.ttf",
            "Quantico-Regular.ttf",
            "Quattrocento-Bold.ttf",
            "Quattrocento-Regular.ttf",
            "QuattrocentoSans-Bold.ttf",
            "QuattrocentoSans-BoldItalic.ttf",
            "QuattrocentoSans-Italic.ttf",
            "QuattrocentoSans-Regular.ttf",
            "Questrial-Regular.ttf",
            "Quicksand-Bold.ttf",
            "Quicksand-Light.ttf",
            "Quicksand-Medium.ttf",
            "Quicksand-Regular.ttf",
            "Quintessential-Regular.ttf",
            "Qwigley-Regular.ttf",
            "RacingSansOne-Regular.ttf",
            "Radley-Italic.ttf",
            "Radley-Regular.ttf",
            "Rajdhani-Bold.ttf",
            "Rajdhani-Light.ttf",
            "Rajdhani-Medium.ttf",
            "Rajdhani-Regular.ttf",
            "Rajdhani-SemiBold.ttf",
            "Rakkas-Regular.ttf",
            "Raleway-Black.ttf",
            "Raleway-BlackItalic.ttf",
            "Raleway-Bold.ttf",
            "Raleway-BoldItalic.ttf",
            "Raleway-ExtraBold.ttf",
            "Raleway-ExtraBoldItalic.ttf",
            "Raleway-ExtraLight.ttf",
            "Raleway-ExtraLightItalic.ttf",
            "Raleway-Italic.ttf",
            "Raleway-Light.ttf",
            "Raleway-LightItalic.ttf",
            "Raleway-Medium.ttf",
            "Raleway-MediumItalic.ttf",
            "Raleway-Regular.ttf",
            "Raleway-SemiBold.ttf",
            "Raleway-SemiBoldItalic.ttf",
            "Raleway-Thin.ttf",
            "Raleway-ThinItalic.ttf",
            "RalewayDots-Regular.ttf",
            "Rambla-Bold.ttf",
            "Rambla-BoldItalic.ttf",
            "Rambla-Italic.ttf",
            "Rambla-Regular.ttf",
            "RammettoOne-Regular.ttf",
            "Ranchers-Regular.ttf",
            "Rancho-Regular.ttf",
            "Ranga-Bold.ttf",
            "Ranga-Regular.ttf",
            "Rasa-Bold.ttf",
            "Rasa-Light.ttf",
            "Rasa-Medium.ttf",
            "Rasa-Regular.ttf",
            "Rasa-SemiBold.ttf",
            "Rationale-Regular.ttf",
            "RedHatDisplay-Black.ttf",
            "RedHatDisplay-BlackItalic.ttf",
            "RedHatDisplay-Bold.ttf",
            "RedHatDisplay-BoldItalic.ttf",
            "RedHatDisplay-Italic.ttf",
            "RedHatDisplay-Medium.ttf",
            "RedHatDisplay-MediumItalic.ttf",
            "RedHatDisplay-Regular.ttf",
            "RedHatText-Bold.ttf",
            "RedHatText-BoldItalic.ttf",
            "RedHatText-Italic.ttf",
            "RedHatText-Medium.ttf",
            "RedHatText-MediumItalic.ttf",
            "RedHatText-Regular.ttf",
            "Redressed-Regular.ttf",
            "ReemKufi-Regular.ttf",
            "ReenieBeanie.ttf",
            "Revalia-Regular.ttf",
            "RhodiumLibre-Regular.ttf",
            "Ribeye-Regular.ttf",
            "RibeyeMarrow-Regular.ttf",
            "Righteous-Regular.ttf",
            "Risque-Regular.ttf",
            "Roboto-Black.ttf",
            "Roboto-BlackItalic.ttf",
            "Roboto-Bold.ttf",
            "Roboto-BoldItalic.ttf",
            "Roboto-Italic.ttf",
            "Roboto-Light.ttf",
            "Roboto-LightItalic.ttf",
            "Roboto-Medium.ttf",
            "Roboto-MediumItalic.ttf",
            "Roboto-Regular.ttf",
            "Roboto-Thin.ttf",
            "Roboto-ThinItalic.ttf",
            "RobotoCondensed-Bold.ttf",
            "RobotoCondensed-BoldItalic.ttf",
            "RobotoCondensed-Italic.ttf",
            "RobotoCondensed-Light.ttf",
            "RobotoCondensed-LightItalic.ttf",
            "RobotoCondensed-Regular.ttf",
            "RobotoMono-Bold.ttf",
            "RobotoMono-BoldItalic.ttf",
            "RobotoMono-Italic.ttf",
            "RobotoMono-Light.ttf",
            "RobotoMono-LightItalic.ttf",
            "RobotoMono-Medium.ttf",
            "RobotoMono-MediumItalic.ttf",
            "RobotoMono-Regular.ttf",
            "RobotoMono-Thin.ttf",
            "RobotoMono-ThinItalic.ttf",
            "RobotoSlab-Bold.ttf",
            "RobotoSlab-Light.ttf",
            "RobotoSlab-Regular.ttf",
            "RobotoSlab-Thin.ttf",
            "Rochester-Regular.ttf",
            "RockSalt-Regular.ttf",
            "Rokkitt-Black.ttf",
            "Rokkitt-Bold.ttf",
            "Rokkitt-ExtraBold.ttf",
            "Rokkitt-ExtraLight.ttf",
            "Rokkitt-Light.ttf",
            "Rokkitt-Medium.ttf",
            "Rokkitt-Regular.ttf",
            "Rokkitt-SemiBold.ttf",
            "Rokkitt-Thin.ttf",
            "RokkittVFBeta.ttf",
            "Romanesco-Regular.ttf",
            "RopaSans-Italic.ttf",
            "RopaSans-Regular.ttf",
            "Rosario-Bold.ttf",
            "Rosario-BoldItalic.ttf",
            "Rosario-Italic.ttf",
            "Rosario-Regular.ttf",
            "Rosarivo-Italic.ttf",
            "Rosarivo-Regular.ttf",
            "RougeScript-Regular.ttf",
            "RoundedMplus1c-Black.ttf",
            "RoundedMplus1c-Bold.ttf",
            "RoundedMplus1c-ExtraBold.ttf",
            "RoundedMplus1c-Light.ttf",
            "RoundedMplus1c-Medium.ttf",
            "RoundedMplus1c-Regular.ttf",
            "RoundedMplus1c-Thin.ttf",
            "RozhaOne-Regular.ttf",
            "Rubik-Black.ttf",
            "Rubik-BlackItalic.ttf",
            "Rubik-Bold.ttf",
            "Rubik-BoldItalic.ttf",
            "Rubik-Italic.ttf",
            "Rubik-Light.ttf",
            "Rubik-LightItalic.ttf",
            "Rubik-Medium.ttf",
            "Rubik-MediumItalic.ttf",
            "Rubik-Regular.ttf",
            "RubikOne-Regular.ttf",
            "Ruda-Black.ttf",
            "Ruda-Bold.ttf",
            "Ruda-Regular.ttf",
            "Rufina-Bold.ttf",
            "Rufina-Regular.ttf",
            "RugeBoogie-Regular.ttf",
            "Ruluko-Regular.ttf",
            "RumRaisin-Regular.ttf",
            "RuslanDisplay.ttf",
            "RussoOne-Regular.ttf",
            "Ruthie-Regular.ttf",
            "Rye-Regular.ttf",
            "Sacramento-Regular.ttf",
            "Sahitya-Bold.ttf",
            "Sahitya-Regular.ttf",
            "Sail-Regular.ttf",
            "Saira-Black.ttf",
            "Saira-Bold.ttf",
            "Saira-ExtraBold.ttf",
            "Saira-ExtraLight.ttf",
            "Saira-Light.ttf",
            "Saira-Medium.ttf",
            "Saira-Regular.ttf",
            "Saira-SemiBold.ttf",
            "Saira-Thin.ttf",
            "SairaCondensed-Black.ttf",
            "SairaCondensed-Bold.ttf",
            "SairaCondensed-ExtraBold.ttf",
            "SairaCondensed-ExtraLight.ttf",
            "SairaCondensed-Light.ttf",
            "SairaCondensed-Medium.ttf",
            "SairaCondensed-Regular.ttf",
            "SairaCondensed-SemiBold.ttf",
            "SairaCondensed-Thin.ttf",
            "SairaExtraCondensed-Black.ttf",
            "SairaExtraCondensed-Bold.ttf",
            "SairaExtraCondensed-ExtraBold.ttf",
            "SairaExtraCondensed-ExtraLight.ttf",
            "SairaExtraCondensed-Light.ttf",
            "SairaExtraCondensed-Medium.ttf",
            "SairaExtraCondensed-Regular.ttf",
            "SairaExtraCondensed-SemiBold.ttf",
            "SairaExtraCondensed-Thin.ttf",
            "SairaSemiCondensed-Black.ttf",
            "SairaSemiCondensed-Bold.ttf",
            "SairaSemiCondensed-ExtraBold.ttf",
            "SairaSemiCondensed-ExtraLight.ttf",
            "SairaSemiCondensed-Light.ttf",
            "SairaSemiCondensed-Medium.ttf",
            "SairaSemiCondensed-Regular.ttf",
            "SairaSemiCondensed-SemiBold.ttf",
            "SairaSemiCondensed-Thin.ttf",
            "Sancreek-Regular.ttf",
            "Sansation-Bold.ttf",
            "Sansation-BoldItalic.ttf",
            "Sansation-Italic.ttf",
            "Sansation-Light.ttf",
            "Sansation-LightItalic.ttf",
            "Sansation-Regular.ttf",
            "Sansita-Black.ttf",
            "Sansita-BlackItalic.ttf",
            "Sansita-Bold.ttf",
            "Sansita-BoldItalic.ttf",
            "Sansita-ExtraBold.ttf",
            "Sansita-ExtraBoldItalic.ttf",
            "Sansita-Italic.ttf",
            "Sansita-Regular.ttf",
            "SansitaOne-Regular.ttf",
            "Sarabun-Bold.ttf",
            "Sarabun-BoldItalic.ttf",
            "Sarabun-ExtraBold.ttf",
            "Sarabun-ExtraBoldItalic.ttf",
            "Sarabun-ExtraLight.ttf",
            "Sarabun-ExtraLightItalic.ttf",
            "Sarabun-Italic.ttf",
            "Sarabun-Light.ttf",
            "Sarabun-LightItalic.ttf",
            "Sarabun-Medium.ttf",
            "Sarabun-MediumItalic.ttf",
            "Sarabun-Regular.ttf",
            "Sarabun-SemiBold.ttf",
            "Sarabun-SemiBoldItalic.ttf",
            "Sarabun-Thin.ttf",
            "Sarabun-ThinItalic.ttf",
            "Sarala-Bold.ttf",
            "Sarala-Regular.ttf",
            "Sarina-Regular.ttf",
            "Sarpanch-Black.ttf",
            "Sarpanch-Bold.ttf",
            "Sarpanch-ExtraBold.ttf",
            "Sarpanch-Medium.ttf",
            "Sarpanch-Regular.ttf",
            "Sarpanch-SemiBold.ttf",
            "Satisfy-Regular.ttf",
            "SawarabiGothic-Regular.ttf",
            "Scada-Bold.ttf",
            "Scada-BoldItalic.ttf",
            "Scada-Italic.ttf",
            "Scada-Regular.ttf",
            "Scheherazade-Bold.ttf",
            "Scheherazade-Regular.ttf",
            "Schoolbell-Regular.ttf",
            "ScopeOne-Regular.ttf",
            "SeaweedScript-Regular.ttf",
            "SecularOne-Regular.ttf",
            "Sedan-Italic.ttf",
            "Sedan-Regular.ttf",
            "SedanSC-Regular.ttf",
            "SedgwickAve-Regular.ttf",
            "SedgwickAveDisplay-Regular.ttf",
            "segoepr.ttf",
            "segoeprb.ttf",
            "segoesc.ttf",
            "segoescb.ttf",
            "segoeui.ttf",
            "segoeuib.ttf",
            "segoeuii.ttf",
            "segoeuil.ttf",
            "segoeuisl.ttf",
            "segoeuiz.ttf",
            "seguibl.ttf",
            "seguibli.ttf",
            "seguiemj.ttf",
            "seguihis.ttf",
            "seguili.ttf",
            "seguisb.ttf",
            "seguisbi.ttf",
            "seguisli.ttf",
            "seguisym.ttf",
            "SerifBd_.ttf",
            "SerifIt_.ttf",
            "SerifRm_.ttf",
            "Sevillana-Regular.ttf",
            "SeymourOne-Regular.ttf",
            "SFProDisplay-Black.ttf",
            "SFProDisplay-Bold.ttf",
            "SFProDisplay-Heavy.ttf",
            "SFProDisplay-Light.ttf",
            "SFProDisplay-Medium.ttf",
            "SFProDisplay-Regular.ttf",
            "SFProDisplay-Semibold.ttf",
            "SFProDisplay-Thin.ttf",
            "SFProDisplay-Ultralight.ttf",
            "SFProText-Bold.ttf",
            "SFProText-Heavy.ttf",
            "SFProText-Light.ttf",
            "SFProText-Medium.ttf",
            "SFProText-Regular.ttf",
            "SFProText-Semibold.ttf",
            "ShadowsIntoLight.ttf",
            "ShadowsIntoLightTwo-Regular.ttf",
            "Shanti-Regular.ttf",
            "Share-Bold.ttf",
            "Share-BoldItalic.ttf",
            "Share-Italic.ttf",
            "Share-Regular.ttf",
            "ShareTech-Regular.ttf",
            "ShareTechMono-Regular.ttf",
            "ShipporiMincho-Bold.ttf",
            "ShipporiMincho-ExtraBold.ttf",
            "ShipporiMincho-Medium.ttf",
            "ShipporiMincho-Regular.ttf",
            "ShipporiMincho-SemiBold.ttf",
            "ShortStack-Regular.ttf",
            "Shrikhand-Regular.ttf",
            "SigmarOne-Regular.ttf",
            "Signika-Bold.ttf",
            "Signika-Light.ttf",
            "Signika-Regular.ttf",
            "Signika-SemiBold.ttf",
            "SignikaNegative-Bold.ttf",
            "SignikaNegative-Light.ttf",
            "SignikaNegative-Regular.ttf",
            "SignikaNegative-SemiBold.ttf",
            "Simonetta-Black.ttf",
            "Simonetta-BlackItalic.ttf",
            "Simonetta-Italic.ttf",
            "Simonetta-Regular.ttf",
            "Sintony-Bold.ttf",
            "Sintony-Regular.ttf",
            "SirinStencil-Regular.ttf",
            "SI_FONT.TTF",
            "Skranji-Bold.ttf",
            "Skranji-Regular.ttf",
            "Slabo13px-Regular.ttf",
            "Slabo27px-Regular.ttf",
            "Slackey-Regular.ttf",
            "Smokum-Regular.ttf",
            "Smythe-Regular.ttf",
            "Sniglet-ExtraBold.ttf",
            "Sniglet-Regular.ttf",
            "Snippet.ttf",
            "SnowburstOne-Regular.ttf",
            "SofadiOne-Regular.ttf",
            "Sofia-Regular.ttf",
            "Solway-Bold.ttf",
            "Solway-ExtraBold.ttf",
            "Solway-Light.ttf",
            "Solway-Medium.ttf",
            "Solway-Regular.ttf",
            "SonsieOne-Regular.ttf",
            "SortsMillGoudy-Italic.ttf",
            "SortsMillGoudy-Regular.ttf",
            "SourceCodePro-Black.ttf",
            "SourceCodePro-Bold.ttf",
            "SourceCodePro-ExtraLight.ttf",
            "SourceCodePro-Light.ttf",
            "SourceCodePro-Medium.ttf",
            "SourceCodePro-Regular.ttf",
            "SourceCodePro-SemiBold.ttf",
            "SourceSansPro-Black.ttf",
            "SourceSansPro-BlackItalic.ttf",
            "SourceSansPro-Bold.ttf",
            "SourceSansPro-BoldItalic.ttf",
            "SourceSansPro-ExtraLight.ttf",
            "SourceSansPro-ExtraLightItalic.ttf",
            "SourceSansPro-Italic.ttf",
            "SourceSansPro-Light.ttf",
            "SourceSansPro-LightItalic.ttf",
            "SourceSansPro-Regular.ttf",
            "SourceSansPro-SemiBold.ttf",
            "SourceSansPro-SemiBoldItalic.ttf",
            "SourceSerifPro-Black.ttf",
            "SourceSerifPro-Bold.ttf",
            "SourceSerifPro-ExtraLight.ttf",
            "SourceSerifPro-Light.ttf",
            "SourceSerifPro-Regular.ttf",
            "SourceSerifPro-SemiBold.ttf",
            "Souvnrdi.ttf",
            "Souvnrl.ttf",
            "Souvnrli.ttf",
            "SpaceMono-Bold.ttf",
            "SpaceMono-BoldItalic.ttf",
            "SpaceMono-Italic.ttf",
            "SpaceMono-Regular.ttf",
            "SpecialElite-Regular.ttf",
            "Spectral-Bold.ttf",
            "Spectral-BoldItalic.ttf",
            "Spectral-ExtraBold.ttf",
            "Spectral-ExtraBoldItalic.ttf",
            "Spectral-ExtraLight.ttf",
            "Spectral-ExtraLightItalic.ttf",
            "Spectral-Italic.ttf",
            "Spectral-Light.ttf",
            "Spectral-LightItalic.ttf",
            "Spectral-Medium.ttf",
            "Spectral-MediumItalic.ttf",
            "Spectral-Regular.ttf",
            "Spectral-SemiBold.ttf",
            "Spectral-SemiBoldItalic.ttf",
            "SpectralSC-Bold.ttf",
            "SpectralSC-BoldItalic.ttf",
            "SpectralSC-ExtraBold.ttf",
            "SpectralSC-ExtraBoldItalic.ttf",
            "SpectralSC-ExtraLight.ttf",
            "SpectralSC-ExtraLightItalic.ttf",
            "SpectralSC-Italic.ttf",
            "SpectralSC-Light.ttf",
            "SpectralSC-LightItalic.ttf",
            "SpectralSC-Medium.ttf",
            "SpectralSC-MediumItalic.ttf",
            "SpectralSC-Regular.ttf",
            "SpectralSC-SemiBold.ttf",
            "SpectralSC-SemiBoldItalic.ttf",
            "SpicyRice-Regular.ttf",
            "Spinnaker-Regular.ttf",
            "Spirax-Regular.ttf",
            "Sriracha-Regular.ttf",
            "Srisakdi-Bold.ttf",
            "Srisakdi-Regular.ttf",
            "Staatliches-Regular.ttf",
            "Stalemate-Regular.ttf",
            "StalinOne-Regular.ttf",
            "StardosStencil-Bold.ttf",
            "StardosStencil-Regular.ttf",
            "StintUltraCondensed-Regular.ttf",
            "StintUltraExpanded-Regular.ttf",
            "Stoke-Light.ttf",
            "Stoke-Regular.ttf",
            "Strait-Regular.ttf",
            "Strong-Regular.ttf",
            "SueEllenFrancisco.ttf",
            "Sumana-Bold.ttf",
            "Sumana-Regular.ttf",
            "Sunshiney-Regular.ttf",
            "SupermercadoOne-Regular.ttf",
            "SwankyandMooMoo.ttf",
            "sylfaen.ttf",
            "Syncopate-Bold.ttf",
            "Syncopate-Regular.ttf",
            "tahoma.ttf",
            "tahomabd.ttf",
            "Tajawal-Black.ttf",
            "Tajawal-Bold.ttf",
            "Tajawal-ExtraBold.ttf",
            "Tajawal-ExtraLight.ttf",
            "Tajawal-Light.ttf",
            "Tajawal-Medium.ttf",
            "Tajawal-Regular.ttf",
            "Tangerine-Bold.ttf",
            "Tangerine-Regular.ttf",
            "Tauri-Regular.ttf",
            "Taviraj-Black.ttf",
            "Taviraj-BlackItalic.ttf",
            "Taviraj-Bold.ttf",
            "Taviraj-BoldItalic.ttf",
            "Taviraj-ExtraBold.ttf",
            "Taviraj-ExtraBoldItalic.ttf",
            "Taviraj-ExtraLight.ttf",
            "Taviraj-ExtraLightItalic.ttf",
            "Taviraj-Italic.ttf",
            "Taviraj-Light.ttf",
            "Taviraj-LightItalic.ttf",
            "Taviraj-Medium.ttf",
            "Taviraj-MediumItalic.ttf",
            "Taviraj-Regular.ttf",
            "Taviraj-SemiBold.ttf",
            "Taviraj-SemiBoldItalic.ttf",
            "Taviraj-Thin.ttf",
            "Taviraj-ThinItalic.ttf",
            "Teko-Bold.ttf",
            "Teko-Light.ttf",
            "Teko-Medium.ttf",
            "Teko-Regular.ttf",
            "Teko-SemiBold.ttf",
            "Telex-Regular.ttf",
            "TenorSans-Regular.ttf",
            "TerminalDosis-Bold.ttf",
            "TerminalDosis-ExtraBold.ttf",
            "TerminalDosis-ExtraLight.ttf",
            "TerminalDosis-Light.ttf",
            "TerminalDosis-Medium.ttf",
            "TerminalDosis-Regular.ttf",
            "TerminalDosis-SemiBold.ttf",
            "TextMeOne-Regular.ttf",
            "Thabit-Bold.ttf",
            "Thabit-BoldOblique.ttf",
            "Thabit-Oblique.ttf",
            "Thabit.ttf",
            "Thasadith-Bold.ttf",
            "Thasadith-BoldItalic.ttf",
            "Thasadith-Italic.ttf",
            "Thasadith-Regular.ttf",
            "TheGirlNextDoor.ttf",
            "Tienne-Black.ttf",
            "Tienne-Bold.ttf",
            "Tienne-Regular.ttf",
            "Tillana-Bold.ttf",
            "Tillana-ExtraBold.ttf",
            "Tillana-Medium.ttf",
            "Tillana-Regular.ttf",
            "Tillana-SemiBold.ttf",
            "times.ttf",
            "timesbd.ttf",
            "timesbi.ttf",
            "timesi.ttf",
            "TIMESS__.ttf",
            "Tinos-Bold.ttf",
            "Tinos-BoldItalic.ttf",
            "Tinos-Italic.ttf",
            "Tinos-Regular.ttf",
            "TitanOne-Regular.ttf",
            "TitilliumWeb-Black.ttf",
            "TitilliumWeb-Bold.ttf",
            "TitilliumWeb-BoldItalic.ttf",
            "TitilliumWeb-ExtraLight.ttf",
            "TitilliumWeb-ExtraLightItalic.ttf",
            "TitilliumWeb-Italic.ttf",
            "TitilliumWeb-Light.ttf",
            "TitilliumWeb-LightItalic.ttf",
            "TitilliumWeb-Regular.ttf",
            "TitilliumWeb-SemiBold.ttf",
            "TitilliumWeb-SemiBoldItalic.ttf",
            "trebuc.ttf",
            "trebucbd.ttf",
            "trebucbi.ttf",
            "trebucit.ttf",
            "Trirong-Black.ttf",
            "Trirong-BlackItalic.ttf",
            "Trirong-Bold.ttf",
            "Trirong-BoldItalic.ttf",
            "Trirong-ExtraBold.ttf",
            "Trirong-ExtraBoldItalic.ttf",
            "Trirong-ExtraLight.ttf",
            "Trirong-ExtraLightItalic.ttf",
            "Trirong-Italic.ttf",
            "Trirong-Light.ttf",
            "Trirong-LightItalic.ttf",
            "Trirong-Medium.ttf",
            "Trirong-MediumItalic.ttf",
            "Trirong-Regular.ttf",
            "Trirong-SemiBold.ttf",
            "Trirong-SemiBoldItalic.ttf",
            "Trirong-Thin.ttf",
            "Trirong-ThinItalic.ttf",
            "Trocchi-Regular.ttf",
            "Trochut-Bold.ttf",
            "Trochut-Italic.ttf",
            "Trochut-Regular.ttf",
            "Trykker-Regular.ttf",
            "Tuffy-Bold.ttf",
            "Tuffy-BoldItalic.ttf",
            "Tuffy-Italic.ttf",
            "Tuffy-Regular.ttf",
            "TulpenOne-Regular.ttf",
            "Ubuntu-Bold.ttf",
            "Ubuntu-BoldItalic.ttf",
            "Ubuntu-Italic.ttf",
            "Ubuntu-Light.ttf",
            "Ubuntu-LightItalic.ttf",
            "Ubuntu-Medium.ttf",
            "Ubuntu-MediumItalic.ttf",
            "Ubuntu-Regular.ttf",
            "UbuntuCondensed-Regular.ttf",
            "UbuntuMono-Bold.ttf",
            "UbuntuMono-BoldItalic.ttf",
            "UbuntuMono-Italic.ttf",
            "UbuntuMono-Regular.ttf",
            "Ultra-Regular.ttf",
            "UncialAntiqua-Regular.ttf",
            "Underdog-Regular.ttf",
            "UnicaOne-Regular.ttf",
            "UnifrakturCook-Bold.ttf",
            "UnifrakturMaguntia-Book.ttf",
            "Unkempt-Bold.ttf",
            "Unkempt-Regular.ttf",
            "Unlock-Regular.ttf",
            "Unna-Bold.ttf",
            "Unna-BoldItalic.ttf",
            "Unna-Italic.ttf",
            "Unna-Regular.ttf",
            "VampiroOne-Regular.ttf",
            "Varela-Regular.ttf",
            "VarelaRound-Regular.ttf",
            "Varta-Bold.ttf",
            "Varta-Light.ttf",
            "Varta-Regular.ttf",
            "Varta-SemiBold.ttf",
            "VastShadow-Regular.ttf",
            "verdana.ttf",
            "verdanab.ttf",
            "verdanai.ttf",
            "verdanaz.ttf",
            "VesperLibre-Bold.ttf",
            "VesperLibre-Heavy.ttf",
            "VesperLibre-Medium.ttf",
            "VesperLibre-Regular.ttf",
            "Vibur-Regular.ttf",
            "Vidaloka-Regular.ttf",
            "Viga-Regular.ttf",
            "Voces-Regular.ttf",
            "Volkhov-Bold.ttf",
            "Volkhov-BoldItalic.ttf",
            "Volkhov-Italic.ttf",
            "Volkhov-Regular.ttf",
            "Vollkorn-Italic.ttf",
            "Vollkorn-Regular.ttf",
            "Voltaire-Regular.ttf",
            "VT323-Regular.ttf",
            "WaitingfortheSunrise.ttf",
            "Wallpoet-Regular.ttf",
            "WalterTurncoat-Regular.ttf",
            "Warnes-Regular.ttf",
            "Wellfleet-Regular.ttf",
            "WendyOne-Regular.ttf",
            "WireOne.ttf",
            "WorkSans-Black.ttf",
            "WorkSans-Bold.ttf",
            "WorkSans-ExtraBold.ttf",
            "WorkSans-ExtraLight.ttf",
            "WorkSans-Light.ttf",
            "WorkSans-Medium.ttf",
            "WorkSans-Regular.ttf",
            "WorkSans-SemiBold.ttf",
            "WorkSans-Thin.ttf",
            "YaldeviColombo-Bold.ttf",
            "YaldeviColombo-ExtraLight.ttf",
            "YaldeviColombo-Light.ttf",
            "YaldeviColombo-Medium.ttf",
            "YaldeviColombo-Regular.ttf",
            "YaldeviColombo-SemiBold.ttf",
            "YanoneKaffeesatz-Bold.ttf",
            "YanoneKaffeesatz-ExtraLight.ttf",
            "YanoneKaffeesatz-Light.ttf",
            "YanoneKaffeesatz-Regular.ttf",
            "Yantramanav-Black.ttf",
            "Yantramanav-Bold.ttf",
            "Yantramanav-Light.ttf",
            "Yantramanav-Medium.ttf",
            "Yantramanav-Regular.ttf",
            "Yantramanav-Thin.ttf",
            "YatraOne-Regular.ttf",
            "Yellowtail-Regular.ttf",
            "YesevaOne-Regular.ttf",
            "Yesteryear-Regular.ttf",
            "Yrsa-Bold.ttf",
            "Yrsa-Light.ttf",
            "Yrsa-Medium.ttf",
            "Yrsa-Regular.ttf",
            "Yrsa-SemiBold.ttf",
            "ZapE711B.ttf",
            "ZapE711I.ttf",
            "ZapE711R.ttf",
            "ZapE711t.ttf",
            "Zeyada.ttf",
            "ZillaSlab-Bold.ttf",
            "ZillaSlab-BoldItalic.ttf",
            "ZillaSlab-Italic.ttf",
            "ZillaSlab-Light.ttf",
            "ZillaSlab-LightItalic.ttf",
            "ZillaSlab-Medium.ttf",
            "ZillaSlab-MediumItalic.ttf",
            "ZillaSlab-Regular.ttf",
            "ZillaSlab-SemiBold.ttf",
            "ZillaSlab-SemiBoldItalic.ttf",
            "Zurche.ttf"

    }; //End-List
    
    
    
    String [] deleteFonts = {
        
        
        
    
    };
    
    
}//End-Class





   /* 3D config
      
      //cam = new PeasyCam (this,240);
      //cam.lookAt(0,0,0);
      //cam.rotateX(PI/2.0);
      //cam.rotateY(PI/4.0);
      //float cameraZ = ((height/2.0) / tan(PI*60.0/360.0));
      //float indexFont = 38;  perspective(PI/2.0 , 16.0/9.0 , cameraZ/k, cameraZ*indexFont);
      //cam.rotateZ(PI/3.0);
      
      
      cam.beginHUD();
        textSize(20);
        fill(255);
        text(""+nfc(frameRate, 2)+" fps", width - 120 , 30.0f);
      cam.endHUD();
      
      */



      
      /*
      //Mostrar cuadriculas de pixeles
      img_ = getImgCharPixels(  NameFonts[indexFont]  ,  String.valueOf('@') , 36,36,36,36);
      MatrixImage =  copyPixelInMatrix( getSectionPixels( imgToMatrixPixelPoints(img_) ) , 28,28);
      drawGridMatrix(0,0 , MatrixImage , 10, 10 );
      
      //pushMatrix ();
      
      //drawText( width - 170 , 16 , NameFonts[indexFont]+""+" n: "+indexFont , 16);
      //drawText( width - 170 , 36 , "w: "+MatrixImage[0].length  + " h: " + MatrixImage.length , 21);
        
      //popMatrix();
      
      */




 /*
        //Buscar fuentes validas.
        CSVFile fichero = new CSVFile();
        ArrayList <String> arr = new ArrayList ();
        arr = getValidFontNames( NameFonts , DataString);
        
        for (int i = 0 ; i < arr.size() ; i++){
            arr.set( i , "\""+arr.get(i)+"\""+","  );
        }
        fichero.createNewFileTXT( "C:\\Users\\JaimeBV\\Desktop\\Datos\\Lista.txt" , arr); 


*/



    /*
    public void controlEvent(ControlEvent theEvent) {
        
        //println(theEvent.getController().getName());
        
        
        try{
            
            StringSelection selection = new StringSelection( NameFonts[indexFont] );
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(selection, selection);
            
        }catch(HeadlessException e){
            
            System.out.println("Error al copiar en el portapapeles. \n"+e.getMessage());
            
        }
        
        
        //println ("Boton presionado! ");
        
       return;
    } */



/*




      
       if (generate){  
           
       //Buscar fuentes invalidas.
       //CSVFile fichero = new CSVFile();
       //ArrayList <String> arrList = new ArrayList ();
       //arrList = getValidFontNames( fichero.getNamesFileArray("C:\\Users\\JaimeBV\\Desktop\\UTP-3-SEMESTRE I\\Inteligencia Artificial\\Codigo\\Java\\PGenerator\\assets\\fonts"), DataString);
       
       //fichero.createNewFileTXT_Custom("C:\\Users\\JaimeBV\\Desktop\\Datos\\lista.txt" , arrList);
       //println ("size: "+arrList.size() );
       
        
       
      } generate = false; 
      












*/






/*      

        //--------------- GUI control de fuentes ---------------


        cp5 = new ControlP5(this);
        
        cp5.addTextfield("default")
        .setPosition(10,30)
        .setAutoClear(false)
        ; 
        

        cp5.addTextfield("Input")
        .setPosition(20,20)
        .setSize(200,40)
        .setFocus(true)
        .setColor(color(255,255,255))
        
        ;
      
        cp5.addButton("Accept")
           .setValue(0)
           .setPosition(50,70)
           .setSize(150,20); 
      
      
        cp5.addButton("Prev")
           .setValue(0)
           .setPosition(20,100)
           .setSize(80,15); 
        
        cp5.addButton("Next")
           .setValue(0)
           .setPosition(140,100)
           .setSize(80,15); 
        
        
        cp5.addButton("Copy name")
           .setValue(0)
           .setPosition(50,130)
           .setSize(150,18);  


           
   public void controlEvent(ControlEvent theEvent) {
        
        //println(theEvent.getController().getName() );
        
      
        if ( theEvent.getController().getName().equals( "Accept" ) ){
            
              try {
                String str = cp5.get(Textfield.class,"Input").getText();
                indexFont  = Integer.parseInt(str);
              }catch (Exception e){}
            
            
        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Next" )  ){
            
            indexFont += 1;  
            if (indexFont >= NameFonts.length ){ indexFont = NameFonts.length-1;  }

        }//End if
        
        
        if ( theEvent.getController().getName().equals( "Prev" )  ){
            
            indexFont -= 1;
            if (indexFont < 0){
               indexFont = 0;
            }
            
        }//End if
        
        if ( theEvent.getController().getName().equals( "Copy name" ) ){
            
            try{

                StringSelection selection = new StringSelection( NameFonts[indexFont] );
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                clipboard.setContents(selection, selection);

            }catch(HeadlessException e){

                System.out.println("Error al copiar en el portapapeles. \n"+e.getMessage());

            }

        }//End if
        
        
        //println ("Boton presionado! ");
        
       return;
    }
    
    



*/
      