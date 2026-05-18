package com.client.controller;


import com.client.model.EquipModel;
import com.client.model.MsgModel;
import com.client.service.CsvService;
import com.client.vo.EditEquipVO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.xmlbeans.impl.common.SystemCache;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


/**
 * <p>
 */
@Slf4j
@RequestMapping("/nacelle")
@AllArgsConstructor
@CrossOrigin
public class NacelleController {

//    private final SystemCache systemCache;
//
//    private final CsvService csvService;
//
//
//    @GetMapping(value = "/equipInit")
//    @ApiOperation(value = "设备csv文件初始化", notes = "设备csv文件初始化")
//    public List<EquipModel> csvInit () throws Exception {
//        List<EquipModel> list = csvService.equipInit();
//        return list;
//    }
//
//    @GetMapping(value = "/readEquip")
//    @ApiOperation(value = "读取设备文件", notes = "读取设备文件")
//    public List<EquipModel> readCsv () throws Exception {
//        List<EquipModel> list = csvService.readEquip();
//        return list;
//    }
//
//    @GetMapping(value = "/getAllEquip")
//    public List<EquipModel> getAllEquip () throws Exception {
//        List<EquipModel> list = csvService.getAllEquip();
//        return list;
//    }
//
//    @PostMapping(value = "/editEquipInfo")
//    @ApiOperation(value = "修改设备信息", notes = "修改设备信息")
//    public void editEquipInfo (@RequestBody EditEquipVO equipVOs) throws Exception {
//        csvService.editEquip(equipVOs);
//    }
//
//    @PostMapping(value = "/addEquip")
//    @ApiOperation(value = "添加设备", notes = "添加设备")
//    public void addEquip (@RequestBody EditEquipVO equipVOs) throws Exception {
//        csvService.addEquip(equipVOs);
//    }
//
//
//    @PostMapping(value = "/saveMsg")
//    @ApiOperation(value = "添加设备实时信息", notes = "添加设备实时信息")
//    public void saveMsg (@RequestBody MsgModel msgModel) throws Exception {
//        csvService.saveMsg(msgModel);
//    }

}
