

package cakeshope.Decorator.Class;
import cakeshope.Decorator.Interface.DecoratorCake;
import cakeshope.Decorator.Interface.Cake;
/**
 *
 * @author PC
 */
public class skittlesDecorator extends DecoratorCake {

    public skittlesDecorator(Cake c) {
        cake=c;
    }
    
    @Override
    public  int price(){
    return 10+cake.price();
    }
    public String description(){
    return cake.description()+ "skittles";
    }
}
