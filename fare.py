def calculate_fare(luggage_weight):
    base_fare = 100

    if luggage_weight > 20:
        extra_charge = (luggage_weight - 20) * 5
        total_fare = base_fare + extra_charge
    else:
        total_fare = base_fare

    return total_fare

