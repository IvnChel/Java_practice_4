import java.util.Locale;
import java.util.Objects;

/**
 * Предметная область: расчёт кинетической энергии движущихся тел (развитие калькулятора из Task5).
 * Базовый класс Body: E = m * v^2 / 2.
 * Car: масса включает пассажиров. RollingBall: катящийся шар, учитывается энергия вращения.
 *
 * Инкапсуляция: поля private, доступ через методы, конструкторы проверяют параметры.
 * Наследование: Car и RollingBall получают поля и методы Body через extends.
 * Переопределение: наследники заменяют kineticEnergy(), toString(), equals() и hashCode().
 * Полиморфизм: переменная типа Body хранит Car или RollingBall, а kineticEnergy()
 * выполняется по реальному типу объекта.
 */
public class Task3 {

    static class Body {
        private final String name;
        private final double mass;
        private final double speed;

        public Body(String name, double mass, double speed) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Название не может быть пустым");
            }
            if (!Double.isFinite(mass) || mass <= 0) {
                throw new IllegalArgumentException("Масса должна быть строго больше нуля");
            }
            if (!Double.isFinite(speed) || speed < 0) {
                throw new IllegalArgumentException("Скорость не может быть отрицательной");
            }
            this.name = name;
            this.mass = mass;
            this.speed = speed;
        }

        public String getName() { return name; }
        public double getMass() { return mass; }
        public double getSpeed() { return speed; }

        public double kineticEnergy() {
            return mass * speed * speed / 2.0;
        }

        @Override
        public String toString() {
            return String.format("Body{name='%s', mass=%.2f кг, speed=%.2f м/с}", name, mass, speed);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Body b = (Body) o;
            return Double.compare(mass, b.mass) == 0 && Double.compare(speed, b.speed) == 0
                    && name.equals(b.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, mass, speed);
        }
    }

    static class Car extends Body {
        private final int passengers;
        private final double passengerMass;

        public Car(String name, double mass, double speed, int passengers, double passengerMass) {
            super(name, mass, speed);
            if (passengers < 0) {
                throw new IllegalArgumentException("Число пассажиров не может быть отрицательным");
            }
            if (!Double.isFinite(passengerMass) || passengerMass <= 0) {
                throw new IllegalArgumentException("Масса пассажира должна быть больше нуля");
            }
            this.passengers = passengers;
            this.passengerMass = passengerMass;
        }

        @Override
        public double kineticEnergy() {
            double total = getMass() + passengers * passengerMass;
            return total * getSpeed() * getSpeed() / 2.0;
        }

        @Override
        public String toString() {
            return String.format("Car{name='%s', mass=%.2f кг, speed=%.2f м/с, passengers=%d, passengerMass=%.2f кг}",
                    getName(), getMass(), getSpeed(), passengers, passengerMass);
        }

        @Override
        public boolean equals(Object o) {
            return super.equals(o) && passengers == ((Car) o).passengers
                    && Double.compare(passengerMass, ((Car) o).passengerMass) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), passengers, passengerMass);
        }
    }

    static class RollingBall extends Body {
        private final double radius;

        public RollingBall(String name, double mass, double speed, double radius) {
            super(name, mass, speed);
            if (!Double.isFinite(radius) || radius <= 0) {
                throw new IllegalArgumentException("Радиус должен быть строго больше нуля");
            }
            this.radius = radius;
        }

        // Сплошной шар без проскальзывания: E = m*v^2/2 + I*w^2/2 = 0.7 * m * v^2.
        @Override
        public double kineticEnergy() {
            return 0.7 * getMass() * getSpeed() * getSpeed();
        }

        @Override
        public String toString() {
            return String.format("RollingBall{name='%s', mass=%.2f кг, speed=%.2f м/с, radius=%.2f м}",
                    getName(), getMass(), getSpeed(), radius);
        }

        @Override
        public boolean equals(Object o) {
            return super.equals(o) && Double.compare(radius, ((RollingBall) o).radius) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), radius);
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Body single = new Body("Камень", 2, 5);
        System.out.println(single + " -> " + single.kineticEnergy() + " Дж");

        Body[] bodies = {
                single,
                new Car("Легковой", 1200, 20, 3, 70),
                new Car("Автобус", 8000, 15, 30, 70),
                new RollingBall("Мяч", 0.45, 10, 0.11),
                new RollingBall("Шар для боулинга", 6, 8, 0.108),
        };

        double total = 0;
        for (Body b : bodies) {
            double e = b.kineticEnergy();
            total += e;
            System.out.printf("%s%n  Кинетическая энергия: %.2f Дж%n", b, e);
        }
        System.out.printf("Суммарная энергия: %.2f Дж%n", total);

        Body copy = new Car("Легковой", 1200, 20, 3, 70);
        System.out.println("\nbodies[1].equals(copy): " + bodies[1].equals(copy));
        System.out.println("hashCode равны: " + (bodies[1].hashCode() == copy.hashCode()));
        System.out.println("bodies[1].equals(bodies[2]): " + bodies[1].equals(bodies[2]));

        try {
            new Body("Ошибка", -1, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
