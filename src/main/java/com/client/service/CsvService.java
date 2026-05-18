package com.client.service;


import com.client.model.EquipModel;
import com.client.model.MsgModel;
import com.client.vo.EditEquipVO;
import java.util.List;

/**
 *csv文件服务
 */

public interface CsvService {

    List<EquipModel> equipInit() throws Exception;

    List<EquipModel> readEquip() throws Exception;

    List<EquipModel> getAllEquip() throws Exception;

    void editEquip(EditEquipVO equipVOs) throws Exception;

    void addEquip(EditEquipVO equipVOs) throws Exception;

    void saveMsg(MsgModel msgModel) throws Exception;


}