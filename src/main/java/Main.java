public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();


        logger1.log("Application started");

        ServiceA serviceA = new ServiceA();
        serviceA.doWork();

        ServiceB serviceB = new ServiceB();
        serviceB.process();

        logger2.log("Application finished");

        System.out.println("All logged messages:");
        for (String entry : Logger.getInstance().getLogs()) {
            System.out.println(entry);
        }
    }
}