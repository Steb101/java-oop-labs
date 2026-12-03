package labs.lab4;

public interface StudentFormatter {
    String format(Student student);
}

class Format1 implements StudentFormatter {
    @Override
    public String format(Student student) {
        return "Format 1: " + "\n" +
                "----------------------" + "\n" +
                "Name: " + student.Name() + "\n" +
                "Age: " + student.Age() + "\n" +
                "Nickname: " + student.Nickname() + "\n";
    }
}

class Format2 implements StudentFormatter {
    @Override
    public String format(Student student) {
        return "Format 2: " + "\n" +
                "----------------------" + "\n" +
                "Name: " + student.Name() + "\n" +
                "Age: " + student.Age() + "\n" +
                "Nickname: " + student.Nickname() + "\n" +
                "Study List: " + student.Schedule() + "\n";
    }
}

class Format3 implements StudentFormatter {
    @Override
    public String format(Student student) {
        return "Format 3: " + "\n" +
                "----------------------" + "\n" +
                "Name: " + student.Name() + "\n" +
                "Age: " + student.Age() + "\n" +
                "Nickname: " + student.Nickname() + "\n" +
                "Study List: " + student.Schedule() + "\n";
    }
}