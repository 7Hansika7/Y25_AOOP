public class SOLID_ISP_Incorrect {
    interface Worker {
        void work();
        void eat();
    }

    static class Robot implements Worker {
        public void work() {
            System.out.println("Robot working");
        }

        public void eat() {
            // Robot does not eat
        }
    }

    public static void main(String[] args) {
        Worker robot = new Robot();
        robot.work();
        robot.eat();
    }
}
