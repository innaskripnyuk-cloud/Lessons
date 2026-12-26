public class Product {
    private String nazvanie;
    private String dataProizvodstva;
    private String proizvoditel;
    private String strana;
    private double tsena;
    private boolean bron;

    public Product(
            String nazvanie,
            String dataProizvodstva,
            String proizvoditel,
            String strana,
            double tsena,
            boolean bron) {
        this.nazvanie = nazvanie;
        this.dataProizvodstva = dataProizvodstva;
        this.proizvoditel = proizvoditel;
        this.strana = strana;
        this.tsena = tsena;
        this.bron = bron;
    }

    public void printInfo() {
        System.out.println("Название: " + nazvanie);
        System.out.println("Дата производства: " + dataProizvodstva);
        System.out.println("Производитель: " + proizvoditel);
        System.out.println("Страна происхождения: " + strana);
        System.out.println("Цена: " + tsena);
        System.out.println("Забронирован покупателем: " + (bron ? "Да" : "Нет"));
        System.out.println();
    }
}
