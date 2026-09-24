package ma.enset.bank;
import org.springframework.stereotype.Component; import org.springframework.graphql.execution.*; import graphql.GraphQLError; import graphql.GraphqlErrorBuilder; import graphql.schema.*; import java.util.NoSuchElementException;
@Component public class GraphErrors extends DataFetcherExceptionResolverAdapter {
 protected GraphQLError resolveToSingleError(Throwable e,DataFetchingEnvironment env){
 if(e instanceof NoSuchElementException || e instanceof IllegalArgumentException)return GraphqlErrorBuilder.newError(env).errorType(e instanceof NoSuchElementException?ErrorType.NOT_FOUND:ErrorType.BAD_REQUEST).message(e.getMessage()).build();return null;
 }
}
