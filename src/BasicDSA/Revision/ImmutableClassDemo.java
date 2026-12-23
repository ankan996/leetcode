package BasicDSA.Revision;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableClassDemo {

    static final class Employee {
        private final String name;
        private final int age;
        private final List<String> skills;

        // constructor
        Employee(String name, int age, List<String> skills) {
            this.name = name;
            this.age = age;
            this.skills = new ArrayList<>(skills);
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public List<String> getSkills() {
            return Collections.unmodifiableList(skills);
        }

        @Override
        public String toString() {
            return "Employee{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", skills=" + skills +
                    '}';
        }

        record Point(int x, int y) {}

        public static void main(String[] args) throws Exception {
            List<String> skills = new ArrayList<>(List.of("Java"));
            Employee employee = new Employee("Ankan", 30, skills);
            skills.add("Kafka");
            System.out.println("1. employee skills (Kafka not added): " + employee.getSkills());

            try {
                employee.getSkills().add("Redis");
            } catch (UnsupportedOperationException e) {
                System.out.println("2. add through getter blocked: UnsupportedOperationException");
            }

            Field nameField = Employee.class.getDeclaredField("name");
            nameField.setAccessible(true);
            nameField.set(employee, "Hacker");
            System.out.println("4. after reflection, name = " + employee.getName());

            Point point = new Point(1, 2);
            Field xField = Point.class.getDeclaredField("x");
            xField.setAccessible(true);
            try {
                xField.set(point, 99);
            } catch (IllegalAccessException e) {
                System.out.println("5. record field protected: IllegalAccessException");
            }
            System.out.println("Point is still - " + point);
        }
    }

}