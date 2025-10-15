package calculation.client;

import com.proto.calculation.CalculationServiceGrpc;
import com.proto.calculation.PrimeNumberRequest;
import com.proto.calculation.SumRequest;
import com.proto.calculation.SumResponse;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class CalculationClient {
    private static void doSum(ManagedChannel channel) {
        System.out.println("Enter doSum");
        CalculationServiceGrpc.CalculationServiceBlockingStub stub = CalculationServiceGrpc.newBlockingStub(channel);
        SumResponse response = stub.sum(SumRequest.newBuilder().setX(5).setY(5).build());

        System.out.println("Printing " + response.getResult());
    }

    private static void doPrimeNumber(ManagedChannel channel) {
        System.out.println("Enter doPrimeNumber");
        CalculationServiceGrpc.CalculationServiceBlockingStub stub = CalculationServiceGrpc.newBlockingStub(channel);
        stub.prime(PrimeNumberRequest.newBuilder().setNum(120).build()).forEachRemaining(response -> {
            System.out.println("Prime number is " + response.getResult());
        });
    }

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Need one argument to work");
            return;
        }

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50052)
                .usePlaintext()
                .build();

        switch (args[0]) {
            case "sum":
                doSum(channel);
                break;
            case "prime_number":
                doPrimeNumber(channel);
                break;
            default:
                System.out.println("Keyword invalid " + args[0]);
        }

        System.out.println("Shutting down");

        channel.shutdown();
    }
}