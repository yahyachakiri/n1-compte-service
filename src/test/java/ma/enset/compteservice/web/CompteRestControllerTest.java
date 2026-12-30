package ma.enset.compteservice.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CompteRestControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void creerUnCompte() throws Exception {
        mvc.perform(post("/api/comptes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"solde": 500, "type": "EPARGNE", "devise": "MAD"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.type").value("EPARGNE"));
    }

    @Test
    void refuserUnSoldeNegatif() throws Exception {
        mvc.perform(post("/api/comptes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"solde": -1, "type": "COURANT", "devise": "MAD"}
                        """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void compteIntrouvable() throws Exception {
        mvc.perform(get("/api/comptes/inconnu")).andExpect(status().isNotFound());
    }

    @Test
    void projectionResumeSansDevise() throws Exception {
        mvc.perform(get("/data/comptes").param("projection", "resume"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.comptes[0].solde").exists())
                .andExpect(jsonPath("$._embedded.comptes[0].devise").doesNotExist());
    }
}
