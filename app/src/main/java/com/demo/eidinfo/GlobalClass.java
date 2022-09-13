package com.demo.eidinfo;

import android.app.Application;

import com.demo.eidinfo.Admin.Model.AdminDashboard;
import com.demo.eidinfo.model.Dashboard;

import java.util.List;

public class GlobalClass extends Application {

    public static AdminDashboard adminDashboard;

    public static AdminDashboard getAdminDashboard() {
        return adminDashboard;
    }

    public static void setAdminDashboard(AdminDashboard adminDashboard) {
        GlobalClass.adminDashboard = adminDashboard;
    }
}
