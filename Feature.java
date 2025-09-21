import javax.swing.*;
 
abstract class Feature {
	
	protected String name;
	
public Feature () {}
public Feature (String name) {this.name = name;}

public void setName (String name) {this.name = name;}
public String getName () {return name;}


public abstract JPanel getPanel();

public abstract void update();
	
}