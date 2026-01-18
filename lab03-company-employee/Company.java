public class Company {
	
	    private String name;
	    private int code;
	    private double scale;

	   
	    public Company(String name, int code) {
	        this.name = name;
	        this.code = code;
	        this.scale = 4.0;
	    }

	    public Company(String name, int code, double scale) {
	        this.name = name;
	        this.code = code;
	        this.scale = scale;
	    }

	    
	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public int getCode() {
	        return code;
	    }

	    public void setCode(int code) {
	        this.code = code;
	    }

	    public double getScale() {
	        return scale;
	    }

	    public void setScale(double scale) {
	        this.scale = scale;
	    }

	    
	    public String toString() {
	        return name;
	    }
	
	    }
	

