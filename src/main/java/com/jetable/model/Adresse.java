//package com.jetable.model;
//
//import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
//
//public class Adresse {
//
//    private Long id;
//
//    private  DBuser  user;
//    private String nom;
//    private String adresse1;
//    private String adresse2;
//    private String pays;
//    private String region;
//    private String quartier;
//
//    public String getFullAddress() {
//        StringBuilder sb = new StringBuilder();
//        sb.append(adresse1);
//        if (adresse2 != null && !adresse2.isEmpty()) {
//            sb.append(", ").append(adresse2);
//        }
//        sb.append(", ").append(pays);
//        sb.append(", ").append(region);
//        sb.append(" ").append(quartier);
//        return sb.toString();
//    }
//
//}
