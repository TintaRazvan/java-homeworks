package isp.lab7.safehome;

import java.util.*;

public class DoorLockController implements ControllerInterface {
    private final Map<Tenant, AccessKey> validAccess = new HashMap<>();
    private final List<AccessLog> logs = new ArrayList<>();
    private final Door door = new Door();

    private final String MASTER_KEY = "0000";
    private int failedAttempts = 0;
    private boolean lockedOut = false;

    @Override
    public DoorStatus enterPin(String pin) throws InvalidPinException, TooManyAttemptsException {
        for (Map.Entry<Tenant, AccessKey> entry : validAccess.entrySet()) {
            if (entry.getValue().getPin().equals(pin)) {
                if (lockedOut && !pin.equals(MASTER_KEY)) {
                    log(entry.getKey().getName(), "enterPin", "Too many attempts", door.getStatus());
                    throw new TooManyAttemptsException();
                }

                failedAttempts = 0;
                lockedOut = false;

                door.toggle();
                log(entry.getKey().getName(), "enterPin", null, door.getStatus());
                return door.getStatus();
            }
        }

        if (pin.equals(MASTER_KEY)) {
            lockedOut = false;
            failedAttempts = 0;
            door.toggle();
            log("MASTER", "enterPin", null, door.getStatus());
            return door.getStatus();
        }

        failedAttempts++;
        if (failedAttempts >= 3) {
            lockedOut = true;
            log("UNKNOWN", "enterPin", "Too many attempts", door.getStatus());
            throw new TooManyAttemptsException();
        }

        log("UNKNOWN", "enterPin", "Invalid PIN", door.getStatus());
        throw new InvalidPinException();
    }

    @Override
    public void addTenant(String pin, String tenantName) throws TenantAlreadyExistsException {
        Tenant tenant = new Tenant(tenantName);
        if (validAccess.containsKey(tenant)) {
            throw new TenantAlreadyExistsException();
        }
        validAccess.put(tenant, new AccessKey(pin));
    }

    @Override
    public void removeTenant(String name) throws TenantNotFoundException {
        Tenant tenant = new Tenant(name);
        if (!validAccess.containsKey(tenant)) {
            throw new TenantNotFoundException();
        }
        validAccess.remove(tenant);
    }

    public List<AccessLog> getAccessLogs() {
        return logs;
    }

    private void log(String tenantName, String operation, String error, DoorStatus status) {
        logs.add(new AccessLog(tenantName, operation, status, error));
    }
}
