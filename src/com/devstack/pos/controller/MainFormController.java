package com.devstack.pos.controller;

import com.devstack.pos.env.StaticResource;
import javafx.scene.control.Label;

public class MainFormController {
    public Label lblVersion;
    public Label lblCompany;
    public void initialize(){
        setStatic();
    }

    private void setStatic(){
        lblVersion.setText("Version: "+ StaticResource.getVersion());
        lblCompany.setText("Company: "+ StaticResource.getCompany());
    }

}
