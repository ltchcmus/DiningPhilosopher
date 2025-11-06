import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.atomic.AtomicInteger;

public class Utils{
    public static final int NUM_PHILOSOPHERS = 5;
    public static final int NUM_FORKS = 5;
    public static final ReentrantLock[] forks = new ReentrantLock[NUM_FORKS];
    
    // Đếm tổng số lần ăn (tất cả philosophers)
    public static final AtomicInteger eatCount = new AtomicInteger(0);
    
    // Đếm số lần ăn của TỪNG philosopher
    public static final AtomicInteger[] philosopherEatCount = new AtomicInteger[NUM_PHILOSOPHERS];
    
    static {
        for(int i = 0; i < NUM_FORKS; i++){
            forks[i] = new ReentrantLock();
        }
        
        // Khởi tạo mảng đếm cho từng philosopher
        for(int i = 0; i < NUM_PHILOSOPHERS; i++){
            philosopherEatCount[i] = new AtomicInteger(0);
        }
    }

    public static int RandomInt(int min, int max){
        return (int)(Math.random() * (max - min)) + min;
    }
}