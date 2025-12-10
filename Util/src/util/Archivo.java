package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Archivo {
public static ArrayList<String> leerArchivo(String nombre){
    return leerArchivo(new File(nombre));    
  }  
  
  public static ArrayList<String> leerArchivo(File nombre) {  
    try {
      return leerArchivo(new FileInputStream(nombre));
    } catch (FileNotFoundException ex) {
      System.out.println("Error de archivo!!"+ex);
      System.exit(-1);
    }
    return null;
  }  
  
  public static ArrayList<String> leerArchivo(InputStream nombre){  // <===  
    ArrayList<String> lineas = new ArrayList(); //<==
    try {
      InputStreamReader flujo = new InputStreamReader(nombre);
      BufferedReader buffer = new BufferedReader(flujo);
      String linea = buffer.readLine();   // Lectura de la 1a. linea
      while(linea!=null){
        lineas.add(linea);
        linea = buffer.readLine();
      }      
    } catch (IOException ex) {
      System.out.println("Error de archivo!! "+ex);
      System.exit(-1);
    }
    return lineas;
  } 
  
  public static void grabarArchivo(String archivo, ArrayList<String> lineas){
    try {
      FileWriter flujo = new FileWriter(archivo);
      BufferedWriter buffer = new BufferedWriter(flujo);
      
//      for(int i=0;i<lineas.size();i++){
//        String linea=lineas.get(i);
//        buffer.write(linea);
//        buffer.newLine();
//      }
      
      for(String linea:lineas){
        buffer.write(linea);
        buffer.newLine();        
      }
      
      buffer.close();
      flujo.close();
    } catch (IOException ex) {
      System.out.println("Error de archivo "+ex);
      System.exit(-1);
    }
  }
} 
