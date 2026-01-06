import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class Test2 {

	public static void main(String[] args) {
		String s = "hello";
		List<Character> list = new ArrayList<>();
		s.chars().sorted().forEach(s1->list.add(Character.valueOf((char)s1)));
		System.out.println(list);
		
		System.out.println("==============================");
		List<String> list1 = Arrays.asList("Modified Failed","All");
		String s1 = "ALL:MangementState=Modified Failed1";
		Optional<String> op = Optional.of("s1");
		String[] s2 = op.split(":");
		//String[] a =s1.split(":");
		//String[] temp = a[1].split("=");
		//String temp2 = temp[1];
		//Predicate<String> p = p1->p1.equals(temp2);
		//System.out.println(list1.stream().anyMatch(p));
		
	}

}
