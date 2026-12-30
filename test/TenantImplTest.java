import com.friendlyNeighbours.data.models.Tenant;
import com.friendlyNeighbours.data.repositories.Tenants;
import com.friendlyNeighbours.data.repositories.TenantsImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TenantImplTest {
    Tenants tenants;

    @BeforeEach
    public void setUp() {
        tenants = new TenantsImpl();
    }

    @Test
    public void saveOneTenantCountIsOneTest() {
        assertEquals(0L, tenants.count());
        tenants.save(sophie);
        assertEquals(1L, tenants.count());

    }
}
