package com.watermonitoring.mqtt;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.watermonitoring.entity.Device;
import com.watermonitoring.entity.DeviceData;
import com.watermonitoring.service.IDeviceDataService;
import com.watermonitoring.service.IDeviceService;
import com.watermonitoring.websocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
@Component
public class PushCallback implements MqttCallback {
    @Autowired
    private MqttConfiguration mqttConfiguration;

    @Autowired
    IDeviceDataService deviceDataService;
    @Autowired
    IDeviceService deviceService;

    HashMap<String, Integer> timeHashmap = new HashMap<>();
//    @Autowired
//    private DeviceService deviceService;
//    private static PushCallback pushCallback;
//
//    @PostConstruct //通过@PostConstruct实现初始化bean之前进行的操作
//    public void init() {
//        pushCallback = this;
//        pushCallback.deviceService = this.deviceService;
//        // 初始化时将已静态化的testService实例化
//    }


    @Override
    public void connectionLost(Throwable cause) {        // 连接丢失后，一般在这里面进行重连
        log.info("连接断开，正在重连");
        MqttPushClient mqttPushClient = mqttConfiguration.getMqttPushClient();
        if (null != mqttPushClient) {
            mqttPushClient.connect(mqttConfiguration.getHost(), mqttConfiguration.getClientid(), mqttConfiguration.getUsername(),
                    mqttConfiguration.getPassword(), mqttConfiguration.getTimeout(), mqttConfiguration.getKeepalive());
            log.info("已重连");
        }
    }

    /**
     * 发送消息，消息到达后处理方法
     *
     * @param token
     */
    @Override
    public void deliveryComplete(IMqttDeliveryToken token) {

    }

    /**
     * 订阅主题接收到消息处理方法
     *
     * @param topic
     * @param message
     */
    @Override
//    @Transactional(propagation = Propagation.REQUIRED)
    public void messageArrived(String topic, MqttMessage message) {
        // subscribe后得到的消息会执行到这里面,这里在控制台有输出
        log.info("接收消息主题 : " + topic);
//        log.info("接收消息Qos : " + message.getQos());
        log.info("接收消息内容 : " + new String(message.getPayload()));
        if (topic.equals("flow_s")) {
            String data = new String(message.getPayload());
            String[] dataarray = data.split("[:,]");
            String idstr=dataarray[0];
            if (dataarray[1].equals("OK")){
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("waterstate","off"));
            }
            if (dataarray[1].equals("wrong")) {
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("state","on"));
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("waterstate","on"));
                try{
                    WebSocketServer.sendInfo("id:"+idstr+",waterstate:"+"wrong");
                }catch(IOException e){
                    e.printStackTrace();
                }
            }
            if (dataarray[1].equals("time")) {
                String flowstr = dataarray[4];
                String timestr = dataarray[2];
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("state","on"));

                Date date = new Date();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String datestr = simpleDateFormat.format(date);

                try {
                    WebSocketServer.sendInfo("id:" + idstr + ",flow:" + flowstr + ",time:" + timestr + ",uploadtime:" + datestr);
                } catch (IOException e) {
                    e.printStackTrace();
                }

                int timeint = Integer.parseInt(timestr);
                Float flowfloat=Float.parseFloat(flowstr);

                deviceDataService.save(new DeviceData(idstr,flowfloat,timeint,datestr));
//                if (timestr.equals("0")) {
//                    if (!timeHashmap.containsKey(idstr) || timeHashmap.get(idstr)==0) {
//                        log.info("暂无用水");
//                    } else {
//                        Date date = new Date();
//                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
//                        String datestr = simpleDateFormat.format(date);
//
//                        deviceDataService.save(new DeviceData(idstr,flowfloat,timeHashmap.get(idstr),datestr));
//                        timeHashmap.put(idstr,0);
//                    }
//                } else {
//                    if (timeHashmap.containsKey(idstr)){
//                        Integer newtime=timeHashmap.get(idstr)+timeint;
//                        timeHashmap.put(idstr,newtime);
//                    }else{
//                        timeHashmap.put(idstr,timeint);
//                    }
//                }
            }
        }
        if (topic.equals("flow_s_2")) {
            String data = new String(message.getPayload());
            String[] dataarray = data.split("[:,]");
            String idstr=dataarray[0];
            if (dataarray[1].equals("OK")){
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("waterstate","off"));
            }
            if (dataarray[1].equals("wrong")) {
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("state","on"));
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("waterstate","on"));
                try{
                    WebSocketServer.sendInfo("id:"+idstr+",waterstate:"+"wrong");
                }catch(IOException e){
                    e.printStackTrace();
                }
            }
            if (dataarray[1].equals("time")) {
                String flowstr = dataarray[4];
                String timestr = dataarray[2];
                deviceService.update(new UpdateWrapper<Device>().eq("id",idstr).set("state","on"));

                Date date = new Date();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String datestr = simpleDateFormat.format(date);

                try {
                    WebSocketServer.sendInfo("id:" + idstr + ",flow:" + flowstr + ",time:" + timestr + ",uploadtime:" + datestr);
                } catch (IOException e) {
                    e.printStackTrace();
                }

                int timeint = Integer.parseInt(timestr);
                Float flowfloat=Float.parseFloat(flowstr);

                deviceDataService.save(new DeviceData(idstr,flowfloat,timeint,datestr));
//                if (timestr.equals("0")) {
//                    if (!timeHashmap.containsKey(idstr) || timeHashmap.get(idstr)==0) {
//                        log.info("暂无用水");
//                    } else {
//                        Date date = new Date();
//                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
//                        String datestr = simpleDateFormat.format(date);
//
//                        deviceDataService.save(new DeviceData(idstr,flowfloat,timeHashmap.get(idstr),datestr));
//                        timeHashmap.put(idstr,0);
//                    }
//                } else {
//                    if (timeHashmap.containsKey(idstr)){
//                        Integer newtime=timeHashmap.get(idstr)+timeint;
//                        timeHashmap.put(idstr,newtime);
//                    }else{
//                        timeHashmap.put(idstr,timeint);
//                    }
//                }
            }
        }
        if (topic.equals("flow_will")){
            String iddata = new String(message.getPayload());
            deviceService.update(new UpdateWrapper<Device>().eq("id",iddata).set("state","off"));
        }
    }

}