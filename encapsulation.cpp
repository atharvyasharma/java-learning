#include <iostream>
using namespace std;

class Person {
private:
    // Private attribute (hidden from outside the class)
    string name;

public:
    // Setter method to set the name
    void setName(string n) {
        name = n;
    }

    // Getter method to get the name
    string getName() {
        return name;
    }
};

int main() {
    // Create an object of the Person class
    Person person;

    // Set the name using the setter method
    person.setName("Alice");

    // Get the name using the getter method and print it
    cout << "Name: " << person.getName() << endl;

    return 0;
}