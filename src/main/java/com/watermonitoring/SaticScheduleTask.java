package com.watermonitoring;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.watermonitoring.entity.Setting;
import com.watermonitoring.mqtt.MqttPushClient;
import com.watermonitoring.service.ISettingService;
import com.watermonitoring.websocket.WebSocketServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Configuration      //1.主要用于标记配置类，兼备Component的效果。
@EnableScheduling   // 2.开启定时任务
public class SaticScheduleTask {
    int flag=0;
    int device1flag=0;
    int device2flag=0;

    @Autowired
    private MqttPushClient mqttPushClient;

    @Autowired
    private WebSocketServer webSocketServer;

    @Autowired
    private ISettingService settingService;

    //3.添加定时任务
    @Scheduled(cron = "0 */1 * * * ?")
    private void configureTasks() throws IOException {
        String[] weekDays = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        Calendar cal = Calendar.getInstance();
        cal.setTime(new Date());
        int w = cal.get(Calendar.DAY_OF_WEEK) - 1;
        if (w < 0){w = 0;}
        List<Setting> settinglist = settingService.list(new QueryWrapper<Setting>().eq("date",weekDays[w]));
        if (settinglist.size()==0){
            mqttPushClient.publish("flow_r",String.format("%05d",5)+"#");
            try
            {
                Thread.sleep(10000);//单位：毫秒
            } catch (Exception e) {
            }
            mqttPushClient.publish("flow_r",String.format("%05d",5)+"*");
        }else{
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm");
            String datestr = simpleDateFormat.format(date);
            for (Setting setting:settinglist){
                if (datestr.compareTo(setting.getStarttime())>=0&&setting.getEndtime().compareTo(datestr)>=0){
                    flag=1;
                    if (setting.getId().equals("1")){
                        device1flag=1;
                        mqttPushClient.publish("flow_r",String.format("%05d",setting.getTimemax())+"#");
                        try
                        {
                            Thread.sleep(5000);//单位：毫秒
                        } catch (Exception e) {
                        }
                    }
                    if (setting.getId().equals("2")){
                        device2flag=1;
                        mqttPushClient.publish("flow_r",String.format("%05d",setting.getTimemax())+"*");
                        try
                        {
                            Thread.sleep(5000);//单位：毫秒
                        } catch (Exception e) {
                        }
                    }
                }
            }
            if (device1flag==1&&device2flag==0){
                try
                {
                    Thread.sleep(5000);//单位：毫秒
                } catch (Exception e) {
                }
                mqttPushClient.publish("flow_r",String.format("%05d",5)+"*");
            }
            if (device1flag==0&&device2flag==1){
                try
                {
                    Thread.sleep(5000);//单位：毫秒
                } catch (Exception e) {
                }
                mqttPushClient.publish("flow_r",String.format("%05d",5)+"#");
            }
            if (flag==0){
                mqttPushClient.publish("flow_r",String.format("%05d",5)+"#");
                try
                {
                    Thread.sleep(5000);//单位：毫秒
                } catch (Exception e) {
                }
                mqttPushClient.publish("flow_r",String.format("%05d",5)+"*");
            }
            flag=0;
            device2flag=0;
            device1flag=0;
        }
    }

//    //3.添加定时任务
//    @Scheduled(cron = "0 */1 * * * ?")
//    private void configureTasks1() {
////        System.err.println("执行静态定时任务时间: " + LocalDateTime.now());
//        mqttPushClient.publish("time1","22222");
//    }
}
