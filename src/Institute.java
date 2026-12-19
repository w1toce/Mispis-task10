import java.util.*;

public class Institute {
    public final String name;
    public final String address;

    public Institute(String name, String address) {
        Objects.requireNonNull(name);
        if (name.isBlank()) throw new IllegalArgumentException("name");
        Objects.requireNonNull(address);
        if (address.isBlank()) throw new IllegalArgumentException("address");
        this.name = name;
        this.address = address;
    }
}
