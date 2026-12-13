/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;



import java.util.ArrayList;

public interface CRUDoperations {

    public boolean Create();

    public ArrayList<Object> Read();

    public boolean Update();

    public boolean Delete(int id);
}