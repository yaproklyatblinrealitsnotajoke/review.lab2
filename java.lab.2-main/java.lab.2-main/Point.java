public class Point {
    private int x;
    private int y;//отдельное объявление на каждую переменную
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }//добавлены пустые строки и пробелы между =

    public void setY(int y) {
        this.y = y;
    }//добавлены пустые строки и пробелы между =

    public Point() {//добавлен пробел перед {
        this.x = 0;
        this.y = 0;
    }

    public Point(int x, int y) {//добавлен пробел перед {
        this.x=x;
        this.y=y;
    }

    @Override//добавлено @Override
    public String toString() {//добавлен пробел перед {
        return "{" + x + ";" + y + "}";

    }
}//убраны ненужные пустые строки