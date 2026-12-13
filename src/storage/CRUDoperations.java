/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package storage;

/**
 *
 * @author hP
 */

import java.util.ArrayList;

public interface CRUDoperations {

    public boolean Create();

    public Object[] Read();

    public boolean Update();

    public boolean Delete(int id);
}