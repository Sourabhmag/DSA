package test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import test.model.Employee;

public class Main {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
		List<String> strList = Arrays.asList("soud", "asajhdjha1", "eoud2", "123", "nishu", "soud", "sou", "abs",
				"abs");

		List<Employee> empList = Arrays.asList(new Employee(1, "Prod", 230000, "Sourabh"),
				new Employee(1, "Stg", 30000, "Nishu"), new Employee(1, "Tst", 120000, "Aniket"),
				new Employee(4, "Prod", 25000, "Shubham"), new Employee(5, "Tst", 70000, "Ajay"),
				new Employee(6, "Stg", 90000, "Sachin"));

		Map<String, Integer> students = new HashMap<String, Integer>();
		students.put("Sourabh", 90);
		students.put("Rohit", 70);
		students.put("Nishu", 67);
		students.put("Alankar", 78);
		students.put("Rutuja", 90);
		students.put("Rajesh", 24);
		students.put("Kartik", 35);

		Map<String, List<Integer>> numMap = new HashMap<String, List<Integer>>();
		numMap.put("ten", Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
		numMap.put("twentry", Arrays.asList(11, 12, 13, 14, 15, 16, 17, 18, 19, 20));
		numMap.put("thirty", Arrays.asList(21, 22, 23, 24, 25, 26, 27, 28, 29, 30));

//		Map<Integer, List<String>> map = strList.stream().distinct().collect(Collectors.groupingBy(String::length));
//		
//		int sqrSum = list.stream().filter(num -> num%2 == 1).map(num -> num*num).reduce(0, (n1,n2) -> n1+n2);
//		System.out.println(sqrSum);
//		
//		System.out.println(strList.stream().collect(Collectors.toMap(k->k.charAt(0), v -> 1, (x,y) -> x+y)));
//		
//		empList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
//		
//		Map<Boolean, Set<String>> setMap = strList.stream().collect(Collectors.partitioningBy(str -> str.length() > 3, Collectors.toSet()));
//		System.out.println(setMap);
//		
//		Map<Boolean, Double> avg = list.stream().collect(Collectors.partitioningBy(num -> num%2 == 0, Collectors.averagingDouble(x -> x)));
//		System.out.println(avg);
//		
//		Optional<String> str = strList.stream().sorted((str1, str2) -> str2.length() - str1.length()).findFirst();
//		System.out.println(str);

		Map<String, List<String>> map1 = empList.stream().collect(
				Collectors.groupingBy(Employee::getDept, Collectors.mapping(Employee::getName, Collectors.toList())));
		System.out.println(map1);
		List<Employee> emList = empList.stream()
				.collect(Collectors.toMap(Employee::getId, e -> e, (e1, e2) -> e1, LinkedHashMap::new)).values()
				.stream().collect(Collectors.toList());
		System.out.println(emList);
		Map<String, Double> map2 = empList.stream().filter(emp -> emp.getSalary() > 50000)
				.collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println(map2);
		Map<Boolean, List<Integer>> map4 = list.stream().collect(
				Collectors.partitioningBy(num -> num % 3 == 0, Collectors.collectingAndThen(Collectors.toList(), l -> {
					l.sort(Comparator.reverseOrder());
					return l;
				})));

		// Given a List<Integer>, return the count of distinct elements.
		long cnt = list.stream().distinct().count();

		/*
		 * key = department value = employees in that department whose salary ≥ 40,000
		 */

		Map<String, List<Employee>> emps = empList.stream().filter(emp -> emp.getSalary() >= 40000)
				.collect(Collectors.groupingBy(Employee::getDept, Collectors.toList()));

		/*
		 * key = word value = length of the word If duplicate words exist, keep the
		 * maximum length (think defensively)
		 */

		Map<String, Integer> map7 = strList.stream().distinct()
				.collect(Collectors.toMap(str -> str, str -> str.length(), Math::max));

		/*
		 * key = department value = total salary of that department
		 */

		Map<String, Double> salMap = empList.stream().collect(Collectors.groupingBy(Employee::getDept,
				Collectors.mapping(Employee::getSalary, Collectors.reducing(0.0, Double::sum))));

		/*
		 * true → strings containing only digits false → all other strings
		 */

		Map<Boolean, Integer> boolMap = strList.stream().collect(Collectors.partitioningBy(str -> str.matches("\\d+O"),
				Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));

		/*
		 * Given a List<Integer>, find the minimum value.
		 */

		Optional<Integer> minVal = list.stream().min(Integer::compareTo);

		/*
		 * key = length of the word value = count of words of that length
		 */

		Map<Integer, Long> lenCount = strList.stream()
				.collect(Collectors.groupingBy(String::length, Collectors.counting()));

		/*
		 * Given a Map<String, Integer> representing: <name, marks> Return a
		 * List<String> containing names of students who scored ≥ 60, sorted
		 * alphabetically.
		 */
		List<String> stu = students.entrySet().stream().filter(ent -> ent.getValue() >= 60).map(Map.Entry::getKey)
				.sorted().collect(Collectors.toList());
		/*
		 * key = department value = maximum salary in that department
		 */

		Map<String, Double> mapSal = empList.stream().collect(Collectors.groupingBy(Employee::getDept,
				Collectors.mapping(Employee::getSalary, Collectors.reducing(Double.MIN_VALUE, Double::max))));

		/*
		 * Given a List<String>, partition strings into: true → strings whose length is
		 * even false → strings whose length is odd return type : Map<Boolean,
		 * List<Integer>>
		 */

		Map<Boolean, List<Integer>> lenList = strList.stream().collect(Collectors
				.partitioningBy(str -> str.length() % 2 == 0, Collectors.mapping(String::length, Collectors.toList())));

		/*
		 * Given a List<Integer>, calculate the sum of distinct elements.
		 */

		int sum = list.stream().distinct().reduce(0, Integer::sum);

		/*
		 * key = department value = set of employee names in that department
		 */

		Map<String, Set<String>> set = empList.stream().collect(
				Collectors.groupingBy(Employee::getDept, Collectors.mapping(Employee::getName, Collectors.toSet())));

		/*
		 * Given a List<String>, return: IntSummaryStatistics Computed on the length of
		 * strings.
		 */

		IntSummaryStatistics sumStat = strList.stream().collect(Collectors.summarizingInt(String::length));

		/*
		 * Given a List<Employee> Return: Map<Boolean, List<String>> Where: true → names
		 * of employees whose salary ≥ 60,000 false → names of employees whose salary <
		 * 60,000
		 */

		Map<Boolean, List<String>> part = empList.stream().collect(Collectors.partitioningBy(
				emp -> emp.getSalary() >= 60000, Collectors.mapping(Employee::getName, Collectors.toList())));

		/*
		 * Given a List<String> words, return: Map<Character, Integer> Where: key =
		 * first character of the word value = length of the longest word starting with
		 * that character
		 */

		Map<Character, Integer> map8 = strList.stream()
				.collect(Collectors.groupingBy(str -> str.charAt(0), Collectors.collectingAndThen(
						Collectors.mapping(String::length, Collectors.maxBy(Integer::compareTo)), Optional::get)));

		/*
		 * Given a List<Integer>, check whether any number is divisible by 7. Return
		 * type: Boolean
		 */

		boolean isSeven = list.stream().anyMatch(num -> num % 7 == 0);

		/*
		 * key = department value = list of ages of employees in that department
		 */

		Map<String, List<Integer>> map9 = empList.stream().collect(
				Collectors.groupingBy(Employee::getDept, Collectors.mapping(Employee::getId, Collectors.toList())));

		/*
		 * Given a Map<String, List<Integer>> where values are numbers, return: Where:
		 * key = same key value = sum of the integers in the list
		 */
		
		Map<String, Integer> map10 = numMap.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().stream().reduce(0, Integer::sum)));

		/*
		 * key = department
		 * value = count of employees with salary ≥ 70,000 in that department
		 */
		Map<String, Long> map11 = empList.stream().filter(emp -> emp.getSalary() >= 70000).collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
		
		/*
		 * true → strings with length ≥ 4
		 * false → strings with length < 4
		 */
		
		Map<Boolean, String> map12 = strList.stream().collect(Collectors.partitioningBy(str -> str.length() >= 4, Collectors.joining(",")));
	
		/*
		 * Given a List<Integer>, check whether all numbers are positive.
		 */
		
		boolean isAllPositive = list.stream().allMatch(num -> num > 0);
		
		/*
		 * key = department
		 * value = employee names sorted alphabetically in that department
		 */
		
		Map<String, List<String>> map13 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.mapping(Employee::getName, 
				Collectors.collectingAndThen(Collectors.toList(), l -> l.stream().sorted().collect(Collectors.toList())))));
		
		/*
		 * key = character
		 * value = frequency of that character
		 */
		
		String input = "dhfjsfkshdfkjshfdjksdfh";
		Map<Character, Long> freq = input.chars().filter(c -> c != ' ').mapToObj(c -> (char) c)
			         .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
				
		/*
		 * key = department
		 * value = average salary of employees whose salary ≥ 80,000
		 */

		Map<String, Double> map15 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.filtering(emp -> emp.getSalary() >= 80000, Collectors.averagingDouble(Employee::getSalary))));
	
		/*
		 * true → strings containing only alphabets
		 * false → all other strings
		 */
		
		Map<Boolean, Set<Integer>> map16 = strList.stream().collect(Collectors.partitioningBy(str -> str.matches("[a-zA-Z]+"), Collectors.mapping(String::length, Collectors.toSet())));
		
		/*
		 * Given a List<Integer>, check whether no number is negative
		 */
		
		boolean isNegative = list.stream().anyMatch(num -> num < 0);
		
		/*
		 * key = department
		 * value = distinct project names worked on by employees in that department
		 */
		
		Map<String, Set<String>> distinctProjects = empList.stream().collect(
				Collectors.groupingBy(Employee::getDept, Collectors.mapping(Employee::getName, Collectors.toSet()))
			);
		
		/*
		 * Given a List<String> words, return:
		 * key = word
		 * value = number of vowels in that word
		 */
		
