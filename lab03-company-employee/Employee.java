public class Employee {
	
	    private String name;
	    private Company comp;
	    private double rate1, rate2, rate3, score;
	    private int year;

	    
	    public Employee(int year, String name, Company comp) {
	        this.year = year;
	        this.name = name;
	        this.comp = comp;
	        this.rate1 = 0;
	        this.rate2 = 0;
	        this.rate3 = 0;
	        this.score = 0;
	    }

	   
	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public Company getCompany() {
	        return comp;
	    }

	    public void setCompany(Company ccomp) {
	        this.comp = comp;
	    }

	    public int getYear() {
	        return year;
	    }

	    public void setYear(int year) {
	        this.year = year;
	    }

	    public double getRate1() {
	        return rate1;
	    }

	    public void setRate1(double rate1) {
	        if (rate1 < 0 || rate1 > 100) {
	            System.out.println("Rate1 value has to be between 0-100");
	            return;
	        }
	        this.rate1 = rate1;
	        updateScore();
	    }

	    public double getRate2() {
	        return rate2;
	    }

	    public void setRate2(double rate2) {
	        if (rate2 < 0 || rate2 > 100) {
	            System.out.println("Rate2 value has to be between 0-100");
	            return;
	        }
	        this.rate2 = rate2;
	        updateScore();
	    }

	    public double getRate3() {
	        return rate3;
	    }

	    public void setRate3(double rate3) {
	        if (rate3 < 0 || rate3 > 100) {
	            System.out.println("Rate3 value has to be between 0-100");
	            return;
	        }
	        this.rate3 = rate3;
	        updateScore();
	    }

	    public double getScore() {
	        return score;
	    }

	    
	    private void updateScore() {
	        score = ((rate1 + rate2 + rate3) / 3.0) * (comp.getScale() / 100.0);
	    }

	   
	    public void updateRates(double rate1, double rate2, double rate3) {
	        setRate1(rate1);
	        setRate2(rate2);
	        setRate3(rate3);
	    }

	    
	    public void displayRates() {
	        System.out.println("Rate1: " + rate1 + " Rate2: " + rate2 + " Rate3: " + rate3 + " Score: " + score);
	    }

	    
	    public String toString() {
	        String empNumber = year + "" + comp.getCode();
	        return "Name: " + name + " Company: " + comp.getName() + " Employee Number: " + empNumber + " Score: " + score;
	    }
	}

