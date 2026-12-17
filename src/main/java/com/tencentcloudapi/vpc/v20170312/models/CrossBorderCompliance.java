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
package com.tencentcloudapi.vpc.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CrossBorderCompliance extends AbstractModel {

    /**
    * <p>服务商，可选值：<code>UNICOM</code>。</p>
    */
    @SerializedName("ServiceProvider")
    @Expose
    private String ServiceProvider;

    /**
    * <p>合规化审批单<code>ID</code>。</p>
    */
    @SerializedName("ComplianceId")
    @Expose
    private Long ComplianceId;

    /**
    * <p>公司全称。</p>
    */
    @SerializedName("Company")
    @Expose
    private String Company;

    /**
    * <p>统一社会信用代码。</p>
    */
    @SerializedName("UniformSocialCreditCode")
    @Expose
    private String UniformSocialCreditCode;

    /**
    * <p>法定代表人。</p>
    */
    @SerializedName("LegalPerson")
    @Expose
    private String LegalPerson;

    /**
    * <p>发证机关。</p>
    */
    @SerializedName("IssuingAuthority")
    @Expose
    private String IssuingAuthority;

    /**
    * <p>营业执照。</p>
    */
    @SerializedName("BusinessLicense")
    @Expose
    private String BusinessLicense;

    /**
    * <p>营业执照住所。</p>
    */
    @SerializedName("BusinessAddress")
    @Expose
    private String BusinessAddress;

    /**
    * <p>邮编。</p>
    */
    @SerializedName("PostCode")
    @Expose
    private Long PostCode;

    /**
    * <p>经办人。</p>
    */
    @SerializedName("Manager")
    @Expose
    private String Manager;

    /**
    * <p>经办人身份证号。</p>
    */
    @SerializedName("ManagerId")
    @Expose
    private String ManagerId;

    /**
    * <p>经办人身份证。</p>
    */
    @SerializedName("ManagerIdCard")
    @Expose
    private String ManagerIdCard;

    /**
    * <p>经办人身份证地址。</p>
    */
    @SerializedName("ManagerAddress")
    @Expose
    private String ManagerAddress;

    /**
    * <p>经办人联系电话。</p>
    */
    @SerializedName("ManagerTelephone")
    @Expose
    private String ManagerTelephone;

    /**
    * <p>电子邮箱。</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>服务受理单。</p>
    */
    @SerializedName("ServiceHandlingForm")
    @Expose
    private String ServiceHandlingForm;

    /**
    * <p>授权函。</p>
    */
    @SerializedName("AuthorizationLetter")
    @Expose
    private String AuthorizationLetter;

    /**
    * <p>信息安全承诺书。</p>
    */
    @SerializedName("SafetyCommitment")
    @Expose
    private String SafetyCommitment;

    /**
    * <p>服务开始时间。</p>
    */
    @SerializedName("ServiceStartDate")
    @Expose
    private String ServiceStartDate;

    /**
    * <p>服务截止时间。</p>
    */
    @SerializedName("ServiceEndDate")
    @Expose
    private String ServiceEndDate;

    /**
    * <p>状态。待审批：<code>PENDING</code>，已通过：<code>APPROVED</code>，已拒绝：<code>DENY</code>。</p>
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>审批单创建时间。</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>法定代表人身份证号。</p>
    */
    @SerializedName("LegalPersonId")
    @Expose
    private String LegalPersonId;

    /**
    * <p>法定代表人身份证。</p>
    */
    @SerializedName("LegalPersonIdCard")
    @Expose
    private String LegalPersonIdCard;

    /**
    * <p>白名单开关是否开启</p>
    */
    @SerializedName("WhiteListFlag")
    @Expose
    private Boolean WhiteListFlag;

    /**
    * <p>账户类型</p><p>枚举值：</p><ul><li>DOMESTIC： 国内站</li><li>INTERNATIONAL： 国际站</li></ul>
    */
    @SerializedName("AccountType")
    @Expose
    private String AccountType;

    /**
     * Get <p>服务商，可选值：<code>UNICOM</code>。</p> 
     * @return ServiceProvider <p>服务商，可选值：<code>UNICOM</code>。</p>
     */
    public String getServiceProvider() {
        return this.ServiceProvider;
    }

    /**
     * Set <p>服务商，可选值：<code>UNICOM</code>。</p>
     * @param ServiceProvider <p>服务商，可选值：<code>UNICOM</code>。</p>
     */
    public void setServiceProvider(String ServiceProvider) {
        this.ServiceProvider = ServiceProvider;
    }

    /**
     * Get <p>合规化审批单<code>ID</code>。</p> 
     * @return ComplianceId <p>合规化审批单<code>ID</code>。</p>
     */
    public Long getComplianceId() {
        return this.ComplianceId;
    }

    /**
     * Set <p>合规化审批单<code>ID</code>。</p>
     * @param ComplianceId <p>合规化审批单<code>ID</code>。</p>
     */
    public void setComplianceId(Long ComplianceId) {
        this.ComplianceId = ComplianceId;
    }

    /**
     * Get <p>公司全称。</p> 
     * @return Company <p>公司全称。</p>
     */
    public String getCompany() {
        return this.Company;
    }

    /**
     * Set <p>公司全称。</p>
     * @param Company <p>公司全称。</p>
     */
    public void setCompany(String Company) {
        this.Company = Company;
    }

    /**
     * Get <p>统一社会信用代码。</p> 
     * @return UniformSocialCreditCode <p>统一社会信用代码。</p>
     */
    public String getUniformSocialCreditCode() {
        return this.UniformSocialCreditCode;
    }

    /**
     * Set <p>统一社会信用代码。</p>
     * @param UniformSocialCreditCode <p>统一社会信用代码。</p>
     */
    public void setUniformSocialCreditCode(String UniformSocialCreditCode) {
        this.UniformSocialCreditCode = UniformSocialCreditCode;
    }

    /**
     * Get <p>法定代表人。</p> 
     * @return LegalPerson <p>法定代表人。</p>
     */
    public String getLegalPerson() {
        return this.LegalPerson;
    }

    /**
     * Set <p>法定代表人。</p>
     * @param LegalPerson <p>法定代表人。</p>
     */
    public void setLegalPerson(String LegalPerson) {
        this.LegalPerson = LegalPerson;
    }

    /**
     * Get <p>发证机关。</p> 
     * @return IssuingAuthority <p>发证机关。</p>
     */
    public String getIssuingAuthority() {
        return this.IssuingAuthority;
    }

    /**
     * Set <p>发证机关。</p>
     * @param IssuingAuthority <p>发证机关。</p>
     */
    public void setIssuingAuthority(String IssuingAuthority) {
        this.IssuingAuthority = IssuingAuthority;
    }

    /**
     * Get <p>营业执照。</p> 
     * @return BusinessLicense <p>营业执照。</p>
     */
    public String getBusinessLicense() {
        return this.BusinessLicense;
    }

    /**
     * Set <p>营业执照。</p>
     * @param BusinessLicense <p>营业执照。</p>
     */
    public void setBusinessLicense(String BusinessLicense) {
        this.BusinessLicense = BusinessLicense;
    }

    /**
     * Get <p>营业执照住所。</p> 
     * @return BusinessAddress <p>营业执照住所。</p>
     */
    public String getBusinessAddress() {
        return this.BusinessAddress;
    }

    /**
     * Set <p>营业执照住所。</p>
     * @param BusinessAddress <p>营业执照住所。</p>
     */
    public void setBusinessAddress(String BusinessAddress) {
        this.BusinessAddress = BusinessAddress;
    }

    /**
     * Get <p>邮编。</p> 
     * @return PostCode <p>邮编。</p>
     */
    public Long getPostCode() {
        return this.PostCode;
    }

    /**
     * Set <p>邮编。</p>
     * @param PostCode <p>邮编。</p>
     */
    public void setPostCode(Long PostCode) {
        this.PostCode = PostCode;
    }

    /**
     * Get <p>经办人。</p> 
     * @return Manager <p>经办人。</p>
     */
    public String getManager() {
        return this.Manager;
    }

    /**
     * Set <p>经办人。</p>
     * @param Manager <p>经办人。</p>
     */
    public void setManager(String Manager) {
        this.Manager = Manager;
    }

    /**
     * Get <p>经办人身份证号。</p> 
     * @return ManagerId <p>经办人身份证号。</p>
     */
    public String getManagerId() {
        return this.ManagerId;
    }

    /**
     * Set <p>经办人身份证号。</p>
     * @param ManagerId <p>经办人身份证号。</p>
     */
    public void setManagerId(String ManagerId) {
        this.ManagerId = ManagerId;
    }

    /**
     * Get <p>经办人身份证。</p> 
     * @return ManagerIdCard <p>经办人身份证。</p>
     */
    public String getManagerIdCard() {
        return this.ManagerIdCard;
    }

    /**
     * Set <p>经办人身份证。</p>
     * @param ManagerIdCard <p>经办人身份证。</p>
     */
    public void setManagerIdCard(String ManagerIdCard) {
        this.ManagerIdCard = ManagerIdCard;
    }

    /**
     * Get <p>经办人身份证地址。</p> 
     * @return ManagerAddress <p>经办人身份证地址。</p>
     */
    public String getManagerAddress() {
        return this.ManagerAddress;
    }

    /**
     * Set <p>经办人身份证地址。</p>
     * @param ManagerAddress <p>经办人身份证地址。</p>
     */
    public void setManagerAddress(String ManagerAddress) {
        this.ManagerAddress = ManagerAddress;
    }

    /**
     * Get <p>经办人联系电话。</p> 
     * @return ManagerTelephone <p>经办人联系电话。</p>
     */
    public String getManagerTelephone() {
        return this.ManagerTelephone;
    }

    /**
     * Set <p>经办人联系电话。</p>
     * @param ManagerTelephone <p>经办人联系电话。</p>
     */
    public void setManagerTelephone(String ManagerTelephone) {
        this.ManagerTelephone = ManagerTelephone;
    }

    /**
     * Get <p>电子邮箱。</p> 
     * @return Email <p>电子邮箱。</p>
     */
    public String getEmail() {
        return this.Email;
    }

    /**
     * Set <p>电子邮箱。</p>
     * @param Email <p>电子邮箱。</p>
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * Get <p>服务受理单。</p> 
     * @return ServiceHandlingForm <p>服务受理单。</p>
     */
    public String getServiceHandlingForm() {
        return this.ServiceHandlingForm;
    }

    /**
     * Set <p>服务受理单。</p>
     * @param ServiceHandlingForm <p>服务受理单。</p>
     */
    public void setServiceHandlingForm(String ServiceHandlingForm) {
        this.ServiceHandlingForm = ServiceHandlingForm;
    }

    /**
     * Get <p>授权函。</p> 
     * @return AuthorizationLetter <p>授权函。</p>
     */
    public String getAuthorizationLetter() {
        return this.AuthorizationLetter;
    }

    /**
     * Set <p>授权函。</p>
     * @param AuthorizationLetter <p>授权函。</p>
     */
    public void setAuthorizationLetter(String AuthorizationLetter) {
        this.AuthorizationLetter = AuthorizationLetter;
    }

    /**
     * Get <p>信息安全承诺书。</p> 
     * @return SafetyCommitment <p>信息安全承诺书。</p>
     */
    public String getSafetyCommitment() {
        return this.SafetyCommitment;
    }

    /**
     * Set <p>信息安全承诺书。</p>
     * @param SafetyCommitment <p>信息安全承诺书。</p>
     */
    public void setSafetyCommitment(String SafetyCommitment) {
        this.SafetyCommitment = SafetyCommitment;
    }

    /**
     * Get <p>服务开始时间。</p> 
     * @return ServiceStartDate <p>服务开始时间。</p>
     */
    public String getServiceStartDate() {
        return this.ServiceStartDate;
    }

    /**
     * Set <p>服务开始时间。</p>
     * @param ServiceStartDate <p>服务开始时间。</p>
     */
    public void setServiceStartDate(String ServiceStartDate) {
        this.ServiceStartDate = ServiceStartDate;
    }

    /**
     * Get <p>服务截止时间。</p> 
     * @return ServiceEndDate <p>服务截止时间。</p>
     */
    public String getServiceEndDate() {
        return this.ServiceEndDate;
    }

    /**
     * Set <p>服务截止时间。</p>
     * @param ServiceEndDate <p>服务截止时间。</p>
     */
    public void setServiceEndDate(String ServiceEndDate) {
        this.ServiceEndDate = ServiceEndDate;
    }

    /**
     * Get <p>状态。待审批：<code>PENDING</code>，已通过：<code>APPROVED</code>，已拒绝：<code>DENY</code>。</p> 
     * @return State <p>状态。待审批：<code>PENDING</code>，已通过：<code>APPROVED</code>，已拒绝：<code>DENY</code>。</p>
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>状态。待审批：<code>PENDING</code>，已通过：<code>APPROVED</code>，已拒绝：<code>DENY</code>。</p>
     * @param State <p>状态。待审批：<code>PENDING</code>，已通过：<code>APPROVED</code>，已拒绝：<code>DENY</code>。</p>
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * Get <p>审批单创建时间。</p> 
     * @return CreatedTime <p>审批单创建时间。</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>审批单创建时间。</p>
     * @param CreatedTime <p>审批单创建时间。</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>法定代表人身份证号。</p> 
     * @return LegalPersonId <p>法定代表人身份证号。</p>
     */
    public String getLegalPersonId() {
        return this.LegalPersonId;
    }

    /**
     * Set <p>法定代表人身份证号。</p>
     * @param LegalPersonId <p>法定代表人身份证号。</p>
     */
    public void setLegalPersonId(String LegalPersonId) {
        this.LegalPersonId = LegalPersonId;
    }

    /**
     * Get <p>法定代表人身份证。</p> 
     * @return LegalPersonIdCard <p>法定代表人身份证。</p>
     */
    public String getLegalPersonIdCard() {
        return this.LegalPersonIdCard;
    }

    /**
     * Set <p>法定代表人身份证。</p>
     * @param LegalPersonIdCard <p>法定代表人身份证。</p>
     */
    public void setLegalPersonIdCard(String LegalPersonIdCard) {
        this.LegalPersonIdCard = LegalPersonIdCard;
    }

    /**
     * Get <p>白名单开关是否开启</p> 
     * @return WhiteListFlag <p>白名单开关是否开启</p>
     */
    public Boolean getWhiteListFlag() {
        return this.WhiteListFlag;
    }

    /**
     * Set <p>白名单开关是否开启</p>
     * @param WhiteListFlag <p>白名单开关是否开启</p>
     */
    public void setWhiteListFlag(Boolean WhiteListFlag) {
        this.WhiteListFlag = WhiteListFlag;
    }

    /**
     * Get <p>账户类型</p><p>枚举值：</p><ul><li>DOMESTIC： 国内站</li><li>INTERNATIONAL： 国际站</li></ul> 
     * @return AccountType <p>账户类型</p><p>枚举值：</p><ul><li>DOMESTIC： 国内站</li><li>INTERNATIONAL： 国际站</li></ul>
     */
    public String getAccountType() {
        return this.AccountType;
    }

    /**
     * Set <p>账户类型</p><p>枚举值：</p><ul><li>DOMESTIC： 国内站</li><li>INTERNATIONAL： 国际站</li></ul>
     * @param AccountType <p>账户类型</p><p>枚举值：</p><ul><li>DOMESTIC： 国内站</li><li>INTERNATIONAL： 国际站</li></ul>
     */
    public void setAccountType(String AccountType) {
        this.AccountType = AccountType;
    }

    public CrossBorderCompliance() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CrossBorderCompliance(CrossBorderCompliance source) {
        if (source.ServiceProvider != null) {
            this.ServiceProvider = new String(source.ServiceProvider);
        }
        if (source.ComplianceId != null) {
            this.ComplianceId = new Long(source.ComplianceId);
        }
        if (source.Company != null) {
            this.Company = new String(source.Company);
        }
        if (source.UniformSocialCreditCode != null) {
            this.UniformSocialCreditCode = new String(source.UniformSocialCreditCode);
        }
        if (source.LegalPerson != null) {
            this.LegalPerson = new String(source.LegalPerson);
        }
        if (source.IssuingAuthority != null) {
            this.IssuingAuthority = new String(source.IssuingAuthority);
        }
        if (source.BusinessLicense != null) {
            this.BusinessLicense = new String(source.BusinessLicense);
        }
        if (source.BusinessAddress != null) {
            this.BusinessAddress = new String(source.BusinessAddress);
        }
        if (source.PostCode != null) {
            this.PostCode = new Long(source.PostCode);
        }
        if (source.Manager != null) {
            this.Manager = new String(source.Manager);
        }
        if (source.ManagerId != null) {
            this.ManagerId = new String(source.ManagerId);
        }
        if (source.ManagerIdCard != null) {
            this.ManagerIdCard = new String(source.ManagerIdCard);
        }
        if (source.ManagerAddress != null) {
            this.ManagerAddress = new String(source.ManagerAddress);
        }
        if (source.ManagerTelephone != null) {
            this.ManagerTelephone = new String(source.ManagerTelephone);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.ServiceHandlingForm != null) {
            this.ServiceHandlingForm = new String(source.ServiceHandlingForm);
        }
        if (source.AuthorizationLetter != null) {
            this.AuthorizationLetter = new String(source.AuthorizationLetter);
        }
        if (source.SafetyCommitment != null) {
            this.SafetyCommitment = new String(source.SafetyCommitment);
        }
        if (source.ServiceStartDate != null) {
            this.ServiceStartDate = new String(source.ServiceStartDate);
        }
        if (source.ServiceEndDate != null) {
            this.ServiceEndDate = new String(source.ServiceEndDate);
        }
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.LegalPersonId != null) {
            this.LegalPersonId = new String(source.LegalPersonId);
        }
        if (source.LegalPersonIdCard != null) {
            this.LegalPersonIdCard = new String(source.LegalPersonIdCard);
        }
        if (source.WhiteListFlag != null) {
            this.WhiteListFlag = new Boolean(source.WhiteListFlag);
        }
        if (source.AccountType != null) {
            this.AccountType = new String(source.AccountType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceProvider", this.ServiceProvider);
        this.setParamSimple(map, prefix + "ComplianceId", this.ComplianceId);
        this.setParamSimple(map, prefix + "Company", this.Company);
        this.setParamSimple(map, prefix + "UniformSocialCreditCode", this.UniformSocialCreditCode);
        this.setParamSimple(map, prefix + "LegalPerson", this.LegalPerson);
        this.setParamSimple(map, prefix + "IssuingAuthority", this.IssuingAuthority);
        this.setParamSimple(map, prefix + "BusinessLicense", this.BusinessLicense);
        this.setParamSimple(map, prefix + "BusinessAddress", this.BusinessAddress);
        this.setParamSimple(map, prefix + "PostCode", this.PostCode);
        this.setParamSimple(map, prefix + "Manager", this.Manager);
        this.setParamSimple(map, prefix + "ManagerId", this.ManagerId);
        this.setParamSimple(map, prefix + "ManagerIdCard", this.ManagerIdCard);
        this.setParamSimple(map, prefix + "ManagerAddress", this.ManagerAddress);
        this.setParamSimple(map, prefix + "ManagerTelephone", this.ManagerTelephone);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "ServiceHandlingForm", this.ServiceHandlingForm);
        this.setParamSimple(map, prefix + "AuthorizationLetter", this.AuthorizationLetter);
        this.setParamSimple(map, prefix + "SafetyCommitment", this.SafetyCommitment);
        this.setParamSimple(map, prefix + "ServiceStartDate", this.ServiceStartDate);
        this.setParamSimple(map, prefix + "ServiceEndDate", this.ServiceEndDate);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "LegalPersonId", this.LegalPersonId);
        this.setParamSimple(map, prefix + "LegalPersonIdCard", this.LegalPersonIdCard);
        this.setParamSimple(map, prefix + "WhiteListFlag", this.WhiteListFlag);
        this.setParamSimple(map, prefix + "AccountType", this.AccountType);

    }
}

