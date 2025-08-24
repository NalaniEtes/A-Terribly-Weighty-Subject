package org.example;

public class Converter {
  double toPounds(double ounces) {
    double returnOunces = ounces/16.0;
    return returnOunces;
  }

String toPoundsAndOunces(int ounces) {
    int returnOunces = ounces/16;
    int returnPounds = ounces % 16;
    return returnOunces + " lbs " + returnPounds + " oz";
  }
}
