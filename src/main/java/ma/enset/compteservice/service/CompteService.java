package ma.enset.compteservice.service;

import lombok.RequiredArgsConstructor;
import ma.enset.compteservice.dto.CompteRequest;
import ma.enset.compteservice.dto.CompteResponse;
import ma.enset.compteservice.entities.Compte;
import ma.enset.compteservice.mappers.CompteMapper;
import ma.enset.compteservice.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Couche métier, partagée par l'API REST et l'API GraphQL. */
@Service
@Transactional
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository repository;
    private final CompteMapper mapper;

    @Transactional(readOnly = true)
    public List<CompteResponse> lister() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CompteResponse consulter(String id) {
        return mapper.toResponse(trouver(id));
    }

    public CompteResponse creer(CompteRequest request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    public CompteResponse modifier(String id, CompteRequest request) {
        Compte compte = trouver(id);
        mapper.update(compte, request);
        return mapper.toResponse(compte);
    }

    public void supprimer(String id) {
        repository.delete(trouver(id));
    }

    private Compte trouver(String id) {
        return repository.findById(id).orElseThrow(() -> new CompteNotFoundException(id));
    }
}
