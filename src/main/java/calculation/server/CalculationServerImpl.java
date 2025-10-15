package calculation.server;

import com.proto.calculation.*;
import io.grpc.stub.StreamObserver;

public class CalculationServerImpl extends CalculationServiceGrpc.CalculationServiceImplBase {

    @Override
    public void sum(SumRequest request, StreamObserver<SumResponse> responseStreamObserver) {
        responseStreamObserver.onNext(SumResponse.newBuilder().setResult(request.getX() + request.getY()).build());
        responseStreamObserver.onCompleted();
    }

    @Override
    public void prime(PrimeNumberRequest request, StreamObserver<PrimeNumberResponse> responseStreamObserver) {
        int number = request.getNum();
        int divisor = 2;

        while(number > 1) {
            if(number % divisor == 0) {
                number = number / divisor;
                responseStreamObserver.onNext(PrimeNumberResponse.newBuilder().setResult(divisor).build());
            } else {
                ++divisor;
            }
        }

        responseStreamObserver.onCompleted();

    }

}
