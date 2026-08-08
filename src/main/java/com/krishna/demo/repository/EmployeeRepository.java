package com.krishna.demo.repository;

import com.krishna.demo.model.Employee;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
//public interface EmployeeRepository extends CrudRepository<Employee, Long> {
//public interface EmployeeRepository extends PagingAndSortingRepository<Employee, Long> {

  List<Employee> findAll();
  Optional<Employee> findById(Long id);
  Employee findByName(String name);
  Employee findByAge(Integer age);
  Employee findByNameStartingWith(String name);
  Employee save(Employee employee);
//  Employee updateEmployeeById(Long id, Employee employee);

//  @Query(value = "delete from Employee where id = ?") //, nativeQuery = true)
//  Employee deleteEmployee(Long id);

  void delete(Employee employee);

//  Employee deleteEmployee(Long id);

  void deleteById(Long id);

  //TODO Custom Methods
}
