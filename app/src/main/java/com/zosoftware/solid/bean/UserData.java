package com.zosoftware.solid.bean;
//这段代码的主要用途是创建一个 UserDate 对象，用于存储和处理各种用户或事件的详细信息。通过 toString 方法，可以方便地输出对象的所有字段信息，有助于调试和日志记录。
import java.sql.Timestamp;
public class UserData  {
    public String username = "";
    public String userid;
    public String bloodtype;
    public String gender;
    public String department;
    public String temp;
    public String sbpressure; // 收缩压
    public String dbpressure; // 舒张压
    public String hr; // 心率
    public String npb; // npb
    public String bo; // 血氧
    public String bp; //呼吸率
    public Float bp_float = 0f; //呼吸率
    public String age;
    public float ecg = 1;

    @Override
    public String toString() {
        return "UserData{" +
                "username='" + username + '\'' +
                ", userid='" + userid + '\'' +
                ", bloodtype='" + bloodtype + '\'' +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                ", temp='" + temp + '\'' +
                ", sbpressure='" + sbpressure + '\'' +
                ", dbpressure='" + dbpressure + '\'' +
                ", hr='" + hr + '\'' +
                ", npb='" + npb + '\'' +
                ", bo='" + bo + '\'' +
                ", bp='" + bp + '\'' +
                ", bp_float=" + bp_float +
                ", age='" + age + '\'' +
                ", ecg=" + ecg +
                '}';
    }
}

