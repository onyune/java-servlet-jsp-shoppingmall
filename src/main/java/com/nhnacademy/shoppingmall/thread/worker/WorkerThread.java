package com.nhnacademy.shoppingmall.thread.worker;


import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WorkerThread extends Thread{
    private final RequestChannel requestChannel;

    public WorkerThread(RequestChannel requestChannel) {
        this.requestChannel = requestChannel;
    }

    @Override
    public void run() {
        while (true){
            try {
                ChannelRequest channelRequest = requestChannel.getRequest();
                channelRequest.execute();
            } catch (InterruptedException e) {
                log.error("WorkerThread interrupted", e);
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("WorkerThread 처리 중 오류",e);
            }
        }
    }

}
