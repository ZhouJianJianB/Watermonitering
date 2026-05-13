package com.watermonitoring.entity;

import java.time.LocalDateTime;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author sorrymaker
 * @since 2021-11-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class DeviceData implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    private Float flow;

    private int time;

    private String uploadtime;


}
