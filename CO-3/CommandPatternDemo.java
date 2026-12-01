interface Command {
    void execute();
}

class ParkingService {
    public void reserve() {
        System.out.println("Parking reserved");
    }

    public void cancel() {
        System.out.println("Booking cancelled");
    }
}

class ReserveCommand implements Command {
    private ParkingService service;

    ReserveCommand(ParkingService service) {
        this.service = service;
    }

    public void execute() {
        service.reserve();
    }
}

class CancelCommand implements Command {
    private ParkingService service;

    CancelCommand(ParkingService service) {
        this.service = service;
    }

    public void execute() {
        service.cancel();
    }
}

class BookingButton {
    private Command command;

    BookingButton(Command command) {
        this.command = command;
    }

    public void click() {
        command.execute();
    }
}

public class CommandPatternDemo {
    public static void main(String[] args) {
        ParkingService service = new ParkingService();
        Command reserve = new ReserveCommand(service);
        Command cancel = new CancelCommand(service);

        BookingButton button1 = new BookingButton(reserve);
        BookingButton button2 = new BookingButton(cancel);

        button1.click();
        button2.click();
    }
}
