/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.actividad_4;

import java.util.HashMap;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author Lisaa
 */
public class AddressBook {
    String archivoCSV = "C:\\Users\\Lisaa\\OneDrive - Universidad Tecmilenio\\Tec Milenio\\Tetramestre IV\\Computación en Java\\Semana 4\\Datos_Actividad_4.csv";
    
    BufferedReader bufferReader = null;
    BufferedWriter bufferWriter = null;
    
    HashMap<String, String> contacts = new HashMap<>();

  
    public void load(){
        contacts.clear();
        try{
            bufferReader = new BufferedReader(new FileReader(archivoCSV));
            String line;
            while((line= bufferReader.readLine())!= null){
                line = line.trim();
            if (line.isEmpty()) continue;
                String[] parts = line.split(",", 2);
                if (parts.length==2 ){
                    contacts.put(parts[0].trim(), parts[1].trim());
                }
            }
            bufferReader.close();
        }
        catch(IOException e){
            System.out.println("Error loading contacts." + e);
        }
    }
    
    public void save(){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoCSV))){
            writer.write("Number, Name");
            writer.newLine();
            for (HashMap.Entry<String,String> entry: contacts.entrySet()){
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
        }
        catch(IOException e){
            System.out.print("Error"+ e);
        }
    }
    
    public void list(){
        System.out.print("====Contacts====\n");
        for(HashMap.Entry<String, String> entry: contacts.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
    
    public void create(String Number, String Name){
        if (contacts.containsKey(Number)){
            System.out.print("This number has already been saved.");
        }
        else{
            contacts.put(Number,Name);
            System.out.print("New contact saved");
        }
    }
    
    public void delete(String Number){
        if (contacts.remove(Number)!=null){
            System.out.print("Contact deleted.");
        }
        else{
            System.out.print("Number not found");
        }
    }
}
