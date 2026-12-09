package lib;

import java.awt.Font;

import jgame.JGColor;
import jgame.JGFont;

public class StripeBall extends Ball {

	public StripeBall(double x, double y, double radius, JGColor color,int number,int COLLISION_ID) {
		super("StrupeBall", x, y, radius, color,number,COLLISION_ID);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void paint() {
		// TODO Auto-generated method stub
		eng.setColor(JGColor.white);
		eng.drawOval(x, y, radius * 2, radius * 2,
				true, true);
		
		eng.setColor(color);
		eng.drawRect(x + 1.5, y + 1, radius * 1.15, radius * 2, true, true);
		
		eng.setColor(JGColor.white);
		eng.drawOval(x, y, radius * 1.15, radius * 1.15, true, true);
		
		
		eng.setFont(new JGFont("Arial", Font.BOLD, 10));
		eng.setColor(JGColor.black);
		eng.drawString(String.valueOf(number), x + 0.85, y - 2.2, 0);
	}
		
	
	

}
