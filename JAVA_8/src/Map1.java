import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

public class Map1 {
	
	public static <T,R> Map<T,R> MapMake(List<T> list, Function<T, R> func){
		Map<T, R> map = new HashMap<>();
		for(T t:list) {
			map.put(t, func.apply(t));
		}
		return map;
	}
	
	public static <T> T Make(List<T> list, T init, BinaryOperator<T> accum){
		T sum = init;
		for(T t:list) {
			sum = accum.apply(sum, t);
		}
		return sum;
	}
	
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Ronish","Gaurav","Rachit","Rony","Jio");
		List<Integer> list1 = Arrays.asList(11,222,343,232,2323,2323);
		Function<String, Integer> f = a->a.length();
		BinaryOperator<Integer> b = (c,d)->c+d;
		System.out.println(MapMake(list, f));
		System.out.println(Make(list1, 0, b));

	}
}
