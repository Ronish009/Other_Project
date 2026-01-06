import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test1 {
	public static void main(String[] args) {
		Map<String, Integer> budget = new HashMap<>(); 
		budget.put("clothes", 120);
		budget.put("clothes", 110);
		budget.put("grocery", 150); 
		budget.put("transportation", 100); 
		budget.put("utility", 130); 
		budget.put("rent", 1150); 
		budget.put("miscellneous", 90);
		budget.forEach((a,b)->System.out.println(a + " -->" +b));
		System.out.println("After Sorting by key  ");
		budget.entrySet().stream().
		sorted(Map.Entry.comparingByValue()).
		collect(Collectors.toMap(e->e.getKey(), e->e.getValue(), (e1,e2)->e2, HashMap::new))
		.forEach((a,b)->System.out.println(a + " -->" +b));

		
		

	}

}
