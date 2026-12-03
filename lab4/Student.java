package labs.lab4;
import java.util.ArrayList;
import java.util.List;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.*;
public class Student {
    private String name;
    private int age;
    private String nickname;
    private int ID;
    private static int lastID = 420694;

    private List<String> schedule;

    private List<String> roster;


    public Student(String name, int age, String nickname) {
        this.name = name;
        this.age = age;
        this.nickname = nickname;
        this.schedule = new ArrayList<>();
        this.ID = ++lastID;

    }

    public void addCourse(String CID) {
        roster = Roster.getRoster("roster.txt");
        boolean Exists = false;
        for (String info : roster) {
            String[] split = info.split(", ");
            if (split[2].equals(CID)) {
                Exists = true;
                break;
            }
        }
        if (Exists) {
            if(schedule.contains(CID)){
                System.out.println("Course " + CID + " already added.");
            } else {
                schedule.add(CID);
                System.out.println("Course " + CID + " added!");
            }
        } else {
            System.out.println("Course " + CID + " was not added because it does not exist.");
        }
    }

    public void dropCourse(String CID) {
        if (schedule.contains(CID)) {
            schedule.remove(CID);
            System.out.println("Class successfully dropped.");
        } else {
            System.out.println("Wrong course ID or class wasn't in student's schedule.");
        }
    }
    public String Name() {
        return name;
    }

    public int Age() {
        return age;
    }

    public String Nickname() {
        return nickname;
    }

    public List<String> Schedule() {
        return schedule;
    }


    public void output(StudentFormatter formatter) {
        String outputString = formatter.format(this);

        try {
            File output = new File(this.ID + ".txt");
            PrintWriter writer = new PrintWriter(output, "UTF-8");
            writer.println(outputString);
            writer.close();

            System.out.println("The file has been saved to: " + output.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("ERROR with student file:" + this.ID);
        }
    }

}



