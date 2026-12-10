# Service Appointment Booking System (Salon)

IT-OOPROG21 final project: a menu-driven Java console program.

**Members:** Collins P. Betonio, (partner's name)  
**Section:** 2E

## What it does
- Menu: [1] View services, [2] Book appointment, [3] Cancel last booking, [0] Exit
- Shows each service with its base fee, duration and the Open/Taken status of 4 time slots
- Customer picks a service code, a slot number and enters their name
- The chosen slot changes from Open to Taken, and an appointment summary with the fee is printed
- Rejects invalid service codes, invalid slot numbers, taken slots and empty names

## Fee rules
- Basic service: base fee + PHP 20 booking fee
- Premium service: base fee + PHP 50 premium products + PHP 30 priority fee
- Only one customer per slot

## Classes
- Service (abstract, implements Schedulable): code, name, base fee, duration, slots, abstract `computeFee()`
- BasicService extends Service
- PremiumService extends Service
- Schedulable (interface): book(int slot), cancel()
- AppointmentApp: main class with the menu loop and booking workflow

## Class Diagram
![Class Diagram](class-diagram.png)


## How to run
javac *.java

java AppointmentApp

## Contributions
- Collins P. Betonio: Service, BasicService, PremiumService, service display
- (Partner's name): Schedulable, booking workflow, slot validation, summary

## Acknowledgement
This project was developed with help from an AI assistant (Claude). We reviewed, tested and understand all of the code.
