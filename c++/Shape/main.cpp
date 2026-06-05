#include <iostream>
using std::cout;
using std::endl;
using std::string;

class Shape
{
protected:
    int x;
    int y;

public:
    int getX()
    {
        return x;
    }
    int getY()
    {
        return y;
    }

    void setX(int value)
    {
        x = value;
    }

    void setY(int value)
    {
        y = value;
    }
    Shape()
    {
    }

    Shape(int x, int y)
    {
        this->x = x;
        this->y = y;
    }

    virtual void draw() = 0;
};

class Triangle : public Shape
{
public:
    Triangle(int x, int y) : Shape(x, y)
    {
    }
    void draw()
    {
        cout << "The triangle (" << x << "," << y << ") has been drawed" << endl;
    }
};

class Rectangle : public Shape
{
public:
    Rectangle(int x, int y) : Shape(x, y)
    {
    }
    void draw() override
    {
        cout << "The Rectangle (" << x << ", " << y << "). has been drawed." << endl;
    }
};

class Square : public Rectangle
{
public:
    Square(int x) : Rectangle(x,x)
    {

    }
    void draw() override
    {
        cout << "The square ("<< x << "," << y <<")has been drawn." << endl;
    }
};

int main()
{
    Triangle shp1 = Triangle(3, 5);
    Rectangle shp2 = Rectangle(4, 8);
    Square shp3= Square(5);

    shp1.draw();
    shp2.draw();
    shp3.draw();

    char c = getchar(); // ekranda kalmasını sağlama
    return 0;
}