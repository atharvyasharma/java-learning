#include <iostream> 
using namespace std;
class Vehicle{
    public:
    virtual void start()=0;
};
class test: public Vehicle{
    public:
    void start(){
        cout<<"Implemented \n";
    }
};
int main(){
    test t1;
    t1.start();
    return 0;
}