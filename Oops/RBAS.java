package Oops;
 enum Role {
    ADMIN,
	MANAGER,
	EMPLOYEE
}
interface Permission {
    void performAction();
}
class Admin implements Permission {
    @Override
    public void performAction() {
        System.out.println("Admin can create and delete users");
    }
}

class Manager implements Permission {
    @Override
    public void performAction() {
        System.out.println("Manager can approve tasks");
    }
}

class Employee implements Permission {
    @Override
    public void performAction() {
        System.out.println("Employee can submit tasks");
    }
}

class PermissionFactory {

    public static Permission getPermission(Role role) {

        switch (role) {

            case ADMIN:
                return new Admin();

            case MANAGER:
                return new Manager();

            case EMPLOYEE:
                return new Employee();

            default:
                return null;
        }
    }
}

public class RBAS {
    public static void main(String[] args) {

    	 Permission p1 = PermissionFactory.getPermission(Role.ADMIN);
         Permission p2 = PermissionFactory.getPermission(Role.MANAGER);
         Permission p3 = PermissionFactory.getPermission(Role.EMPLOYEE);

        p1.performAction();
        p2.performAction();
        p3.performAction();
    }
}