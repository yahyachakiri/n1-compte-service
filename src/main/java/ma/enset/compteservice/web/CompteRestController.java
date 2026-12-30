package ma.enset.compteservice.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.enset.compteservice.dto.CompteRequest;
import ma.enset.compteservice.dto.CompteResponse;
import ma.enset.compteservice.service.CompteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteRestController {

    private final CompteService service;

    @GetMapping
    public List<CompteResponse> lister() {
        return service.lister();
    }

    @GetMapping("/{id}")
    public CompteResponse consulter(@PathVariable String id) {
        return service.consulter(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponse creer(@Valid @RequestBody CompteRequest request) {
        return service.creer(request);
    }

    @PutMapping("/{id}")
    public CompteResponse modifier(@PathVariable String id, @Valid @RequestBody CompteRequest request) {
        return service.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable String id) {
        service.supprimer(id);
    }
}
