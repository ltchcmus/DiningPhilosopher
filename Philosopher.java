class Philosopher implements Runnable{
    private DiningPhilosophers dp;
    private int id;

    public Philosopher(DiningPhilosophers dp, int i){
        this.dp = dp;
        this.id = i;
    }

    @Override
    public void run(){
        try{
            for(int i = 0;i < 10000;i ++){
                // Đảm bảo putDown luôn được gọi ngay cả khi có exception
                dp.pickUp(id);
                try {
                    // Eating time
                    Thread.sleep(Utils.RandomInt(5,10));
                } finally {
                    // Luôn unlock forks
                    dp.putDown(id);
                }
            }
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
        catch(Throwable t){
            throw new RuntimeException(t);
        }
        
    }

}