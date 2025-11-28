/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Decorator.Class;
import cakeshope.Decorator.Interface.Cake;
/**
 *
 * @author PC
 */
public class ChocolateCake implements Cake {

    @Override
    public int price() {
       return 55;
    }

    @Override
    public String description() {
        return "ChocolateCake";
    }
    
}
