package com.zosoftware.solid.bean;

public class UserInfo {
    public String userid;
    public String username;
    public String gender;
    public String age;
    public String birthdate;
    public String ID_number;
    public String native_place;
    public String home_address;
    public String bednum;
    public String inpatient_number;
    public String inpatient_date;
    public String bloodtype;
    public String department;
    public String allergies;
    public String person2contact;
    public String phone2contact;

    @Override
    public String toString() {
        return "UserInfo{" +
                "userid='" + userid + '\'' +
                ", username='" + username + '\'' +
                ", gender='" + gender + '\'' +
                ", age='" + age + '\'' +
                ", birthdate='" + birthdate + '\'' +
                ", ID_number='" + ID_number + '\'' +
                ", native_place='" + native_place + '\'' +
                ", home_address='" + home_address + '\'' +
                ", bednum='" + bednum + '\'' +
                ", inpatient_number='" + inpatient_number + '\'' +
                ", inpatient_date='" + inpatient_date + '\'' +
                ", bloodtype='" + bloodtype + '\'' +
                ", department='" + department + '\'' +
                ", allergies='" + allergies + '\'' +
                ", person2contact='" + person2contact + '\'' +
                ", phone2contact='" + phone2contact + '\'' +
                '}';
    }
}
