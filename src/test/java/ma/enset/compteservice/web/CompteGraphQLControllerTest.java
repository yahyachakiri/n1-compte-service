package ma.enset.compteservice.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.tester.AutoConfigureGraphQlTester;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.graphql.test.tester.GraphQlTester;

@SpringBootTest
@AutoConfigureGraphQlTester
class CompteGraphQLControllerTest {

    @Autowired
    private GraphQlTester tester;

    @Test
    void creerPuisConsulterUnCompte() {
        String id = tester.document("""
                        mutation {
                            creerCompte(compte: {solde: 250.5, type: COURANT, devise: "MAD"}) { id }
                        }
                        """)
                .execute().path("creerCompte.id").entity(String.class).get();

        tester.document("query($id: ID!) { compte(id: $id) { solde devise } }")
                .variable("id", id)
                .execute()
                .path("compte.solde").entity(Double.class).isEqualTo(250.5)
                .path("compte.devise").entity(String.class).isEqualTo("MAD");
    }

    @Test
    void compteIntrouvable() {
        tester.document("{ compte(id: \"inconnu\") { id } }")
                .execute()
                .errors()
                .expect(error -> error.getErrorType() == ErrorType.NOT_FOUND)
                .verify();
    }
}
