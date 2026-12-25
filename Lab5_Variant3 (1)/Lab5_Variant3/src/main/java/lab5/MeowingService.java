package lab5;

public class MeowingService {
    private final String serviceName;

    public MeowingService(String serviceName) { this.serviceName = serviceName; }

    public void meowsCare(Meowable... animals) {
        for (Meowable animal : animals) {
            if (animal != null) animal.meow();
        }
    }

    @Override
    public String toString() { return "Служба мяуканья: " + serviceName; }
}
