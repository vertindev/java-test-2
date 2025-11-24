package com.example.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerServiceTest {

    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService();
    }

    @Nested
    class RegisterCustomerTests {

        // Teste de análise de valor limite: idade mínima (18) e máxima (99) válidas
        @Test
        @DisplayName("Should accept customers aged at lower bound (18) and upper bound (99)")
        void registerCustomerWithBoundaryAges() {
            Customer adult = new Customer(1, "Alice", "alice@example.com", 18, true);
            Customer senior = new Customer(2, "Bob", "bob@example.com", 99, true);

            assertTrue(customerService.registerCustomer(adult));
            assertTrue(customerService.registerCustomer(senior));
        }

        // Teste de análise de valor limite: idades inválidas (17 e 100)
        @Test
        @DisplayName("Should reject customers younger than 18 or older than 99")
        void registerCustomerWithInvalidAges() {
            Customer tooYoung = new Customer(3, "Charlie", "charlie@example.com", 17, true);
            Customer tooOld = new Customer(4, "Diana", "diana@example.com", 100, true);

            assertFalse(customerService.registerCustomer(tooYoung));
            assertFalse(customerService.registerCustomer(tooOld));
        }

        // Teste de partição de equivalência: validação de formato de e-mail
        @Test
        @DisplayName("Should validate email format using partitions")
        void registerCustomerEmailValidation() {
            Customer validEmail = new Customer(5, "Eve", "eve@example.com", 25, true);
            Customer missingAt = new Customer(6, "Frank", "frankexample.com", 30, true);
            Customer missingDomain = new Customer(7, "Grace", "grace@", 40, true);

            assertTrue(customerService.registerCustomer(validEmail));
            assertFalse(customerService.registerCustomer(missingAt));
            assertFalse(customerService.registerCustomer(missingDomain));
        }

        // Teste de cadastro completo com todos os campos válidos
        @Test
        @DisplayName("Should register customer successfully with all valid fields")
        void registerCustomerSuccess() {
            Customer customer = new Customer(8, "Harry", "harry@example.com", 35, true);

            assertTrue(customerService.registerCustomer(customer));
        }
    }

    @Nested
    class UpdateCustomerTests {

        // Teste de partição de equivalência: cliente ativo pode ser atualizado
        @Test
        @DisplayName("Active customer can be updated")
        void updateActiveCustomer() {
            Customer customer = new Customer(9, "Isa", "isa@example.com", 28, true);

            boolean updated = customerService.updateCustomer(customer, "Isa Updated", "isa.updated@example.com", 29);

            assertTrue(updated);
        }

        // Teste de partição de equivalência: cliente inativo não pode ser atualizado
        @Test
        @DisplayName("Inactive customer cannot be updated")
        void updateInactiveCustomer() {
            Customer customer = new Customer(10, "Jon", "jon@example.com", 45, false);

            boolean updated = customerService.updateCustomer(customer, "Jon Updated", "jon.updated@example.com", 46);

            assertFalse(updated);
        }
    }

    @Nested
    class DeleteCustomerTests {

        // Teste de partição de equivalência: cliente ativo pode ser excluído
        @Test
        @DisplayName("Active customer can be deleted")
        void deleteActiveCustomer() {
            Customer customer = new Customer(11, "Kate", "kate@example.com", 32, true);

            assertTrue(customerService.deleteCustomer(customer));
        }

        // Teste de partição de equivalência: cliente inativo não pode ser excluído
        @Test
        @DisplayName("Inactive customer cannot be deleted")
        void deleteInactiveCustomer() {
            Customer customer = new Customer(12, "Leo", "leo@example.com", 38, false);

            assertFalse(customerService.deleteCustomer(customer));
        }
    }
}

