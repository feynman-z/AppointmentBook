//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        boolean[][] schedule = new boolean[8][60];
        AppointmentBook a = new AppointmentBook(schedule);
        for(int i = 10; i < 15; i++) schedule[1][i] = true;
        for(int i = 30; i < 45; i++) schedule[1][i] = true;
        for(int i = 50; i < 60; i++) schedule[1][i] = true;

        a.printPeriod(2);
        a.findFreeBlock(2,15);
        a.findFreeBlock(2,9);
        a.findFreeBlock(2,20);

        System.out.println(a.findFreeBlock(2,15));
        System.out.println(a.findFreeBlock(2,9));
        System.out.println(a.findFreeBlock(2,20));

//        AppointmentBook b = new AppointmentBook(schedule);
//        b.printPeriod(4);
//        System.out.println(b.makeAppointment(2,4,22));
//        b.printPeriod(4);

    }
}