import java.util.stream.*;

public class StreamDemo {

	public static void main(String[] args) {
		IntStream is = IntStream.of(12,4,5,6,7,8,23);
		is.forEach(n->System.out.println(n));
		System.out.println("---------------------------");
		LongStream ls = LongStream.of(12L,4L,5L,6L,7L,8L,23L);
		ls.forEach(n->System.out.println(n));
		System.out.println("---------------------------");
		DoubleStream ds = DoubleStream.of(12.4,4.6,5.89,6.23,7.44,8.67,23.12);
		ds.forEach(n->System.out.println(n));
		
		System.out.println("\n---------------------------\n");
		
		IntStream is1= IntStream.range(1, 100);
		is1.forEach(n->System.out.println(n));
System.out.println("\n---------------------------\n");
		
		IntStream is2= IntStream.rangeClosed(1, 100);
		is2.forEach(n->System.out.println(n));
		
		
		System.out.println("\n----------Even Elements with Filter-----------------\n");
		IntStream is3= IntStream.rangeClosed(1, 20);
		is3.filter(no->no%2==0).forEach(System.out::println);
		
		System.out.println("\n----------Square Elements-----------------\n");
		IntStream is4= IntStream.rangeClosed(1, 10);
		is4.map(no->no*no).forEach(System.out::println);
		
		
		System.out.println("\n----------min Elements-----------------\n");
		IntStream is5= IntStream.rangeClosed(1, 10);
		System.out.println(is5.min().getAsInt());
		
		
		System.out.println("\n----------max Elements-----------------\n");
		IntStream is7= IntStream.rangeClosed(1, 10);
		System.out.println(is7.max().getAsInt());
		
		
		System.out.println("\n----------AnyMatch Elements-----------------\n");
		boolean res= IntStream.rangeClosed(1, 10).anyMatch(no->no==0);
		System.out.println(res);
		
		


	}

}
