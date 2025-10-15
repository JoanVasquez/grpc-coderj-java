package greeting.server;

import com.proto.greeting.GreetingRequest;
import com.proto.greeting.GreetingResponse;
import com.proto.greeting.GreetingServiceGrpc;
import io.grpc.stub.StreamObserver;

public class GreetingServerImpl extends GreetingServiceGrpc.GreetingServiceImplBase {

    @Override
    public void greet(GreetingRequest request, StreamObserver<GreetingResponse> responseStreamObserver) {
        responseStreamObserver
                .onNext(GreetingResponse.newBuilder().setResult("Hello " + request.getFirstName()).build());
        responseStreamObserver.onCompleted();
    }

    @Override
    public void greetManyTimes(GreetingRequest greetingRequest, StreamObserver<GreetingResponse> responseStreamObserver) {
        GreetingResponse response = GreetingResponse.newBuilder().setResult("Hello " + greetingRequest.getFirstName()).build();

        for (int i = 0; i < 10; i++) {
            responseStreamObserver.onNext(response);
        }

        responseStreamObserver.onCompleted();
    }

    @Override
    public StreamObserver<GreetingRequest> longGreet(StreamObserver<GreetingResponse> responseStreamObserver) {
        StringBuilder sb = new StringBuilder();

        return new StreamObserver<GreetingRequest>() {
            @Override
            public void onNext(GreetingRequest greetingRequest) {
                sb.append("Hello ");
                sb.append(greetingRequest.getFirstName());
                sb.append("\n");
            }

            @Override
            public void onError(Throwable throwable) {
                responseStreamObserver.onError(throwable);
            }

            @Override
            public void onCompleted() {
                responseStreamObserver.onNext(GreetingResponse.newBuilder().setResult(sb.toString()).build());
                responseStreamObserver.onCompleted();
            }
        };
    }
}
