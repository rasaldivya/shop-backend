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

public interface ShopSettingsRepository extends JpaRepository<ShopSettings,Long> { @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select s from ShopSettings s where s.id=?1") Optional<ShopSettings> lock(Long id); }
