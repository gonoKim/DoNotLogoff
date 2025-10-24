import java.awt.MouseInfo;
import java.awt.PointerInfo;
import java.awt.Robot;
import java.util.concurrent.atomic.AtomicBoolean;

public class DoNotLogoff implements Runnable {

    private final AtomicBoolean running = new AtomicBoolean(false);
    public void stop() {
        running.set(false);
    }
	public void run() {
		// TODO Auto-generated method stub
		running.set(true);
		while(running.get()) {
			try{
				Robot robot = new Robot();
				PointerInfo pt = MouseInfo.getPointerInfo();
				pt = MouseInfo.getPointerInfo();
				robot.mouseMove(pt.getLocation().x, pt.getLocation().y);
				Thread.sleep(290000);
				//Thread.sleep(1000);
				//System.out.println("kimtest");
			}catch(Exception exception) {
				new Exception();
			}
		}
	}
}
