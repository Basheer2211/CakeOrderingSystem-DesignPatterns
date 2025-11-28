/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cakeshope.Observer.Interface;

/**
 *
 * @author PC
 */
public interface Subject {
    public void AddObserver(Observer observer);
    public void RemoveObserver(Observer observer);
   public void notifyObservers(String s );
}
