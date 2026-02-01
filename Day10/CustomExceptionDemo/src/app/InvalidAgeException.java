package app;

class InvalidAgeException  extends RuntimeException{
	String msg;
	
	public InvalidAgeException(String msg) {
		super();
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "InvalidAgeException [msg=" + msg + "]";
	}

	
	

}
