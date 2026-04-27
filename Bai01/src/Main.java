public class Main {

    /* 
    public double calculateFee(String t, int h, double r, boolean m) {
        double f = h * r;
        if (m) {
            f = f * 0.9;
        }
        return f;
    }
    Đặt tên tối nghĩa, tham số không dùng tới, số không biết ý nghĩa (0.9)
    => Viết lại: định nghĩa cụ thể từng tên biến, xóa tham số không dùng, tách hằng số có tên riêng 
    */
    private static final double MEMBER_RATE = 0.9; // Hoặc là cái gì đó mà ở đây tôi cx chả hiểu :v
    // Dưới đây cx hỏi AI chứ nhìn f, h, r ai biết có ý nghĩa gì :v
    public double calculateFee(int hours, double ratePerHour, boolean isMember) {
        double totalFee = hours * ratePerHour;
        if (isMember) {
            totalFee = totalFee * MEMBER_RATE;
        }
        return totalFee;
    }



    /* 
    public double getArea(String shapeType, double a, double b) {
        if (shapeType.equals("rectangle"))
            return a * b;
        if (shapeType.equals("triangle"))
            return 0.5 * a * b;
        if (shapeType.equals("circle"))
            return 3.14159 * a * a;
        return -1;
    }
    If-conditionals rất phức tạp, và khi số lượng hình tăng lên sửa sẽ rất cực
    => Viết lại: tách thành các class con thừa kế cùng 1 phương thức của class cha (hoặc trong trường hợp này là interface)...
    */
    interface Shape {
        double getArea();
    }
    class Rectangle implements Shape {
        private double width, height;
        public Rectangle(double width, double height) { this.width = width; this.height = height; }

        @Override
        public double getArea() { return width * height; }
    }
    class Triangle implements Shape {
        private double base, height;
        public Triangle(double base, double height) { this.base = base; this.height = height; }
        
        @Override
        public double getArea() { return 0.5 * base * height; }
    }
    class Circle implements Shape {
        private double radius;
        public Circle(double radius) { this.radius = radius; }
        
        @Override
        public double getArea() { return Math.PI * radius * radius; } // Dùng hằng số chuẩn của Java để tránh sai số
    }
    // ...sau đó gọi mỗi phương thức đó ra là xong
    public double calculateArea(Shape shape) {
        return shape.getArea();
    }

    public static void main(String[] args) {

    }
}