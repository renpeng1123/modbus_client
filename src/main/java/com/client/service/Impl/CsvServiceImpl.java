package com.client.service.Impl;

import com.client.commons.cache.SystemCache;
import com.client.commons.config.CsvProperties;
import com.client.commons.utils.EquipCsvTools;
import com.client.commons.utils.MsgCsvTools;
import com.client.model.EquipModel;
import com.client.model.MsgModel;
import com.client.service.CsvService;
import com.client.vo.EditEquipVO;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;


/**
 * 数据存储 服务实现类
 */
@Log4j2
@Service
@AllArgsConstructor
public class CsvServiceImpl implements CsvService {

    @Resource
    private CsvProperties csvProperties;

    @Resource
    private SystemCache systemCache;

    @Override
    public List<EquipModel> equipInit() throws Exception {
        List<EquipModel> list = new ArrayList<EquipModel>();
        list.add(new EquipModel(1, "ACC797", "震动传感器", "K1021-V-1", "3到5000HZ", "10", "100"));
        list.add(new EquipModel(2, "ACC797", "震动传感器", "K1021-V-2", "3到5000HZ", "10", "100"));
        list.add(new EquipModel(3, "ACC797", "震动传感器", "K1041-V-1", "3到5000HZ", "10", "100"));
        list.add(new EquipModel(4, "ACC797", "震动传感器", "K1041-V-2", "3到5000HZ", "10", "100"));
        list.add(new EquipModel(5, "PX409", "压力传感器", "K1021-P-1", "0.3MPa—3MPa", "10", "100"));
        list.add(new EquipModel(6, "PX409", "压力传感器", "K5011-P-1", "0.3MPa—3MPa", "10", "100"));
        list.add(new EquipModel(7, "PR-21", "温度传感器", "K103-T-1 ", "负20到正85", "10", "100"));
        list.add(new EquipModel(8, "PR-21", "温度传感器", "K1021-T-1", "负20到正85", "10", "100"));
        list.add(new EquipModel(9, "PR-21", "温度传感器", "K5011-T-1", "负20到正85", "10", "100"));
        list.add(new EquipModel(10, "PR-21", "温度传感器", "K5012-T-1", "负20到正85", "10", "100"));
        list.add(new EquipModel(11, "FMG70B", "流量传感器", "K5044-Q-1", "最低导电率 50us/cm", "10", "100"));
        list.add(new EquipModel(12, "KLD-Z-X", "油质传感器", "K5045", "50—300ml/min", "10", "100"));
        list.add(new EquipModel(13, "Sfrer720", "电压传感器", "K103-AC-1", "380VAC", "10", "100"));
        list.add(new EquipModel(14, "DC", "电流传感器", "K103-11-1", "5A", "10", "100"));
        list.add(new EquipModel(15, "FL", "冷却风量传感器", "K4", "50CFM ", "10", "100"));
        String url = csvProperties.getCsvUrl() + csvProperties.getEquipTable();
        EquipCsvTools.isExist(url);
        EquipCsvTools.beanToCsvByPosition(url, list, false);
        return list;
    }

    @Override
    public List<EquipModel> readEquip() throws Exception {
        String csvName = systemCache.getCsvName();
        String url = csvProperties.getCsvUrl() + csvName;
        List<EquipModel> list = EquipCsvTools.csvToBeanByPosition(url);
        return list;
    }

    @Override
    public List<EquipModel> getAllEquip() throws Exception {
        String url = csvProperties.getCsvUrl() + csvProperties.getEquipTable();
        List<EquipModel> list = EquipCsvTools.csvToBeanByPosition(url);
        return list;
    }

    @Override
    public void editEquip(EditEquipVO equipVOs) throws Exception {
//        String url = csvProperties.getCsvUrl()+csvProperties.getEquipTable();
//        List<EquipModel> list = CsvToolsUtil.csvToBeanByPosition(url);
//        Map<Integer,Object> equipModelMap = list.stream().collect(Collectors.toMap(EquipModel::getId, Function.identity()));
//        List<EquipModel> editList = equipVOs.getEquipModels();
//        Map<Integer,Object> editMap = editList.stream().collect(Collectors.toMap(EquipModel::getId, Function.identity()));
        String url = csvProperties.getCsvUrl() + csvProperties.getEquipTable();
        EquipCsvTools.isExist(url);
        EquipCsvTools.beanToCsvByPosition(url, equipVOs.getEquipModels(), false);

    }

    @Override
    public void addEquip(EditEquipVO equipVOs) throws Exception {
        List<EquipModel> list = new ArrayList<>();
        String url = csvProperties.getCsvUrl() + csvProperties.getEquipTable();
        List<EquipModel> all = EquipCsvTools.csvToBeanByPosition(url);
        for (int i = 0; i < equipVOs.getEquipModels().size(); i++) {
            EquipModel equipModel = equipVOs.getEquipModels().get(i);
            equipModel.setId(all.size() + i + 1);
            list.add(equipModel);
        }
        EquipCsvTools.beanToCsvByPosition(url, list, true);
    }

    @Override
    public void saveMsg(MsgModel msgModel) throws Exception {
        String url = csvProperties.getCsvUrl() + csvProperties.getEquipMessage();
        EquipCsvTools.isExist(url);
        MsgCsvTools.saveMsg(url, msgModel);
    }
}