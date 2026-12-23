package com.yupohsuan.batteryexchangesystem.dto;

import com.yupohsuan.batteryexchangesystem.constant.ExchangeStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ExchangeRequestCreateRequest {
    @Pattern(regexp = "^09\\d{8}$", message = "手機號碼格式錯誤")
    private String sendersPhone;

    @Pattern(regexp = "^09\\d{8}$", message = "手機號碼格式錯誤")
    private String receiversPhone;

    @NotNull
    private ExchangeStatus status;

    public String getSendersPhone() {
        return sendersPhone;
    }

    public void setSendersPhone(String sendersPhone) {
        this.sendersPhone = sendersPhone;
    }

    public String getReceiversPhone() {
        return receiversPhone;
    }

    public void setReceiversPhone(String receiversPhone) {
        this.receiversPhone = receiversPhone;
    }

    public ExchangeStatus getStatus() {
        return status;
    }

    public void setStatus(ExchangeStatus status) {
        this.status = status;
    }
}
