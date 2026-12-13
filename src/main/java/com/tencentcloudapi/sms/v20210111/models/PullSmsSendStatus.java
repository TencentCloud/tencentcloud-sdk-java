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
package com.tencentcloudapi.sms.v20210111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PullSmsSendStatus extends AbstractModel {

    /**
    * <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
    */
    @SerializedName("UserReceiveTime")
    @Expose
    private Long UserReceiveTime;

    /**
    * <p>国家（或地区）码。</p>
    */
    @SerializedName("CountryCode")
    @Expose
    private String CountryCode;

    /**
    * <p>用户号码，普通格式，示例如：18501234444。</p>
    */
    @SerializedName("SubscriberNumber")
    @Expose
    private String SubscriberNumber;

    /**
    * <p>手机号码，E.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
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
    * <p>用户的 session 内容。与请求中的 SessionContext 一致，默认为空，如需开通请联系 <a href="https://cloud.tencent.com/document/product/382/3773#.E6.8A.80.E6.9C.AF.E4.BA.A4.E6.B5.81">腾讯云短信小助手</a> 评估。</p>
    */
    @SerializedName("SessionContext")
    @Expose
    private String SessionContext;

    /**
    * <p>子错误码，描述失败具体原因 参数格式：515</p>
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
     * Get <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p> 
     * @return UserReceiveTime <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     */
    public Long getUserReceiveTime() {
        return this.UserReceiveTime;
    }

    /**
     * Set <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     * @param UserReceiveTime <p>用户实际接收到短信的时间，UNIX 时间戳（单位：秒）。</p>
     */
    public void setUserReceiveTime(Long UserReceiveTime) {
        this.UserReceiveTime = UserReceiveTime;
    }

    /**
     * Get <p>国家（或地区）码。</p> 
     * @return CountryCode <p>国家（或地区）码。</p>
     */
    public String getCountryCode() {
        return this.CountryCode;
    }

    /**
     * Set <p>国家（或地区）码。</p>
     * @param CountryCode <p>国家（或地区）码。</p>
     */
    public void setCountryCode(String CountryCode) {
        this.CountryCode = CountryCode;
    }

    /**
     * Get <p>用户号码，普通格式，示例如：18501234444。</p> 
     * @return SubscriberNumber <p>用户号码，普通格式，示例如：18501234444。</p>
     */
    public String getSubscriberNumber() {
        return this.SubscriberNumber;
    }

    /**
     * Set <p>用户号码，普通格式，示例如：18501234444。</p>
     * @param SubscriberNumber <p>用户号码，普通格式，示例如：18501234444。</p>
     */
    public void setSubscriberNumber(String SubscriberNumber) {
        this.SubscriberNumber = SubscriberNumber;
    }

    /**
     * Get <p>手机号码，E.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p> 
     * @return PhoneNumber <p>手机号码，E.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
     */
    public String getPhoneNumber() {
        return this.PhoneNumber;
    }

    /**
     * Set <p>手机号码，E.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
     * @param PhoneNumber <p>手机号码，E.164标准，+[国家或地区码][手机号] ，示例如：+8618501234444， 其中前面有一个+号 ，86为国家码，18501234444为手机号。</p>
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
     * Get <p>用户的 session 内容。与请求中的 SessionContext 一致，默认为空，如需开通请联系 <a href="https://cloud.tencent.com/document/product/382/3773#.E6.8A.80.E6.9C.AF.E4.BA.A4.E6.B5.81">腾讯云短信小助手</a> 评估。</p> 
     * @return SessionContext <p>用户的 session 内容。与请求中的 SessionContext 一致，默认为空，如需开通请联系 <a href="https://cloud.tencent.com/document/product/382/3773#.E6.8A.80.E6.9C.AF.E4.BA.A4.E6.B5.81">腾讯云短信小助手</a> 评估。</p>
     */
    public String getSessionContext() {
        return this.SessionContext;
    }

    /**
     * Set <p>用户的 session 内容。与请求中的 SessionContext 一致，默认为空，如需开通请联系 <a href="https://cloud.tencent.com/document/product/382/3773#.E6.8A.80.E6.9C.AF.E4.BA.A4.E6.B5.81">腾讯云短信小助手</a> 评估。</p>
     * @param SessionContext <p>用户的 session 内容。与请求中的 SessionContext 一致，默认为空，如需开通请联系 <a href="https://cloud.tencent.com/document/product/382/3773#.E6.8A.80.E6.9C.AF.E4.BA.A4.E6.B5.81">腾讯云短信小助手</a> 评估。</p>
     */
    public void setSessionContext(String SessionContext) {
        this.SessionContext = SessionContext;
    }

    /**
     * Get <p>子错误码，描述失败具体原因 参数格式：515</p> 
     * @return SubError <p>子错误码，描述失败具体原因 参数格式：515</p>
     */
    public String getSubError() {
        return this.SubError;
    }

    /**
     * Set <p>子错误码，描述失败具体原因 参数格式：515</p>
     * @param SubError <p>子错误码，描述失败具体原因 参数格式：515</p>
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
            this.UserReceiveTime = new Long(source.UserReceiveTime);
        }
        if (source.CountryCode != null) {
            this.CountryCode = new String(source.CountryCode);
        }
        if (source.SubscriberNumber != null) {
            this.SubscriberNumber = new String(source.SubscriberNumber);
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
        if (source.SessionContext != null) {
            this.SessionContext = new String(source.SessionContext);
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
        this.setParamSimple(map, prefix + "CountryCode", this.CountryCode);
        this.setParamSimple(map, prefix + "SubscriberNumber", this.SubscriberNumber);
        this.setParamSimple(map, prefix + "PhoneNumber", this.PhoneNumber);
        this.setParamSimple(map, prefix + "SerialNo", this.SerialNo);
        this.setParamSimple(map, prefix + "ReportStatus", this.ReportStatus);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "SessionContext", this.SessionContext);
        this.setParamSimple(map, prefix + "SubError", this.SubError);
        this.setParamSimple(map, prefix + "SubErrorDesc", this.SubErrorDesc);

    }
}

