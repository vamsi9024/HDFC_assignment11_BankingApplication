package com.vamsi;


import com.vamsi.entities.*;
import com.vamsi.enums.AccountType;
import com.vamsi.enums.TransactionType;
import com.vamsi.exceptions.InsufficientBalanceException;
import com.vamsi.exceptions.InvalidDepositValueException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final  Map<String, Customer> customers=new HashMap<>();
    private static final  Map<String, Account> accounts=new HashMap<>();
    private static final List<Transaction> transactions=new ArrayList<>();

    private static final Scanner scan=new Scanner(System.in);

    private static final DateTimeFormatter dateFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd:HH-mm-ss");

    public static void main(String[] args) {

        System.out.println("Welcome to HDFC Banking Application");

        try{
            while(true){
                showMainMenu();
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally {
            scan.close();
        }




    }

    private static void showMainMenu(){
        System.out.println("\n  ==== Main Menu ==== ");
        System.out.println("1. Register New Customer ");
        System.out.println("2. Create Account ");
        System.out.println("3. Perform Transactions ");
        System.out.println("4. View Account Details ");
        System.out.println("5. View Transaction History");
        System.out.println("6. Demo Mode (Complete Flow)");
        System.out.println("7. Simulate Concurrent Transfers");
        System.out.println("6. Exit ");

        System.out.print("Enter your Choice: ");
        int choice=getInput();

        switch (choice){
            case 1:
                registerCustomer();
                break;
            case 2:
                createAccount();
                break;
            case 3:
                performTranscations();
                break;
            case 4:
                viewAccountDetails();
                break;
            case 5:
                viewTransactionHistory();
                break;
            case 6:
                demoMode();
                break;
        }


    }

    private static int getInput(){
        while(true){
            try{
                return Integer.parseInt(scan.nextLine().trim());
            }
            catch(NumberFormatException e){
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static void registerCustomer(){
        System.out.println("\n ==== Customer Registration ====");

        System.out.print("Enter Customer ID : ");
        String customerId=scan.nextLine().trim();

        if(customers.containsKey(customerId)){
            System.out.print("Customer Already Exists! ");
            return;
        }

        System.out.print("Enter Name : ");
        String name=scan.nextLine().trim();

        System.out.print("Enter Email : ");
        String email=scan.nextLine().trim();

        System.out.print("Enter Mobile No : ");
        String phone=scan.nextLine().trim();

        System.out.print("Enter the DOB in yyyy-mm-dd :");
        String dobstr=scan.nextLine().trim();

        LocalDate dateOfBirth;
        try{
            dateOfBirth=LocalDate.parse(dobstr,dateFormatter);
        }catch(Exception e){
            System.out.println("Invalid Date Format!");
            return;
        }

        System.out.print("Enter Password: ");
        String password=scan.nextLine().trim();

        Customer customer=new Customer(customerId,name,phone,email,password,dateOfBirth);
        customers.put(customerId,customer);
        System.out.println("Successfully Created the Customer..!");
        System.out.println(customers);
    }


    private static void createAccount(){
        System.out.println("\n ==== Creating New Account! ====");
        System.out.print("Please Enter customer ID: ");
        String customerId=scan.nextLine().trim();

        Customer customer=customers.get(customerId);
        if(customer==null){
            System.out.println("Customer Not Found! ");
            return;
        }

        System.out.println("Choose Account Type");
        System.out.println("1. Savings Account(6% Interest Rate and minimum balance of 1000");
        System.out.println("2. Current Account(4% Interest Rate and No minimum balance ");
        System.out.print("Select account type: ");

        int typeChoice=getInput();
        Account account=null;

        System.out.print("Enter Initial balance: ");
        String balance =scan.nextLine().trim();

        try{
            BigDecimal initialBalance=new BigDecimal(balance);
            String accountNo=generateAccountNo();

            switch(typeChoice){
                case 1:
                    account=new SavingsAccount(accountNo,customerId,initialBalance);
                    break;
                case 2:
                    account=new CurrentAccount(accountNo,customerId,initialBalance);
                    break;
                default:
                    System.out.println("Invalid Account Type!");
                    return;
            }
            accounts.put(accountNo,account);
            System.out.println("Congratulations, account created Successfully! with the account no: "+accountNo);
        }catch(NumberFormatException e){
            System.out.println("Invalid Balance amount! ");
            return;
        }

    }

    private static String generateAccountNo(){
        return String.format("%10d",System.currentTimeMillis() %10000000000L);
    }

    private static void performTranscations(){
        System.out.println("\n ==== Perform Transactions ====");
        System.out.println("1. Deposit ");
        System.out.println("2. Withdraw ");
        System.out.println("3. Transfer ");

        System.out.print("Please Select transaction Type: ");

        int transactionChoice=getInput();

        switch(transactionChoice){
            case 1:
                performDeposit();
                break;
            case 2:
                performWithdraw();
                break;
            case 3:
                performTransfer();
                break;
            default:
                System.out.println("Invalid Transaction Type! ");
        }
    }

    private static void performDeposit(){
        System.out.print("Enter the account number: ");
        String accountNo=scan.nextLine().trim();

        Account account=accounts.get(accountNo);
        if(account==null){
            System.out.println("Account Not Found! ");
            return;
        }

        System.out.print("Enter the deposit amount: ");
        String amountStr=scan.nextLine().trim();

        try{
            BigDecimal amount=new BigDecimal(amountStr);
            account.deposit(amount);

            String transactionId=generateTransactionId();

            Transaction transaction=new Transaction(transactionId,amount,accountNo, LocalDateTime.now(), TransactionType.DEPOSIT);

            transactions.add(transaction);
            System.out.println("Deposit was Successfully, New Balance: "+account.getBalance());

        }catch(NumberFormatException e){
            System.out.println("Invalid Amount! ");
        }catch(InvalidDepositValueException e){
            System.out.println("Errror: "+e.getMessage());
        }
    }

    private static void performWithdraw(){
        System.out.println("Enter Account Number: ");
        String accountNo=scan.nextLine().trim();

        Account account=accounts.get(accountNo);

        if(account==null){
            System.out.println("Account Not Found! ");
            return;
        }

        System.out.print("Enter the Withdraw amount: ");
        String amountStr=scan.nextLine().trim();

        try{
            BigDecimal amount=new BigDecimal(amountStr);
            account.withdraw(amount);

            String transactionId=generateTransactionId();

            Transaction transaction=new Transaction(transactionId,amount,accountNo,LocalDateTime.now(),TransactionType.WITHDRAW);
            transactions.add(transaction);

            System.out.println("Withdraw succesfully Balance: "+account.getBalance());

        }catch (NumberFormatException e){
            System.out.println("Invalid Amount! ");
        }catch(InsufficientBalanceException e){
            System.out.println("Error: "+e.getMessage());
        }

    }

    private static void performTransfer(){
        System.out.println("Enter source account No: ");
        String fromAccountNo=scan.nextLine().trim();

        Account fromAccount=accounts.get(fromAccountNo);
        if(fromAccount==null){
            System.out.println("Source Account Not found!");
            return;
        }

        System.out.println("Enter Destination account No: ");
        String toAccountNo=scan.nextLine().trim();

        Account toAccount=accounts.get(fromAccountNo);
        if(toAccount==null){
            System.out.println("Source Account Not found!");
            return;
        }

        if(fromAccountNo.equals(toAccountNo)){
            System.out.println("Can't Transfer to same account! ");
            return;
        }

        System.out.println("Enter Amount: ");
        String amountStr=scan.nextLine().trim();

        try{
            BigDecimal amount=new BigDecimal(amountStr);

            fromAccount.withdraw(amount);
            toAccount.deposit(amount);

            String transactionId=generateTransactionId();
            Transaction transaction=new Transaction(transactionId,amount,fromAccountNo,LocalDateTime.now(),TransactionType.TRANSFER,toAccountNo);
            transactions.add(transaction);

            System.out.println(" succesfully Transfer!, Balance: "+fromAccount.getBalance());
        }catch(NumberFormatException e){
            System.out.println();
        }catch(InsufficientBalanceException e){
            System.out.println("Error: "+e.getMessage());
        }catch(InvalidDepositValueException e){
            System.out.println("Error: "+e.getMessage());
        }


    }
    private static String generateTransactionId(){
        return "HDFC_TXN"+System.currentTimeMillis();
    }
    private static void viewAccountDetails(){
        System.out.println("\n ====Account Details ====");

        System.out.print("Enter Account Number: ");
        String accountNo=scan.nextLine().trim();
        Account account=accounts.get(accountNo);

        if(account==null){
            System.out.println("Account Not Found! ");
            return;
        }

        System.out.println(account.toString());
        if(account instanceof SavingsAccount){
            System.out.println("Account type: Savings Account! ");
        }else{
            System.out.println("Account type: Current Account! ");
        }

    }

    private static void viewTransactionHistory(){
        System.out.println("\n ==== Transaction History ====");

        System.out.print("Enter the Account Number: ");
        String accountNo=scan.nextLine().trim();

        Account account=accounts.get(accountNo);
        if(account==null){
            System.out.println("Account Not Found! ");
            return;
        }

        List<Transaction> accountTransactions=transactions.stream()
                .filter(t->t.getAccountNo().equals(accountNo))
                .sorted(Comparator.comparing(Transaction::getTimestamp).reversed())
                .toList();

        if(accountTransactions.isEmpty()){
            System.out.println("No Transactions Found! ");
            return;
        }

        for(Transaction transaction:accountTransactions){
            System.out.println(transaction.toString());
        }

        Map<TransactionType,Long> transactionSummary=accountTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::getTransactionType, Collectors.counting()));

        System.out.println("\n ==== Transaction Summary ====");
        transactionSummary.forEach((transactionType, count) ->
                System.out.println(transactionType + ": " + count)
        );

    }

    public static void demoMode(){

        System.out.println("\n=== Demo Mode - Complete Banking Flow ===");
        System.out.println("Demonstrating all Java concepts...\n");

        try {
            // 1. Customer Registration
            System.out.println("1. Registering customers...");
            Customer c1 = new Customer("101","Rahul Sharma", "9876543210","rahul@example.com", "password@123", LocalDate.parse("1995-03-15",dateFormatter));
            Customer c2 = new Customer("102","Priya Patel", "9123456780","priya@example.com",  "password@456",LocalDate.parse("1995-03-15",dateFormatter));
            Customer c3 = new Customer("103","Amit Kumar", "9988776655","amit@example.com",  "password@789",LocalDate.parse("1995-03-15",dateFormatter));
            System.out.println("✓ Customers registered successfully");

            // 2. Account Creation (Polymorphism)
            System.out.println("\n2. Creating accounts (demonstrating polymorphism)...");
            Account a1 = new SavingsAccount("587987632102",c1.getCustomerId(),BigDecimal.valueOf(5000));
            Account a2 = new CurrentAccount("587987632102",c2.getCustomerId(), BigDecimal.valueOf(10000));
            Account a3 = new SavingsAccount("587987632102",c3.getCustomerId(), BigDecimal.valueOf(15000));
            System.out.println("✓ Accounts created successfully");

            // 3. Transaction Operations
            System.out.println("\n3. Performing transactions...");
            // Deposit Money
            int amount=2000;
            a1.deposit(BigDecimal.valueOf(amount));
            String transactionId=generateTransactionId();
            Transaction transaction=new Transaction(transactionId,BigDecimal.valueOf(amount), a1.getAccountNo(), LocalDateTime.now(), TransactionType.DEPOSIT);
            transactions.add(transaction);
            System.out.println("✓ Deposit successful");

            // Withdraw Money
            a1.withdraw(BigDecimal.valueOf(amount));
            transactionId=generateTransactionId();
            Transaction transaction2=new Transaction(transactionId,BigDecimal.valueOf(amount), a1.getAccountNo(), LocalDateTime.now(), TransactionType.DEPOSIT);
            transactions.add(transaction2);
            System.out.println("✓ Withdrawal successful");

            //Transfer Money
            a2.withdraw(BigDecimal.valueOf(amount));
            a3.deposit(BigDecimal.valueOf(amount));

            System.out.println("✓ Transfer successful");

            // 4. Account Details (showing polymorphism)
            System.out.println("\n4. Account details (demonstrating polymorphism):");
            System.out.println("Savings Account: ₹" + String.format("%.2f", a1.getBalance()) +
                    " (Interest: ₹" + String.format("%.2f", a1.calculateInterest()) + ")");
            System.out.println("Current Account: ₹" + String.format("%.2f", a2.getBalance()) +
                    " (Interest: ₹" + String.format("%.2f", a2.calculateInterest()) + ")");

            // 5. Java 8 Streams demonstration
            System.out.println("\n5. Transaction history (using Java 8 Streams):");
            List<Transaction> a1Txns = bankService.getTransactions(a1.getAccountId());
            System.out.println("Account " + a1.getAccountId() + " transactions:");
            a1Txns.stream()
                    .forEach(t -> System.out.println("  " + t));

            // 6. Concurrent transfers demonstration
            System.out.println("\n6. Demonstrating concurrent transfers (thread safety):");
            bankService.simulateConcurrentTransfers(a3.getAccountId(), a1.getAccountId(), 500, 3);

            // 7. Final summary
            System.out.println("\n=== Demo completed successfully! ===");
            System.out.println("All Java concepts demonstrated:");
            System.out.println("✓ OOPs: Inheritance, Polymorphism, Encapsulation, Abstraction");
            System.out.println("✓ Collections: HashMap, ArrayList, proper equals/hashCode");
            System.out.println("✓ Java 8: Streams, Lambdas, Date/Time API");
            System.out.println("✓ Exception Handling: Custom exceptions and proper error handling");
            System.out.println("✓ Concurrency: Thread safety and concurrent operations");
            System.out.println("✓ Input Validation: Regex patterns and validation");

        } catch (Exception e) {
            System.out.println("Demo failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
    }


        }