package com.example.banqueservice.exception;

import org.springframework.stereotype.Component;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import graphql.GraphQLError;
import graphql.ErrorClassification;
import graphql.language.SourceLocation;
import graphql.schema.DataFetchingEnvironment;

import java.util.List;
import java.util.Map;

@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {
    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        return new GraphQLError() {
            @Override
            public String getMessage() {
                return ex.getMessage();
            }

            @Override
            public List<SourceLocation> getLocations() {
                return null;
            }

            @Override
            public List<Object> getPath() {
                return null;
            }

            @Override
            public Map<String, Object> getExtensions() {
                return null;
            }

            @Override
            public ErrorClassification getErrorType() {
                return null;
            }

            @Override
            public Map<String, Object> toSpecification() {
                return Map.of("message", getMessage());
            }
        };
    }
}

