package snooker4j;


public abstract class Timer {
	private Thread thread;
	private int millis;
	private boolean kill = false;
	
	public Timer(int millis) {
		this.millis = millis;
	}
	
	public abstract void tick();
	
	public void off(){
		kill = true;
	}
	
	public void on() {
		kill = false;
		
		thread = new Thread(() ->{
			while(!kill) {
				try {
					Thread.sleep(millis);
					
				}catch (InterruptedException e) {
					return;
				}
				
				if(!kill) {
					tick();
				}
			}	
		
		});
			
		thread.start();
	}
}
