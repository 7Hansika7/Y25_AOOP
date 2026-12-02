public class SOLID_ISP_Correct {
    interface Workable {
        void work();
    }

    interface Eatable {
        void eat();
    }

    static class Human implements Workable, Eatable {
        public void work() {
            System.out.println("Human working");
        }

        public void eat() {
            System.out.println("Human eating");
        }
    }

    static class Robot implements Workable {
        public void work() {
            System.out.println("Robot working");
        }
    }

    public static void main(String[] args) {
        Human human = new Human();
        human.work();
        human.eat();

        Robot robot = new Robot();
        robot.work();
    }
}
