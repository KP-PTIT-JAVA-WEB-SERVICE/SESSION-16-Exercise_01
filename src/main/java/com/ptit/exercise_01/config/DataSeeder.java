package com.ptit.exercise_01.config;

import com.ptit.exercise_01.entity.Employee;
import com.ptit.exercise_01.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final EmployeeRepository employeeRepository;
    private final Random random = new Random();

    String[] surname = {"Phan", "Lưu", "Hồ", "Cao", "Bùi", "Lò", "Trần Huy", "Nguyễn", "Hoàng", "Huỳnh", "Lâm", "Lu"};
    String[] middleName = {"Trung", "La", "Quốc", "Gia", "Nhựt", "Võ", "Hữu", "Hồng", "Tuấn", "Anh"};
    String[] name = {"Kiên", "Đình", "Kôn", "Lùi", "Gemini", "GPT", "Tungsahur", "Tiến", "Ngoại Lai", "Đức"};

    @Override
    public void run(String... args) throws Exception {
        if (employeeRepository.count() > 0) return;

        for (int i = 0; i < 50; i++) {
            String fullName =
                surname[random.nextInt(surname.length)] + " " +
                middleName[random.nextInt(middleName.length)] + " " +
                name[random.nextInt(name.length)];

            double salary = random.nextLong(8_000_000, 80_000_001);

            employeeRepository.save(new Employee(null, fullName, salary));
        }
    }
}
