package examen.laboratorio;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/materiales")
public class MaterialController {
    private final List<Material> materiales = new ArrayList<>(List.of(
        new Material("Cables", 8),
        new Material("Sensores", 0),
        new Material("Placas", 3)
    ));

    @GetMapping
    public List<Material> listar() {
        return materiales;
    }

    @PostMapping
    public Material agregar(@RequestBody Material material) {
        materiales.add(material);
        return material;
    }
}
