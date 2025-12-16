import utils.*;

public class main {
    public static void main(String[] arg) {

        Connection E = new Connection("time-b.timefreq.bldrdoc.gov", 13);
        String x = E.receive();
        String y = E.receive();
        System.out.print(x+y);
    }
}
