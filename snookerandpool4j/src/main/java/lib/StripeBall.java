package lib;

import jgame.JGColor;

public class StripeBall extends Ball {

	public StripeBall(double x, double y, double radius, JGColor color,int number) {
		super("StrupeBall", x, y, radius, color,number);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void paint() {
		// TODO Auto-generated method stub
		eng.setColor(JGColor.white);
		eng.drawOval(x, y, radius * 2, radius * 2,
				true, true);
		
		eng.setColor(color);
		eng.drawOv(x + 1.5, y + 1, radius * 1.15, radius * 2, true, true);
		
		
	}
	
	

}
