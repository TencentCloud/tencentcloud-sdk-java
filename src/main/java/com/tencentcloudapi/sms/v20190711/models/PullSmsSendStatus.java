/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.sms.v20190711.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PullSmsSendStatus extends AbstractModel {

    /**
    * <p>用户实际接收到短信的时间。</p>
    */
    @SerializedName("UserReceiveTime")
    @Expose
    private String UserReceiveTime;

    /**
    * <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
    */
    @SerializedName("UserReceiveUnixTime")
    @Expose
    private Long UserReceiveUnixTime;

    /**
    * <p>国家（或地区）码。</p>
    */
    @SerializedName("NationCode")
    @Expose
    private String NationCode;

    /**
    * <p>手机号码,e.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
    */
    @SerializedName("PurePhoneNumber")
    @Expose
    private String PurePhoneNumber;

    /**
    * <p>手机号码，普通格式，示例如：18501234444。</p>
    */
    @SerializedName("PhoneNumber")
    @Expose
    private String PhoneNumber;

    /**
    * <p>本次发送标识 ID。</p>
    */
    @SerializedName("SerialNo")
    @Expose
    private String SerialNo;

    /**
    * <p>实际是否收到的短信接收状态，SUCCESS（下发成功）、FAIL（下发失败）。<br>注：仅当运营商有返回短信接收状态时回包中才会有状态数据。</p>
    */
    @SerializedName("ReportStatus")
    @Expose
    private String ReportStatus;

    /**
    * <p>用户接收短信状态描述。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>子错误码，描述失败具体原因</p><p>参数格式：515</p>
    */
    @SerializedName("SubError")
    @Expose
    private String SubError;

    /**
    * <p>子错误码对应的失败原因描述</p>
    */
    @SerializedName("SubErrorDesc")
    @Expose
    private String SubErrorDesc;

    /**
     * Get <p>用户实际接收到短信的时间。</p> 
     * @return UserReceiveTime <p>用户实际接收到短信的时间。</p>
     */
    public String getUserReceiveTime() {
        return this.UserReceiveTime;
    }

    /**
     * Set <p>用户实际接收到短信的时间。</p>
     * @param UserReceiveTime <p>用户实际接收到短信的时间。</p>
     */
    public void setUserReceiveTime(String UserReceiveTime) {
        this.UserReceiveTime = UserReceiveTime;
    }

    /**
     * Get <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p> 
     * @return UserReceiveUnixTime <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     */
    public Long getUserReceiveUnixTime() {
        return this.UserReceiveUnixTime;
    }

    /**
     * Set <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     * @param UserReceiveUnixTime <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     */
    public void setUserReceiveUnixTime(Long UserReceiveUnixTime) {
        this.UserReceiveUnixTime = UserReceiveUnixTime;
    }

    /**
     * Get <p>国家（或地区）码。</p> 
     * @return NationCode <p>国家（或地区）码。</p>
     */
    public String getNationCode() {
        return this.NationCode;
    }

    /**
     * Set <p>国家（或地区）码。</p>
     * @param NationCode <p>国家（或地区）码。</p>
     */
    public void setNationCode(String NationCode) {
        this.NationCode = NationCode;
    }

    /**
     * Get <p>手机号码,e.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p> 
     * @return PurePhoneNumber <p>手机号码,e.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
     */
    public String getPurePhoneNumber() {
        return this.PurePhoneNumber;
    }

    /**
     * Set <p>手机号码,e.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
     * @param PurePhoneNumber <p>手机号码,e.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
     */
    public void setPurePhoneNumber(String PurePhoneNumber) {
        this.PurePhoneNumber = PurePhoneNumber;
    }

    /**
     * Get <p>手机号码，普通格式，示例如：18501234444。</p> 
     * @return PhoneNumber <p>手机号码，普通格式，示例如：18501234444。</p>
     */
    public String getPhoneNumber() {
        return this.PhoneNumber;
    }

    /**
     * Set <p>手机号码，普通格式，示例如：18501234444。</p>
     * @param PhoneNumber <p>手机号码，普通格式，示例如：18501234444。</p>
     */
    public void setPhoneNumber(String PhoneNumber) {
        this.PhoneNumber = PhoneNumber;
    }

    /**
     * Get <p>本次发送标识 ID。</p> 
     * @return SerialNo <p>本次发送标识 ID。</p>
     */
    public String getSerialNo() {
        return this.SerialNo;
    }

    /**
     * Set <p>本次发送标识 ID。</p>
     * @param SerialNo <p>本次发送标识 ID。</p>
     */
    public void setSerialNo(String SerialNo) {
        this.SerialNo = SerialNo;
    }

    /**
     * Get <p>实际是否收到的短信接收状态，SUCCESS（下发成功）、FAIL（下发失败）。<br>注：仅当运营商有返回短信接收状态时回包中才会有状态数据。</p> 
     * @return ReportStatus <p>实际是否收到的短信接收状态，SUCCESS（下发成功）、FAIL（下发失败）。<br>注：仅当运营商有返回短信接收状态时回包中才会有状态数据。</p>
     */
    public String getReportStatus() {
        return this.ReportStatus;
    }

    /**
     * Set <p>实际是否收到的短信接收状态，SUCCESS（下发成功）、FAIL（下发失败）。<br>注：仅当运营商有返回短信接收状态时回包中才会有状态数据。</p>
     * @param ReportStatus <p>实际是否收到的短信接收状态，SUCCESS（下发成功）、FAIL（下发失败）。<br>注：仅当运营商有返回短信接收状态时回包中才会有状态数据。</p>
     */
    public void setReportStatus(String ReportStatus) {
        this.ReportStatus = ReportStatus;
    }

    /**
     * Get <p>用户接收短信状态描述。</p> 
     * @return Description <p>用户接收短信状态描述。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>用户接收短信状态描述。</p>
     * @param Description <p>用户接收短信状态描述。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>子错误码，描述失败具体原因</p><p>参数格式：515</p> 
     * @return SubError <p>子错误码，描述失败具体原因</p><p>参数格式：515</p>
     */
    public String getSubError() {
        return this.SubError;
    }

    /**
     * Set <p>子错误码，描述失败具体原因</p><p>参数格式：515</p>
     * @param SubError <p>子错误码，描述失败具体原因</p><p>参数格式：515</p>
     */
    public void setSubError(String SubError) {
        this.SubError = SubError;
    }

    /**
     * Get <p>子错误码对应的失败原因描述</p> 
     * @return SubErrorDesc <p>子错误码对应的失败原因描述</p>
     */
    public String getSubErrorDesc() {
        return this.SubErrorDesc;
    }

    /**
     * Set <p>子错误码对应的失败原因描述</p>
     * @param SubErrorDesc <p>子错误码对应的失败原因描述</p>
     */
    public void setSubErrorDesc(String SubErrorDesc) {
        this.SubErrorDesc = SubErrorDesc;
    }

    public PullSmsSendStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PullSmsSendStatus(PullSmsSendStatus source) {
        if (source.UserReceiveTime != null) {
            this.UserReceiveTime = new String(source.UserReceiveTime);
        }
        if (source.UserReceiveUnixTime != null) {
            this.UserReceiveUnixTime = new Long(source.UserReceiveUnixTime);
        }
        if (source.NationCode != null) {
            this.NationCode = new String(source.NationCode);
        }
        if (source.PurePhoneNumber != null) {
            this.PurePhoneNumber = new String(source.PurePhoneNumber);
        }
        if (source.PhoneNumber != null) {
            this.PhoneNumber = new String(source.PhoneNumber);
        }
        if (source.SerialNo != null) {
            this.SerialNo = new String(source.SerialNo);
        }
        if (source.ReportStatus != null) {
            this.ReportStatus = new String(source.ReportStatus);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.SubError != null) {
            this.SubError = new String(source.SubError);
        }
        if (source.SubErrorDesc != null) {
            this.SubErrorDesc = new String(source.SubErrorDesc);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserReceiveTime", this.UserReceiveTime);
        this.setParamSimple(map, prefix + "UserReceiveUnixTime", this.UserReceiveUnixTime);
        this.setParamSimple(map, prefix + "NationCode", this.NationCode);
        this.setParamSimple(map, prefix + "PurePhoneNumber", this.PurePhoneNumber);
        this.setParamSimple(map, prefix + "PhoneNumber", this.PhoneNumber);
        this.setParamSimple(map, prefix + "SerialNo", this.SerialNo);
        this.setParamSimple(map, prefix + "ReportStatus", this.ReportStatus);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "SubError", this.SubError);
        this.setParamSimple(map, prefix + "SubErrorDesc", this.SubErrorDesc);

    }
}

