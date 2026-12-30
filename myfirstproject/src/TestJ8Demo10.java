import java.util.function.Function;

public class TestJ8Demo10 {

	public static void main(String[] args) {
		Function<String, Integer> f=(s)->s.length();
		System.out.println(f.apply("Prashanth"));
		
		Function<Integer, Integer> f1=(i)->i*i;
		System.out.println(f1.apply(99));
		
		Function<Integer, String> f2=(i)->Integer.toString(i);
		System.out.println(f2.apply(123)+123);
		
		Function<String, String> f3=(s)->s.toUpperCase();
		System.out.println(f3.apply("Prashanth"));
	}

}
