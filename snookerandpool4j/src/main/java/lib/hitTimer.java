package lib;
import jgame.JGColor;
import jgame.platform.JGEngine;

public class hitTimer {
	private final JGEngine engine;
	private double seconds;
	private JGColor color = JGColor.green;
	private double length;

	
	public hitTimer(JGEngine engine) {
		this.engine = engine;
		}
	
		
	
	public void updateTimer(double seconds) {
		this.seconds = seconds;
		
		
		if(seconds > 20.0) {
			color = JGColor.green;
		}else if(seconds > 10.0) {
			color = JGColor.yellow;
		}else {
			color = JGColor.red;
			
		}
	
		
		
		double perc = seconds/40.0;
		
		
		length = (int)1078 * perc; 
		
		
		
	}
	
	public void paint() {
		
		
		// Timer
		engine.setColor(JGColor.white);
		engine.drawRect(60, 40, 1080, 10, false,
				false);
		engine.setColor(color);
		engine.drawRect(61, 41, length, 8, true,
				false);
	}
	
	

	
}
