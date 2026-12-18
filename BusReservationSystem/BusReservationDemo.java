class BusReservation {
   private boolean isBooked = false;
   
   // Unsynchronized
   public void bookSeatUnsafe(String customer) {
      if(!isBooked) {
         try{Thread.sleep(100);} 
         catch(InterruptedException e) {}
         isBooked = true;
         System.out.println(customer + ":BOOKING SUCCESS (Seat 1A)");
      } else {
         System.out.println(customer +":BOOKING FAILED (Seat Already Booked)");
      }
   }
   
   // Synchronized
   public synchronized void bookSeatSafe(String customer) {
      if(!isBooked) {
         try{Thread.sleep(100);} 
         catch(InterruptedException e) {}
         isBooked = true;
         System.out.println(customer + ":BOOKING SUCCESS (Seat 1A)");
      } else {
         System.out.println(customer +":BOOKING FAILED (Seat Already Booked)");
      }
   }  
}

public class BusReservationDemo {
   public static void main(String args[]) throws InterruptedException {
      System.out.println("---Without Synchronization---");
      BusReservation unsafeBus = new BusReservation();
      Thread t1 = new Thread(() -> unsafeBus.bookSeatUnsafe("Alice"));
      Thread t2 = new Thread(() -> unsafeBus.bookSeatUnsafe("Bob"));
      Thread t3 = new Thread(() -> unsafeBus.bookSeatUnsafe("Charlie"));
      t1.start();
      t2.start();
      t3.start();
      t1.join();
      t2.join();
      t3.join();
      
      System.out.println("\n---With Synchronization---");
      BusReservation safeBus = new BusReservation();
      Thread t4 = new Thread(() -> safeBus.bookSeatSafe("Alice"));
      Thread t5 = new Thread(() -> safeBus.bookSeatSafe("Bob"));
      Thread t6 = new Thread(() -> safeBus.bookSeatSafe("Charlie"));
      t4.start();
      t5.start();
      t6.start();
      t4.join();
      t5.join();
      t6.join();
   }
}