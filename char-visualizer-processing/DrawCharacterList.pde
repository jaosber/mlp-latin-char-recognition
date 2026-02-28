
color WindowColor = color (0,0,0,255);
final int FrameRate = 60;
final String Characters = "A Á B C D E É F G H I Í J K L M N Ñ O Ó P Q R S T U Ú Ü V W X Y Z a á b c d e é f g h i í j k l m n ñ o ó p q r s t u ú ü v w x y z  0 1 2 3 4 5 6 7 8 9 ¡ ! ¿ ? * - + / \\ ~ ‘ ’ “ ” , ; . : _ < > = ° ^ ¬ | @ ( ) [ ] { } # $ % & ";
String [] NameFonts = { "latinmodernMath.otf" , "LiberationSans-Regular.ttf" };


ArrayList <String> DataString = new ArrayList <String> ();
PFont font;
PImage img_;
PixelPoint [][] MatrixImage;


public void setup (){
  
  size (1080,720,P2D);
  
  frameRate (FrameRate);
  background (0);
  
  smooth(8);
  colorMode(RGB,255);
   
  font = createFont("font/latinmodernMath.otf", 32); 
  textFont(font);
  //textMode(SHAPE); 
  textMode(MODEL);
  
  char c = ' ';
  
  for (int i = 0 ; i < Characters.length() ; i++){
    
    if ( Characters.charAt(i)  != c ){
       
       DataString.add( Character.toString( Characters.charAt(i) ) );
       
    }
    
  }
  
  //Mostrar cuadricula de pixeles
  //BlockText(0,0, s ,false);
  //img_ = get (0,0,28,28);
  //MatrixImage = MatrixPixelPoints(img_);
  
  //println ( "W: "+MatrixImage[0].length +  " H: "+MatrixImage.length );
  
  
  return;
}



float Scale = 1;
String s = "W";

public void draw (){
  
  //Mostrar cuadricula de pixeles
  /*background (0);
  font = createFont("font/"+NameFonts[k] , 32);  textFont(font);
  BlockText(0,0, s ,false); img_ = get (0,0,28,28); MatrixImage = MatrixPixelPoints(img_); */
  
  background (0);
  
  pushMatrix ();
  
  
  translate (xt , yt);
  scale (Scale);
  
  
  // -------------------------  PRUEBAS AQUÍ  ------------------------- 
  
  int i = 0;
  float y_ = 0.0;
  float _y = 0.0;
  float x_ = 0.0;
  float _x = 0.0;
  
  for (int j = 0 ; j <  NameFonts.length   ; j++){ //NameFonts.length
     
    font = createFont("font/"+NameFonts[j] , 32); 
    textFont(font);
    
     for (float y = y_ ; y <= y_ + 28*(12) ; y += 28.0 + 3.0 ){  
        for (float x = x_ ; x <= x_ + 28*(12) ; x += 28.0 + 3.0 ){ 
          
          if ( i < DataString.size() ){ String sdt = DataString.get(i);  BlockText (x , y , sdt  , false);  _y = y; _x = x; }
          i++;
          x_ = 0.0;
        }
        //y_ = 0.0;
      }
      
      
      x_ = _x + 28.0 + 3.0 ;
      y_ = _y;
      i = 0;
      
  }
  
  // ------------------------------------------------------------------------------- 
  
  


  
  //Mostrar cuadricula de pixeles 
  //DrawGrid ( MatrixImage ); BlockText(0,0, s ,false);
  
  
  
  popMatrix ();
  

 
  
  return;
}

public void Rectangle (float x , float y , float w , float h){
  
  rect (x- w/2.0 , y - h/2.0 , w , h);
  
  return;
}


