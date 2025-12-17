package com.myapp;

public class EmployeeArray {
    Employee[] employees;
    int numberOfEmployees = 0;
    int capacity;
    int idSize = 0;

    EmployeeArray(int capacity) {
        this.capacity = capacity;
        employees = new Employee[capacity];
    }

    void expand() {
        int newCapacity = capacity * 2;
        Employee[] newEmployeesArray = new Employee[newCapacity];
        for(int i = 0; i < numberOfEmployees; i++) {
            newEmployeesArray[i] = employees[i];
        }
        capacity = newCapacity;
        employees = newEmployeesArray;
    }

    void shrink() {
        int newCapacity = capacity / 2;
        Employee[] newEmployeesArray = new Employee[newCapacity];
        for(int i = 0; i < numberOfEmployees; i++) {
        newEmployeesArray[i] = employees[i];
        }
        capacity = newCapacity;
        employees = newEmployeesArray;
    }

    void addEmployee(String name, String department) {
        Employee newEmployee = new Employee("E" + (idSize + 1), name, department);
        System.out.println(newEmployee.id);
        if(numberOfEmployees >= capacity) {
            expand();
        }
        employees[numberOfEmployees] = newEmployee;
        numberOfEmployees++;
        idSize++;
    }

    void deleteEmployee(String id) {
        for(int i = 0; i < numberOfEmployees; i++) {
            if(employees[i].id.equals(id)) {
                for(int j = 0; j < (numberOfEmployees - i - 1); i++) {
                    employees[i + j] = employees[i + j + 1];
                }
                employees[numberOfEmployees - 1] = null;
                numberOfEmployees--;
                if(numberOfEmployees < (capacity / 3)) {
                    shrink();
                }
                break;
            }
        }
    }

    Employee searchEmployee(String id) {
        for(int i = 0; i < numberOfEmployees; i++) {
            if (employees[i].id.equals(id)) {
                return employees[i];
            }
        }
        return new Employee("", "", "");
    }
}

class Employee {
    String id;
    String name;
    String department;
    int attendance;
    int absences;
    int late;

    Employee(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        attendance = 0;
        absences = 0;
        late = 0;
    }
}