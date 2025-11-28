/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Decorator.Class;
import cakeshope.Decorator.Interface.Cake;
import cakeshope.Decorator.Interface.DecoratorCake;
/**
 *
 * @author PC
 */
public class chocolateChipsDecorator extends DecoratorCake {

    public chocolateChipsDecorator(Cake c) {
        cake=c;
    }
     
    public  int price(){
    return 10+cake.price();
    }
    public String description(){
    return cake.description()+"chocolateChips";
    }
}