//		Map<String, Integer> map17 = strList.stream().collect(Collectors.toMap(Function.identity(), 
//				s -> (int)s.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) >= 0).count()
//		));
				
		/*
		 * key = department
		 * value = sum of salaries greater than 90,000 in that department
		 */
		
		Map<String, Double> sum1 = empList.stream().collect(Collectors.groupingBy(Employee::getDept,
					Collectors.filtering(emp -> emp.getSalary() >= 90000, Collectors.mapping(
							Employee::getSalary, Collectors.reducing(0.0, Double::sum)))
				));
		
		/*
		 * Given a List<String>, partition strings into:
		 * true → strings that are palindromes
		 * false → non-palindromes
		 */
		
		Map<Boolean, List<String>> map18 = strList.stream().collect(Collectors.partitioningBy(
				str -> str.equalsIgnoreCase(new StringBuilder(str).reverse().toString()),
				Collectors.collectingAndThen(Collectors.toList(), l -> {
					l.sort(String::compareToIgnoreCase);
					return l;
				})
		));
		
		/*
		 * Given a List<Integer>, find the first even number.
		 */
		
		Optional<Integer> numO = list.stream().filter(num -> num%2 == 0).findFirst();
		
		/*
		 * key = word (case-insensitive, store in lowercase)
		 * value = frequency of that word
		 */
		
		Map<String, Integer> map19 = strList.stream().collect(Collectors.groupingBy(Function.identity(), 
				Collectors.collectingAndThen(Collectors.toList(), l -> l.size())));
		
		Map<String, Long> map20 = strList.stream().collect(Collectors.groupingBy(Function.identity(), 
				Collectors.counting()));
		
		/*
		 * Given a Map<String, Integer> representing:
		 * <employeeName, experienceInYears>
		 * Return: List<String>
		 * Containing:
		 * 	names of employees with experience ≥ 5 years
		 * 	sorted by experience descending
		 * 	if experience is same, sort alphabetically
		 */
		
		List<String> s = students.entrySet().stream().filter(e -> e.getValue() >= 5).sorted((e1, e2) -> {
			if(e1.getValue() == e2.getValue()) {
				return e1.getKey().compareTo(e2.getKey());
			}
			return Integer.compare(e1.getValue(), e2.getValue());
		}).collect(Collectors.mapping(e ->e.getKey(), Collectors.toList()));
		
		/*
		 * key = department
		 * value = average salary of employees whose salary ≥ 100,000
		 * departments with no qualifying employees must be excluded
		 */
		
		Map<String, Double> map21 = empList.stream().collect(Collectors.filtering(emp -> emp.getSalary() >= 100000, 
				Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary))
		));
		
		/*
		 * Given a List<Integer>, partition numbers into:
		 * true → numbers that are perfect squares
		 * false → all other numbers
		 */
		
		Map<Boolean, List<Integer>> map22 = list.stream().collect(Collectors.partitioningBy(num -> {
			double val = Math.sqrt((double)num);
			return val * val == num;
		}));
		
		/*
		 * Given a List<Integer>, return the count of even numbers.
		 */
		
		long cnt1 = list.stream().filter(num -> num%2 == 0).count();
		
		/*
		 * key = department
		 * value = distinct skills of employees in that department
		 */
		
		Map<String, Set<String>> map23 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, 
				Collectors.mapping(Employee::getName, Collectors.toSet())
		));
		
		/*
		 * key = department
		 * value = maximum salary ≥ 85,000 in that department
		 */
		
