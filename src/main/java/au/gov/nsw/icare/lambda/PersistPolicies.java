package au.gov.nsw.icare.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import java.util.Map;

public class PersistPolicies implements RequestHandler<Map<String, Object>, String> {

    @Override
    public String handleRequest(Map<String, Object> event, Context context) {
        // Use the LambdaLogger from the Context object for CloudWatch logs
        context.getLogger().log("Request ID: " + context.getAwsRequestId() + "\n");
        return "Persist policies function executed successfuly!";
    }
    
}