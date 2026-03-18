package net.kite.service;


import io.grpc.stub.StreamObserver;
import jakarta.persistence.Entity;
import net.kite.StockRequest;
import net.kite.StockResponse;
import net.kite.StockTradingServiceGrpc;
import net.kite.entity.EntityStock;
import net.kite.repo.RepoEntityStock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.server.service.GrpcService;

import java.time.LocalDateTime;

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

    //StreamObserver<StockResponse> responseObserver  =>
    // To sendRequest  onNext
    //

}
