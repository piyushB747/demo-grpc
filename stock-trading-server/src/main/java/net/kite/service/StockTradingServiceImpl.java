package net.kite.service;


import io.grpc.stub.StreamObserver;
import jakarta.persistence.Entity;
import net.kite.*;
import net.kite.entity.EntityStock;
import net.kite.repo.RepoEntityStock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.server.service.GrpcService;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@GrpcService    //Then This class will be exposed by grpc as grpcService
public class StockTradingServiceImpl extends StockTradingServiceGrpc.StockTradingServiceImplBase {

    @Autowired
    private RepoEntityStock repoEntityStock;

    @Override
    public void getStockPrice(StockRequest request, StreamObserver<StockResponse> responseObserver) {

        String symbolName = request.getStockSymbol();
        EntityStock stockEntity = repoEntityStock.findByStockSymbol(symbolName);

        // Use grpc Builder map stockEntity to stockSYmbro
       StockResponse response = StockResponse.newBuilder()
                .setStockSymbol(stockEntity.getStockSymbol())
                .setPrice(stockEntity.getPrice().doubleValue())
                .setTimestamp(stockEntity.getLasUpdate()!=null?stockEntity.getLasUpdate().toString():
                                LocalDateTime.now().toString()
                        ).build();


       responseObserver.onNext(response);
       responseObserver.onCompleted();
    }

    @Override
    public void subscribeToStockPrice(StockRequest request, StreamObserver<StockResponse> responseObserver) {
        String symbol = request.getStockSymbol();
        Random random = new Random();
        try {
            for (int i = 0; i < 10; i++) {
                StockResponse response = StockResponse.newBuilder()
                        .setStockSymbol(symbol)
                        .setPrice(random.nextDouble(200))
                        .setTimestamp(Instant.now().toString())
                        .build();

                responseObserver.onNext(response);
                TimeUnit.SECONDS.sleep(1);
            }
            responseObserver.onCompleted();

        } catch (Exception ex) {
            responseObserver.onError(ex);
        }
    }


    @Override
    public StreamObserver<StockOrder> bulkStockOrdering(StreamObserver<OrderSummary> responseObserver) {
        return new StreamObserver<StockOrder>() {

            private int totalorders =0;
            private double totalAmounts=0;
            private int successCount=0;
            @Override
            public void onNext(StockOrder value) {
                totalorders  ++;
                totalAmounts += value.getPrice()* value.getQuantity();
                successCount ++;
                System.out.println("Received Order "+value);
            }

            @Override
            public void onError(Throwable t) {
                System.out.println("Server Unable process to request "+t.getMessage());

            }

            @Override
            public void onCompleted() {
                OrderSummary summary = OrderSummary.newBuilder()
                        .setTotalOrders(totalorders)
                        .setSuccessCount(successCount)
                        .setTotalAmount(totalAmounts)
                        .build();

                responseObserver.onNext(summary);
                responseObserver.onCompleted();

            }
        };
    }
}
