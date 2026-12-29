/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ovaron;

import java.util.List;
import java.util.Vector;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Stefan.Dietzel
 */

@XmlRootElement
public class Unit{

    public String category = "core";
    public String name = "";
    public String models = "0";
    public String maxModelsInArmy = "9999";
    public String costs = "0";
    public List<Profile> profiles = new Vector<>();
    public String description = "";
    public List<AdditionalModel> additionalModels = new Vector<>();
    public List<Equipment> equipments = new Vector<>();
    public String nxID = "";
    public String nxCost = "0";
    public String nxMaxOccurrence = "9999";
    public String nxMinOccurrence = "0";
    public String nxOccurrenceperPoints = "99999";
    
    public String maxMagicItems = "9999";
    public String minPM = "0";
    public String maxPM = "0";
    public String minBM = "0";
    public String maxBM = "0";

    public void copyValuesFromUnit(Unit actUnit) {
        this.name = actUnit.name;
        this.category = actUnit.category;
        this.costs = actUnit.costs;
        this.maxModelsInArmy = actUnit.maxModelsInArmy;
        this.description = actUnit.description;
        this.equipments.addAll(actUnit.equipments);
        this.maxMagicItems = actUnit.maxMagicItems;
        this.models = actUnit.models;
        this.nxCost = actUnit.nxCost;
        this.nxMaxOccurrence = actUnit.nxMaxOccurrence;
        this.nxMinOccurrence = actUnit.nxMinOccurrence;
        this.nxID = actUnit.nxID;
        this.profiles.addAll(actUnit.profiles);
        this.additionalModels.addAll(actUnit.additionalModels);
        this.minPM = actUnit.minPM;
        this.maxPM = actUnit.maxPM;
        this.minBM = actUnit.minBM;
        this.maxBM = actUnit.maxBM;
        this.nxOccurrenceperPoints = actUnit.nxOccurrenceperPoints;
    }

}
