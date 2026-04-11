public class LibrarySystem {
    public static void main(String[] args) {
        Student student = new Student("Sakiki Abad");

        Resource book = new Book ("DSA 7th Edition in Java");
        Resource journal = new Journal ("A Case Study in Implementation of Design Patterns");

        student.borrowResource((book));
        student.borrowResource((journal));
    }
}
