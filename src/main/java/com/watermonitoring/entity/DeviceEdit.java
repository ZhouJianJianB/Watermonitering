package com.watermonitoring.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceEdit {
    private String editbeforeid;
    private String id;
    private String address;
}
