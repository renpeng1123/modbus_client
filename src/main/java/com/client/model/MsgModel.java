package com.client.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MsgModel {
        //型号
        public String version;

        //实时数据
        public String data;

        public static String[] getAllField(){
                String[] fields ={"version","data"};
                return fields;
        }

}
