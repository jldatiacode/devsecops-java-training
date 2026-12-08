package com.datiacode.securebank;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BankController {
    private final BankRepository repository;

    public BankController(BankRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/customers")
    public List<BankRepository.Customer> customers() {
        return repository.customers();
    }

    @GetMapping("/customers/search")
    public List<BankRepository.Customer> search(@RequestParam String name) {
        return repository.search(name);
    }

    @PostMapping("/customers")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@Valid @RequestBody NewCustomer input) {
        repository.create(input.name(), input.email());
    }

    public record NewCustomer(
        @NotBlank @Size(max = 100) String name,
        @NotBlank @Email @Size(max = 150) String email
    ) {}
}
