package net.kite.service;


import net.kite.StockRequest;
import net.kite.StockResponse;
import net.kite.StockTradingServiceGrpc;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.stereotype.Service;

@Service
public class StockClientService {

    private final StockTradingServiceGrpc.StockTradingServiceBlockingStub serviceBlockingStub;

    public StockClientService(GrpcChannelFactory channelFactory) {
        this.serviceBlockingStub = StockTradingServiceGrpc.newBlockingStub(
                channelFactory.createChannel("stock-trading-server")
        );
    }


    //Unary call
    public StockResponse getStockPrice(String stockSymbol) {
        StockRequest request = StockRequest.newBuilder()
                .setStockSymbol(stockSymbol)
                .build();  // ← this was missing
        return serviceBlockingStub.getStockPrice(request);
    }

}
