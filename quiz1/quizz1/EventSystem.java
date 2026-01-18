package quizz1;
import java.util.Scanner;

class Event {
    private int eventID;
    private String eventName;
    private int eventDate;
    private int eventAttendance;

    public Event(int eventID, String eventName, int eventDate, int eventAttendance) {
        this.eventID = eventID;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.eventAttendance = eventAttendance;
    }

    public void displayEvent() {
        System.out.println("Event ID: " + eventID);
        System.out.println("Event Name: " + eventName);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Number of Attendees: " + eventAttendance);
        System.out.println("-----------------------");
    }

    public String getEventName() {
        return eventName;
    }

    public int getEventID() {
        return eventID;
    }
}

public class EventSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Event[] event = new Event[5];
        int count = 0;

        System.out.println("Welcome to Event Management System!");

        int choice;
        do {
            System.out.println("\n==== Function Menu ====");
            System.out.println("1) Add Event");
            System.out.println("2) Show All Events");
            System.out.println("3) Search Event by Name");
            System.out.println("4) Delete Event by Name");
            System.out.println("5) Exit Program");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                if (count >= event.length) {
                    System.out.println("Storage is full.");
                } else {
                    System.out.print("Enter Event ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    boolean duplicate = false;
                    for (int i = 0; i < count; i++) {
                        if (event[i].getEventID() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Duplicate ID.");
                    } else {
                        System.out.print("Enter Event Name: ");
                        String name = input.nextLine();
                        System.out.print("Enter Event Date: ");
                        int date = input.nextInt();
                        System.out.print("Enter Number of Attendees: ");
                        int attendees = input.nextInt();
                        input.nextLine();

                        event[count] = new Event(id, name, date, attendees);
                        count++;
                        System.out.println("Event added.");
                    }
                }
            }

            else if (choice == 2) {
                for (int i = 0; i < count; i++) {
                    event[i].displayEvent();
                }
            }

            else if (choice == 3) {
                System.out.print("Enter Event Name: ");
                String search = input.nextLine();
                boolean found = false;

                for (int i = 0; i < count; i++) {
                    if (event[i].getEventName().equalsIgnoreCase(search)) {
                        event[i].displayEvent();
                        found = true;
                    }
                }

                if (!found) System.out.println("Not found.");
            }

            else if (choice == 4) {
                System.out.print("Enter Event Name: ");
                String del = input.nextLine();
                boolean deleted = false;

                for (int i = 0; i < count; i++) {
                    if (event[i].getEventName().equalsIgnoreCase(del)) {
                        for (int j = i; j < count - 1; j++) {
                            event[j] = event[j + 1];
                        }
                        count--;
                        deleted = true;
                        break;
                    }
                }

                if (!deleted) System.out.println("Not found.");
            }

        } while (choice != 5);

        input.close();
    }
}
