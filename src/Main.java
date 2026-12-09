public class Main {
   public static void main(String[] args) {
      Student student1 = new Student("Ali",101,75);
      Student student2 = new Student("Sara",102,45);

      System.out.println("student1  :");
      student1.displayInfo();
      System.out.println();

      System.out.println("student2  ;");
      student2.displayInfo();
      System.out.println();
      student2.updateGrade(65);

      System.out.println("After updating Sara's grade: ");
      System.out.println("Grade: " + student2.getGrade());
      System.out.println();


      System.out.println("Ali: " +
              (Boolean.parseBoolean(student1.isPassed()) ? "Passed" : "Failed"));

      System.out.println("Sara: " +
              (Boolean.getBoolean(student2.isPassed()) ? "Passed" : "Failed"));

      System.out.println();

      System.out.println("Ali's letter grade: " +
              student1.getGradeLetter());

      System.out.println("Sara's letter grade: " +
              student2.getGradeLetter());




   }
}