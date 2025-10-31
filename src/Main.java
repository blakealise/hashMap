import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student blake = new Student(5223, "Blake");
        Student kiley = new Student(123, "Kiley");
        Student stoica = new Student(824, "Stoica");
        Student scott = new Student(132991, "Scott");

        Student scott2 = new Student(132991, "Scott v2");

        MyHashmap<Integer, Student> myHashMap = new MyHashmap<>();


        myHashMap.put(blake.getStudentID(),blake);
        myHashMap.put(kiley.getStudentID(),kiley);
        myHashMap.put(stoica.getStudentID(),stoica);
        myHashMap.put(scott.getStudentID(),scott);

        myHashMap.replace(132991,scott,scott2);
        System.out.println(myHashMap);






    }
}