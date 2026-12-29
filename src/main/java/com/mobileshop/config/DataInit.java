package com.mobileshop.config;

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
import org.springframework.data.jpa.repository.*;
import org.springframework.http.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@org.springframework.context.annotation.Configuration
public class DataInit {
  @org.springframework.context.annotation.Bean org.springframework.boot.CommandLineRunner seed(ShopSettingsRepository s){
    return a -> { if (s.count()==0) s.save(new ShopSettings()); };
  }
}
