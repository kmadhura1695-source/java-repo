package revision;

interface Login {
    void login();
}

interface Logout {
    void logout();
}

class UserActions implements Login, Logout {

    public void login() {
        System.out.println("User logged in");
    }

    public void logout() {
        System.out.println("User logged out");
    }

}
public class multipleInterface {

	public static void main(String[] args) {
		  UserActions user = new UserActions();
	        user.login();
	        user.logout();

	}

}
