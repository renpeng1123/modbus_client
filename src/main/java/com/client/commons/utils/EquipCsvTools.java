package com.client.commons.utils;

import com.client.model.EquipModel;
import com.opencsv.bean.*;
import lombok.Data;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;

import java.io.*;
import java.nio.charset.Charset;
import java.util.List;

@Log4j2
@Data
@Configuration
public class EquipCsvTools {

    /**
     * 基于位置映射的写入
     * isOverWrite 是否覆盖  true：覆盖  false：不覆盖(继续写入，添加数据)
     */

    public static void beanToCsvByPosition(String fileName, List<EquipModel> list,boolean isOverWrite) throws Exception {
        OutputStreamWriter writer = null;
        if(!isOverWrite){
            writer = new OutputStreamWriter(new FileOutputStream(fileName), Charset.forName("UTF-8"));
        }else{
            writer = new OutputStreamWriter(new FileOutputStream(fileName,true), Charset.forName("UTF-8"));
        }
        ColumnPositionMappingStrategy<EquipModel> strategy = new ColumnPositionMappingStrategy();
        // 未指定的列不写入
        String[] columns =  EquipModel.getAllField();
        strategy.setColumnMapping(columns);
        strategy.setType(EquipModel.class);
        StatefulBeanToCsv<EquipModel> statefulBeanToCsv = new StatefulBeanToCsvBuilder<EquipModel>(writer)
                .withMappingStrategy(strategy)
                .withApplyQuotesToAll(false)
                .build();
        statefulBeanToCsv.write(list);
        writer.close();
    }


    /**
     * 基于位置映射的读取
     * @throws Exception
     */
    public static List<EquipModel> csvToBeanByPosition(String fileName) throws Exception {
        InputStreamReader reader = new InputStreamReader(new FileInputStream(fileName), Charset.forName("UTF-8"));
        // 不需要标题行，列的顺序通过列位置映射指定
        ColumnPositionMappingStrategy<EquipModel> strategy = new ColumnPositionMappingStrategy();
        String[] columns =  EquipModel.getAllField();
        strategy.setColumnMapping(columns);
        strategy.setType(EquipModel.class);
        CsvToBean<EquipModel> csvToBean = new CsvToBeanBuilder<EquipModel>(reader)
                .withMappingStrategy(strategy)
                .build();
        List<EquipModel> list = csvToBean.parse();
//        for (EquipModel equipModel : list) {
//            System.out.println(JSON.toJSONString(equipModel));
//        }
        reader.close();
        return list;
    }


    public static void isExist(String path) throws IOException {
        File file = new File(path);
        //判断文件夹是否存在,如果不存在则创建文件夹
        if (!file.exists()) {
            file.createNewFile();//创建文件
        }
    }


//    public static void main(String[] args) throws Exception {
//        获取文件的相对路径  可在控制台打印查看输出结果
//        String filePath = ResourceUtils.getFile("classpath:QT/test.csv").getPath();
//        log.info("filePath: {}", filePath);
//        CsvToolsUtil.beanToCsvByPosition();
//        String fileName1 = "D:\\DeskTop\\test\\test2.csv";
//        List<EquipModel> list = CsvToolsUtil.csvToBeanByPosition(fileName1);
//        System.out.println(list);
//        String fileName = "D:\\DeskTop\\test\\test1.csv";
//        isExist(fileName);
//    }
}
