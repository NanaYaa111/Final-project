import os
import time
from fare import calculate_fare
from passenger import Passenger

passengers = []         
bus_capacity = 45    

while len(passengers) < bus_capacity:
    name = input("Enter passenger name: ")
    kin = input("Enter next of kin: ")
    weight = float(input("Enter luggage weight (kg): "))

    seat_number = len(passengers) + 1
    fare = calculate_fare(weight)

    new_passenger = Passenger(name, seat_number, kin)
    passengers.append(new_passenger)

    print("Passenger booked successfully")
    print("Total fare: GHS", fare)

    choice = input("Do you want to add another passenger? (yes/no): ")
    if choice != "yes":
        break

print("\nBooking has ended")
print("\nVIP Passengers (First 5 Bookings):")

vip_passengers = passengers[:5]

for p in vip_passengers:
    print(p.name, "- Seat", p.seat)
