package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC123");
    }

    // ========== Constructor Tests ==========

    // Verifica que se cree una cuenta con saldo cero cuando se proporciona un número de cuenta válido
    @Test
    void constructor_withValidAccountNumber_createsAccountWithZeroBalance() {
        // Arrange & Act
        BankAccount newAccount = new BankAccount("ACC456");

        // Assert
        assertEquals("ACC456", newAccount.getAccountNumber());
        assertEquals(0.0, newAccount.getBalance(), 0.001);
        assertTrue(newAccount.isActive());
    }

    // Verifica que se cree una cuenta con el saldo inicial especificado
    @Test
    void constructor_withInitialBalance_createsAccountWithBalance() {
        // Arrange & Act
        BankAccount newAccount = new BankAccount("ACC789", 500.0);

        // Assert
        assertEquals("ACC789", newAccount.getAccountNumber());
        assertEquals(500.0, newAccount.getBalance(), 0.001);
        assertTrue(newAccount.isActive());
    }

    // Verifica que se lance IllegalArgumentException cuando el número de cuenta es null
    @Test
    void constructor_withNullAccountNumber_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(null);
        });
    }

    // Verifica que se lance IllegalArgumentException cuando el número de cuenta está vacío
    @Test
    void constructor_withEmptyAccountNumber_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("");
        });
    }

    // Verifica que se lance IllegalArgumentException cuando el número de cuenta solo contiene espacios
    @Test
    void constructor_withWhitespaceAccountNumber_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("   ");
        });
    }

    // Verifica que se lance IllegalArgumentException cuando el saldo inicial es negativo
    @Test
    void constructor_withNegativeInitialBalance_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("ACC999", -100.0);
        });
    }

    // Verifica que se pueda crear una cuenta con saldo inicial de cero
    @Test
    void constructor_withZeroInitialBalance_createsAccount() {
        // Arrange & Act
        BankAccount newAccount = new BankAccount("ACC000", 0.0);

        // Assert
        assertEquals(0.0, newAccount.getBalance(), 0.001);
    }

    // ========== Deposit Tests ==========

    // Verifica que un depósito válido incrementa correctamente el saldo de la cuenta
    @Test
    void deposit_withValidAmount_increasesBalance() {
        // Arrange
        double depositAmount = 100.0;

        // Act
        account.deposit(depositAmount);

        // Assert
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    // Verifica que múltiples depósitos acumulen correctamente el saldo
    @Test
    void deposit_multipleDeposits_increasesBalanceCorrectly() {
        // Arrange & Act
        account.deposit(50.0);
        account.deposit(75.0);
        account.deposit(25.0);

        // Assert
        assertEquals(150.0, account.getBalance(), 0.001);
    }

    // Verifica que se lance IllegalArgumentException al intentar depositar cero
    @Test
    void deposit_withZeroAmount_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(0.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar depositar un monto negativo
    @Test
    void deposit_withNegativeAmount_throwsIllegalArgumentException() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-50.0);
        });
    }

    // Verifica que se lance IllegalStateException al intentar depositar en una cuenta inactiva
    @Test
    void deposit_toInactiveAccount_throwsIllegalStateException() {
        // Arrange
        account.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.deposit(100.0);
        });
    }

    // Verifica que se puedan depositar montos pequeños (como centavos)
    @Test
    void deposit_withSmallAmount_increasesBalance() {
        // Arrange
        double depositAmount = 0.01;

        // Act
        account.deposit(depositAmount);

        // Assert
        assertEquals(0.01, account.getBalance(), 0.001);
    }

    // ========== Withdrawal Tests ==========

    // Verifica que un retiro con saldo suficiente disminuye correctamente el saldo
    @Test
    void withdraw_withSufficientBalance_decreasesBalance() {
        // Arrange
        account.deposit(200.0);

        // Act
        account.withdraw(50.0);

        // Assert
        assertEquals(150.0, account.getBalance(), 0.001);
    }

    // Verifica que se pueda retirar todo el saldo, dejando la cuenta en cero
    @Test
    void withdraw_entireBalance_leavesZeroBalance() {
        // Arrange
        account.deposit(100.0);

        // Act
        account.withdraw(100.0);

        // Assert
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    // Verifica que se lance IllegalStateException al intentar retirar más del saldo disponible
    @Test
    void withdraw_withInsufficientBalance_throwsIllegalStateException() {
        // Arrange
        account.deposit(50.0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.withdraw(100.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar retirar cero
    @Test
    void withdraw_withZeroAmount_throwsIllegalArgumentException() {
        // Arrange
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(0.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar retirar un monto negativo
    @Test
    void withdraw_withNegativeAmount_throwsIllegalArgumentException() {
        // Arrange
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-50.0);
        });
    }

    // Verifica que se lance IllegalStateException al intentar retirar de una cuenta inactiva
    @Test
    void withdraw_fromInactiveAccount_throwsIllegalStateException() {
        // Arrange
        account.deposit(100.0);
        account.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.withdraw(50.0);
        });
    }

    // Verifica que se lance IllegalStateException al intentar retirar cuando el saldo es cero
    @Test
    void withdraw_fromZeroBalance_throwsIllegalStateException() {
        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.withdraw(10.0);
        });
    }

    // ========== Account Status Tests ==========

    // Verifica que una cuenta nueva esté activa por defecto
    @Test
    void isActive_newAccount_returnsTrue() {
        // Act
        boolean result = account.isActive();

        // Assert
        assertTrue(result);
    }

    // Verifica que cerrar una cuenta la marque como inactiva
    @Test
    void closeAccount_makesAccountInactive() {
        // Act
        account.closeAccount();

        // Assert
        assertFalse(account.isActive());
    }

    // Verifica que se pueda obtener el número de cuenta correcto
    @Test
    void getAccountNumber_returnsCorrectNumber() {
        // Act
        String accountNumber = account.getAccountNumber();

        // Assert
        assertEquals("ACC123", accountNumber);
    }

    // ========== Transfer Tests ==========

    // Verifica que una transferencia con saldo suficiente se realice correctamente entre dos cuentas
    @Test
    void transfer_withSufficientBalance_transfersSuccessfully() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(200.0);

        // Act
        account.transfer(targetAccount, 100.0);

        // Assert
        assertEquals(100.0, account.getBalance(), 0.001);
        assertEquals(100.0, targetAccount.getBalance(), 0.001);
    }

    // Verifica que se pueda transferir todo el saldo de una cuenta a otra
    @Test
    void transfer_entireBalance_transfersSuccessfully() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(150.0);

        // Act
        account.transfer(targetAccount, 150.0);

        // Assert
        assertEquals(0.0, account.getBalance(), 0.001);
        assertEquals(150.0, targetAccount.getBalance(), 0.001);
    }

    // Verifica que se lance IllegalStateException al intentar transferir más del saldo disponible
    @Test
    void transfer_withInsufficientBalance_throwsIllegalStateException() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(50.0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.transfer(targetAccount, 100.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar transferir a una cuenta null
    @Test
    void transfer_toNullAccount_throwsIllegalArgumentException() {
        // Arrange
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.transfer(null, 50.0);
        });
    }

    // Verifica que se lance IllegalStateException al intentar transferir desde una cuenta inactiva
    @Test
    void transfer_fromInactiveAccount_throwsIllegalStateException() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(100.0);
        account.closeAccount();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.transfer(targetAccount, 50.0);
        });
    }

    // Verifica que se lance IllegalStateException al intentar transferir hacia una cuenta inactiva
    @Test
    void transfer_toInactiveAccount_throwsIllegalStateException() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        targetAccount.closeAccount();
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            account.transfer(targetAccount, 50.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar transferir cero
    @Test
    void transfer_withZeroAmount_throwsIllegalArgumentException() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.transfer(targetAccount, 0.0);
        });
    }

    // Verifica que se lance IllegalArgumentException al intentar transferir un monto negativo
    @Test
    void transfer_withNegativeAmount_throwsIllegalArgumentException() {
        // Arrange
        BankAccount targetAccount = new BankAccount("ACC456");
        account.deposit(100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            account.transfer(targetAccount, -50.0);
        });
    }

    // Verifica que múltiples transferencias entre varias cuentas mantengan la integridad de los saldos
    @Test
    void transfer_betweenMultipleAccounts_maintainsBalanceIntegrity() {
        // Arrange
        BankAccount account1 = new BankAccount("ACC001", 1000.0);
        BankAccount account2 = new BankAccount("ACC002", 500.0);
        BankAccount account3 = new BankAccount("ACC003", 0.0);

        // Act
        account1.transfer(account2, 200.0);
        account2.transfer(account3, 300.0);

        // Assert
        assertEquals(800.0, account1.getBalance(), 0.001);
        assertEquals(400.0, account2.getBalance(), 0.001);
        assertEquals(300.0, account3.getBalance(), 0.001);
    }

    // ========== Complex Scenarios ==========

    // Verifica que múltiples operaciones (depósitos y retiros) mantengan el saldo correcto
    @Test
    void complexScenario_multipleOperations_maintainsCorrectBalance() {
        // Arrange
        BankAccount testAccount = new BankAccount("ACC999", 1000.0);

        // Act
        testAccount.deposit(500.0);     // 1500.0
        testAccount.withdraw(200.0);    // 1300.0
        testAccount.deposit(100.0);     // 1400.0
        testAccount.withdraw(400.0);    // 1000.0

        // Assert
        assertEquals(1000.0, testAccount.getBalance(), 0.001);
        assertTrue(testAccount.isActive());
    }

    // Verifica que el saldo sea correcto después de realizar múltiples operaciones
    @Test
    void getBalance_afterMultipleOperations_returnsCorrectValue() {
        // Arrange & Act
        account.deposit(100.0);
        account.deposit(50.0);
        account.withdraw(30.0);

        // Assert
        assertEquals(120.0, account.getBalance(), 0.001);
    }
}
