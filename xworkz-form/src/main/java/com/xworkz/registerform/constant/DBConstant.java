package com.xworkz.registerform.constant;

public enum DBConstant {
     URL("jdbc:mysql://localhost:3306/jdbc"),
    USERNAME("root"),
    PASSWORD("Chethan17@08");

    private String propertis;

    private DBConstant(String propertis) {
        this.propertis = propertis;
        System.out.println("running in Constant constructor");
    }

    public String getPropertis() {
        return propertis;
    }
}
