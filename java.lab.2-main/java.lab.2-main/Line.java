public class Line {
    private Point x1;
    private Point x2;//отдельное объявление на каждую переменную

    public Line(Point x1, Point x2) {//убран ненужный пробел перед (
        this.x1 = x1;//добавлены пробелы между =
        this.x2 = x2;//добавлены пробелы между =
    }//убраны ненужные пустые строки

    @Override//добавлено @Override
    public String toString() {//добавлен пробел перед {
        return "Линия от " + x1 + " до " + x2;
    }
}//убраны ненужные пустые строки