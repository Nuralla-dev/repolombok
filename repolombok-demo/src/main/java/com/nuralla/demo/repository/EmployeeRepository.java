package com.nuralla.demo.repository;

import com.nuralla.repolombok.annotation.AutoRepoMethods;

@AutoRepoMethods
public interface EmployeeRepository {
    // You don’t need to manually write methods like existsById,
    // they will be generated into EmployeeRepositoryGenerated.java
}

