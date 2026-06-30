package com.zosoftware.solid.ui.home.record;

import android.view.View;

import com.zosoftware.solid.R;
import com.zosoftware.solid.bean.Record;
import com.zosoftware.solid.bean.User;
import com.zosoftware.solid.databinding.FragmentRecordBinding;
import com.zosoftware.solid.ui.AppFragment;
import com.zosoftware.solid.ui.home.record.dialog.AnesthesiaDialog;
import com.zosoftware.solid.utils.UserManager;
import com.zosoftware.solid.utils.Utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RecordFragment extends AppFragment<FragmentRecordBinding> implements View.OnClickListener {
    public void init() {
        checkboxOnClickListener();
//        binding.recordAdd.setOnClickListener(view -> {
//            recordInit();
//            Record new_record = new Record();
//            if (UserManager.getCurrentUser() != null) {
//                User user = UserManager.getCurrentUser();
//                if (user.recordList.isEmpty()) {
//                    user.recordList.add(new_record);
//                    user.rcd_ind = 0;
//                } else {
//                    user.recordList.add(new_record);
//                    user.rcd_ind += 1;
//                }
//            }
//            Utils.loginfo("new_record:" + new_record);
//            Utils.toastinfo(context,"record has added");
//        });
//
//        binding.pdfOutput.setOnClickListener(view -> {
//            Record record = new Record();
//            updateRecordData(record);
//            if (UserManager.getCurrentUser() != null) {
//                User user = UserManager.getCurrentUser();
//                updateUserData(record, user);
//                if (user.recordList.isEmpty()) {
//                    user.recordList.add(record);
//                    user.rcd_ind = 0;
//                } else {
//                    user.recordList.set(user.rcd_ind, record);
//                }
//            }
//            Utils.loginfo("record:" + record);
//            Utils.toastinfo(context,"record has been output");
//        });

    }
    @Override
    public void onResume() {
        super.onResume();
    }
    @Override
    public void initdata() {

    }
    @Override
    public void onClick(View view) {
        //checkboxRefresh();
        // 是否急诊
        if(view.getId() == R.id.emergency1) {
            binding.emergency0.setChecked(false);
        }
        if(view.getId() == R.id.emergency0) {
            binding.emergency1.setChecked(false);
        }
        // 是否术前禁食
        if(view.getId() == R.id.preoperative_fasting0) {
            binding.preoperativeFasting1.setChecked(false);
        }
        if(view.getId() == R.id.preoperative_fasting1) {
            binding.preoperativeFasting0.setChecked(false);
        }
        // 全身麻痹
        if(view.getId() == R.id.induction0) {
            //binding.isGeneralAnesthesia.setChecked(true);
            checkboxRefresh();
            binding.induction1.setChecked(false);
            binding.induction2.setChecked(false);
        }
        if(view.getId() == R.id.induction1) {
            //binding.isGeneralAnesthesia.setChecked(true);
            checkboxRefresh();
            binding.induction0.setChecked(false);
            binding.induction2.setChecked(false);
        }
        if(view.getId() == R.id.induction2) {
            //binding.isGeneralAnesthesia.setChecked(true);
            checkboxRefresh();
            binding.induction0.setChecked(false);
            binding.induction1.setChecked(false);
        }
        // 气管插管
        if(view.getId() == R.id.intratracheal) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.endobronchial) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.endobronchial_left) {
            //binding.isTracheaIntubated.setChecked(true);
            //binding.endobronchial.setChecked(true);
            checkboxRefresh();
            binding.endobronchialRight.setChecked(false);
        }
        if(view.getId() == R.id.endobronchial_right) {
            //binding.isTracheaIntubated.setChecked(true);
            //binding.endobronchial.setChecked(true);
            checkboxRefresh();
            binding.endobronchialLeft.setChecked(false);
        }
        if(view.getId() == R.id.by_mouth) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
            binding.byNose.setChecked(false);
            binding.byTracheostomy.setChecked(false);
        }
        if(view.getId() == R.id.by_nose) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
            binding.byMouth.setChecked(false);
            binding.byTracheostomy.setChecked(false);
        }
        if(view.getId() == R.id.by_tracheostomy) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
            binding.byMouth.setChecked(false);
            binding.byNose.setChecked(false);
        }
        if(view.getId() == R.id.cuffed0) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
            binding.cuffed1.setChecked(false);
        }
        if(view.getId() == R.id.cuffed1) {
            //binding.isTracheaIntubated.setChecked(true);
            checkboxRefresh();
            binding.cuffed0.setChecked(false);
        }
        // 椎管内麻醉
        if(view.getId() == R.id.anesthesia_position0) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.anesthesia_position1) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.anesthesia_position2) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.anesthesia_position3) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
        }
        if(view.getId() == R.id.anesthesia_cathetered0) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
            binding.anesthesiaCathetered1.setChecked(false);
        }
        if(view.getId() == R.id.anesthesia_cathetered1) {
            //binding.isSpinalAnesthesia.setChecked(true);
            checkboxRefresh();
            binding.anesthesiaCathetered0.setChecked(false);
        }
        if(view.getId() == R.id.block_cathetered0) {
            //binding.isRegionalBlocked.setChecked(true);
            checkboxRefresh();
            binding.blockCathetered1.setChecked(false);
        }
        if(view.getId() == R.id.block_cathetered1) {
            //binding.isRegionalBlocked.setChecked(true);
            checkboxRefresh();
            binding.blockCathetered0.setChecked(false);
        }
        // 有创操作
        if(view.getId() == R.id.procedures_type0) {
            //binding.isProceduresInvasive.setChecked(true);
            checkboxRefresh();
            binding.proceduresType1.setChecked(false);
            binding.proceduresType2.setChecked(false);
        }
        if(view.getId() == R.id.procedures_type1) {
            //binding.isProceduresInvasive.setChecked(true);
            checkboxRefresh();
            binding.proceduresType0.setChecked(false);
            binding.proceduresType2.setChecked(false);
        }
        if(view.getId() == R.id.procedures_type2) {
            //binding.isProceduresInvasive.setChecked(true);
            checkboxRefresh();
            binding.proceduresType0.setChecked(false);
            binding.proceduresType1.setChecked(false);
        }
        // 有无特殊情况
        if(view.getId() == R.id.special_situation0) {
            binding.specialSituation1.setChecked(false);
        }
        if(view.getId() == R.id.special_situation1) {
            binding.specialSituation0.setChecked(false);
        }
        // 拔管地点
        if(view.getId() == R.id.extubation_location0) {
            binding.extubationLocation1.setChecked(false);
            binding.extubationLocation2.setChecked(false);
        }
        if(view.getId() == R.id.extubation_location1) {
            binding.extubationLocation0.setChecked(false);
            binding.extubationLocation2.setChecked(false);
        }
        if(view.getId() == R.id.extubation_location2) {
            binding.extubationLocation0.setChecked(false);
            binding.extubationLocation1.setChecked(false);
        }
        // 肌力恢复
        if(view.getId() == R.id.recovered0) {
            binding.recovered1.setChecked(false);
        }
        if(view.getId() == R.id.recovered1) {
            binding.recovered0.setChecked(false);
        }
        // 咳嗽吞咽反射
        if(view.getId() == R.id.reflex0) {
            binding.reflex1.setChecked(false);
        }
        if(view.getId() == R.id.reflex1) {
            binding.reflex0.setChecked(false);
        }
        // 意识
        if(view.getId() == R.id.consciousness0) {
            binding.consciousness1.setChecked(false);
            binding.consciousness2.setChecked(false);
            binding.consciousness3.setChecked(false);
            binding.consciousness4.setChecked(false);
        }
        if(view.getId() == R.id.consciousness1) {
            binding.consciousness0.setChecked(false);
            binding.consciousness2.setChecked(false);
            binding.consciousness3.setChecked(false);
            binding.consciousness4.setChecked(false);
        }
        if(view.getId() == R.id.consciousness2) {
            binding.consciousness0.setChecked(false);
            binding.consciousness1.setChecked(false);
            binding.consciousness3.setChecked(false);
            binding.consciousness4.setChecked(false);
        }
        if(view.getId() == R.id.consciousness3) {
            binding.consciousness0.setChecked(false);
            binding.consciousness1.setChecked(false);
            binding.consciousness2.setChecked(false);
            binding.consciousness4.setChecked(false);
        }
        if(view.getId() == R.id.consciousness4) {
            binding.consciousness0.setChecked(false);
            binding.consciousness1.setChecked(false);
            binding.consciousness2.setChecked(false);
            binding.consciousness3.setChecked(false);
        }
        // 患者自控镇痛
        if(view.getId() == R.id.analgesia0) {
            binding.analgesia1.setChecked(false);
        }
        if(view.getId() == R.id.analgesia1) {
            binding.analgesia0.setChecked(false);
        }
        // 患者去向
        if(view.getId() == R.id.went0) {
            binding.went1.setChecked(false);
            binding.went2.setChecked(false);
            binding.went3.setChecked(false);
            binding.went4.setChecked(false);
        }
        if(view.getId() == R.id.went1) {
            binding.went0.setChecked(false);
            binding.went2.setChecked(false);
            binding.went3.setChecked(false);
            binding.went4.setChecked(false);
        }
        if(view.getId() == R.id.went2) {
            binding.went0.setChecked(false);
            binding.went1.setChecked(false);
            binding.went3.setChecked(false);
            binding.went4.setChecked(false);
        }
        if(view.getId() == R.id.went3) {
            binding.went0.setChecked(false);
            binding.went1.setChecked(false);
            binding.went2.setChecked(false);
            binding.went4.setChecked(false);
        }
        if(view.getId() == R.id.went4) {
            binding.went0.setChecked(false);
            binding.went1.setChecked(false);
            binding.went2.setChecked(false);
            binding.went3.setChecked(false);
        }

        if(view.getId()== R.id.anaesthetize) {
            if(UserManager.getCurrentUser() != null) {
                AnesthesiaTimer timer = AnesthesiaTimer.get();
                if (UserManager.getCurrentUser().record.anesthesia_begin_ms > 0) {
                    timer.restore(UserManager.getCurrentUser().record.anesthesia_begin_ms,   // 开始时间
                            UserManager.getCurrentUser().record.anesthesia_end_ms);    // 结束时间（0 表示没结束）
                }
                // 弹出 Dialog
                AnesthesiaDialog dialog = new AnesthesiaDialog(context, activity);
                // Dialog 关闭时把结果写回 Record
                dialog.setOnDismissListener(d -> {
                    UserManager.getCurrentUser().record.anesthesia_begin_ms = timer.getStartMs();
                    UserManager.getCurrentUser().record.anesthesia_end_ms   = timer.isRunning() ? 0 : timer.getEndMs();
                });
                dialog.show();
//                new AnesthesiaDialog(context, activity).show();
                updateRecordData(UserManager.getCurrentUser().record);
            }
            else {
                Utils.toastinfo(context,"请连接设备");
            }
//            updateRecordData(UserManager.getCurrentUser().record);
//            new AnesthesiaDialog(context, activity).show();
        }
    }
    private void checkboxOnClickListener() {
        binding.pdfOutput.setOnClickListener(this);
//        binding.recordAdd.setOnClickListener(this);
        binding.anaesthetize.setOnClickListener(this);
        binding.emergency0.setOnClickListener(this);
        binding.emergency1.setOnClickListener(this);
        binding.preoperativeFasting0.setOnClickListener(this);
        binding.preoperativeFasting1.setOnClickListener(this);
        binding.preoperativeFasting0.setOnClickListener(this);
        binding.preoperativeFasting1.setOnClickListener(this);
        binding.isGeneralAnesthesia.setOnClickListener(this);
        binding.induction0.setOnClickListener(this);
        binding.induction1.setOnClickListener(this);
        binding.induction2.setOnClickListener(this);
        binding.isTracheaIntubated.setOnClickListener(this);
        binding.intratracheal.setOnClickListener(this);
        binding.endobronchial.setOnClickListener(this);
        binding.endobronchialLeft.setOnClickListener(this);
        binding.endobronchialRight.setOnClickListener(this);
        binding.byMouth.setOnClickListener(this);
        binding.byNose.setOnClickListener(this);
        binding.byTracheostomy.setOnClickListener(this);
        binding.cuffed0.setOnClickListener(this);
        binding.cuffed1.setOnClickListener(this);
        binding.isThroatMasked.setOnClickListener(this);
        binding.isAnestheticCared.setOnClickListener(this);
        binding.isSpinalAnesthesia.setOnClickListener(this);
        binding.anesthesiaPosition0.setOnClickListener(this);
        binding.anesthesiaPosition1.setOnClickListener(this);
        binding.anesthesiaPosition2.setOnClickListener(this);
        binding.anesthesiaPosition3.setOnClickListener(this);
        binding.anesthesiaCathetered0.setOnClickListener(this);
        binding.anesthesiaCathetered1.setOnClickListener(this);
        binding.isRegionalBlocked.setOnClickListener(this);
        binding.blockCathetered0.setOnClickListener(this);
        binding.blockCathetered1.setOnClickListener(this);
        binding.isProceduresInvasive.setOnClickListener(this);
        binding.proceduresType0.setOnClickListener(this);
        binding.proceduresType1.setOnClickListener(this);
        binding.proceduresType2.setOnClickListener(this);
        binding.extubationLocation0.setOnClickListener(this);
        binding.extubationLocation1.setOnClickListener(this);
        binding.extubationLocation2.setOnClickListener(this);
        binding.work0.setOnClickListener(this);
        binding.work1.setOnClickListener(this);
        binding.work2.setOnClickListener(this);
        binding.recovered0.setOnClickListener(this);
        binding.recovered1.setOnClickListener(this);
        binding.reflex0.setOnClickListener(this);
        binding.reflex1.setOnClickListener(this);
        binding.consciousness0.setOnClickListener(this);
        binding.consciousness1.setOnClickListener(this);
        binding.consciousness2.setOnClickListener(this);
        binding.consciousness3.setOnClickListener(this);
        binding.consciousness4.setOnClickListener(this);
        binding.analgesia0.setOnClickListener(this);
        binding.analgesia1.setOnClickListener(this);
        binding.went0.setOnClickListener(this);
        binding.went1.setOnClickListener(this);
        binding.went2.setOnClickListener(this);
        binding.went3.setOnClickListener(this);
        binding.went4.setOnClickListener(this);
    }
    private void recordInit() {

    }
    private void checkboxRefresh() {
        binding.isGeneralAnesthesia.setChecked(binding.induction0.isChecked() || binding.induction1.isChecked() || binding.induction2.isChecked());
        binding.endobronchial.setChecked(binding.endobronchialLeft.isChecked() || binding.endobronchialLeft.isChecked());
        binding.isTracheaIntubated.setChecked(binding.intratracheal.isChecked() || binding.endobronchial.isChecked() || binding.byMouth.isChecked()
                || binding.byNose.isChecked() || binding.byTracheostomy.isChecked() || binding.cuffed0.isChecked() || binding.cuffed1.isChecked());
        binding.isSpinalAnesthesia.setChecked(binding.anesthesiaPosition0.isChecked() || binding.anesthesiaPosition1.isChecked() || binding.anesthesiaPosition2.isChecked()
                || binding.anesthesiaPosition3.isChecked() || binding.anesthesiaCathetered0.isChecked() || binding.anesthesiaCathetered1.isChecked());
        binding.isRegionalBlocked.setChecked(binding.blockCathetered0.isChecked() || binding.blockCathetered1.isChecked());
        binding.isProceduresInvasive.setChecked(binding.proceduresType0.isChecked() || binding.proceduresType1.isChecked() || binding.proceduresType2.isChecked());
    }
    private void updateRecordData(Record record) {
        record.operate_begin = startMsToTime(record.anesthesia_begin_ms);
        record.operate_end   = startMsToTime(record.anesthesia_end_ms);

        record.ASA = String.valueOf(binding.asa.getText());
        record.is_emergency = binding.emergency1.isChecked();
        record.is_preoperative_fasting = binding.preoperativeFasting1.isChecked();
        record.preoperative_diagnosis = String.valueOf(binding.preoperativeDiagnosis.getText());
        record.scheduled_surgery = String.valueOf(binding.scheduledSurgery.getText());
        record.pre_medication = String.valueOf(binding.preMedication.getText());
        record.surgery_position = String.valueOf(binding.surgeryPosition.getText());
        record.preoperative_special_situation = String.valueOf(binding.remark0.getText());

        record.is_general_anesthesia = binding.isGeneralAnesthesia.isChecked();
        if(binding.induction0.isChecked())
            record.induction_method = 0;
        if(binding.induction1.isChecked())
            record.induction_method = 1;
        if(binding.induction2.isChecked())
            record.induction_method = 2;

        record.is_trachea_intubated = binding.isTracheaIntubated.isChecked();
        if(binding.intratracheal.isChecked())
            record.intubation_position = 0;
        if(binding.endobronchial.isChecked())
            record.intubation_position = 1;
        if(binding.endobronchialLeft.isChecked())
            record.intubation_position = 10;
        if(binding.endobronchialLeft.isChecked())
            record.intubation_position = 11;
        if(binding.byMouth.isChecked())
            record.intubation_position = 2;
        if(binding.byNose.isChecked())
            record.intubation_position = 3;
        if(binding.byTracheostomy.isChecked())
            record.intubation_position = 4;
        record.intubation_type = String.valueOf(binding.intubationType.getText());
        record.intubation_depth = String.valueOf(binding.intubationDepth.getText());
        record.is_intubation_cuffed = binding.cuffed1.isChecked();
        record.is_throat_masked = binding.isThroatMasked.isChecked();
        record.throat_mask_type = String.valueOf(binding.throatMaskType.getText());

        record.maintenance_method = String.valueOf(binding.maintenanceMethod.getText());
        record.is_anesthetic_cared = binding.isAnestheticCared.isChecked();

        record.is_spinal_anesthesia = binding.isSpinalAnesthesia.isChecked();
        if(binding.anesthesiaPosition0.isChecked())
            record.anesthesia_position = 0;
        if(binding.anesthesiaPosition1.isChecked())
            record.anesthesia_position = 1;
        if(binding.anesthesiaPosition2.isChecked())
            record.anesthesia_position = 2;
        if(binding.anesthesiaPosition3.isChecked())
            record.anesthesia_position = 3;
        record.puncture_point = String.valueOf(binding.puncturePoint.getText());
        record.is_anesthesia_cathetered = binding.anesthesiaCathetered1.isChecked();
        record.anesthesia_catheter_depth = String.valueOf(binding.anesthesiaCatheterDepth.getText());
        record.anesthesia_level = String.valueOf(binding.anesthesiaLevel.getText());
        record.anesthesia_medication = String.valueOf(binding.anesthesiaMedication.getText());

        record.is_regional_blocked = binding.isRegionalBlocked.isChecked();
        record.block_position = String.valueOf(binding.blockPosition.getText());
        record.block_range = String.valueOf(binding.blockRange.getText());
        record.is_block_cathetered = binding.blockCathetered1.isChecked();
        record.block_catheter_depth = String.valueOf(binding.blockCatheterDepth.getText());
        record.block_medication = String.valueOf(binding.blockMedication.getText());

        record.is_procedures_invasive = binding.isProceduresInvasive.isChecked();
        if(binding.proceduresType0.isChecked())
            record.procedures_type = 0;
        if(binding.proceduresType1.isChecked())
            record.procedures_type = 1;
        if(binding.proceduresType2.isChecked())
            record.procedures_type = 2;
        record.other_invasive_procedures = String.valueOf(binding.otherInvasiveProcedures.getText());
        record.remark0 = String.valueOf(binding.remark0.getText());

        if(binding.extubationLocation0.isChecked())
            record.extubation_location = 0;
        if(binding.extubationLocation0.isChecked())
            record.extubation_location = 1;
        if(binding.extubationLocation0.isChecked())
            record.extubation_location = 2;
        record.operating_room_number = String.valueOf(binding.operatingRoomNumber.getText());
        record.ward_or_icu_number = String.valueOf(binding.wardOrIcuNumber.getText());
        record.recovery_room_number = String.valueOf(binding.recoveryRoomNumber.getText());
        record.extubation_time = String.valueOf(binding.extubationTime.getText());

        record.preextubation_work0 = binding.work0.isChecked();
        record.preextubation_work1 = binding.work1.isChecked();
        record.preextubation_work2 = binding.work2.isChecked();

        record.is_muscle_recovered = binding.recovered1.isChecked();
        record.has_cough_reflex = binding.reflex1.isChecked();
        if(binding.consciousness0.isChecked())
            record.consciousness = 0;
        if(binding.consciousness1.isChecked())
            record.consciousness = 1;
        if(binding.consciousness2.isChecked())
            record.consciousness = 2;
        if(binding.consciousness3.isChecked())
            record.consciousness = 3;
        if(binding.consciousness4.isChecked())
            record.consciousness = 4;
        record.has_controlled_analgesia = binding.analgesia1.isChecked();
        record.level_range = String.valueOf(binding.levelRange.getText());

        if(binding.went0.isChecked())
            record.direction = 0;
        if(binding.went1.isChecked())
            record.direction = 1;
        if(binding.went2.isChecked())
            record.direction = 2;
        if(binding.went3.isChecked())
            record.direction = 3;
        if(binding.went4.isChecked())
            record.direction = 4;
        record.modified_aldrete_score = String.valueOf(binding.modifiedAldreteScore.getText());
        record.remark1 = String.valueOf(binding.remark1.getText());

        record.has_special_situation = binding.specialSituation1.isChecked();
        record.special_situation = String.valueOf(binding.specialSituation.getText());

        record.operate_methods = String.valueOf(binding.operateMethods.getText());
        record.anesthesia_methods = String.valueOf(binding.anesthesiaMethods.getText());
        record.operate_doctor = String.valueOf(binding.operateDoctor.getText());
        record.anesthesia_doctor = String.valueOf(binding.anesthesiaDoctor.getText());
        record.anesthesia_nurse = String.valueOf(binding.anesthesiaNurse.getText());
        record.device_nurse = String.valueOf(binding.deviceNurse.getText());
        record.itinerant_nurse = String.valueOf(binding.itinerantNurse.getText());
    }
    private void updateUserData(Record record, User user) {
        record.name = user.username;
        record.gender = user.gender;
        record.department = user.department;
        record.ward = user.wardnum;
        record.record_number = user.record_number;
    }
    private static String startMsToTime(long ms) {
        if (ms <= 0) return "";
        return new SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                .format(new Date(ms));
    }
}
