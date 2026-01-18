public class Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account account1, account2, account3;

        account1 = new Account(100, "gamer1", 1);
        account2 = new Account(100, "gamer2", 2);
        account3 = new Account(100, "gamer3", 3);

        account2.hit(500);
        account3.hit(500);
        account2.hit(10);
        account3.hit(20);

        account2.changeName("gamer4");

        System.out.println(account1.toString());
        System.out.println(account2.toString());
        System.out.println(account3.toString());
		

	}

}
