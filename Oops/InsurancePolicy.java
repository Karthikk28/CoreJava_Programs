package Oops;

class PolicyException extends Exception {
	private static final long serialVersionUID=1L;
    public PolicyException(String msg) {
        super(msg);
    }
}

    abstract class Policy {
    String policyHolder;
    int age;
    double premium;

    public Policy(String policyHolder, int age, double premium) throws PolicyException {
        if(age < 18 || age > 70)
            throw new PolicyException("Age must be between 18 and 70");
        if(premium <= 0)
            throw new PolicyException("Premium must be positive");

        this.policyHolder = policyHolder;
        this.age = age;
        this.premium = premium;
    }

    abstract void showPolicyDetails();
}

class HealthPolicy extends Policy {
    String medicalHistory;

    public HealthPolicy(String name, int age, double premium, String medHistory)
            throws PolicyException {
        super(name, age, premium);

        if(medHistory == null || medHistory.isEmpty())
            throw new PolicyException("Medical history cannot be empty");

        this.medicalHistory = medHistory;
    }

    @Override
    void showPolicyDetails() {
        System.out.println("Health Policy");
        System.out.println("Holder: " + policyHolder);
        System.out.println("Age: " + age);
        System.out.println("Premium: " + premium);
        System.out.println("Medical History: " + medicalHistory);
    }
}

class TermPolicy extends Policy {
    int years;

    public TermPolicy(String name, int age, double premium, int years)
            throws PolicyException {
        super(name, age, premium);

        if(years <= 0)
            throw new PolicyException("Term years must be > 0");

        this.years = years;
    }

    @Override
    void showPolicyDetails() {
        System.out.println("Term Policy");
        System.out.println("Holder: " + policyHolder);
        System.out.println("Age: " + age);
        System.out.println("Premium: " + premium);
        System.out.println("Years: " + years);
    }
}

class VehiclePolicy extends Policy {
    String vehicleType;

    public VehiclePolicy(String name, int age, double premium, String vehicleType)
            throws PolicyException {

        super(name, age, premium);

        if(vehicleType == null || vehicleType.isEmpty())
            throw new PolicyException("Vehicle type cannot be empty");

        this.vehicleType = vehicleType;
    }

    @Override
    void showPolicyDetails() {
        System.out.println("Vehicle Policy");
        System.out.println("Holder: " + policyHolder);
        System.out.println("Age: " + age);
        System.out.println("Premium: " + premium);
        System.out.println("Vehicle: " + vehicleType);
    }
}

class PolicyFactory {
    public static Policy createPolicy(String type) throws PolicyException {

        switch(type.toLowerCase()) {

            case "health":
                return new HealthPolicy("Karthik", 30, 5000, "No major issues");

            case "term":
                return new TermPolicy("Karthik", 30, 3000, 20);

            case "vehicle":
                return new VehiclePolicy("Karthik", 30, 2000, "Car");

            default:
                throw new PolicyException("Invalid Policy Type");
        }
    }
}

public class InsurancePolicy {
    public static void main(String[] args) {
        try {
            Policy p1 = PolicyFactory.createPolicy("health");
            p1.showPolicyDetails();

            Policy p2 = PolicyFactory.createPolicy("term");
            p2.showPolicyDetails();

            Policy p3 = PolicyFactory.createPolicy("vehicle");
            p3.showPolicyDetails();

        } catch (PolicyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
