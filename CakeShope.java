 
package cakeshope;

import cakeshope.Decorator.Class.AppleCake;
import cakeshope.Decorator.Class.CheeseCake;
import cakeshope.Observer.Class.customerDashboard;
import cakeshope.Observer.Class.mangerDashboard;
import cakeshope.Singleton.CakeOrdering;
import java.util.Arrays;

 
public class CakeShope {

    public static void main(String[] args) {
        CakeOrdering order1=CakeOrdering.getInstance();
        order1.AddObserver(new customerDashboard() );
        order1.AddObserver(new mangerDashboard() );
        order1.createCake(new AppleCake(), Arrays.asList("chocolateChipsDecorator"));
        order1.createCake(new CheeseCake(), Arrays.asList("chocolateChipsDecorator"));
    }
    
}
