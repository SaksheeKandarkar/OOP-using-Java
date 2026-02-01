package app;

public class InvalidNameException extends RuntimeException {
	String  msg;

	public InvalidNameException(String msg) {
		super();
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "InvalidNameException [msg=" + msg + "]";
	}
	

}
