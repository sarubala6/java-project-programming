package javap;

import java.util.*;

class Customer {
    private int customerId;
    private String name;
    private boolean active;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.active = true;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public boolean isActive() { return active; }

    public void deactivate() { this.active = false; }

    @Override
    public String toString() {
        return "Customer[ID=" + customerId + ", Name=" + name + ", Active=" + active + "]";
    }
}

class Policy {
    private int policyId;
    private String type;
    private boolean active;
    private Customer customer;

    public Policy(int policyId, String type, Customer customer) {
        this.policyId = policyId;
        this.type = type;
        this.active = true;
        this.customer = customer;
    }

    public int getPolicyId() { return policyId; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }
    public Customer getCustomer() { return customer; }

    @Override
    public String toString() {
        return "Policy[ID=" + policyId + ", Type=" + type + ", Active=" + active + ", Customer=" + customer.getName() + "]";
    }
}

class PremiumPayment {
    private int paymentId;
    private double amount;
    private boolean paid;

    public PremiumPayment(int paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paid = false;
    }

    public void payPremium() {
        this.paid = true;
        System.out.println("Premium payment of " + amount + " successful. Receipt ID: " + paymentId);
    }

    public boolean isPaid() { return paid; }
}

class Claim {
    private int claimId;
    private Policy policy;
    private Customer customer;
    private String status;

    public Claim(int claimId, Policy policy, Customer customer) {
        this.claimId = claimId;
        this.policy = policy;
        this.customer = customer;
        this.status = "Filed";
    }

    public Policy getPolicy() { return policy; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Claim[ID=" + claimId + ", PolicyID=" + policy.getPolicyId() + ", Customer=" + customer.getName() + ", Status=" + status + "]";
    }
}

class ClaimAssessment {
    private int assessmentId;
    private String notes;

    public ClaimAssessment(int assessmentId, String notes) {
        this.assessmentId = assessmentId;
        this.notes = notes;
    }

    public String getNotes() { return notes; }
}

class ClaimDecision {
    private int decisionId;
    private boolean approved;
    private String reason;

    public ClaimDecision(int decisionId, boolean approved, String reason) {
        this.decisionId = decisionId;
        this.approved = approved;
        this.reason = reason;
    }

    public boolean isApproved() { return approved; }
    public String getReason() { return reason; }
}

class Payout {
    private int payoutId;
    private double amount;

    public Payout(int payoutId, double amount) {
        this.payoutId = payoutId;
        this.amount = amount;
    }

    public void processPayout() {
        System.out.println("Payout of " + amount + " processed successfully. Payout ID: " + payoutId);
    }
}

public class InsuranceSystem {
    private static Scanner sc = new Scanner(System.in);
    private static Map<Integer, Customer> customers = new HashMap<>();
    private static Map<Integer, Policy> policies = new HashMap<>();
    private static Map<Integer, Claim> claims = new HashMap<>();
    private static int custCounter = 1, policyCounter = 1, paymentCounter = 1, claimCounter = 1, payoutCounter = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Insurance Management System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Policy");
            System.out.println("3. Record Premium");
            System.out.println("4. File Claim");
            System.out.println("5. Assess Claim");
            System.out.println("6. Decide Claim");
            System.out.println("7. Process Payout");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1: addCustomer(); break;
                case 2: createPolicy(); break;
                case 3: recordPremium(); break;
                case 4: fileClaim(); break;
                case 5: assessClaim(); break;
                case 6: decideClaim(); break;
                case 7: processPayout(); break;
                case 8: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = sc.next();
        Customer c = new Customer(custCounter++, name);
        customers.put(c.getCustomerId(), c);
        System.out.println("Customer added: " + c);
    }

    private static void createPolicy() {
        System.out.print("Enter customer ID: ");
        int id = sc.nextInt();
        Customer c = customers.get(id);
        if (c != null) {
            System.out.print("Enter policy type: ");
            String type = sc.next();
            Policy p = new Policy(policyCounter++, type, c);
            policies.put(p.getPolicyId(), p);
            System.out.println("Policy created: " + p);
        } else {
            System.out.println("Customer not found.");
        }
    }

    private static void recordPremium() {
        System.out.print("Enter premium amount: ");
        double amt = sc.nextDouble();
        PremiumPayment payment = new PremiumPayment(paymentCounter++, amt);
        payment.payPremium();
    }

    private static void fileClaim() {
        System.out.print("Enter policy ID: ");
        int pid = sc.nextInt();
        Policy p = policies.get(pid);
        if (p != null && p.isActive()) {
            Claim cl = new Claim(claimCounter++, p, p.getCustomer());
            claims.put(claimCounter, cl);
            System.out.println("Claim filed: " + cl);
        } else {
            System.out.println("Policy not active or not found.");
        }
    }

    private static void assessClaim() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl != null) {
            ClaimAssessment ca = new ClaimAssessment(cid, "Assessment complete. Looks valid.");
            System.out.println("Claim assessed: " + ca.getNotes());
            cl.setStatus("Assessed");
        } else {
            System.out.println("Claim not found.");
        }
    }

    private static void decideClaim() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl != null) {
            boolean approved = new Random().nextBoolean();
            ClaimDecision cd = new ClaimDecision(cid, approved, approved ? "Approved" : "Rejected - Policy issue");
            cl.setStatus(cd.isApproved() ? "Approved" : "Rejected");
            System.out.println("Claim decision: " + cd.getReason());
        } else {
            System.out.println("Claim not found.");
        }
    }

    private static void processPayout() {
        System.out.print("Enter claim ID: ");
        int cid = sc.nextInt();
        Claim cl = claims.get(cid);
        if (cl != null && cl.getStatus().equals("Approved")) {
            Payout po = new Payout(payoutCounter++, 10000);
            po.processPayout();
            cl.setStatus("Paid");
        } else {
            System.out.println("Claim not approved or not found.");
        }
    }
}
