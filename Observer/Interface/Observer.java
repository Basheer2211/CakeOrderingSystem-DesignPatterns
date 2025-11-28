/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Observer.Interface;

import cakeshope.Decorator.Interface.Cake;
import java.util.HashMap;

/**
 *
 * @author PC
 */
public interface Observer {
   public void Update(HashMap<String,Integer> map,int num,String str);
}
