package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.entity.*;

public interface PrescriptionRepository  extends JpaRepository<Prescription, Long>{

}
