package PGenerator;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;


//import java.util.List;
//import java.io.FileOutputStream;
//import java.io.OutputStreamWriter;


/**
 //https://www.codejava.net/java-se/file-io/how-to-read-and-write-text-file-in-java
 //https://riptutorial.com/csv/example/27605/reading-and-writing-in-java
 //https://mkyong.com/java/how-to-write-utf-8-encoded-data-into-a-file-java/
 */

public class CSVFile {
    
    //Atributos
    private String Separator;
    private String LastPath;
    private String LastFileName;
    
    //Constructores
    public CSVFile (){
        
        Separator = ";";
        
        return;
    }
    
    public CSVFile (String createNameFile){
        
        LastFileName = createNameFile; 
        Separator = ";";
        createNewCSV(createNameFile);
        
        return;
    }
    
    public CSVFile (String createNameFile , String separator){
        
        LastFileName = createNameFile; 
        Separator = separator;
        createNewCSV(createNameFile);
        
        return;
    }
    
    public CSVFile (String createNameFile , String separator , ArrayList <String [] > data){
        
        LastFileName = createNameFile; 
        Separator = separator;
        createNewCSV(createNameFile);
        writeCSV(LastFileName , Separator, data);
        
        return;
    }
    
    
    
    //Métodos 
    public void createNewFileTXT (String fileName){
        
        try{
            File newFile = new File(fileName);
            
            if (newFile.createNewFile()){     
              System.out.println("File created: " + newFile.getName());
            
            } else {
              System.out.println("File already exists.");
            }
            
        }catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
            
          }
    
        
        return;
    }
    
    public void createNewFileTXT (String fileName , String text){
        
        try{
            File newFile = new File(fileName);
            
            if (newFile.createNewFile()){     
              
              System.out.println("File created: " + newFile.getName());
              writeTXT (fileName,text);
              
            } else {
              System.out.println("File already exists.");
            }
            
        }catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
            
          }
    
        
        return;
    }
    
    public void writeTXT (String fileName , String text){
        
        try{
            
            //FileWriter myWriter = new FileWriter(fileName , StandardCharsets.UTF_16);
            //myWriter.write(text);
            //myWriter.close();
            
            Path path = Paths.get(fileName);
            BufferedWriter writer = Files.newBufferedWriter( path , StandardCharsets.UTF_8);
            writer.write(text);
            
            writer.close();
            
            System.out.println("Successfully wrote to the file.");
            
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return;
    }
    
    public void appendTXT (String fileName , String text){
        
        /*
        try{
            
            FileWriter myWriter = new FileWriter(fileName+".txt");
            myWriter.append(text);
           
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
            
        } catch (IOException e) {
            System.out.println("An error occurred.");
            //e.printStackTrace();
        } */
        
        
        try{
            
            FileWriter writer = new FileWriter(fileName , StandardCharsets.UTF_8 , true);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            
            bufferedWriter.append(text);
            
            //bufferedWriter.write(text);
            bufferedWriter.close();
            writer.close();
            System.out.println("Successfully wrote to the file.");
            
        } catch (IOException e){
            
             System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        /*
        try {
            FileOutputStream outputStream = new FileOutputStream(fileName+".txt" , true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, "UTF-16");
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
             
            bufferedWriter.write("Xin chào");
            bufferedWriter.newLine();
            bufferedWriter.write("Hẹn gặp lại!");
             
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        } */
        
        
        
        
        
        return;
    }
    
    public void appendTXT (String fileName , ArrayList <String> text){
        
        
        try{
            
            FileWriter writer = new FileWriter(fileName , StandardCharsets.UTF_8 , true);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            
            
            for (String s : text){
                  
                bufferedWriter.append(s+"\n");
                 
             }
             
            
            bufferedWriter.close();
            writer.close();
            System.out.println("Successfully wrote to the file.");
            
        } catch (IOException e){
            
             System.out.println("An error occurred.");
            e.printStackTrace();
        }
           
        
        return;
    }
    
    public void readTXT (String fileName){
        
        try {
            FileReader reader = new FileReader(fileName , StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(reader);
 
            String line;
 
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
 
        } catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return;
    }
    
    
    
    public String getStringTXT (String fileName){
        
        String str = "";
        
        try {
            FileReader reader = new FileReader(fileName);
            BufferedReader bufferedReader = new BufferedReader(reader);
 
            String line;
 
            while ((line = bufferedReader.readLine()) != null) {
                //System.out.println(line);
                //str += "\""+line+"\",\n";
                
                /*
                if (line == "\"" && line == "\\" && line == "\'"){
                    str += "\""+"\\"+line+"\"" + ", ";
                }*/
                
                str += "\"" + line + "\"" + ", ";
                
            }
            
            reader.close();
 
        } catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return str;
    }
    
    public ArrayList <String> getTextTXT (String fileName){
        
        ArrayList <String> arrList = new  ArrayList ();
        
        try {
            FileReader reader = new FileReader(fileName , StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(reader);
 
            String line;
 
            while ((line = bufferedReader.readLine()) != null) {
                //System.out.println(line);
                
                arrList.add(line);
                
            }
            reader.close();
 
        } catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return arrList;
    }
    
    
    
    public void createNewCSV (String fileName){
        
          try{
            File newFile = new File(fileName);
            
            if (newFile.createNewFile()){     
              System.out.println(" Successfully file created: " + newFile.getName());
            
            } else {
              System.out.println("File already exists.");
            }
            
        }catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
          }
        
        return;
    }
    
    public void createNewCSV (String fileName , String separator , ArrayList<String[]> data){
        
          try{
            File newFile = new File(fileName);
            
            if (newFile.createNewFile()){     
              
               System.out.println(" Successfully file created: " + newFile.getName());
               writeCSV(fileName, separator, data);
            
            } else {
              System.out.println("File already exists.");
            }
            
        }catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
          }
        
        return;
    }
    
    public void writeCSV (String fileName , String separator , ArrayList<String[]> data){
        
         try{
            
            FileWriter writer = new FileWriter(fileName , StandardCharsets.UTF_8 );
             
            for (String[] strings : data) {
                
                for (int i = 0; i < strings.length; i++) {
                    writer.append(strings[i]);
                    if(i < (strings.length-1))
                        writer.append(separator);
                }
                
                writer.append( System.lineSeparator() );
            }
            writer.flush();
            
            writer.close();
            
            System.out.println("Successfully wrote to the csv file.");
            
        } catch (IOException e) {
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return;
    }
    
    public void appendCSV (String fileName , String separator , ArrayList<String[]> data){
        
         try{
            
            FileWriter fileWriter = new FileWriter(fileName , StandardCharsets.UTF_8 , true);
            BufferedWriter writer = new BufferedWriter(fileWriter);
            
            for (String[] strings : data) {
                
                for (int i = 0; i < strings.length; i++){
                    
                    writer.append(strings[i]);
                    if(i < (strings.length-1)) {
                        writer.append(separator);
                    }
                    
                }
                
                writer.append( System.lineSeparator() );
            }
            
            //writer.flush();
            writer.close();
            fileWriter.close();
          
            System.out.println("Successfully append to the csv file.");
            
        } catch (IOException e) {
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return;
    }
    
    
    
    public ArrayList<String[]> readCSV (String fileName , String separator){
        
        try{
            
            BufferedReader reader = new BufferedReader(new FileReader(fileName , StandardCharsets.UTF_8 ));
            
            ArrayList<String[]> list = new ArrayList<>();
            String line = "";
            while((line = reader.readLine()) != null){
                String[] array = line.split(separator);
                list.add(array);
            }
            
            reader.close();
            
            return list;
            
        } catch (IOException e){
            e.printStackTrace();
            System.out.println("An error occurred.");
            return null;
        }  
        
    }
   
    
    public void writeCSV (ArrayList<String[]> data){
        
         try{
             
            FileWriter writer = new FileWriter(LastFileName, StandardCharsets.UTF_8);
            
            for (String[] strings : data) {
                
                for (int i = 0; i < strings.length; i++) {
                    writer.append(strings[i]);
                    if(i < (strings.length-1))
                        writer.append(Separator);
                }
                
                writer.append( System.lineSeparator() );
            }
            
            writer.flush();
            writer.close();
            
            System.out.println("Successfully wrote to the csv file.");
            
        } catch (IOException e) {
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return;
    }
    
    public ArrayList<String[]> readCSV (){
        
        try{
            
            BufferedReader reader = new BufferedReader(new FileReader(LastFileName , StandardCharsets.UTF_8 ) );
            
            ArrayList<String[]> list = new ArrayList<>();
            String line = "";
            while((line = reader.readLine()) != null){
                String[] array = line.split(Separator);
                list.add(array);
            }
            
            reader.close();
            
            return list;
            
        } catch (IOException e){
            e.printStackTrace();
            System.out.println("An error occurred.");
            return null;
        }  
        
    }
    
    
    
    public String getNamesFiles (String pathFolder){
        
        String allNames = "";
        
        try{
            
            File file = new File (pathFolder);
            String [] array = file.list();
       
            for (String s : array){
                allNames += s+"\n";
            }
        
        }catch (Exception e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return allNames;
    }
    
    public ArrayList <String> getNamesFileList (String pathFolder){
        
        ArrayList <String> allNames = new ArrayList() ;
        
        
        try{
            
            File file = new File (pathFolder);
            String [] array = file.list();
            
            // for (int i = 0 ; i < array.length ; i++){ allNames.add(array[i]); }
            allNames.addAll(Arrays.asList(array));
            
            //Quita los espacios en blanco
            /*for (int i = 0 ; i < allNames.size() ; i++){
                allNames.set(i, allNames.get(i).replaceAll( "\\s", "") );
            }*/
        
        }catch (Exception e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        
        return allNames;
    }
       
    public String [] getNamesFileArray (String pathFolder){
        
        String [] allNames;
        
        try{
            
            File file = new File (pathFolder);
            allNames = file.list();
            
            
            return allNames;
        
        }catch (Exception e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
            
        }
        
        
        return new String [1];
    }
    
    
    
    public void createNewTXT (String fileName , ArrayList <String> arrList){
    
        
        
        
        return;
    }
    
    public void createTXT_WithNamesFiles (String pathFolder , String nameFileTXT){
        
        String allNames = "";
        
        try{
            
            File file = new File (pathFolder);
            String [] array = file.list();
       
            for (String s : array){
                allNames += "\""+ s +"\","+   "\n";
            }
            
            createNewFileTXT( nameFileTXT , allNames);
            
        }catch (Exception e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return;
    }
    
    public void createNewFileTXT(String fileName , ArrayList <String> text ){
        
        try{
            
            File newFile = new File(fileName);
            
            
            if (newFile.createNewFile()){     
              
              System.out.println("File created: " + newFile.getName());
             
              FileWriter writer = new FileWriter(fileName , StandardCharsets.UTF_8 , true);
              BufferedWriter bufferedWriter = new BufferedWriter(writer);
  
              //bufferedWriter.write(text);
              
              
              for (String s : text){
                  
                bufferedWriter.append(s+"\n");
                  
              }
              
              
              bufferedWriter.close();
              writer.close();
              System.out.println("Successfully wrote to the file.");
              
              
            }else{
              
                System.out.println("File already exists.");
            }
            
            
        }catch (Exception e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return;
    }
    
    public void createNewFileTXT_Custom(String fileName , ArrayList <String> arrListext ){
        
        try{
            
            File newFile = new File(fileName);
            
            
            if (newFile.createNewFile()){     
              
              System.out.println("File created: " + newFile.getName());
             
              FileWriter writer = new FileWriter(fileName , StandardCharsets.UTF_8 , true);
              BufferedWriter bufferedWriter = new BufferedWriter(writer);
  
              //bufferedWriter.write(text);
              
              
              for (String s : arrListext ){
                  
                bufferedWriter.append( "\"" +s+ "\""+","  + "\n");
                  
              }
              
              
              bufferedWriter.close();
              writer.close();
              System.out.println("Successfully wrote to the file.");
              
              
            }else{
              
                System.out.println("File already exists.");
            }
            
            
        }catch (IOException e){
            
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        
        return;
    }
    
    
    
    public void deleteFile (String fileName , String pathFile){
        
        try{
            
            File file = new File(pathFile+"\\"+fileName);
            
            if ( file.delete() ){
            
                System.out.println("El archivo "+fileName+" se eliminó correctamente");
                
            }else {
            
                System.out.println("El archivo "+fileName+" no se pudo eliminar.");
                
            }
            
            
        
        }catch(Exception e){
            
            System.out.println("Error al tratar de eliminar"+fileName+" \n"+e.getMessage());
           
        }
        
        
        return;
    }
    
    public void deleteFile (String fileName){
        
        try{
            
            File file = new File(fileName);
            
            if ( file.delete() ){
            
                System.out.println("El archivo "+file.getName()+" se eliminó correctamente");
                
            }else {
            
                System.out.println("El archivo "+file.getName()+" no se pudo eliminar.");
                
            }
            
           
        }catch(Exception e){
            
            System.out.println("Error al tratar de eliminar"+fileName+" \n"+e.getMessage());
           
        }
        
        
        return;
    }
    
    public void deleteFiles (String [] filesNames , String pathFolder){
        
        for (int i = 0 ; i < filesNames.length ; i++){
             
            deleteFile (pathFolder+"\\"+filesNames[i] );
        }
        
        
        return;
    }
    
    public void deleteFiles (ArrayList <String> filesNames , String pathFolder){
        
        
        for (int i = 0 ; i < filesNames.size() ; i++){
            deleteFile (pathFolder+"\\"+filesNames.get(i));
        }
        
        return;
    }
    
    
    public void printCSV (){
       
        printCSV ( readCSV (LastFileName, Separator) );
                
        return;
    }
    
    public void printCSV ( String fileName , String separator){
       
        printCSV ( readCSV (fileName,separator) );
                
        return;
    }
    
    public void printCSV ( ArrayList<String[]> text ){
        
        for ( String s [] : text){
            
            print(s);
            System.out.println("");
        }
               
        return;
    }
    
    public void print (String [] textArray){
        
        
        for (String text : textArray) {
            
            System.out.println(text+" ");
            
        }
        
        
        return;
    }
        
    public void print (ArrayList<String> textList){
        
        
        for (String text : textList) {
            
            System.out.println(text+" ");
            
        }
        
        
        return;
    }
    
    
    public String [] convertArrayListToVector (ArrayList <String> arrList){
        
        String [] vector = new String [arrList.size()];
        
        for (int i = 0 ; i < vector.length ; i++){
            vector[i] = arrList.get(i);
        }
           
        return vector;
    }
    
    public ArrayList <String> convertVectorToArrayList (String [] vector){
        
        ArrayList <String> arr = new ArrayList ();
        
        for (int i = 0 ; i < vector.length ; i++){
            arr.add(vector[i]);
        }
           
        return arr;
    }
    
    
    public String removeLastCharacter(String str) {
        
       String result = null;
       if ((str != null) && (str.length() > 0)) {
           result = str.substring(0, str.length() - 1);
       }
        
      return result;
    }
    
    public String removeSpace (String str){
    
        return str.replaceAll("\\s", "");
    } 
    
    public char getLastChar (String str){
    
        if (str != null && str.length() > 0){
            
            return str.charAt(  str.length()-1 );
        }
        
        return ' ';
    }
    
}//End-Class





