package Controller;

import Models.EstudanteModel;
import Service.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "estudantes")
public class EstudanteController {
    private final Service service;

    public EstudanteController(Service service) {
        this.service = service;
    }

    @GetMapping
    public List<EstudanteModel> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id){
        service.deleteById(id);

        return "Deletado com Sucesso";
    }

    @PostMapping
    public EstudanteModel create(@RequestBody EstudanteModel estudante){
        return service.create(estudante);
    }

    @GetMapping("/{id}")
    public EstudanteModel findById(@PathVariable Long id){
        return service.findById(id);
    }


}