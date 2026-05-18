package com.client.commons.utils;

import com.client.model.MsgModel;
import com.opencsv.bean.*;
import lombok.Data;
import lombok.extern.log4j.Log4j2;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

@Log4j2
@Data
@Configuration
public class MsgCsvTools {

    /**
     * 基于位置映射的写入
     */

    public static void saveMsg(String fileName,MsgModel msgModel) throws Exception {
        List<MsgModel> list = new ArrayList<>();
        list.add(msgModel);
        OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(fileName,true), Charset.forName("UTF-8"));;
        ColumnPositionMappingStrategy<MsgModel> strategy = new ColumnPositionMappingStrategy();
        // 未指定的列不写入
        String[] columns =  MsgModel.getAllField();
        strategy.setColumnMapping(columns);
        strategy.setType(MsgModel.class);
        StatefulBeanToCsv<MsgModel> statefulBeanToCsv = new StatefulBeanToCsvBuilder<MsgModel>(writer)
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
    public static List<MsgModel> readMsg(String fileName) throws Exception {
        InputStreamReader reader = new InputStreamReader(new FileInputStream(fileName), Charset.forName("UTF-8"));
        // 不需要标题行，列的顺序通过列位置映射指定
        ColumnPositionMappingStrategy<MsgModel> strategy = new ColumnPositionMappingStrategy();
        String[] columns =  MsgModel.getAllField();
        strategy.setColumnMapping(columns);
        strategy.setType(MsgModel.class);
        CsvToBean<MsgModel> csvToBean = new CsvToBeanBuilder<MsgModel>(reader)
                .withMappingStrategy(strategy)
                .build();
        List<MsgModel> list = csvToBean.parse();
        reader.close();
        return list;
    }

}
