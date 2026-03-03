package com.poc;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

@DisplayName("BankAccount")
@Tag("banking")
class BankAccountTest {

    private BankAccount account;

    @BeforeAll
    static void initSuite() {
        System.out.println(">> BankAccount test suite starting");
    }

    @AfterAll
    static void tearDownSuite() {
        System.out.println(">> BankAccount test suite completed");
    }

    @BeforeEach
    void setUp() {
        account = new BankAccount("Alice", 1000.0);
    }

    @AfterEach
    void tearDown() {
        account = null;
    }

    @Test
    @DisplayName("owner and initial balance are set correctly")
    void ownerAndInitialBalanceAreSetCorrectly() {
        assertAll(
            () -> assertEquals("Alice", account.getOwner()),
            () -> assertEquals(1000.0, account.getBalance())
        );
    }

    @Test
    @DisplayName("deposit increases balance")
    void depositIncreasesBalance() {
        account.deposit(500.0);
        assertEquals(1500.0, account.getBalance());
    }

    @Test
    @DisplayName("withdrawal reduces balance")
    void withdrawalReducesBalance() {
        account.withdraw(300.0);
        assertEquals(700.0, account.getBalance());
    }

    @RepeatedTest(value = 3, name = "deposit #{currentRepetition} of {totalRepetitions}")
    @DisplayName("balance grows with every deposit")
    void balanceGrowsWithEveryDeposit() {
        account.deposit(100.0);
        assertTrue(account.getBalance() > 1000.0);
    }

    @Nested
    @DisplayName("Exception scenarios")
    class ExceptionScenarios {

        @Test
        @DisplayName("throws InsufficientFundsException on overdraft")
        void throwsOnOverdraft() {
            InsufficientFundsException ex = assertThrows(
                InsufficientFundsException.class,
                () -> account.withdraw(2000.0)
            );
            assertEquals(2000.0, ex.getAmount());
        }

        @Test
        @DisplayName("throws IllegalArgumentException for non-positive deposit")
        void throwsForNonPositiveDeposit() {
            assertThrows(IllegalArgumentException.class, () -> account.deposit(-50.0));
            assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
        }

        @Test
        @DisplayName("throws IllegalArgumentException when creating account with negative balance")
        void throwsForNegativeInitialBalance() {
            assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("Bob", -100.0));
        }
    }

    @Test
    @Disabled("Overdraft protection feature not yet implemented")
    @DisplayName("overdraft protection allows temporary negative balance")
    void overdraftProtectionAllowsNegativeBalance() {
        account.withdraw(1500.0);
        assertEquals(-500.0, account.getBalance());
    }

    @Test
    @Tag("production")
    @DisplayName("skips unless running in production environment")
    void skipsUnlessProductionEnvironment() {
        assumeTrue(
            "production".equals(System.getProperty("env")),
            "Skipped: env is not 'production'"
        );
        assertNotNull(account);
    }

    @Test
    @DisplayName("conditionally asserts large withdrawal when balance is sufficient")
    void conditionallyAssertsLargeWithdrawal() {
        assumingThat(
            account.getBalance() >= 1000.0,
            () -> {
                account.withdraw(800.0);
                assertEquals(200.0, account.getBalance());
            }
        );
    }
}
