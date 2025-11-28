/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Factory.Class;
import cakeshope.Decorator.Interface.Cake;
import cakeshope.Factory.Interface.CakeFactory;
import cakeshope.Decorator.Class.CheeseCake;
/**
 *
 * @author PC
 */
public class CheeseFactory implements CakeFactory {

    @Override
    public Cake CreateCake() {
        return new CheeseCake();
    }
    
}
