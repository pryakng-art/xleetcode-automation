package demo;
import java.net.MalformedURLException;


public class App {
    public void getGreeting() throws InterruptedException, MalformedURLException {
        
        // This is to remove unnecessary warnings from your console
        System.setProperty("java.util.logging.config.file", "logging.properties");
        
        TestCases tests = new TestCases(); // Initialize your test class

        //TODO: call your test case functions one after other here
        System.out.println("TestCase01 Execution");
        tests.testCase01();
        System.out.println("TestCase02 Execution");
        tests.testCase02();
        System.out.println("TestCase03 Execution");
        tests.testCase03();
        System.out.println("TestCase04 Execution");
        tests.testCase04();

        //END Tests


        tests.endTest(); // End your test by clearning connections and closing browser
    }

    public static void main(String[] args) throws InterruptedException, MalformedURLException {
        new App().getGreeting();
    }
}
