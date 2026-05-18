package com.client.commons.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 */

@Data
@Configuration
public class CsvProperties {
    /**
     * csv文件读取配置
     */
    @Value("${csv.url}")
    private String csvUrl;

    @Value("${csv.equipTable}")
    private String equipTable;

    @Value("${csv.equipMessage}")
    private String equipMessage ;

    @Value("${csv.warning}")
    private String warning ;


}