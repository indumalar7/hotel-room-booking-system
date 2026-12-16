import java.util.*;

public class Solution {
      public int FLOORS = 10;
        public int ROOMS_PER_FLOOR = 26;
        public String[][] hotelRooms = new String[FLOORS][ROOMS_PER_FLOOR];
        public int totalCoins=0;
        public int activeBookings=0;

        public  void bookingroom(String roomID, String customername){
          if(roomID==null || roomID.length() != 2||roomID.charAt(0)>'9'||   roomID.charAt(0)<'0'||roomID.charAt(1)>'Z'||roomID.charAt(1)<'A'){
            System.out.println("Invalid entry ");
            return;
          }
          
          int floor = roomID.charAt(0)-'0';
          int room = roomID.charAt(1)-'A';

          if(hotelRooms[floor][room] !=null){
            System.out.println("Already booked");
            return;
          }
          hotelRooms[floor][room]=customername;
          totalCoins +=1;
          activeBookings +=1;
          System.out.println("Room"+roomID+" booked sucessfully "+customername+".");
        }
        public void checkoutRoom(String roomID){
          if(roomID==null || roomID.length() != 2||roomID.charAt(0)>'9'||   roomID.charAt(0)<'0'||roomID.charAt(1)>'Z'||roomID.charAt(1)<'A'){
            System.out.println("Invalid entry ");
            return;
          }
         
          int floor = roomID.charAt(0)-'0';
          int room = roomID.charAt(1)-'A';
          
          if(hotelRooms[floor][room] !=null){
            hotelRooms[floor][room]=null;
            activeBookings -=1;
            System.out.println("Checkout successful");
          }else{
            System.out.println("Room is already vacant");
          }
          
        }

        public void printRooms(){
          
          for(int i=0; i<FLOORS;i++){
            for(int j=0; j<ROOMS_PER_FLOOR; j++){
              char roomletter = (char)('A'+j);
              if (hotelRooms[i][j]==null){
                System.out.println(i+""+roomletter+" (Vacant)");
              }else{
                 System.out.println(i+""+roomletter+" (Booked)");
              }
            }
          }
        }

          public int getTotalCoins(){
            return totalCoins;
          }

          public int getActiveBookings(){
            return activeBookings;
          }

          public void printBookedRooms(){
            for(int i=0; i<FLOORS;i++){
            for(int j=0; j<ROOMS_PER_FLOOR; j++){
              char roomletter = (char)('A'+j);
              if (hotelRooms[i][j]!=null){
                System.out.println(i+""+roomletter+" -> "+hotelRooms[i][j]);
              }
            }
            }
          }

          public String checkRoomAvailability(String roomID){
            if(roomID==null || roomID.length() != 2||roomID.charAt(0)>'9'||   roomID.charAt(0)<'0'||roomID.charAt(1)>'Z'||roomID.charAt(1)<'A'){
           return "Invalid entry " ;
          }
          int floor = roomID.charAt(0)-'0';
          int room = roomID.charAt(1)-'A';

            if(hotelRooms[floor][room]==null){
              return "Room is available.";
            }else{
              return "Room is already booked";
            }
          }


          public String getCustomerName(String roomID){
            if(roomID==null || roomID.length() != 2||roomID.charAt(0)>'9'||   roomID.charAt(0)<'0'||roomID.charAt(1)>'Z'||roomID.charAt(1)<'A'){
           return "Invalid entry " ;
          }
          int floor = roomID.charAt(0)-'0';
          int room = roomID.charAt(1)-'A';

          if(hotelRooms[floor][room] !=null){
            return hotelRooms[floor][room];
          }else{
            return "Room is vacant.";
          }
          }
      


    public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
        Solution hotel = new Solution();
        while (true) {
            System.out.println("Hotel Management System:");
            System.out.println("1. Book a Room");
            System.out.println("2. Checkout a Room");
            System.out.println("3. Print all Rooms");
            System.out.println("4. Show Total Coins");
            System.out.println("5. Show Active Bookings");
            System.out.println("6. Show Booked Rooms with Customers");
            System.out.println("7. Check Room Availability");
            System.out.println("8. Get Customer Name by Room ID");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    String bookRoomID = sc.next();
                    String customerName = sc.next();
                    hotel.bookingroom(bookRoomID, customerName);
                    break;
                case 2:
                    String checkoutID = sc.next();
                    hotel.checkoutRoom(checkoutID);
                    break;
                case 3:
                    hotel.printRooms();
                    break;
                case 4:
                    System.out.println(hotel.getTotalCoins());
                    break;
                case 5:
                    System.out.println(hotel.getActiveBookings());
                    break;
                case 6:
                    hotel.printBookedRooms();
                    break;
                case 7:
                    String availID = sc.next();
                    System.out.println(hotel.checkRoomAvailability(availID));
                    break;
                case 8:
                    String nameID = sc.next();
                    System.out.println(hotel.getCustomerName(nameID));
                    break;
                case 9:
                    System.out.println("Exiting. Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
       // sc.close();
    }
    
}
