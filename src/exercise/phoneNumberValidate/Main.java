package exercise.phoneNumberValidate;

public class Main {
    public static void main(String[] args){
        final String[] validPhoneNumber = new String[]{"(84)-(0978489648)"};
        final String[] unValidPhoneNumber = new String[]{"(a8)-(22222222)", "(84)-(22b22222)", "(84)-(9978489648)"};

        PhoneNumberValidate pnv = new PhoneNumberValidate();

        for (String phoneNumber : validPhoneNumber){
            boolean result = pnv.validate(phoneNumber);
            if (result){
                System.out.println("Số điện thoại: " + phoneNumber + " hợp lệ");
            } else {
                System.out.println("Số điện thoại: " + phoneNumber + " không hợp lệ");
            }
        }

        for (String phoneNumber : unValidPhoneNumber){
            boolean result = pnv.validate(phoneNumber);
            if (result){
                System.out.println("Số điện thoại: " + phoneNumber + " hợp lệ");
            } else {
                System.out.println("Số điện thoại: " + phoneNumber + " không hợp lệ");
            }
        }

    }
}
