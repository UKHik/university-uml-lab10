import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== University System Demo ===");

        Faculty f = new Faculty();
        f._name = "VMK";

        Institute i1 = new Institute();
        i1._name = "SP";
        i1._address = "addr1";

        f._unnamed_Institute_.add(i1);
        i1._unnamed_Faculty_ = f;

        System.out.println("Faculty: " + f._name);
        System.out.println("Institute: " + i1._name + ", address: " + i1._address);

        Research_Associate r = new Research_Associate();
        r._ssNo = 1;
        r._name = "Ivanov";
        r._email = "iv@uni.ru";
        r._fieldOfStudy = "AI";

        r._unnamed_Institute_.add(i1);
        i1._unnamed_Research_Associate_.add(r);

        System.out.println("Research: " + r._name + ", field: " + r._fieldOfStudy);

        Project p = new Project();
        p._name = "AI-2025";
        p._start = new Date();
        p._end = new Date();

        Participation part = new Participation();
        part._hours = 100;
        part.setUnnamed_Project_(p);
        part.setUnnamed_Research_Associate_(r);

        r._unnamed_Participation_.add(part);
        p._unnamed_Participation_.add(part);

        System.out.println("Project: " + p._name + ", hours: " + part._hours);

        Lecturer lect = new Lecturer();
        lect._ssNo = 2;
        lect._name = "Petrov";
        lect._email = "pet@uni.ru";
        lect._fieldOfStudy = "DB";

        Course c = new Course();
        c._id = 101;
        c._name = "Databases";
        c._hours = 4.0f;

        lect._teachers.add(c);
        c._teachers.add(lect);

        System.out.println("Lecturer: " + lect._name + " teaches: " + c._name + " (" + c._hours + " h/week)");

        System.out.println("=== Demo finished ===");
    }
}