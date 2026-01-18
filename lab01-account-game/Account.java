public class Account {
    private double HP;
    private String name;
    private long charnum;

    public Account(double HP, String name, long charnum) {
        this.HP = HP;
        this.name = name;
        this.charnum = charnum;
    }

    public double getHP() {
        return HP;
    }

    public void setHP(double HP) {
        this.HP = HP;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCharacternumber() {
        return charnum;
    }

    public void setCharacternumber(long characternumber) {
        this.charnum = characternumber;
    }

    public void hit(double damage) {
        if (HP < damage) {
            System.out.println("Too many damage taken for " + getName() + "'s character");
        } else {
            HP -= damage;
            additionaldamage();
            newHP();
        }
    }

    public void additionaldamage() {
        HP -= 10;
    }

    public void newHP() {
        System.out.println("New HP of " + getName() + "'s character: " + getHP());
    }

    public void changeName(String newName) {
        // önce eski ismi göster, sonra değiştir
        System.out.println("New name of the " + this.name + "'s character is: " + newName);
        this.name = newName;
    }

    public String toString() {
        return "Name: " + name + " , Character number: " + charnum + " and HP: " + HP;
    }
}
