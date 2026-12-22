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
package com.tencentcloudapi.ess.v20201111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RegisterInfo extends AbstractModel {

    /**
    * <p>法人姓名</p>
    */
    @SerializedName("LegalName")
    @Expose
    private String LegalName;

    /**
    * <p>社会统一信用代码</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Uscc")
    @Expose
    private String Uscc;

    /**
    * <p>社会统一信用代码</p>
    */
    @SerializedName("UnifiedSocialCreditCode")
    @Expose
    private String UnifiedSocialCreditCode;

    /**
    * <p>组织机构企业注册地址。 请确认该企业注册地址与企业营业执照中注册的地址一致。</p>
    */
    @SerializedName("OrganizationAddress")
    @Expose
    private String OrganizationAddress;

    /**
    * <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
    */
    @SerializedName("AuthorizationTypes")
    @Expose
    private Long [] AuthorizationTypes;

    /**
    * <p>指定企业认证的授权方式:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
    */
    @SerializedName("AuthorizationType")
    @Expose
    private Long AuthorizationType;

    /**
    * <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>1</strong>: 上传营业执照</li><li><strong>2</strong>: 腾讯云快速认证</li><li><strong>3</strong>: 腾讯商户号授权<font color="red">（仅支持小程序端）</font></li></ul>
    */
    @SerializedName("AuthorizationMethods")
    @Expose
    private Long [] AuthorizationMethods;

    /**
    * <p>企业证照类型：</p><p>USCC :(默认)工商组织营业执照<br>PRACTICELICENSEOFMEDICALINSTITUTION :医疗机构执业许可证<br>CLINICFILLINGCERTIFICATE:诊所备案证</p>
    */
    @SerializedName("OrganizationIdCardType")
    @Expose
    private String OrganizationIdCardType;

    /**
    * <p>企业创建时候的个性化参数。<br>其中，包括一下内容：<br>LegalNameSame  是否可以编辑法人。<br>UnifiedSocialCreditCodeSame  是否可以编辑证件号码。<br>OrganizationIdCardTypeSame  是否可以更改证照类型。</p>
    */
    @SerializedName("RegisterInfoOption")
    @Expose
    private RegisterInfoOption RegisterInfoOption;

    /**
    * <p>指定企业认证时超管（经办人）的实名认证方式，支持多选:<br>注： 数组的第一位表示默认认证方式，如果失败会让用户选择设置的认证方式</p><p><img src="https://qcloudimg.tencent-cloud.cn/raw/afd9aae15cbb94f9e6096f2080d4c403.png" alt="image"></p><p>枚举值：</p><ul><li>1： 人脸认证</li><li>11：  微信授权认证（仅微信小程序端支持）</li><li>3： 运营商三要素，需到运营商处比对手机号实名信息（名字、手机号、证件号）校验一致才能成功进行实名认证。（如果是港澳台客户，不支持该参数）</li></ul>
    */
    @SerializedName("AdminVerifyTypes")
    @Expose
    private Long [] AdminVerifyTypes;

    /**
     * Get <p>法人姓名</p> 
     * @return LegalName <p>法人姓名</p>
     */
    public String getLegalName() {
        return this.LegalName;
    }

    /**
     * Set <p>法人姓名</p>
     * @param LegalName <p>法人姓名</p>
     */
    public void setLegalName(String LegalName) {
        this.LegalName = LegalName;
    }

    /**
     * Get <p>社会统一信用代码</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Uscc <p>社会统一信用代码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public String getUscc() {
        return this.Uscc;
    }

    /**
     * Set <p>社会统一信用代码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Uscc <p>社会统一信用代码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @deprecated
     */
    @Deprecated
    public void setUscc(String Uscc) {
        this.Uscc = Uscc;
    }

    /**
     * Get <p>社会统一信用代码</p> 
     * @return UnifiedSocialCreditCode <p>社会统一信用代码</p>
     */
    public String getUnifiedSocialCreditCode() {
        return this.UnifiedSocialCreditCode;
    }

    /**
     * Set <p>社会统一信用代码</p>
     * @param UnifiedSocialCreditCode <p>社会统一信用代码</p>
     */
    public void setUnifiedSocialCreditCode(String UnifiedSocialCreditCode) {
        this.UnifiedSocialCreditCode = UnifiedSocialCreditCode;
    }

    /**
     * Get <p>组织机构企业注册地址。 请确认该企业注册地址与企业营业执照中注册的地址一致。</p> 
     * @return OrganizationAddress <p>组织机构企业注册地址。 请确认该企业注册地址与企业营业执照中注册的地址一致。</p>
     */
    public String getOrganizationAddress() {
        return this.OrganizationAddress;
    }

    /**
     * Set <p>组织机构企业注册地址。 请确认该企业注册地址与企业营业执照中注册的地址一致。</p>
     * @param OrganizationAddress <p>组织机构企业注册地址。 请确认该企业注册地址与企业营业执照中注册的地址一致。</p>
     */
    public void setOrganizationAddress(String OrganizationAddress) {
        this.OrganizationAddress = OrganizationAddress;
    }

    /**
     * Get <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul> 
     * @return AuthorizationTypes <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     */
    public Long [] getAuthorizationTypes() {
        return this.AuthorizationTypes;
    }

    /**
     * Set <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     * @param AuthorizationTypes <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     */
    public void setAuthorizationTypes(Long [] AuthorizationTypes) {
        this.AuthorizationTypes = AuthorizationTypes;
    }

    /**
     * Get <p>指定企业认证的授权方式:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul> 
     * @return AuthorizationType <p>指定企业认证的授权方式:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     * @deprecated
     */
    @Deprecated
    public Long getAuthorizationType() {
        return this.AuthorizationType;
    }

    /**
     * Set <p>指定企业认证的授权方式:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     * @param AuthorizationType <p>指定企业认证的授权方式:</p><ul><li><strong>2</strong>: 法人授权方式</li><li><strong>5</strong>: 授权书+对公打款方式</li></ul>
     * @deprecated
     */
    @Deprecated
    public void setAuthorizationType(Long AuthorizationType) {
        this.AuthorizationType = AuthorizationType;
    }

    /**
     * Get <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>1</strong>: 上传营业执照</li><li><strong>2</strong>: 腾讯云快速认证</li><li><strong>3</strong>: 腾讯商户号授权<font color="red">（仅支持小程序端）</font></li></ul> 
     * @return AuthorizationMethods <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>1</strong>: 上传营业执照</li><li><strong>2</strong>: 腾讯云快速认证</li><li><strong>3</strong>: 腾讯商户号授权<font color="red">（仅支持小程序端）</font></li></ul>
     */
    public Long [] getAuthorizationMethods() {
        return this.AuthorizationMethods;
    }

    /**
     * Set <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>1</strong>: 上传营业执照</li><li><strong>2</strong>: 腾讯云快速认证</li><li><strong>3</strong>: 腾讯商户号授权<font color="red">（仅支持小程序端）</font></li></ul>
     * @param AuthorizationMethods <p>指定企业认证的授权方式 支持多选:</p><ul><li><strong>1</strong>: 上传营业执照</li><li><strong>2</strong>: 腾讯云快速认证</li><li><strong>3</strong>: 腾讯商户号授权<font color="red">（仅支持小程序端）</font></li></ul>
     */
    public void setAuthorizationMethods(Long [] AuthorizationMethods) {
        this.AuthorizationMethods = AuthorizationMethods;
    }

    /**
     * Get <p>企业证照类型：</p><p>USCC :(默认)工商组织营业执照<br>PRACTICELICENSEOFMEDICALINSTITUTION :医疗机构执业许可证<br>CLINICFILLINGCERTIFICATE:诊所备案证</p> 
     * @return OrganizationIdCardType <p>企业证照类型：</p><p>USCC :(默认)工商组织营业执照<br>PRACTICELICENSEOFMEDICALINSTITUTION :医疗机构执业许可证<br>CLINICFILLINGCERTIFICATE:诊所备案证</p>
     */
    public String getOrganizationIdCardType() {
        return this.OrganizationIdCardType;
    }

    /**
     * Set <p>企业证照类型：</p><p>USCC :(默认)工商组织营业执照<br>PRACTICELICENSEOFMEDICALINSTITUTION :医疗机构执业许可证<br>CLINICFILLINGCERTIFICATE:诊所备案证</p>
     * @param OrganizationIdCardType <p>企业证照类型：</p><p>USCC :(默认)工商组织营业执照<br>PRACTICELICENSEOFMEDICALINSTITUTION :医疗机构执业许可证<br>CLINICFILLINGCERTIFICATE:诊所备案证</p>
     */
    public void setOrganizationIdCardType(String OrganizationIdCardType) {
        this.OrganizationIdCardType = OrganizationIdCardType;
    }

    /**
     * Get <p>企业创建时候的个性化参数。<br>其中，包括一下内容：<br>LegalNameSame  是否可以编辑法人。<br>UnifiedSocialCreditCodeSame  是否可以编辑证件号码。<br>OrganizationIdCardTypeSame  是否可以更改证照类型。</p> 
     * @return RegisterInfoOption <p>企业创建时候的个性化参数。<br>其中，包括一下内容：<br>LegalNameSame  是否可以编辑法人。<br>UnifiedSocialCreditCodeSame  是否可以编辑证件号码。<br>OrganizationIdCardTypeSame  是否可以更改证照类型。</p>
     */
    public RegisterInfoOption getRegisterInfoOption() {
        return this.RegisterInfoOption;
    }

    /**
     * Set <p>企业创建时候的个性化参数。<br>其中，包括一下内容：<br>LegalNameSame  是否可以编辑法人。<br>UnifiedSocialCreditCodeSame  是否可以编辑证件号码。<br>OrganizationIdCardTypeSame  是否可以更改证照类型。</p>
     * @param RegisterInfoOption <p>企业创建时候的个性化参数。<br>其中，包括一下内容：<br>LegalNameSame  是否可以编辑法人。<br>UnifiedSocialCreditCodeSame  是否可以编辑证件号码。<br>OrganizationIdCardTypeSame  是否可以更改证照类型。</p>
     */
    public void setRegisterInfoOption(RegisterInfoOption RegisterInfoOption) {
        this.RegisterInfoOption = RegisterInfoOption;
    }

    /**
     * Get <p>指定企业认证时超管（经办人）的实名认证方式，支持多选:<br>注： 数组的第一位表示默认认证方式，如果失败会让用户选择设置的认证方式</p><p><img src="https://qcloudimg.tencent-cloud.cn/raw/afd9aae15cbb94f9e6096f2080d4c403.png" alt="image"></p><p>枚举值：</p><ul><li>1： 人脸认证</li><li>11：  微信授权认证（仅微信小程序端支持）</li><li>3： 运营商三要素，需到运营商处比对手机号实名信息（名字、手机号、证件号）校验一致才能成功进行实名认证。（如果是港澳台客户，不支持该参数）</li></ul> 
     * @return AdminVerifyTypes <p>指定企业认证时超管（经办人）的实名认证方式，支持多选:<br>注： 数组的第一位表示默认认证方式，如果失败会让用户选择设置的认证方式</p><p><img src="https://qcloudimg.tencent-cloud.cn/raw/afd9aae15cbb94f9e6096f2080d4c403.png" alt="image"></p><p>枚举值：</p><ul><li>1： 人脸认证</li><li>11：  微信授权认证（仅微信小程序端支持）</li><li>3： 运营商三要素，需到运营商处比对手机号实名信息（名字、手机号、证件号）校验一致才能成功进行实名认证。（如果是港澳台客户，不支持该参数）</li></ul>
     */
    public Long [] getAdminVerifyTypes() {
        return this.AdminVerifyTypes;
    }

    /**
     * Set <p>指定企业认证时超管（经办人）的实名认证方式，支持多选:<br>注： 数组的第一位表示默认认证方式，如果失败会让用户选择设置的认证方式</p><p><img src="https://qcloudimg.tencent-cloud.cn/raw/afd9aae15cbb94f9e6096f2080d4c403.png" alt="image"></p><p>枚举值：</p><ul><li>1： 人脸认证</li><li>11：  微信授权认证（仅微信小程序端支持）</li><li>3： 运营商三要素，需到运营商处比对手机号实名信息（名字、手机号、证件号）校验一致才能成功进行实名认证。（如果是港澳台客户，不支持该参数）</li></ul>
     * @param AdminVerifyTypes <p>指定企业认证时超管（经办人）的实名认证方式，支持多选:<br>注： 数组的第一位表示默认认证方式，如果失败会让用户选择设置的认证方式</p><p><img src="https://qcloudimg.tencent-cloud.cn/raw/afd9aae15cbb94f9e6096f2080d4c403.png" alt="image"></p><p>枚举值：</p><ul><li>1： 人脸认证</li><li>11：  微信授权认证（仅微信小程序端支持）</li><li>3： 运营商三要素，需到运营商处比对手机号实名信息（名字、手机号、证件号）校验一致才能成功进行实名认证。（如果是港澳台客户，不支持该参数）</li></ul>
     */
    public void setAdminVerifyTypes(Long [] AdminVerifyTypes) {
        this.AdminVerifyTypes = AdminVerifyTypes;
    }

    public RegisterInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RegisterInfo(RegisterInfo source) {
        if (source.LegalName != null) {
            this.LegalName = new String(source.LegalName);
        }
        if (source.Uscc != null) {
            this.Uscc = new String(source.Uscc);
        }
        if (source.UnifiedSocialCreditCode != null) {
            this.UnifiedSocialCreditCode = new String(source.UnifiedSocialCreditCode);
        }
        if (source.OrganizationAddress != null) {
            this.OrganizationAddress = new String(source.OrganizationAddress);
        }
        if (source.AuthorizationTypes != null) {
            this.AuthorizationTypes = new Long[source.AuthorizationTypes.length];
            for (int i = 0; i < source.AuthorizationTypes.length; i++) {
                this.AuthorizationTypes[i] = new Long(source.AuthorizationTypes[i]);
            }
        }
        if (source.AuthorizationType != null) {
            this.AuthorizationType = new Long(source.AuthorizationType);
        }
        if (source.AuthorizationMethods != null) {
            this.AuthorizationMethods = new Long[source.AuthorizationMethods.length];
            for (int i = 0; i < source.AuthorizationMethods.length; i++) {
                this.AuthorizationMethods[i] = new Long(source.AuthorizationMethods[i]);
            }
        }
        if (source.OrganizationIdCardType != null) {
            this.OrganizationIdCardType = new String(source.OrganizationIdCardType);
        }
        if (source.RegisterInfoOption != null) {
            this.RegisterInfoOption = new RegisterInfoOption(source.RegisterInfoOption);
        }
        if (source.AdminVerifyTypes != null) {
            this.AdminVerifyTypes = new Long[source.AdminVerifyTypes.length];
            for (int i = 0; i < source.AdminVerifyTypes.length; i++) {
                this.AdminVerifyTypes[i] = new Long(source.AdminVerifyTypes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LegalName", this.LegalName);
        this.setParamSimple(map, prefix + "Uscc", this.Uscc);
        this.setParamSimple(map, prefix + "UnifiedSocialCreditCode", this.UnifiedSocialCreditCode);
        this.setParamSimple(map, prefix + "OrganizationAddress", this.OrganizationAddress);
        this.setParamArraySimple(map, prefix + "AuthorizationTypes.", this.AuthorizationTypes);
        this.setParamSimple(map, prefix + "AuthorizationType", this.AuthorizationType);
        this.setParamArraySimple(map, prefix + "AuthorizationMethods.", this.AuthorizationMethods);
        this.setParamSimple(map, prefix + "OrganizationIdCardType", this.OrganizationIdCardType);
        this.setParamObj(map, prefix + "RegisterInfoOption.", this.RegisterInfoOption);
        this.setParamArraySimple(map, prefix + "AdminVerifyTypes.", this.AdminVerifyTypes);

    }
}

