public class Student {
    private String name;

    public Student(String name) {
        this.name = name;
        System.out.println("Student: " + name + " has entered the Library");
    }



    public void borrowResource (Resource r) {
        r.borrow();
    }
}
