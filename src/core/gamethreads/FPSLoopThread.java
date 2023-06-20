package core.gamethreads;

public class FPSLoopThread extends Thread{
    private int FPS;
    private boolean active;
    private final Runnable target;
    public FPSLoopThread(Runnable target, int FPS){
        this.FPS = FPS;
        this.target = target;
        this.active = true;
    }

    public void run(){
        double drawInterval = 1000000000.0/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while(this.active){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if(delta >= 1) {
                this.target.run();
                delta--;
            }
        }
    }

    public void setFPS(int FPS){
        this.FPS = FPS;
    }

    public void unable(){
        this.active = false;
    }
}
