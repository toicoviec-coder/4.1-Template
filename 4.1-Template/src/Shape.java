public abstract class Shape {
    protected int x;
    protected int y;

    public Shape(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void draw();
    public abstract void erase();

    // Template method
    public void moveTo(int newX, int newY) {
        erase();        // 1. Xóa hình cũ
        this.x = newX;  // 2. Cập nhật tọa độ
        this.y = newY;
        draw();         // 3. Vẽ hình mới
    }
}