package net.kite.service;


import io.grpc.stub.StreamObserver;
import net.kite.*;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.stereotype.Service;

@Service
public class StockClientStreamingService {

    private final StockTradingServiceGrpc.StockTradingServiceStub stockTradingServiceStub;

    public StockClientStreamingService(GrpcChannelFactory channelFactory) {
        this.stockTradingServiceStub = StockTradingServiceGrpc.newStub(
                channelFactory.createChannel("stock-trading-server")
        );
    }

    public void subscribeToStockPrice(String stockSymbol) {
        StockRequest request = StockRequest.newBuilder()
                .setStockSymbol(stockSymbol)
                .build();  // ← this was missing

         stockTradingServiceStub.subscribeToStockPrice(request, new StreamObserver<StockResponse>() {
            @Override
            public void onNext(StockResponse value) {
                System.out.println("Stock Price update: "+value.getStockSymbol()+" "
                +" Price: "+value.getPrice()+" "+
                "  Time : "+value.getTimestamp());

            }

            @Override
            public void onError(Throwable t) {
                System.out.println("Error: "+t.getMessage());
            }

            @Override
            public void onCompleted() {
                System.out.println("Stock Price Stream Live Updated Completed.");
            }
        });
    }


    public void placeBulkOrder(){

        StreamObserver<OrderSummary> responseObserver = new StreamObserver<OrderSummary>() {
            @Override
            public void onNext(OrderSummary value) {
                System.out.println("Order Summary is received from server: ");
                System.out.println("Total Orders : "+value.getTotalOrders());
                System.out.println("Successful Orders: "+value.getSuccessCount());
                System.out.println("Total Amounts: "+value.getTotalAmount());
            }

            @Override
            public void onError(Throwable t) {
                System.out.println("Got error "+t.getMessage());
            }

            @Override
            public void onCompleted() {
                System.out.println("Stream completed!");
            }
        };

       StreamObserver<StockOrder> requestObserver = stockTradingServiceStub.bulkStockOrdering(responseObserver);
        //  send multiple stockorder
        //message or request Multiple stream of message
        try{
            requestObserver.onNext(
                    StockOrder.newBuilder()
                            .setOrderId("1")
                            .setOrderType("SELL")
                            .setPrice(100)
                            .setQuantity(2)
                            .setOrderSymbol("abc")
                            .build()
            );
            requestObserver.onNext(
                    StockOrder.newBuilder()
                            .setOrderId("2")
                            .setOrderType("SELL")
                            .setPrice(100)
                            .setQuantity(1)
                            .setOrderSymbol("pqr")
                            .build()
            );
            requestObserver.onNext(
                    StockOrder.newBuilder()
                            .setOrderId("3")
                            .setOrderType("BUY")
                            .setPrice(200)
                            .setQuantity(3)
                            .setOrderSymbol("tech")
                            .build()
            );

            //done Sending orders!
            requestObserver.onCompleted();

        }catch (Exception ex){ requestObserver.onError(ex);
        }

    }

}
