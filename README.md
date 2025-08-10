# Event Ticket Booking System

## Table of Contents
1. [Introduction](#introduction)
2. [Design](#design)
   - [UML Class Diagram](#uml-class-diagram)
   - [Algorithm/Pseudocode](#algorithmpseudocode)
3. [Implementation](#implementation)
   - [Data Structures](#data-structures)
   - [Key Features](#key-features)
4. [Test Plan](#test-plan)
   - [Test Cases](#test-cases)
   - [Test Data](#test-data)
5. [Program Listing](#program-listing)
6. [Screenshots](#screenshots)
7. [Conclusion](#conclusion)
8. [References](#references)

---

## Introduction

The Event Ticket Booking System is a comprehensive Java application designed to facilitate event ticket reservations for various entertainment and cultural events. The system provides users with the ability to book single or multiple events, apply promotional codes, calculate discounts, and generate professional invoices.

### Key Objectives:
- Provide an intuitive booking interface for 20 different events
- Support both single and multiple event bookings
- Implement flexible discount and VAT calculation systems
- Generate professional receipts and invoices
- Ensure robust input validation and error handling

---

## Design

### UML Class Diagram

```
┌─────────────────────────────────────┐
│              Event                  │
├─────────────────────────────────────┤
│ - eventName: String                 │
│ - ticketPrice: double               │
│ - quantity: int                     │
│ - promoCode: String                 │
│ - discountPercentage: double        │
│ - vatPercentage: double             │
├─────────────────────────────────────┤
│ + Event(String, double, int,        │
│         String, double, double)     │
│ + calculateBill(): double           │
│ + calculateDiscount(double): double │
│ + calculateVAT(double): double      │
│ + displayReceipt(): void            │
│ + displaySystemHeader(): void      │
│ + displayEventMenu(): void         │
│ + getEventDetails(int): String[]    │
│ + generateInvoiceNumber(): String   │
│ + displayMultipleEventsReceipt      │
│   (List<Event>): void               │
│ + main(String[]): void              │
└─────────────────────────────────────┘
```

### Algorithm/Pseudocode

#### Main Booking Algorithm:
```
BEGIN EventBookingSystem
    DISPLAY system header
    INITIALIZE scanner for user input
    
    REPEAT
        DISPLAY booking options (Single/Multiple)
        GET booking type from user
        
        IF booking type = 1 THEN
            CALL singleEventBooking()
        ELSE IF booking type = 2 THEN
            CALL multipleEventBooking()
        END IF
        
        ASK user to continue booking
    UNTIL user chooses to exit
    
    CLOSE scanner
    DISPLAY session completion message
END

FUNCTION singleEventBooking()
    DISPLAY event menu
    GET event choice from user
    VALIDATE event choice
    
    GET quantity, promo code, discount%, VAT%
    VALIDATE all inputs
    
    CREATE event object
    GENERATE and DISPLAY receipt
END FUNCTION

FUNCTION multipleEventBooking()
    INITIALIZE event cart as empty list
    
    REPEAT
        CALL singleEventBooking() without receipt
        ADD event to cart
        ASK user to add more events
    UNTIL user chooses to checkout
    
    GENERATE combined receipt for all events
END FUNCTION

FUNCTION calculateBill()
    RETURN ticketPrice * quantity
END FUNCTION

FUNCTION calculateDiscount(total)
    IF discountPercentage > 0 THEN
        IF promoCode = "EVENT10" OR promoCode is empty THEN
            RETURN total * (discountPercentage / 100)
        END IF
    END IF
    RETURN 0
END FUNCTION

FUNCTION calculateVAT(priceAfterDiscount)
    RETURN priceAfterDiscount * (vatPercentage / 100)
END FUNCTION
```

---

## Implementation

### Data Structures

#### Primary Data Structures Used:
1. **String Arrays**: For storing event details (name and price pairs)
2. **ArrayList<Event>**: For managing multiple events in cart-based booking
3. **Scanner**: For handling user input operations
4. **LocalDateTime**: For timestamp generation in invoices

#### Variable Allocation:
- **Instance Variables**: eventName, ticketPrice, quantity, promoCode, discountPercentage, vatPercentage
- **Local Variables**: Used for calculations, user input validation, and temporary storage
- **Static Arrays**: 2D array for predefined event information

### Key Features

#### 1. Event Management
- 20 predefined events with fixed pricing
- Professional event menu display
- Input validation for event selection

#### 2. Booking Options
- Single event booking with immediate checkout
- Multiple events booking with cart functionality
- Flexible quantity selection per event

#### 3. Pricing System
- Base price calculation (price × quantity)
- Optional promotional code support ("EVENT10")
- Configurable discount percentages
- VAT calculation on discounted amounts

#### 4. Receipt Generation
- Professional invoice formatting
- Unique invoice number generation
- Timestamp inclusion
- Detailed billing breakdown
- Payment information display

---

## Test Plan

### Test Cases

#### Test Case 1: Single Event Booking (Valid Input)
**Objective**: Verify successful single event booking with valid inputs
**Input**: 
- Booking Type: 1
- Event: Music Concert (Option 1)
- Quantity: 2
- Promo Code: EVENT10
- Discount: 10%
- VAT: 13%

**Expected Output**: 
- Subtotal: Rs. 2400.00
- Discount: Rs. 240.00
- After Discount: Rs. 2160.00
- VAT: Rs. 280.80
- Total: Rs. 2440.80

#### Test Case 2: Multiple Events Booking
**Objective**: Test cart functionality with multiple events
**Input**:
- Booking Type: 2
- Event 1: Theater Show (2 tickets, no promo, 5% discount, 13% VAT)
- Event 2: Food Festival (3 tickets, EVENT10 promo, 15% discount, 13% VAT)

**Expected Output**: Combined invoice with individual event breakdowns and grand total

#### Test Case 3: Invalid Input Handling
**Objective**: Verify system handles invalid inputs gracefully
**Input**: 
- Invalid event number (25)
- Invalid quantity (-1)
- Invalid discount percentage (150)

**Expected Output**: Error messages with prompts to re-enter valid data

#### Test Case 4: No Discount Scenario
**Objective**: Test booking without promotional codes or discounts
**Input**:
- Event: Art Exhibition
- Quantity: 1
- No promo code
- Discount: 0%
- VAT: 13%

**Expected Output**: Receipt showing only base price and VAT

### Test Data

| Test ID | Event | Quantity | Promo Code | Discount % | VAT % | Expected Subtotal | Expected Total |
|---------|-------|----------|------------|------------|-------|-------------------|----------------|
| T001    | Music Concert | 2 | EVENT10 | 10 | 13 | Rs. 2400.00 | Rs. 2440.80 |
| T002    | Theater Show | 1 | None | 0 | 13 | Rs. 800.00 | Rs. 904.00 |
| T003    | Tech Conference | 3 | EVENT10 | 20 | 15 | Rs. 6000.00 | Rs. 5520.00 |
| T004    | Food Festival | 5 | None | 5 | 10 | Rs. 3000.00 | Rs. 3135.00 |

---

## Program Listing

The complete Java program consists of a single `Event.java` file containing:
- Event class with all necessary attributes and methods
- Main method with user interface logic
- Input validation and error handling
- Receipt generation functionality
- Support for both single and multiple event bookings

**File Structure:**
```
Event.java
├── Class Definition
├── Instance Variables
├── Constructor
├── Business Logic Methods
│   ├── calculateBill()
│   ├── calculateDiscount()
│   └── calculateVAT()
├── Display Methods
│   ├── displaySystemHeader()
│   ├── displayEventMenu()
│   ├── displayReceipt()
│   └── displayMultipleEventsReceipt()
├── Utility Methods
│   ├── getEventDetails()
│   └── generateInvoiceNumber()
└── Main Method
```

---

## Screenshots

### System Startup
```
================================================================
                EVENT TICKET BOOKING SYSTEM                    
                   Premium Event Management                    
================================================================

Welcome to Premium Event Booking Experience!
```

### Event Menu Display
```
================================================================
                        AVAILABLE EVENTS                       
================================================================
No.  Event Name                                         Price
----------------------------------------------------------------
1.   Music Concert                                  Rs. 1,200
2.   Theater Show                                     Rs. 800
3.   Football Match                                 Rs. 1,500
...
================================================================
```

### Single Event Receipt
```
================================================================
                        INVOICE RECEIPT                        
                     Premium Event Booking                     
================================================================
Invoice No: INV-12345        Date: 10-08-2025 14:30:25       
================================================================
                        EVENT DETAILS                          
================================================================
Event Name    : Music Concert                                  
Ticket Price  : Rs. 1200.00                                   
Quantity      : 2                                              
Promo Code    : EVENT10                                        
================================================================
                      BILLING SUMMARY                          
================================================================
Subtotal                              Rs.         2400.00
Discount (10% OFF)                    Rs.         -240.00
----------------------------------------------------------------
Amount after Discount                 Rs.         2160.00
VAT (13%)                             Rs.          280.80
================================================================
TOTAL AMOUNT TO PAY                   Rs.         2440.80
================================================================
```

### Multiple Events Invoice
```
================================================================
                    MULTIPLE EVENTS INVOICE                    
                     Premium Event Booking                     
================================================================
Invoice No: INV-67890        Date: 10-08-2025 14:35:10       
================================================================
                        EVENTS SUMMARY                         
================================================================
Event 1: Theater Show                        
         Price: Rs. 800.00 x 1 = Rs. 800.00
         VAT (13%): Rs. 104.00
         Subtotal: Rs. 904.00
----------------------------------------------------------------
Event 2: Food Festival                       
         Price: Rs. 600.00 x 2 = Rs. 1200.00
         Discount (10%): Rs. 120.00
         VAT (13%): Rs. 140.40
         Subtotal: Rs. 1220.40
----------------------------------------------------------------
================================================================
                      BILLING SUMMARY                          
================================================================
Total Events Booked: 2                                        
Total Discount Saved: Rs. 120.00                             
Total VAT: Rs. 244.40                                        
================================================================
GRAND TOTAL TO PAY: Rs.                     2124.40
================================================================
```

---

## Conclusion

The Event Ticket Booking System successfully demonstrates object-oriented programming principles while providing a robust, user-friendly interface for event ticket management. The system effectively handles both single and multiple event bookings, implements flexible pricing calculations, and generates professional receipts.

### Key Achievements:
1. **Comprehensive Functionality**: Successfully implemented all required features including event selection, quantity management, discount calculations, and receipt generation.

2. **Robust Input Validation**: The system handles various edge cases and invalid inputs gracefully, providing clear error messages and recovery options.

3. **Professional User Interface**: Clean, formatted output that resembles commercial booking systems with proper alignment and professional presentation.

4. **Scalable Design**: The modular approach allows for easy addition of new events, modification of pricing structures, and extension of functionality.

5. **Error Handling**: Comprehensive exception handling ensures system stability and provides meaningful feedback to users.

### Future Enhancements:
- Database integration for persistent event and booking data
- User authentication and booking history
- Payment gateway integration
- Email receipt generation
- Advanced reporting capabilities

The system meets all specified requirements and provides a solid foundation for a commercial event booking application.

---

## References

1. Oracle Java Documentation - https://docs.oracle.com/javase/
2. Java Programming Best Practices - Clean Code Principles
3. Object-Oriented Design Patterns - Gang of Four
4. Java Input/Output Handling - Scanner Class Documentation
5. Date and Time API - java.time package documentation
6. ArrayList and Collections Framework - Java Collections API
7. String Formatting in Java - printf() method documentation
8. Exception Handling in Java - try-catch mechanisms