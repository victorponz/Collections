import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ConsejoEscolarTest {
    @Test
    void  comprobar(){
        assertEquals("Laura", ConsejoEscolar.recuento(new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"))));
        assertEquals("Juan", ConsejoEscolar.recuento(new ArrayList<>(List.of("juan", "andrés", " JUAN", "ANDRÉS", "Pablo ", "juan", "iván", "Nerea", "pablo", "Laura"))));
    }
}
