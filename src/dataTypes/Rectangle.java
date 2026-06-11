package dataTypes;

public class Rectangle {
    private int length;
    private int width;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
    void calculatePerimeter(){
        System.out.println("Perimeter of Rectangle is: "+(2*(this.getLength()+this.getWidth())));
    }
}
