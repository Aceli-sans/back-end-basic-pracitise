package myconstance;

public class TestLogin {
    public static void main(String[] args) {
        login("admin", "1243");
        System.out.println(loginUser("admin", "1243"));
    }


    public static void login(String username, String password) {
        if(username.equals("admin") && password.equals("1243"))
        {
            System.out.println(UserState.SUCCESS);
        }else if(username.equals("user1") && password.equals("43")){
            System.out.println(UserState.FREEZE);
        }else{
            System.out.println(UserState.FAILED);
        }
    }

    //枚举形式实现
    public static EmpState loginUser(String username, String password) {
        if(username.equals("admin") && password.equals("1243"))
        {
            return EmpState.SUCCESS;
        }else if(username.equals("user1") && password.equals("43")){
            return EmpState.FREEZE;
        }else{
            return EmpState.FAILURE;
        }
    }
}
