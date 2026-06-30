package com.zosoftware.solid.bean;

import static com.zosoftware.solid.utils.BleUtil.readUUID1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;

import com.zosoftware.solid.utils.BleUtil;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Record {
    private static final String TAG = "record ";
    public String name; //姓名
    public String gender; //性别
    public String age; //年龄
    public String height; //身高
    public String weight; //体重
    public String BMI; //BMI指数
    public String record_date; //记录日期
    public String department; //科别
    public String ward; //病房
    public String record_number; //病历号
    public String ASA; //ASA分级
    public boolean is_emergency; //急诊或择期
    public boolean is_preoperative_fasting; //是否术前禁食
    public String preoperative_diagnosis; //术前诊断
    public String scheduled_surgery; //拟施手术
    public String pre_medication; //麻醉前用药
    public String surgery_position; //手术体位
    public String preoperative_special_situation; //术前特殊情况
    public boolean is_general_anesthesia; //是否全身麻醉
    public int induction_method; //诱导方法 0:快速诱导; 1:慢诱导; 2:清醒气管插管
    public boolean is_trachea_intubated; //是否气管插管
    public int intubation_position; //插管部位 0:气管内; 1:支气管内左; 2:支气管内右; 3:经口; 4:经鼻; 5:经气管造口
    public String intubation_type; //插管类型
    public String intubation_depth; //插管深度(cm)
    public boolean is_intubation_cuffed; //是否套囊
    public boolean is_throat_masked; //是否喉罩
    public String throat_mask_type; //喉罩类型
    public String maintenance_method; //维持方法
    public boolean is_anesthetic_cared; //是否麻醉监护
    public boolean is_spinal_anesthesia; //椎管内麻醉
    public int anesthesia_position; //椎管内麻醉部位 0:腰麻; 1:硬膜外麻醉; 2:腰硬联合麻醉; 3:骶麻
    public String puncture_point; // 椎管内麻醉穿刺点
    public boolean is_anesthesia_cathetered; //椎管内麻醉是否置管
    public String anesthesia_catheter_depth; //椎管内麻醉置管深度
    public String anesthesia_level; //椎管内麻醉平面
    public String anesthesia_medication; //椎管内麻醉药品
    public boolean is_regional_blocked; //是否区域阻滞
    public String block_position; //阻滞部位
    public String block_range; //阻滞范围
    public boolean is_block_cathetered; //是否阻滞置管
    public String block_catheter_depth; //阻滞置管深度
    public String block_medication; //阻滞药品
    public boolean is_procedures_invasive; //是否有创操作
    public int procedures_type; //有创操作类型 0:动脉穿刺置管; 1:深静脉穿刺置管; 2:其他
    public String other_invasive_procedures; //其他有创操作
    public String remark0; //麻醉备注0

    public int extubation_location; //拔管地点 0:手术室; 1:带气管插管回病房或ICU; 2:麻醉后恢复室,拔管时间
    public String operating_room_number; //手术室
    public String ward_or_icu_number; //病房或ICU
    public String recovery_room_number; //恢复室
    public String extubation_time; //拔管时间
    public boolean preextubation_work0; //拔管前工作0是否完成
    public boolean preextubation_work1; //拔管前工作0是否完成
    public boolean preextubation_work2; //拔管前工作0是否完成
    public boolean is_muscle_recovered; //肌力是否恢复
    public boolean has_cough_reflex; //有无咳嗽吞咽反射
    public int consciousness; //意识 0:清醒; 1:嗜睡; 2:麻醉状态; 3:谵妄; 4:昏迷
    public boolean has_controlled_analgesia; //患者是否有自控镇痛
    public String level_range; //麻醉平面/阻滞范围
    public int direction; //患者离室去向 0:麻醉后恢复室/AICU 1:ICU; 2:直接回病房; 3:门/急诊观察室; 4:离院
    public String modified_aldrete_score; //麻醉后恢复评分
    public String remark1; //离室备注

    public boolean has_special_situation; //有无特殊情况
    public String special_situation; //特殊情况说明

    public String operate_methods; //手术方式
    public String anesthesia_methods; //麻醉方式
    public String operate_doctor; //手术医师
    public String anesthesia_doctor; //麻醉医师
    public String anesthesia_nurse; //麻醉护士
    public String device_nurse; //器械护士
    public String itinerant_nurse; //巡回护士

    public List<String> medicationList = new ArrayList<>();
    public List<String> infusionList = new ArrayList<>();
    public List<String> sbpList = new ArrayList<>();
    public List<String> dbpList = new ArrayList<>();
    public List<String> mapList = new ArrayList<>();
    public List<String> ppList = new ArrayList<>();
    public List<String> tempList = new ArrayList<>();
    public String anesthesia_begin; //麻醉开始时间
    public String operate_begin; //
    public String operate_end; //
    public String out_time; //
    public String in_time; //
    public String remark2; //术中监测备注


    public long anesthesia_begin_ms;   // 开始时间戳
    public long anesthesia_end_ms;     // 结束时间戳（0=未结束）

    @Override
    public String toString() {
        return "Record{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age='" + age + '\'' +
                ", height='" + height + '\'' +
                ", weight='" + weight + '\'' +
                ", BMI='" + BMI + '\'' +
                ", record_date='" + record_date + '\'' +
                ", department='" + department + '\'' +
                ", ward='" + ward + '\'' +
                ", record_number='" + record_number + '\'' +
                ", ASA='" + ASA + '\'' +
                ", is_emergency='" + is_emergency + '\'' +
                ", is_preoperative_fasting='" + is_preoperative_fasting + '\'' +
                ", preoperative_diagnosis='" + preoperative_diagnosis + '\'' +
                ", scheduled_surgery='" + scheduled_surgery + '\'' +
                ", pre_medication='" + pre_medication + '\'' +
                ", surgery_position='" + surgery_position + '\'' +
                ", preoperative_special_situation='" + preoperative_special_situation + '\'' +
                ", is_general_anesthesia='" + is_general_anesthesia + '\'' +
                ", induction_method='" + induction_method + '\'' +
                ", is_trachea_intubated='" + is_trachea_intubated + '\'' +
                ", intubation_position='" + intubation_position + '\'' +
                ", intubation_type='" + intubation_type + '\'' +
                ", intubation_depth='" + intubation_depth + '\'' +
                ", is_intubation_cuffed='" + is_intubation_cuffed + '\'' +
                ", is_throat_masked='" + is_throat_masked + '\'' +
                ", throat_mask_type='" + throat_mask_type + '\'' +
                ", maintenance_method='" + maintenance_method + '\'' +
                ", is_anesthetic_cared='" + is_anesthetic_cared + '\'' +
                ", is_spinal_anesthesia='" + is_spinal_anesthesia + '\'' +
                ", anesthesia_position='" + anesthesia_position + '\'' +
                ", puncture_point='" + puncture_point + '\'' +
                ", is_anesthesia_cathetered='" + is_anesthesia_cathetered + '\'' +
                ", anesthesia_catheter_depth='" + anesthesia_catheter_depth + '\'' +
                ", anesthesia_level='" + anesthesia_level + '\'' +
                ", anesthesia_medication='" + anesthesia_medication + '\'' +
                ", is_regional_blocked='" + is_regional_blocked + '\'' +
                ", block_position='" + block_position + '\'' +
                ", block_range='" + block_range + '\'' +
                ", is_block_cathetered='" + is_block_cathetered + '\'' +
                ", block_catheter_depth='" + block_catheter_depth + '\'' +
                ", block_medication='" + block_medication + '\'' +
                ", is_procedures_invasive='" + is_procedures_invasive + '\'' +
                ", procedures_type='" + procedures_type + '\'' +
                ", other_invasive_procedures='" + other_invasive_procedures + '\'' +
                ", remark0='" + remark0 + '\'' +
                ", extubation_location='" + extubation_location + '\'' +
                ", operating_room_number='" + operating_room_number + '\'' +
                ", ward_or_icu_number='" + ward_or_icu_number + '\'' +
                ", recovery_room_number='" + recovery_room_number + '\'' +
                ", extubation_time='" + extubation_time + '\'' +
                ", preextubation_work0='" + preextubation_work0 + '\'' +
                ", preextubation_work1='" + preextubation_work1 + '\'' +
                ", preextubation_work2='" + preextubation_work2 + '\'' +
                ", is_muscle_recovered='" + is_muscle_recovered + '\'' +
                ", has_cough_reflex='" + has_cough_reflex + '\'' +
                ", consciousness='" + consciousness + '\'' +
                ", has_controlled_analgesia='" + has_controlled_analgesia + '\'' +
                ", level_range='" + level_range + '\'' +
                ", direction='" + direction + '\'' +
                ", modified_aldrete_score='" + modified_aldrete_score + '\'' +
                ", remark1='" + remark1 + '\'' +
                ", has_special_situation='" + has_special_situation + '\'' +
                ", special_situation='" + special_situation + '\'' +
                ", operate_methods='" + operate_methods + '\'' +
                ", anesthesia_methods='" + anesthesia_methods + '\'' +
                ", operate_doctor='" + operate_doctor + '\'' +
                ", anesthesia_doctor='" + anesthesia_doctor + '\'' +
                ", anesthesia_nurse='" + anesthesia_nurse + '\'' +
                ", device_nurse='" + device_nurse + '\'' +
                ", anesthesia_nurse='" + anesthesia_nurse + '\'' +
                ", itinerant_nurse='" + itinerant_nurse + '\'' +
                ", anesthesia_begin='" + anesthesia_begin + '\'' +
                ", operate_begin='" + operate_begin + '\'' +
                ", operate_end='" + operate_end + '\'' +
                ", out_time='" + out_time + '\'' +
                ", in_time='" + in_time + '\'' +
                '}';
    }
}
