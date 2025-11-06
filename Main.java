
public class Main {
    public static void main(String[] args) {

        Thread[] philosophers = new Thread[Utils.NUM_PHILOSOPHERS];
        DiningPhilosophers dp = new DiningPhilosophers();

        for(int i = 0;i < Utils.NUM_PHILOSOPHERS;i++){
            philosophers[i] = new Thread(new Philosopher(dp, i));
            philosophers[i].start();
        }

        for(int i = 0;i < Utils.NUM_PHILOSOPHERS;i++){
            try{
                philosophers[i].join();
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        
        // In thống kê chi tiết
        System.out.println("\n========== SIMULATION FINISHED ==========");
        System.out.println("Total eat count: " + Utils.eatCount.get());
        System.out.println("\nEat count per philosopher:");
        
        for(int i = 0; i < Utils.NUM_PHILOSOPHERS; i++){
            System.out.println("  Philosopher " + i + ": " + Utils.philosopherEatCount[i].get() + " times");
        }
        
        // Kiểm tra tính đúng đắn
        int sum = 0;
        for(int i = 0; i < Utils.NUM_PHILOSOPHERS; i++){
            sum += Utils.philosopherEatCount[i].get();
        }
        System.out.println("\nVerification: " + sum + " == " + Utils.eatCount.get() + " ? " + (sum == Utils.eatCount.get()));
        System.out.println("==========================================");
    }
}