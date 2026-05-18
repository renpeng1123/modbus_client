package com.client.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipModel {
        public Integer id;

        //型号
        public String version;

        //名称
        public String name;

        //安装位置
        public String site;

        //规格
        public String specification;

        //最大值
        public String max;

        //最小值
        public String min;


        public static String[] getAllField(){
                String[] fields ={"id","version","name","site","specification","max","min"};
                return fields;
        }

}
