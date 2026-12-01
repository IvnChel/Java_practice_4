public class Task1 {

    static class TemperatureSensor {
        private final String name;
        private final String room;
        private final double minTemperature;
        private final double maxTemperature;
        private double currentTemperature;

        public TemperatureSensor(String name, String room, double currentTemperature,
                                 double minTemperature, double maxTemperature) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Название датчика не может быть пустым");
            }
            if (room == null || room.isBlank()) {
                throw new IllegalArgumentException("Помещение не может быть пустым");
            }
            if (minTemperature > maxTemperature) {
                throw new IllegalArgumentException("Неверный диапазон: минимум больше максимума");
            }
            this.name = name;
            this.room = room;
            this.minTemperature = minTemperature;
            this.maxTemperature = maxTemperature;
            checkRange(currentTemperature);
            this.currentTemperature = currentTemperature;
        }

        private void checkRange(double value) {
            if (value < minTemperature || value > maxTemperature) {
                throw new IllegalArgumentException("Температура вне диапазона");
            }
        }

        public void updateReading(double newTemperature) {
            checkRange(newTemperature);
            this.currentTemperature = newTemperature;
        }

        public String getDescription() {
            return "Датчик \"" + name + "\", помещение: " + room
                    + ", температура: " + currentTemperature + " °C"
                    + ", допустимый диапазон: [" + minTemperature + "; " + maxTemperature + "]";
        }
    }

    public static void main(String[] args) {
        TemperatureSensor s1 = new TemperatureSensor("T-1", "Серверная", 20.5, 15, 25);
        TemperatureSensor s2 = new TemperatureSensor("T-2", "Склад", -5, -20, 10);
        TemperatureSensor s3 = new TemperatureSensor("T-3", "Офис", 22, 18, 26);

        System.out.println(s1.getDescription());
        System.out.println(s2.getDescription());
        System.out.println(s3.getDescription());

        System.out.println("\n-- Обновление показаний --");
        s1.updateReading(24);
        System.out.println(s1.getDescription());
        s2.updateReading(10);
        System.out.println(s2.getDescription());

        System.out.println("\n-- Ошибочные ситуации --");
        try {
            s3.updateReading(30);
        } catch (IllegalArgumentException e) {
            System.out.println("Обновление: " + e.getMessage());
        }
        try {
            new TemperatureSensor(" ", "Кухня", 20, 10, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Создание: " + e.getMessage());
        }
        try {
            new TemperatureSensor("T-4", "", 20, 10, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Создание: " + e.getMessage());
        }
        try {
            new TemperatureSensor("T-5", "Кухня", 20, 30, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Создание: " + e.getMessage());
        }
        System.out.println(s3.getDescription());
    }
}
