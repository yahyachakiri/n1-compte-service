package ma.enset.compteservice.web;

import graphql.GraphQLError;
import jakarta.validation.ConstraintViolationException;
import ma.enset.compteservice.service.CompteNotFoundException;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Traduit les exceptions en erreurs REST et GraphQL. */
@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler
    public ProblemDetail compteIntrouvable(CompteNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @GraphQlExceptionHandler
    public GraphQLError compteIntrouvableGraphQL(CompteNotFoundException e) {
        return GraphQLError.newError().errorType(ErrorType.NOT_FOUND).message("%s", e.getMessage()).build();
    }

    @GraphQlExceptionHandler
    public GraphQLError donneesInvalidesGraphQL(ConstraintViolationException e) {
        return GraphQLError.newError().errorType(ErrorType.BAD_REQUEST).message("%s", e.getMessage()).build();
    }
}
