/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Observer.Class;

import cakeshope.Decorator.Interface.Cake;
import cakeshope.Observer.Interface.Observer;
import java.util.HashMap;

/**
 *
 * @author PC
 */
public class mangerDashboard implements Observer{
    HashMap<Cake,Integer>Hash;

    public mangerDashboard() {
        this.Hash = new HashMap<>();
    }

   

    @Override
    public void Update(HashMap<String, Integer> map, int num,String s) {
        for(String str:map.keySet())
        System.out.println("mangerDashboard:"+str+"   " + map.get(str));
    }
    
}
