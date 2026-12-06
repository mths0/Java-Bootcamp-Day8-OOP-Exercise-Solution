public class Main {
    public static void main(String[] args) {

        // make at least 3 objects
        Account account1 = new Account("1", "Mohannad", 100);
        Account account2 = new Account("2", "saad", 0);
        Account account3 = new Account("1", "rakan", 50);


        System.out.println("Account");
        System.out.println(account1);
        System.out.println(account2);
        System.out.println(account3);
        System.out.println("--".repeat(10));
        try {
            System.out.println(account1);
            System.out.println(account1.getName() + " balance after Credit 300: " + account1.credit(300));
            System.out.println(account1.getName() + " balance after Debit -100: " + (account1.debit(-100)));
            System.out.println(account1);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("--");
        try {
            System.out.println(account2);
            System.out.println(account2.getName() + " balance after Credit 300: " + account2.credit(300));
            System.out.println(account2.getName() + " balance after Debit 100: " + account2.debit(100));
            System.out.println(account2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("--");
        try {
            System.out.println(account3);
            System.out.println(account3.getName() + " balance after Credit 50: " + account3.credit(50));
            System.out.println(account3.getName() + " balance after Debit 100: " + account3.debit(100));
            System.out.println(account3);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("--");
        System.out.println("Accounts before transferring 100 from " + account1 + "  to " + account2);
        System.out.println(account1.transferTo(account2, 100));
        System.out.println("After: " + account1 + " " + account2);
        System.out.println("--");
        System.out.println("transferring 100 from " + account3 + "  to " + account2);
        try {
            System.out.println(account3.transferTo(account2, 100));
            System.out.println(account3 + " " + account2);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("--");
            System.out.println("transferring 100 from " + account3 + "  to null account");
            account3.transferTo(null, 100);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


        System.out.println();
        System.out.println();


        System.out.println("__".repeat(20));
        System.out.println("Employee");

        Employee employee1 = new Employee("1", "mohannad", 17_000);
        Employee employee2 = new Employee("2", "saad", 7_000);
        Employee employee3 = new Employee("3", "omar", 4_000);

        System.out.println(employee1);
        System.out.println(employee2);
        System.out.println(employee3);
        System.out.println("--");
        System.out.println("Annual salary for " + employee1.getName() + " " + employee1.getAnnualSalary());
        System.out.println("Annual salary for " + employee2.getName() + " " + employee2.getAnnualSalary());
        System.out.println("Annual salary for " + employee3.getName() + " " + employee3.getAnnualSalary());
        System.out.println("--");
        System.out.println("Salary " + employee1.getName() + " before raising %20 " + employee1.getSalary());
        System.out.println("Salary " + employee1.getName() + " after raising %20 " + employee1.raisedSalary(20));
        System.out.println("--");
        try {
            System.out.println("Salary " + employee2.getName() + " before raising %-20 " + employee1.getSalary());
            System.out.println("Salary " + employee2.getName() + " after raising %-20 " + employee1.raisedSalary(-20));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("--");
        try {
            System.out.println("Salary " + employee1.getName() + " before raising %0 " + employee1.getSalary());
            System.out.println("Salary " + employee1.getName() + " after raising %0 " + employee1.raisedSalary(0));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }


    }
}