/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ovaron;

/**
 *
 * @author Stefan.Dietzel
 */

public class Equipment {
    public String type = "";
    public String name = "";
    public String costs = "0";
    public String perModel = "";
    public String selected = "";
    
    
    public void setField(int fieldNo, String value) {
        switch (fieldNo) {
            case 0: type = value; break;
            case 1: name = value; break;
            case 2: costs = value; break;
            case 3: perModel = value; break;
            case 4: selected = value; break;
        }
    }
    
    
    public String toString() {
        return "Type:"+type+";Name:"+name+";Costs:"+costs+";perModel:"+perModel+";Selected: "+selected+";";
    }
    
    
}
