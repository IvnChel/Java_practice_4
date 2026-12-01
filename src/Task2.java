import java.time.Year;
import java.util.Objects;

/** Премия = 1% зарплаты за каждый год стажа (максимум 20%) + надбавка за особенности должности. */
public class Task2 {

    static class Employer {
        private final String fullName;
        private final double salary;
        private final int hireYear;
        private final String education;

        public Employer(String fullName, double salary, int hireYear, String education) {
            if (fullName == null || fullName.isBlank()) {
                throw new IllegalArgumentException("ФИО не может быть пустым");
            }
            if (salary < 0) {
                throw new IllegalArgumentException("Зарплата не может быть отрицательной");
            }
            if (hireYear < 1950 || hireYear > Year.now().getValue()) {
                throw new IllegalArgumentException("Неверный год трудоустройства");
            }
            this.fullName = fullName;
            this.salary = salary;
            this.hireYear = hireYear;
            this.education = education;
        }

        public String getFullName() { return fullName; }
        public double getSalary() { return salary; }
        public int getHireYear() { return hireYear; }
        public String getEducation() { return education; }

        public String getInfo() {
            return fullName + " (" + getClass().getSimpleName() + "), образование: " + education
                    + ", зарплата: " + salary + ", стаж: " + calculateExperience() + " лет";
        }

        public int calculateExperience() {
            return Year.now().getValue() - hireYear;
        }

        public double calculateBonus() {
            return salary * Math.min(calculateExperience(), 20) / 100.0;
        }

        @Override
        public String toString() {
            return getClass().getSimpleName() + "{fullName='" + fullName + "', salary=" + salary
                    + ", hireYear=" + hireYear + ", education='" + education + "'}";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Employer e = (Employer) o;
            return Double.compare(salary, e.salary) == 0 && hireYear == e.hireYear
                    && fullName.equals(e.fullName) && Objects.equals(education, e.education);
        }

        @Override
        public int hashCode() {
            return Objects.hash(fullName, salary, hireYear, education);
        }
    }

    static class Developer extends Employer {
        private final String language;
        private final int projectsCount;

        public Developer(String fullName, double salary, int hireYear, String education,
                         String language, int projectsCount) {
            super(fullName, salary, hireYear, education);
            this.language = language;
            this.projectsCount = projectsCount;
        }

        @Override
        public double calculateBonus() {
            return super.calculateBonus() + getSalary() * 0.02 * projectsCount;
        }

        @Override
        public String toString() {
            return super.toString() + "[language='" + language + "', projects=" + projectsCount + "]";
        }

        @Override
        public boolean equals(Object o) {
            return super.equals(o) && projectsCount == ((Developer) o).projectsCount
                    && Objects.equals(language, ((Developer) o).language);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), language, projectsCount);
        }
    }

    static class Teacher extends Employer {
        private final String subject;
        private final int teachingHours;

        public Teacher(String fullName, double salary, int hireYear, String education,
                       String subject, int teachingHours) {
            super(fullName, salary, hireYear, education);
            this.subject = subject;
            this.teachingHours = teachingHours;
        }

        @Override
        public double calculateBonus() {
            return super.calculateBonus() + getSalary() * 0.001 * teachingHours;
        }

        @Override
        public String toString() {
            return super.toString() + "[subject='" + subject + "', hours=" + teachingHours + "]";
        }

        @Override
        public boolean equals(Object o) {
            return super.equals(o) && teachingHours == ((Teacher) o).teachingHours
                    && Objects.equals(subject, ((Teacher) o).subject);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), subject, teachingHours);
        }
    }

    static class Manager extends Employer {
        private final int teamSize;

        public Manager(String fullName, double salary, int hireYear, String education, int teamSize) {
            super(fullName, salary, hireYear, education);
            this.teamSize = teamSize;
        }

        @Override
        public double calculateBonus() {
            return super.calculateBonus() + getSalary() * 0.015 * teamSize;
        }

        @Override
        public String toString() {
            return super.toString() + "[teamSize=" + teamSize + "]";
        }

        @Override
        public boolean equals(Object o) {
            return super.equals(o) && teamSize == ((Manager) o).teamSize;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), teamSize);
        }
    }

    public static void main(String[] args) {
        Employer dev = new Developer("Иванов Иван Иванович", 150000, 2018, "Бакалавр ИТ", "Java", 7);
        Employer teacher = new Teacher("Петрова Анна Сергеевна", 90000, 2010, "Магистр педагогики", "Математика", 600);
        Employer manager = new Manager("Сидоров Пётр Алексеевич", 200000, 2012, "MBA", 12);

        for (Employer e : new Employer[]{dev, teacher, manager}) {
            System.out.println(e.getInfo());
            System.out.printf("  Премия: %.2f%n", e.calculateBonus());
            System.out.println("  " + e);
        }

        Employer devCopy = new Developer("Иванов Иван Иванович", 150000, 2018, "Бакалавр ИТ", "Java", 7);
        System.out.println("\ndev.equals(devCopy): " + dev.equals(devCopy));
        System.out.println("hashCode равны: " + (dev.hashCode() == devCopy.hashCode()));
        System.out.println("dev.equals(teacher): " + dev.equals(teacher));
    }
}
