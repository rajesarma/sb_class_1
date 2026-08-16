package com.krishna.demo.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class LambdaExample {

  public static void main(String[] args) {
   List<Employee> employeeList = new ArrayList<>();
    Employee employee1 = Employee.builder().id(5).name("krishna5").age(55).salary(50000).build();
    Employee employee2 = Employee.builder().id(2).name("krishna2").age(45).salary(20000).build();
    Employee employee3 = Employee.builder().id(4).name("krishna").age(45).salary(40000).build();
    Employee employee4 = Employee.builder().id(1).name("krishna").age(45).salary(10000).build();
    Employee employee5 = Employee.builder().id(3).name("krishna").age(35).salary(30000).build();
    Employee employee6 = Employee.builder().id(7).name("abc").age(35).salary(70000).build();
    Employee employee7 = Employee.builder().id(8).name("ghi").age(5).salary(80000).build();
    Employee employee8 = Employee.builder().id(9).name("def").age(5).salary(80000).build();
    Employee employee9 = Employee.builder().id(6).name("krishna6").age(55).salary(60000).build();
    employeeList.add(employee1);
    employeeList.add(employee2);
    employeeList.add(employee3);
    employeeList.add(employee4);
    employeeList.add(employee5);
    employeeList.add(employee6);
    employeeList.add(employee7);
    employeeList.add(employee8);
    employeeList.add(employee9);

//    employeeList.stream()
//        .sorted(Comparator.comparing(Employee::getName))
//            .forEach(System.out::println);

//    employeeList.forEach(System.out::println);

    /*for (Employee emp : employeeList) {
      System.out.println(emp);
    }*/

    System.out.println("---------");
//    employeeList.sort((e1, e2) -> e1.getAge() - e2.getAge());
//    employeeList.sort(Comparator.comparingInt(Employee::getAge));
    /*employeeList.sort(
        Comparator.comparing(Employee::getName).reversed()
        .thenComparingDouble(Employee::getSalary)
//        .thenComparingInt(Employee::getAge)
        .thenComparing(Employee::getAge)
    );*/

//    employeeList.forEach(System.out::println);

    Map<Long, String> empMap = employeeList.stream()
        .collect(Collectors.toMap(Employee::getId, Employee::getName));
//    System.out.println(empMap);

    List<String> empNamesList = employeeList.stream()
        .map(Employee::getName)
        .collect(Collectors.toList());

//    System.out.println(empNamesList);

//    empNamesList
//        .stream()
//        .distinct()
//        .forEach(System.out::println);

    Set<String> empNamesSet = employeeList.stream()
        .map(Employee::getName)
        .collect(Collectors.toSet());

//    System.out.println(empNamesSet);

    Optional<String> firstEmpName = empNamesSet.stream()
        .findFirst();

//    System.out.println(firstEmpName.get());

    Optional<String> anyEmpName = empNamesSet.stream()
        .findAny();

//    System.out.println(anyEmpName.get());

    /*String[] names = {"newValue"};
    Optional<String> nameOptional = Stream.of(names)
        .findFirst()
        .or(() -> Optional.of("defaultValue"));

    System.out.println(nameOptional.get());

    String nameOfArray = Stream.of(names)
        .findFirst()
        .orElse("default");

    System.out.println(nameOfArray);

    Stream.of(names)
        .findFirst()
        .ifPresent(System.out::println);

    Optional<String> nameOptional1 = Stream.of(names)
        .findFirst();

    if (!nameOptional1.isEmpty()) {
      System.out.println(nameOptional1.get());
    }*/

    boolean isNamesStartsWithKrishna = employeeList.stream()
        .anyMatch(e -> e.getName().startsWith("krishna"));

//    System.out.println(isNamesStartsWithKrishna);

    boolean isAllNamesStartsWithKrishna = employeeList.stream()
//        .filter(e -> e.getName().startsWith("krishna"))
        .allMatch(e -> e.getName().startsWith("krishna"));

//    System.out.println(isAllNamesStartsWithKrishna);

    List<Employee> employeeListStartsWithKrishna = employeeList.stream()
        .filter(e -> e.getName().startsWith("krishna"))
        .collect(Collectors.toList());


//    employeeList.stream()
//        .filter(e -> e.getName().startsWith("krishna"))
//        .forEach(System.out::println);
//
//    System.out.println("---------");
//    employeeList.forEach(System.out::println);

//    Employee[] employeesArray = employeeList.stream()
//        .toArray(Employee[]::new);
//
//    System.out.println(employeesArray);

    List<List<Employee>> employeeListByList = Arrays.asList(
      Arrays.asList(employee1, employee2, employee3)
    );

    Set<String> empNamesSetByList = employeeListByList.stream()
        .flatMap(List::stream)
        .map(Employee::getName)
        .collect(Collectors.toSet());

//    empNamesSetByList.forEach(System.out::println);

    List<List<List<Employee>>> employeeListByListByList = Arrays.asList(
        Arrays.asList(Arrays.asList(employee1, employee2, employee3))
    );

    Set<String> empNamesSetByListByList = employeeListByListByList.stream()
        .flatMap(List::stream)
        .flatMap(List::stream)
        .map(Employee::getName)
        .collect(Collectors.toSet());
//    empNamesSetByListByList.forEach(System.out::println);


    Map<Integer, List<Employee>> employeeListGroupedByAge = employeeList.stream()
        .collect(Collectors.groupingBy(Employee::getAge));

//    System.out.println(employeeListGroupedByAge);

    // {
    //  35=[Employee(id=3, name=krishna, age=35, salary=30000.0), Employee(id=7, name=abc, age=35, salary=70000.0)],
    //  5=[Employee(id=8, name=ghi, age=5, salary=80000.0), Employee(id=9, name=def, age=5, salary=80000.0)],
    //  55=[Employee(id=5, name=krishna5, age=55, salary=50000.0), Employee(id=6, name=krishna6, age=55, salary=60000.0)],
    //  45=[Employee(id=2, name=krishna2, age=45, salary=20000.0), Employee(id=4, name=krishna, age=45, salary=40000.0), Employee(id=1, name=krishna, age=45, salary=10000.0)]
    //  }

    /*long empCount = employeeList.stream()
        .filter(e -> e.getAge() > 30)
        .count();
    System.out.println(empCount);*/

//    employeeList.stream()
//        .limit(2)
//        .forEach(System.out::println);

//    employeeList.stream()
//        .skip(3)
//        .limit(2)
//        .forEach(System.out::println);

    Map<Long, Employee> krishnaObjects = employeeList.stream()
        .filter(e -> e.getName().startsWith("krishna"))
        .collect(Collectors.toMap(Employee::getId, Function.identity()));

    System.out.println(krishnaObjects);

//    {
//    1=Employee(id=1, name=krishna, age=45, salary=10000.0),
//    2=Employee(id=2, name=krishna2, age=45, salary=20000.0),
//    3=Employee(id=3, name=krishna, age=35, salary=30000.0),
//    4=Employee(id=4, name=krishna, age=45, salary=40000.0),
//    5=Employee(id=5, name=krishna5, age=55, salary=50000.0),
//    6=Employee(id=6, name=krishna6, age=55, salary=60000.0)
//    }

//    Employee(id=1, name=krishna, age=45, salary=10000.0)

    double combinedSalary = employeeList.stream()
        .map(Employee::getSalary)
        .mapToDouble(Double::doubleValue)
        .sum();
//    System.out.println(combinedSalary);

    OptionalDouble average1 = employeeList.stream()
        .map(Employee::getSalary)
        .mapToDouble(Double::doubleValue)
        .average();
//    System.out.println(average1.getAsDouble());

    List<String> empNamesStartsWithK =
        employeeList.stream()
            .map(Employee::getName)
            .filter(name -> name.startsWith("abc"))
            .collect(Collectors.toList());

    employeeList.stream()
//        .max(Comparator.comparing(Employee::getSalary))
        .min(Comparator.comparing(Employee::getSalary))
        .ifPresent(System.out::println);

    System.out.println("Reduce");
    Double sum = employeeList.stream()
        .map(Employee::getSalary)
        .reduce(0.0, Double::sum);
//    System.out.println(sum);

    DoubleSummaryStatistics doubleSummaryStatistics = employeeList.stream()
        .mapToDouble(Employee::getSalary)
        .summaryStatistics();

//    System.out.println(doubleSummaryStatistics);

    //    System.out.println(empNamesStartsWithK);

    //    Condition condition = new ConditionStartsWithAbcImpl();
    //    boolean startsWithAbc = condition.test("abc");
    /*Condition startsWithAbc = (name -> {
            if (StringUtils.hasText(name)) {
               return name.startsWith("abc");
            }
            return false;
          }
    );*/
    //    Predicate<String> startsWithAbc = (name -> name.startsWith("abc"));
    /*String[] names = {"abc", "Krishna", "def"};
    Arrays.asList(names).stream().forEach(System.out::println);
    Stream.of(names)
        .forEach(System.out::println);*/

    NameCondition startsWithAbc = (input -> input.startsWith("abc"));
    NameCondition startsWithDef = (input -> input.startsWith("Krishna"));
//    printByCondition(employeeList, startsWithAbc);
//    printByCondition(employeeList, startsWithDef);

    AgeCondition ageGreaterThan30 = (input -> input > 30);
//    printByCondition(employeeList, ageGreaterThan30);

    NameAgeCondition nameAgeGreaterThan30 = (
        (inputName, inputAge) -> (inputName.startsWith("abc") && inputAge > 30)
    );
//    printByCondition(employeeList, nameAgeGreaterThan30);

    Stream<Integer> iterate = Stream.iterate(2, i -> i + 2);
//    iterate.limit(5)
//        .collect(Collectors.toList())
//        .forEach(System.out::println);

//    IntStream.of(1, 2, 3, 4, 5)
//        .forEach(System.out::println);
  }

  public static void printByCondition(List<Employee> employeeList, NameCondition nameCondition) {
    for(Employee emp : employeeList) {
      if (nameCondition.test(emp.getName())) {
        System.out.println(emp);
      }
    }
  }

  public static void printByCondition(List<Employee> employeeList, AgeCondition ageCondition) {
    for(Employee emp : employeeList) {
      if (ageCondition.test(emp.getAge())) {
        System.out.println(emp);
      }
    }
  }

  public static void printByCondition(List<Employee> employeeList, NameAgeCondition ageCondition) {
    for(Employee emp : employeeList) {
      if (ageCondition.test(emp.getName(), emp.getAge())) {
        System.out.println(emp);
      }
    }
  }


}