public void BlockText (float x , float y , String c , boolean center){
  
  
  if (center){
    fill (0); //#023146
    //stroke (255);
    //strokeWeight(0.2);
    rect (x - 28.0/2.0  , y - 28.0/2.0 , 28 , 28 );
    
    float x_ = x - 28.0/2.0;
    float y_ = y - 28.0/2.0;
    
    textSize(18.0);
    fill(#FFFFFF);
    
    float w = textWidth (s);
    //float h = textAscent();
    text ( c , (14+x_) - w/2.0 , 20.0+y_ );
    
    //stroke (255);
    //strokeWeight(0.3);
    //line (0.0 , h , 40.0 , h );
    
  }else {
    
    //Dibuja Rectangulo
    fill (0); //#023146
    stroke (255); strokeWeight(0.56);
    rect (x, y , 28 , 28 );
    
   
    
    //Dibuja Texto
    textSize(23.0);
    fill(#FFFFFF);
    float w = textWidth (s);
    //float h = textAscent();
    float xt = 14.0 - w/2.0 + x; 
    float yt = 21.8         + y;
    text ( c , xt , yt );
    
   
   
    //stroke(#377CAF); strokeWeight(1.5); point ( xt , yt  );
    //point ( (14+x) - w/2.0 , 22.0+y );
    //float xt_ = 14.0 + w/2.0;
    //stroke(#D88C51); strokeWeight(0.7);
    //line (xt , yt ,  xt_ , yt);
    
    
  }
  
  return;
}


public void grid (float W , float H , float w , float h){
  
  for (float y = 0.0 ; y < H ; y += h){
    
    for (float x = 0.0 ; x < W ; x += w){
        
       noFill();
       stroke (#A5E0E3);
       strokeWeight(0.7);
       rect (x,y, w,h );
    
    }
 
  }
  
  return;
}



public void DrawGrid (PixelPoint Matrix[][]){
  
  float W = 784 , H = 784;
  float w = 28  , h = 28;
  float x = 0 , y = 0;  
  
  for (int r = 0 ; r < Matrix.length ; r++ ){
    
    for (int c = 0 ; c < Matrix[0].length ; c++){
        
        fill ( Matrix[r][c].Color   );
        stroke (#A2C1B1);  strokeWeight(0.4);
        
        rect (x,y, w,h);
        
        x+= w; 
      
    }
    
    y+=h;
    x = 0;
  }
  
  
  
  return;
}



public void DrawImage (PImage img , float xc , float yc){
  
  float w = img.width , h = img.height;
    
  image (img, xc-w/2.0 , yc-h/2.0);
   
  return;
}


public PixelPoint [] VectorPixelPoints (PImage img){
  
  int dimension = img.width * img.height; 
  PixelPoint matrix [] = new PixelPoint [dimension];
  
  float r = -img.height/2.0;
  float c = -img.width/2.0;
  
  img.loadPixels();
  
  for (int i = 0; i < dimension; i += 1) { 
    
    float a = red(img.pixels[i]) + green(img.pixels[i]) + blue(img.pixels[i]) ;
    
    if ( i % img.width == 0 && i != 0){  r++;  c = -img.width/2.0; }
    
    //matrix [i] = new PixelPoint ( new PVector (c,r, random (-7,7) ) , img.pixels[i]);
    
    matrix [i] = new PixelPoint ( new PVector (c,r, a*(20.0/765.0) ) , img.pixels[i]);
    
    c++;
  }//End-For
    
 
  return matrix;
}


public PixelPoint [][] MatrixPixelPoints (PImage img){
  
  
  int dimension = img.width * img.height; 
  PixelPoint matrix [][] = new PixelPoint [img.height][img.width] ;
  
  float r = -img.height/2.0;
  float c = -img.width/2.0;
  
  int r_ = 0;
  int c_ = 0;
  
  img.loadPixels();
  
  for (int i = 0; i < dimension; i += 1) { 
    
    //println (red( img.pixels[i] ));
    
    float a = red( img.pixels[i] ) + green(img.pixels[i]) + blue(img.pixels[i]) ;
    
    if ( i % img.width == 0 && i != 0){  r++; c = -img.width/2.0;  r_++; c_ = 0; }
    
    //matrix [i] = new PixelPoint ( new PVector (c,r, random (-7,7) ) , img.pixels[i]);
    
    if ( r_ < matrix.length  && c_ < matrix[0].length ){
      matrix [r_][c_] = new PixelPoint ( new PVector (c,r, a*(20.0/765.0) ) , img.pixels[i]);
    }
    
    c++;
    c_++;
    
  }//End-For
    
 
  return matrix;
  
}



public void DrawGridXY (PixelPoint Matrix[][] , float t){
  
  int k1 = 2 , k2 = 2;
  
  //float beta = 0.0;
  
  for (int r = 0 ; r < Matrix.length ; r+=k1){
    
    for (int c = 0 ; c < Matrix[0].length ; c+=k2){
         
      
         float x = (Matrix[r][c].Point.x) ;
         float y = (Matrix[r][c].Point.y);
         float z = 0.0;
         
        
         
         Matrix[r][c].Point.z = z;
         
         
         /*stroke (Matrix[r][c].Color);
         strokeWeight(2.1);
         point (x , y , -z); */
         
         
        strokeWeight(0.57); 
        stroke (Matrix[r][c].Color);
        
        if (c+k2 < Matrix[0].length) { Line (Matrix[r][c].Point.x , Matrix[r][c].Point.y , Matrix[r][c].Point.z , Matrix[r][c+k2].Point.x , Matrix[r][c+k2].Point.y , Matrix[r][c+k2].Point.z   ); }

         
         
         
         
    }//X
  
  }//Y
  
  //DrawGridXY(Matrix);
  
  return;
}


public void Line (float x1 , float y1 , float z1 , float x2 , float y2 , float z2){
  
  
  //noFill();
  beginShape(LINES);
    
    //vertex (x1,y1,z1*-1); vertex (x2,y2,z2*-1);
    vertex (x1,y1,z1);  vertex (x2,y2,z2);
    
  endShape();
  
  return;
}  

public void GLine (float x1 , float y1 , float z1 , float x2 , float y2 , float z2){
  
  
  //noFill();
  beginShape(LINES);
    
    //vertex (x1,y1,z1*-1); vertex (x2,y2,z2*-1);
    vertex (x1,y1,-z1);  vertex (x2,y2,-z2);
    
  endShape();
  
  return;
}  


//---------------------------------------------------------------------

int k = 0;
float xt = 0 , yt = 0;

void mouseDragged() {
  
  if (mouseButton == RIGHT){
    
    float dx = mouseX - pmouseX;
    float dy = mouseY - pmouseY;
    
    xt += dx;
    yt += dy;
    
  }
  
  return;
}


void mouseWheel(MouseEvent event) {
  
  float e = event.getCount();
  float factor = 0.1;
  if ( e < 0){
     Scale += factor;
  }else if ( e > 0){
     Scale -= factor;
  }
  
  
  //println(e);
  
  return;
}

void keyPressed() {
   
  s = Character.toString(key);
  
  int aux = k;
  
  switch (key){
    
    case '0': k = 0; break;
    case '1': k = 1; break;
    case '2': k = 2; break;
    case '3': k = 3; break;
    case '4': k = 4; break;
    case '5': k = 5; break;
    case '6': k = 6; break;
    case '7': k = 7; break;
    case '8': k = 8; break;
    case '9': k = 9; break;

    
  }
  
  if (keyCode == ENTER){
    
     save("ImgData.tif");
    
  } 
  
  if ( k >= NameFonts.length ){ k = aux; }
  
  return;
}











//------------------------------------------------------------------------

class PixelPoint{
  
  PVector Point;
  color   Color;
  
  PixelPoint (PVector p , color c){
    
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
