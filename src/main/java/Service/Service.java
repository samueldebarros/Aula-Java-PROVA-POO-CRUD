package Service;

import Models.EstudanteModel;
import Repository.EstudanteRepository;
import java.util.List;

@org.springframework.stereotype.Service
public class Service{

    private final EstudanteRepository repository;

    public Service(EstudanteRepository repository) {
        this.repository = repository;
    }

    public EstudanteModel create(EstudanteModel estudante){
        return repository.save(estudante);
    }

    public EstudanteModel findById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Id não Encontrado"));
    }

    public List<EstudanteModel> getAll(){
        return repository.findAll();
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }
}
