 
package cakeshope.Singleton;

import cakeshope.Decorator.Class.chocolateChipsDecorator;
import cakeshope.Decorator.Class.creamDecorator;
import cakeshope.Decorator.Class.skittlesDecorator;
import cakeshope.Decorator.Interface.Cake;
import cakeshope.Decorator.Interface.DecoratorCake;
import cakeshope.Observer.Interface.Observer;
import cakeshope.Observer.Interface.Subject;
import java.lang.Object;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

 
public class CakeOrdering  implements Subject {
    private static volatile CakeOrdering instance;
    public Cake cake;
    private int orderCounting=0;
    List<Observer>obs=new ArrayList();
    HashMap<String,Integer>map=new HashMap<String,Integer>();
    private CakeOrdering(){}
    public static CakeOrdering getInstance(){
        if (instance==null) {
            synchronized(CakeOrdering.class){
                if (instance==null) {
                    instance=new CakeOrdering();
                }
            }
        }
        return instance;
    }
    public Cake createCake(Cake c,List<String> decor){
    orderCounting++;
    map.put(c.description(), map.getOrDefault(c.description(), 0) + 1);
    cake=c;
    for(String item:decor){
        if (item.toLowerCase()=="cream") {
            c=new creamDecorator(c);
        }
        else if (item.toLowerCase()=="chocolateChips") {
            c=new chocolateChipsDecorator(c);
        }
        else if (item.toLowerCase()=="skittlesDecorator") {
            c=new skittlesDecorator(c);
        }
    }
    notifyObservers(c.description());
    return c;
    }

    @Override
    public void AddObserver(Observer observer) {
        obs.add(observer);
    }

    @Override
    public void RemoveObserver(Observer observer) {
        obs.remove(observer);
    }
    public void notifyObservers( String s ) {
        for(Observer item:obs){
        item.Update(map, orderCounting,s);
        }

     
    
    }}

    
    

   
    

