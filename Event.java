import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Event {
    String eventName;
    double ticketPrice;
    int quantity;
    String promoCode;
    double discountPercentage;
    double vatPercentage;

    public Event(String eventName, double ticketPrice, int quantity, String promoCode, double discountPercentage, double vatPercentage) {
        this.eventName = eventName;
        this.ticketPrice = ticketPrice;
        this.quantity = quantity;
        this.promoCode = (promoCode == null || promoCode.trim().isEmpty()) ? null : promoCode.trim();
        this.discountPercentage = discountPercentage;
        this.vatPercentage = vatPercentage;
    }

    public double calculateBill() {
        return ticketPrice * quantity;
    }

    public double calculateDiscount(double total) {
        if (discountPercentage > 0) {
            if (promoCode != null && promoCode.equalsIgnoreCase("EVENT10")) {
                return total * (discountPercentage / 100);
            } else if (promoCode == null || promoCode.trim().isEmpty()) {
                return total * (discountPercentage / 100);
            }
        }
        return 0;
    }

    public double calculateVAT(double priceAfterDiscount) {
        return priceAfterDiscount * (vatPercentage / 100);
    }

    public static void displaySystemHeader() {
        System.out.println("\n================================================================");
        System.out.println("                EVENT TICKET BOOKING SYSTEM                    ");
        System.out.println("                   Premium Event Management                    ");
        System.out.println("================================================================");
    }

    public static void displayEventMenu() {
        System.out.println("\n================================================================");
        System.out.println("                        AVAILABLE EVENTS                       ");
        System.out.println("================================================================");
        System.out.printf("%-4s %-40s %15s%n", "No.", "Event Name", "Price");
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-4s %-40s %15s%n", "1.", "Music Concert", "Rs. 1,200");
        System.out.printf("%-4s %-40s %15s%n", "2.", "Theater Show", "Rs. 800");
        System.out.printf("%-4s %-40s %15s%n", "3.", "Football Match", "Rs. 1,500");
        System.out.printf("%-4s %-40s %15s%n", "4.", "Comedy Night", "Rs. 1,000");
        System.out.printf("%-4s %-40s %15s%n", "5.", "Movie Premiere", "Rs. 900");
        System.out.printf("%-4s %-40s %15s%n", "6.", "Art Exhibition", "Rs. 700");
        System.out.printf("%-4s %-40s %15s%n", "7.", "Dance Competition", "Rs. 1,100");
        System.out.printf("%-4s %-40s %15s%n", "8.", "Tech Conference", "Rs. 2,000");
        System.out.printf("%-4s %-40s %15s%n", "9.", "Food Festival", "Rs. 600");
        System.out.printf("%-4s %-40s %15s%n", "10.", "Charity Gala", "Rs. 2,500");
        System.out.printf("%-4s %-40s %15s%n", "11.", "Dashain Cultural Festival", "Rs. 1,500");
        System.out.printf("%-4s %-40s %15s%n", "12.", "Tihar Musical Program", "Rs. 1,000");
        System.out.printf("%-4s %-40s %15s%n", "13.", "Holi Celebration Event", "Rs. 800");
        System.out.printf("%-4s %-40s %15s%n", "14.", "Indra Jatra Parade", "Rs. 700");
        System.out.printf("%-4s %-40s %15s%n", "15.", "Nepali Folk Music Night", "Rs. 900");
        System.out.printf("%-4s %-40s %15s%n", "16.", "Mountaineering Seminar", "Rs. 1,800");
        System.out.printf("%-4s %-40s %15s%n", "17.", "Gurung Cultural Dance Show", "Rs. 750");
        System.out.printf("%-4s %-40s %15s%n", "18.", "Local Handicraft Fair", "Rs. 500");
        System.out.printf("%-4s %-40s %15s%n", "19.", "Buddhist Monastery Tour", "Rs. 2,000");
        System.out.printf("%-4s %-40s %15s%n", "20.", "New Year Countdown Party", "Rs. 2,200");
        System.out.println("================================================================");
    }

    public static String[] getEventDetails(int choice) {
        String[][] events = {
            {"Music Concert", "1200"},
            {"Theater Show", "800"},
            {"Football Match", "1500"},
            {"Comedy Night", "1000"},
            {"Movie Premiere", "900"},
            {"Art Exhibition", "700"},
            {"Dance Competition", "1100"},
            {"Tech Conference", "2000"},
            {"Food Festival", "600"},
            {"Charity Gala", "2500"},
            {"Dashain Cultural Festival", "1500"},
            {"Tihar Musical Program", "1000"},
            {"Holi Celebration Event", "800"},
            {"Indra Jatra Parade", "700"},
            {"Nepali Folk Music Night", "900"},
            {"Mountaineering Seminar", "1800"},
            {"Gurung Cultural Dance Show", "750"},
            {"Local Handicraft Fair", "500"},
            {"Buddhist Monastery Tour", "2000"},
            {"New Year Countdown Party", "2200"}
        };
        
        if (choice >= 1 && choice <= events.length) {
            return events[choice - 1];
        }
        return null;
    }

    public static String generateInvoiceNumber() {
        return "INV-" + System.currentTimeMillis() % 100000;
    }

    public static void displayMultipleEventsReceipt(List<Event> events) {
        if (events.isEmpty()) {
            System.out.println("No events in cart!");
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String invoiceNumber = generateInvoiceNumber();

        double grandTotal = 0;
        double totalDiscount = 0;
        double totalVAT = 0;

        System.out.println("\n================================================================");
        System.out.println("                    MULTIPLE EVENTS INVOICE                    ");
        System.out.println("                     Premium Event Booking                     ");
        System.out.println("================================================================");
        System.out.printf("Invoice No: %-20s Date: %-20s%n", invoiceNumber, now.format(formatter));
        System.out.println("================================================================");
        System.out.println("                        EVENTS SUMMARY                         ");
        System.out.println("================================================================");

        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            double total = event.calculateBill();
            double discount = event.calculateDiscount(total);
            double priceAfterDiscount = total - discount;
            double vat = event.calculateVAT(priceAfterDiscount);
            double finalAmount = priceAfterDiscount + vat;

            System.out.printf("Event %d: %-35s%n", (i + 1), event.eventName);
            System.out.printf("         Price: Rs. %.2f x %d = Rs. %.2f%n", event.ticketPrice, event.quantity, total);
            if (discount > 0) {
                System.out.printf("         Discount (%.0f%%): Rs. %.2f%n", event.discountPercentage, discount);
            }
            System.out.printf("         VAT (%.0f%%): Rs. %.2f%n", event.vatPercentage, vat);
            System.out.printf("         Subtotal: Rs. %.2f%n", finalAmount);
            System.out.println("----------------------------------------------------------------");

            grandTotal += finalAmount;
            totalDiscount += discount;
            totalVAT += vat;
        }

        System.out.println("================================================================");
        System.out.println("                      BILLING SUMMARY                          ");
        System.out.println("================================================================");
        System.out.printf("Total Events Booked: %-35d%n", events.size());
        if (totalDiscount > 0) {
            System.out.printf("Total Discount Saved: Rs. %-28.2f%n", totalDiscount);
        }
        System.out.printf("Total VAT: Rs. %-40.2f%n", totalVAT);
        System.out.println("================================================================");
        System.out.printf("GRAND TOTAL TO PAY: Rs. %32.2f%n", grandTotal);
        System.out.println("================================================================");
        System.out.println("                    PAYMENT INFORMATION                        ");
        System.out.println("================================================================");
        System.out.println("Accepted: Cash | Card | Digital Wallet | Bank Transfer        ");
        System.out.println("For support: +977-1-4567890 | support@eventbooking.com       ");
        System.out.println("================================================================");
        System.out.println("                  THANK YOU FOR BOOKING!                       ");
        System.out.println("              Enjoy your event experiences with us!            ");
        System.out.println("================================================================");

        if (totalDiscount > 0) {
            System.out.println("\nCongratulations! You saved Rs. " + String.format("%.2f", totalDiscount) + " in total!");
        }
    }

    public void displayReceipt() {
        double total = calculateBill();
        double discount = calculateDiscount(total);
        double priceAfterDiscount = total - discount;
        double vat = calculateVAT(priceAfterDiscount);
        double finalAmount = priceAfterDiscount + vat;
        
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String invoiceNumber = generateInvoiceNumber();

        System.out.println("\n================================================================");
        System.out.println("                        INVOICE RECEIPT                        ");
        System.out.println("                     Premium Event Booking                     ");
        System.out.println("================================================================");
        System.out.printf("Invoice No: %-20s Date: %-20s%n", invoiceNumber, now.format(formatter));
        System.out.println("================================================================");
        System.out.println("                        EVENT DETAILS                          ");
        System.out.println("================================================================");
        System.out.printf("Event Name    : %-45s%n", eventName);
        System.out.printf("Ticket Price  : Rs. %-40.2f%n", ticketPrice);
        System.out.printf("Quantity      : %-45d%n", quantity);
        System.out.printf("Promo Code    : %-45s%n", (promoCode == null || promoCode.isEmpty() ? "None Applied" : promoCode.toUpperCase()));
        System.out.println("================================================================");
        System.out.println("                      BILLING SUMMARY                          ");
        System.out.println("================================================================");
        System.out.printf("Subtotal                              Rs. %15.2f%n", total);
        
        if (discount > 0) {
            System.out.printf("Discount (%.0f%% OFF)                     Rs. %15.2f%n", discountPercentage, -discount);
            System.out.println("----------------------------------------------------------------");
            System.out.printf("Amount after Discount                 Rs. %15.2f%n", priceAfterDiscount);
        }
        
        System.out.printf("VAT (%.0f%%)                              Rs. %15.2f%n", vatPercentage, vat);
        System.out.println("================================================================");
        System.out.printf("TOTAL AMOUNT TO PAY                   Rs. %15.2f%n", finalAmount);
        System.out.println("================================================================");
        System.out.println("                    PAYMENT INFORMATION                        ");
        System.out.println("================================================================");
        System.out.println("Accepted: Cash | Card | Digital Wallet | Bank Transfer        ");
        System.out.println("For support: +977-1-4567890 | support@eventbooking.com       ");
        System.out.println("================================================================");
        System.out.println("                  THANK YOU FOR BOOKING!                       ");
        System.out.println("              Enjoy your event experience with us!             ");
        System.out.println("================================================================");
        
        if (discount > 0) {
            System.out.println("\nCongratulations! You saved Rs. " + String.format("%.2f", discount) + " with promo code!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "yes";
        
        displaySystemHeader();
        System.out.println("\nWelcome to Premium Event Booking Experience!");

        do {
            System.out.println("\n================================================================");
            System.out.println("                    BOOKING OPTIONS                            ");
            System.out.println("================================================================");
            System.out.println("1. Book Single Event");
            System.out.println("2. Book Multiple Events");
            System.out.println("================================================================");
            System.out.print("Select booking type (1 or 2): ");
            
            String bookingTypeInput = sc.nextLine();
            int bookingType;
            
            try {
                bookingType = Integer.parseInt(bookingTypeInput);
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid input! Please enter 1 or 2.");
                continue;
            }
            
            if (bookingType == 1) {

                System.out.println("\n================================================================");
                System.out.println("                    SINGLE EVENT BOOKING                       ");
                System.out.println("================================================================");
                displayEventMenu();
            
                System.out.print("\nSelect Event (1-20): ");
                String input = sc.nextLine();
                int eventChoice;
                
                try {
                    eventChoice = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("\nInvalid input! Please enter a number between 1-20.");
                    continue;
                }
                
                String[] eventDetails = getEventDetails(eventChoice);
                if (eventDetails == null) {
                    System.out.println("\nInvalid choice! Please select a number between 1-20.");
                    continue;
                }
                
                String eventName = eventDetails[0];
                double ticketPrice = Double.parseDouble(eventDetails[1]);
                
                System.out.println("\n================================================================");
                System.out.println("                    EVENT SELECTED SUCCESSFULLY               ");
                System.out.println("================================================================");
                System.out.printf("Event: %s%n", eventName);
                System.out.printf("Price per ticket: Rs. %.2f%n", ticketPrice);
                System.out.println("================================================================");

                System.out.print("\nEnter Quantity: ");
                int quantity;
                try {
                    quantity = Integer.parseInt(sc.nextLine());
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0. Please try again.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity! Please enter a valid number.");
                    continue;
                }

                System.out.print("Enter Promo Code (optional, press Enter to skip): ");
                String promoCode = sc.nextLine();

                System.out.print("Enter Discount Percentage (optional, press Enter for 0): ");
                String discountInput = sc.nextLine();
                double discountPercentage = 0;
                
                if (!discountInput.trim().isEmpty()) {
                    try {
                        discountPercentage = Double.parseDouble(discountInput);
                        if (discountPercentage < 0 || discountPercentage > 100) {
                            System.out.println("Discount percentage should be between 0-100. Setting to 0.");
                            discountPercentage = 0;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid discount percentage! Setting to 0.");
                        discountPercentage = 0;
                    }
                }

                System.out.print("Enter VAT Percentage (e.g., 13 for 13%): ");
                double vatPercentage;
                try {
                    vatPercentage = Double.parseDouble(sc.nextLine());
                    if (vatPercentage < 0 || vatPercentage > 100) {
                        System.out.println("VAT percentage should be between 0-100. Setting to 13.");
                        vatPercentage = 13;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid VAT percentage! Setting to 13.");
                    vatPercentage = 13;
                }
                
                System.out.println("\n================================================================");
                System.out.println("                    PROCESSING BOOKING...                      ");
                System.out.println("================================================================");

                Event ticket = new Event(eventName, ticketPrice, quantity, promoCode, discountPercentage, vatPercentage);
                ticket.displayReceipt();
                
            } else if (bookingType == 2) {
                List<Event> eventCart = new ArrayList<>();
                String addMore = "yes";
                
                System.out.println("\n================================================================");
                System.out.println("                   MULTIPLE EVENTS BOOKING                     ");
                System.out.println("================================================================");
                
                while (addMore.equalsIgnoreCase("yes")) {
                    displayEventMenu();
                    
                    System.out.print("\nSelect Event (1-20): ");
                    String input = sc.nextLine();
                    int eventChoice;
                    
                    try {
                        eventChoice = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("\nInvalid input! Please enter a number between 1-20.");
                        continue;
                    }
                    
                    String[] eventDetails = getEventDetails(eventChoice);
                    if (eventDetails == null) {
                        System.out.println("\nInvalid choice! Please select a number between 1-20.");
                        continue;
                    }
                    
                    String eventName = eventDetails[0];
                    double ticketPrice = Double.parseDouble(eventDetails[1]);
                    
                    System.out.println("\n================================================================");
                    System.out.println("                    EVENT SELECTED SUCCESSFULLY               ");
                    System.out.println("================================================================");
                    System.out.printf("Event: %s%n", eventName);
                    System.out.printf("Price per ticket: Rs. %.2f%n", ticketPrice);
                    System.out.println("================================================================");

                    System.out.print("\nEnter Quantity: ");
                    int quantity;
                    try {
                        quantity = Integer.parseInt(sc.nextLine());
                        if (quantity <= 0) {
                            System.out.println("Quantity must be greater than 0. Please try again.");
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid quantity! Please enter a valid number.");
                        continue;
                    }

                    System.out.print("Enter Promo Code (optional, press Enter to skip): ");
                    String promoCode = sc.nextLine();

                    System.out.print("Enter Discount Percentage (optional, press Enter for 0): ");
                    String discountInput = sc.nextLine();
                    double discountPercentage = 0;
                    
                    if (!discountInput.trim().isEmpty()) {
                        try {
                            discountPercentage = Double.parseDouble(discountInput);
                            if (discountPercentage < 0 || discountPercentage > 100) {
                                System.out.println("Discount percentage should be between 0-100. Setting to 0.");
                                discountPercentage = 0;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid discount percentage! Setting to 0.");
                            discountPercentage = 0;
                        }
                    }

                    System.out.print("Enter VAT Percentage (e.g., 13 for 13%): ");
                    double vatPercentage;
                    try {
                        vatPercentage = Double.parseDouble(sc.nextLine());
                        if (vatPercentage < 0 || vatPercentage > 100) {
                            System.out.println("VAT percentage should be between 0-100. Setting to 13.");
                            vatPercentage = 13;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid VAT percentage! Setting to 13.");
                        vatPercentage = 13;
                    }
                    
                    Event event = new Event(eventName, ticketPrice, quantity, promoCode, discountPercentage, vatPercentage);
                    eventCart.add(event);
                    
                    System.out.println("\nEvent added to cart successfully!");
                    System.out.printf("Cart now contains %d event(s).%n", eventCart.size());
                    
                    System.out.print("\nAdd another event to cart? (yes/no): ");
                    addMore = sc.nextLine().trim();
                }
                
                if (!eventCart.isEmpty()) {
                    System.out.println("\n================================================================");
                    System.out.println("                    PROCESSING MULTIPLE BOOKINGS...           ");
                    System.out.println("================================================================");
                    displayMultipleEventsReceipt(eventCart);
                }
                
            } else {
                System.out.println("\nInvalid booking type! Please select 1 or 2.");
                continue;
            }

            System.out.println("\n================================================================");
            System.out.println("                    CONTINUE BOOKING?                          ");
            System.out.println("================================================================");
            System.out.print("Would you like to book another event? (yes/no): ");
            choice = sc.nextLine().trim();

        } while (choice.equalsIgnoreCase("yes"));

        sc.close();
        System.out.println("\n================================================================");
        System.out.println("                    SESSION COMPLETED                          ");
        System.out.println("              Thank you for using our booking system!          ");
        System.out.println("                     Have a wonderful day!                     ");
        System.out.println("================================================================");
    }
}
