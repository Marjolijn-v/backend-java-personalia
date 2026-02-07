import java.time.LocalDate;
import java.time.Period;

String name;
//    Definieer hier de variabelen
int age;
String email;
String address;
String phone;
double height;
double weight;
LocalDate dob;



void main(String[] args) {
    printMenu();
    setName();

//        Roep hier de andere methodes aan
    setAge();
    setEmail();
    setAddress();
    setPhone();
    setHeight();
    setWeight();
//    setDob();

    printProfile();
    IO.println("Afsluiten. Tot ziens!");
}

void printMenu() {
    IO.println("======================================");
    IO.println("Welkom bij de profiel app");
    IO.println("Deze app zal het volgende uitvoeren:");
    IO.println(" 1  - Vul naam in ");
//        Vul hier het menu aan
    IO.println(" 2 - Vul leeftijd in ");
    IO.println(" 3 - Vul e-mail in ");
    IO.println(" 4 - Vul adres in ");
    IO.println(" 5 - Vul telefoonnummer in ");
    IO.println(" 6 - Vul lengte in (cm) ");
    IO.println(" 7 - Vul gewicht in (kg) ");
    IO.println(" 8 - Vul geboortedatum in ");
    IO.println(" 9 - Toon profiel");
    IO.println("======================================");

}

void printProfile() {
    IO.println();
    IO.println("----- PROFIEL -----");
    IO.println("Naam: " + name);
//        Print hier de andere variabelen
    IO.println("Geboortedatum: " + dob);
    IO.println("Leeftijd: " + age);
    IO.println("E-mailadres: " + email);
    IO.println("Adres: " +address);
    IO.println("Telefoonnummer: " + phone);
    IO.println("Lengte: " + height + " cm");
    IO.println("Gewicht: " + weight + " kg");


//        Roep de calculateBMI() methode aan.
    calculateBMI();
    IO.println("-------------------");
}

void calculateBMI() {
    double heightInM = height / 100;
    double bmi = weight / (heightInM * heightInM);
    IO.println("Je BMI is: " + bmi);
}



void setName() {
    IO.print("Voer je volledige naam in: ");
    String input = IO.readln().trim();
    name = input;
    IO.println("Naam opgeslagen: " + name);
}

//        Schrijf hier de andere methodes

//void setAge() {
//    IO.println("Wat is je leeftijd?: ");
//    int input = Integer.parseInt(IO.readln());
//    age = input;
//    IO.println("Opgeslagen leeftijd: " + age);
//}

void setEmail() {
    IO.println("Voer je e-mailadres in: ");
    String input = IO.readln();
    email = input;
    IO.println("E-mailadres opgeslagen: " + email);
}

void setAddress() {
    IO.println("Wat is je adres?: ");
    String input = IO.readln();
    address = input;
    IO.println("Het adres is opgeslagen: " + address);
}

void setPhone() {
    IO.println("Voer je telefoonnummer in: ");
    String input = IO.readln();
    phone = input;
    IO.println("Opgeslagen telefoonnummer: " + phone);
}

void setHeight() {
    IO.println("Voer je lengte in, in centimeters: ");
    double input = Double.parseDouble(IO.readln());
    height = input;
    IO.println("Lengte opgeslagen: " + height + " cm");
}

void setWeight() {
    IO.println("Wat is je gewicht in kilogrammen?: ");
    double input = Double.parseDouble(IO.readln());
    weight = input;
    IO.println("Gewicht opgeslagen: " + weight + " kg");
}

//void setDob() {
//    IO.println("Voer je geboortedatum in: (jjjj-mm-dd)");
//    LocalDate input = LocalDate.parse(IO.readln());
//    dob = input;
//    IO.println("Geboortedatum opgeslagen: " + dob);
//}

void setAge() {
    IO.println("Voer je geboortedatum in: (jjjj-mm-dd)");
    dob = LocalDate.parse(IO.readln());
    LocalDate currentDate = LocalDate.now();

    age = Period.between(dob, currentDate).getYears();
    IO.println("Geboortedatum opgeslagen: " + dob);
    IO.println("Leeftijd: " + age);
}









