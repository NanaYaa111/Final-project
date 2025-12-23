import os
import time
from passenger import Passenger
from fare import calculate_fare

def clear_screen():
    os.system('cls' if os.name == 'nt' else 'clear')

clear_screen()
print("Welcome to the Bus Ticket Booking System")
time.sleep(2)
clear_screen()

def book_passengers(bus_capacity=45):
    passengers = []

    while len(passengers) < bus_capacity:
        print(f"Booking passenger {len(passengers)+1} of {bus_capacity}")
        
        name = input("Enter passenger name: ")
        kin = input("Enter next of kin: ")
        
        while True:
            try:
                weight = float(input("Enter luggage weight (kg): "))
                if weight < 0:
                    print("Weight cannot be negative. Try again.")
                    continue
                break
            except ValueError:
                print("Please enter a valid number for weight.")

        seat_number = len(passengers) + 1
        fare = calculate_fare(weight)

        passenger = Passenger(name, seat_number, kin)
        passengers.append(passenger)

        print(f"Passenger booked successfully! Total far: GHS {fare}\n")

        choice = input("Do you want to add another passenger? (yes/no): ").lower()
        if choice != "yes":
            break

    return passengers

def show_vip(passengers, vip_count=5):
    print("\nVIP Passengers (First 5 bookings):")
    for p in passengers[:vip_count]:
        print(f"{p.name} - Seat {p.seat}")
    print("\n")

all_passengers = book_passengers()
print("\nBooking has ended.")
show_vip(all_passengers)
