package exercise.classNameValidate;

public class Main {
    public static void main(String[] args){
        final String[] validName = new String[]{"C0223G", "A0323K"};
        final String[] unValidName = new String[]{"M0318G", "P0323A"};

        ClassNameValidate cnv = new ClassNameValidate();

        for (String className : validName){
            boolean result = cnv.validate(className);
            if (result){
                System.out.println("Tên lớp " + className + " hợp lệ");
            } else {
                System.out.println("Tên lớp " + className + " không hợp lệ");
            }
        }

        for (String className : unValidName){
            boolean result = cnv.validate(className);
            if (result){
                System.out.println("Tên lớp " + className + " hợp lệ");
            } else {
                System.out.println("Tên lớp " + className + " không hợp lệ");
            }
        }
    }
}
