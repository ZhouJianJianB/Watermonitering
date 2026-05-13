package com.watermonitoring.entity;

import java.time.LocalDateTime;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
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
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Setting implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;

    private String date;

    private String starttime;

    private String endtime;

    private Integer flowmax;

    private Integer timemax;


}
