package uebung2;

public class Main {
    public static void main(String[] args) {
        Praxis praxis = new Praxis(2);
        Patient patient1 = new Patient("Mueller", 1, 4000);
        Patient patient2 = new Patient("Mayer", 2, 3000);
        Patient patient3 = new Patient("Holger", 1, 5000);
        Patient patient4 = new Patient("Horst", 1, 7000);
        Patient patient5 = new Patient("Schulze", 2, 5000);
        Patient patient6 = new Patient("Hans", 2, 2000);

        PatientThread t1 = new PatientThread(praxis, patient1);
        PatientThread t2 = new PatientThread(praxis, patient2);
        PatientThread t3 = new PatientThread(praxis, patient3);
        PatientThread t4 = new PatientThread(praxis, patient4);
        PatientThread t5 = new PatientThread(praxis, patient5);
        PatientThread t6 = new PatientThread(praxis, patient6);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
    }
}
