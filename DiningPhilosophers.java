public class DiningPhilosophers {
    
    // Lưu trạng thái: philosopher i đang giữ fork nào
    // lockedForks[i][0] = firstFork, lockedForks[i][1] = secondFork
    private int[][] lockedForks = new int[Utils.NUM_PHILOSOPHERS][2];

    public void pickUp(int i) {
        int leftFork = i;
        int rightFork = (i + 1) % Utils.NUM_FORKS;
        
        // Resource Ordering: luôn lock fork có số nhỏ trước để tránh deadlock
        int firstFork = Math.min(leftFork, rightFork);
        int secondFork = Math.max(leftFork, rightFork);

        // Lock 2 forks theo thứ tự (KHÔNG unlock trong hàm này!)
        Utils.forks[firstFork].lock();
        Utils.forks[secondFork].lock();
        
        // Lưu lại fork nào đã lock để putDown biết phải unlock
        lockedForks[i][0] = firstFork;
        lockedForks[i][1] = secondFork;
        
        // In thông tin
        //System.out.println("Philosopher " + i + " picked up forks " + leftFork + " and " + rightFork);
        
        // Tăng counter tổng (thread-safe)
        Utils.eatCount.incrementAndGet();
        
        // Tăng counter riêng của philosopher này (thread-safe)
        Utils.philosopherEatCount[i].incrementAndGet();
    }

    public void putDown(int i) {
        // Lấy thông tin fork đã lock từ pickUp()
        int firstFork = lockedForks[i][0];
        int secondFork = lockedForks[i][1];
        
        // Unlock theo thứ tự ngược lại (best practice: LIFO)
        Utils.forks[secondFork].unlock();
        Utils.forks[firstFork].unlock();
        
        // In thông tin
        //System.out.println("Philosopher " + i + " put down forks and finished eating");
    }

}

