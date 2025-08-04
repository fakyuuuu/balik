package com.example.demo.dto;

import java.time.LocalDateTime;

public class DegSeviyeAgirlikDto {

    private Long degSeviyeNo;
    private Long seviyeId;
    private Long degerlendiriciSeviyeId;
    private Double agirlikAmir;
    private Double agirlikAmirDegil;
    private String oper;
    private LocalDateTime operSaat;

    // Getter - Setter'lar

    public Long getDegSeviyeNo() {
        return degSeviyeNo;
    }

    public void setDegSeviyeNo(Long degSeviyeNo) {
        this.degSeviyeNo = degSeviyeNo;
    }

    public Long getSeviyeId() {
        return seviyeId;
    }

    public void setSeviyeId(Long seviyeId) {
        this.seviyeId = seviyeId;
    }

    public Long getDegerlendiriciSeviyeId() {
        return degerlendiriciSeviyeId;
    }

    public void setDegerlendiriciSeviyeId(Long degerlendiriciSeviyeId) {
        this.degerlendiriciSeviyeId = degerlendiriciSeviyeId;
    }

    public Double getAgirlikAmir() {
        return agirlikAmir;
    }

    public void setAgirlikAmir(Double agirlikAmir) {
        this.agirlikAmir = agirlikAmir;
    }

    public Double getAgirlikAmirDegil() {
        return agirlikAmirDegil;
    }

    public void setAgirlikAmirDegil(Double agirlikAmirDegil) {
        this.agirlikAmirDegil = agirlikAmirDegil;
    }

    public String getOper() {
        return oper;
    }

    public void setOper(String oper) {
        this.oper = oper;
    }

    public LocalDateTime getOperSaat() {
        return operSaat;
    }

    public void setOperSaat(LocalDateTime operSaat) {
        this.operSaat = operSaat;
    }
}