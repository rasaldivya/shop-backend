package com.mobileshop.repository;

import com.mobileshop.entity.*;
import com.mobileshop.repository.*;
import com.mobileshop.service.*;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.*;
import java.time.*;
import java.util.*;
import lombok.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

public interface ProductRepository extends JpaRepository<Product,Long> { @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select p from Product p where p.id=?1") Optional<Product> lock(Long id); }