//		Map<String, Double> map24 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, 
//				Collectors.filtering(emp -> emp.getSalary() >= 85000.0, Collectors.reducing(0, (e1, e2) -> Double.compare(e1, e2))))
//		);
		
		/*
		 * true → strings with length divisible by 3
		 * false → all others
		 */
		
		Map<Boolean, List<Integer>> map25 = strList.stream().collect(Collectors.partitioningBy(str -> str.length()%3 == 0,
			Collectors.collectingAndThen(Collectors.mapping(String::length, Collectors.toList()),
			l -> { l.sort(Integer::compareTo); return l;}
		)));
		
		/*
		 * Given a List<Integer>, compute the sum of all elements using reduce.
		 */
		
		int sum2 = list.stream().reduce(0, (num1, num2) -> num1 + num2);
		
		/*
		 * key = first character of the word
		 * value = count of words starting with that character
		 */
		
		Map<Character, Long> map26 = strList.stream().filter(str -> !str.equals(" ")).collect(
				Collectors.groupingBy(str -> str.charAt(0), Collectors.counting())
		);
		
		/*
		 * key = name
		 * value = length of the name
		 * If duplicate names exist, keep the maximum length
		 */
		
		Map<String, Integer> map27 = strList.stream().collect(
				Collectors.toMap(Function.identity(), String::length, Integer::max)
		);
		
		/*
		 * key = department
		 * value = total salary of employees with salary ≥ 75,000 in that department
		 */
		
		Map<String, Double> map28 = empList.stream().collect(
				Collectors.groupingBy(Employee::getDept, Collectors.filtering(
						emp -> emp.getSalary() >= 75000, Collectors.mapping(Employee::getSalary, Collectors.reducing(0.0, Double::sum))))
		);
		
		/*
		 * true → prime numbers
		 * false → non-prime numbers
		 */
		
		Map<Boolean, List<Integer>> map29 = list.stream().collect(Collectors.partitioningBy(
				num -> isPrime(num), Collectors.collectingAndThen(Collectors.toList(), 
						l -> {
							l.sort(Integer::compareTo);
							return l;
						}
				)
		));
		
		/*
		 * Given a List<Integer>, find the maximum value using reduce.
		 */
		
		Optional<Integer> max = list.stream().reduce(Integer::max);
		
		/*
		 * key = word in lowercase
		 * value = frequency of the word
		 * Ignore null and empty strings
		 */
		
		Map<String, Long> map30 = strList.stream().filter(word -> !word.isEmpty() && word.length() > 0)
				.collect(Collectors.groupingBy(str -> str.toLowerCase(), Collectors.counting()));
		
		/*
		 * Given a Map<String, Integer> representing: <city, populationInMillions>
		 * Return: List<String>
		 * city names with population ≥ 5
		 * sorted by population descending
		 * if population is same, sort alphabetically
		 */
		
		List<String> li = students.entrySet().stream().filter(entry -> entry.getValue() >= 5).sorted(
				(e1, e2) -> {
					if(e1.getValue() == e2.getValue()) {
						return e1.getKey().compareTo(e2.getKey());
					}
					return e1.getKey().compareTo(e2.getKey());
				}
		).collect(Collectors.mapping(Map.Entry::getKey, Collectors.toList()));
		
		/*
		 * key = department
		 * value = minimum salary in that department
		 */
		
		Map<String, Double> map31 = emList.stream().collect(Collectors.groupingBy(Employee::getDept, 
				Collectors.mapping(Employee::getSalary, Collectors.reducing(Double.MAX_VALUE, Double::min))
		));
		
		/*
		 * true → strings that are valid integers
		 * false → all other strings
		 */
		
		Map<Boolean, List<String>> map32 = strList.stream().collect(Collectors.partitioningBy(
				str -> {
					try {
						int num = Integer.parseInt((String) str);
						return true;
					} catch (Exception e) {
						
					}
					return false;
				}
		));
		
		/*
		 * Given a List<Integer>, compute the product of all elements using reduce.
		 */
		
		int prduct = list.stream().reduce(0, (num1, num2) -> num1*num2);
		
		/*
		 * key = department
		 * value = distinct cities of employees in that department
		 */
		
		Map<String, Set<String>> map33 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, 
				Collectors.mapping(Employee::getName, Collectors.toSet())
		));
		
		/*
		 * key = length of the word
		 * value = count of words of that length
		 * Ignore null and empty strings
		 */
		
		Map<Integer, Long> map34 = strList.stream().filter(word -> !word.isEmpty() && word != null).collect(
				Collectors.groupingBy(String::length, Collectors.counting())
		);
		
		/*
		 * key = department
		 * value = maximum salary less than 90,000 in that department
		 */
		
		Map<String, Double> map35 = empList.stream().collect(Collectors.groupingBy(Employee::getDept, 
				Collectors.filtering(emp -> emp.getSalary() < 90000, Collectors.mapping(Employee::getSalary, 
						Collectors.reducing(0.0, Double::max)))
		));
		
		/*
		 * true → strings that are valid positive integers
		 * false → all other strings
		 */
		
		Map<Boolean, List<Integer>> map36 = strList.stream().collect(Collectors.partitioningBy(str -> {
			try {
				int val = Integer.parseInt(str.trim());
				return val > 0;
			}catch (Exception e) {
				return false;
			}
		}, Collectors.collectingAndThen(Collectors.mapping(str -> {
			try {
				return Integer.parseInt(str);
			}catch (Exception e) {
				return str.length();
			}
		}, Collectors.toList()), l -> { l.sort(Integer::compareTo); return l; })));
		System.out.println(map32);
		
		
		
	}
	
	private static boolean isPrime(int n) {
		if(n <= 1) return false;
		return IntStream.rangeClosed(2, (int)Math.sqrt(n)).noneMatch(i -> n%i == 0);
	}
}
