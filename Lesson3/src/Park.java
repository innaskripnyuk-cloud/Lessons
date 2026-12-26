public class Park {
    private String nazvanieParka;

    public Park(String nazvanieParka) {
        this.nazvanieParka = nazvanieParka;
    }

    public class Attraction {
        private String nazvanie;
        private String vremyaRaboty;
        private double stoimost;

        public Attraction(String nazvanie, String vremyaRaboty, double stoimost) {
            this.nazvanie = nazvanie;
            this.vremyaRaboty = vremyaRaboty;
            this.stoimost = stoimost;
        }

        public void printInfo() {
            System.out.println("Парк: " + nazvanieParka);
            System.out.println("Аттракцион: " + nazvanie);
            System.out.println("Время работы: " + vremyaRaboty);
            System.out.println("Стоимость: " + stoimost);
            System.out.println();
        }
    }
}
