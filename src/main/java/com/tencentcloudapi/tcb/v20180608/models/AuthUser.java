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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AuthUser extends AbstractModel {

    /**
    * <p>用户UUID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>AUD</p>
    */
    @SerializedName("AUD")
    @Expose
    private String AUD;

    /**
    * <p>角色，默认authenticated</p>
    */
    @SerializedName("Role")
    @Expose
    private String Role;

    /**
    * <p>邮箱</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>邮箱确认时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("EmailConfirmedAt")
    @Expose
    private String EmailConfirmedAt;

    /**
    * <p>手机号</p>
    */
    @SerializedName("Phone")
    @Expose
    private String Phone;

    /**
    * <p>手机确认时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("PhoneConfirmedAt")
    @Expose
    private String PhoneConfirmedAt;

    /**
    * <p>用户首次确认时间</p>
    */
    @SerializedName("ConfirmedAt")
    @Expose
    private String ConfirmedAt;

    /**
    * <p>上次确认邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("ConfirmationSentAt")
    @Expose
    private String ConfirmationSentAt;

    /**
    * <p>上次恢复邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("RecoverySentAt")
    @Expose
    private String RecoverySentAt;

    /**
    * <p>上次邮箱变更邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("EmailChangeSentAt")
    @Expose
    private String EmailChangeSentAt;

    /**
    * <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p>
    */
    @SerializedName("AppMetadata")
    @Expose
    private String AppMetadata;

    /**
    * <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p>
    */
    @SerializedName("UserMetadata")
    @Expose
    private String UserMetadata;

    /**
    * <p>封禁截止时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("BannedUntil")
    @Expose
    private String BannedUntil;

    /**
    * <p>是否匿名用户</p>
    */
    @SerializedName("IsAnonymous")
    @Expose
    private Boolean IsAnonymous;

    /**
    * <p>是否SSO用户</p>
    */
    @SerializedName("IsSsoUser")
    @Expose
    private Boolean IsSsoUser;

    /**
    * <p>创建时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>更新时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("LastSignInAt")
    @Expose
    private String LastSignInAt;

    /**
    * <p>软删除时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("DeletedAt")
    @Expose
    private String DeletedAt;

    /**
    * <p>用户的身份（登录方式）列表，一个用户可绑定多个 identity。</p>
    */
    @SerializedName("Identities")
    @Expose
    private AuthIdentity [] Identities;

    /**
     * Get <p>用户UUID</p> 
     * @return Id <p>用户UUID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>用户UUID</p>
     * @param Id <p>用户UUID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>AUD</p> 
     * @return AUD <p>AUD</p>
     */
    public String getAUD() {
        return this.AUD;
    }

    /**
     * Set <p>AUD</p>
     * @param AUD <p>AUD</p>
     */
    public void setAUD(String AUD) {
        this.AUD = AUD;
    }

    /**
     * Get <p>角色，默认authenticated</p> 
     * @return Role <p>角色，默认authenticated</p>
     */
    public String getRole() {
        return this.Role;
    }

    /**
     * Set <p>角色，默认authenticated</p>
     * @param Role <p>角色，默认authenticated</p>
     */
    public void setRole(String Role) {
        this.Role = Role;
    }

    /**
     * Get <p>邮箱</p> 
     * @return Email <p>邮箱</p>
     */
    public String getEmail() {
        return this.Email;
    }

    /**
     * Set <p>邮箱</p>
     * @param Email <p>邮箱</p>
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * Get <p>邮箱确认时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return EmailConfirmedAt <p>邮箱确认时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getEmailConfirmedAt() {
        return this.EmailConfirmedAt;
    }

    /**
     * Set <p>邮箱确认时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param EmailConfirmedAt <p>邮箱确认时间(RFC3339)(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setEmailConfirmedAt(String EmailConfirmedAt) {
        this.EmailConfirmedAt = EmailConfirmedAt;
    }

    /**
     * Get <p>手机号</p> 
     * @return Phone <p>手机号</p>
     */
    public String getPhone() {
        return this.Phone;
    }

    /**
     * Set <p>手机号</p>
     * @param Phone <p>手机号</p>
     */
    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    /**
     * Get <p>手机确认时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return PhoneConfirmedAt <p>手机确认时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getPhoneConfirmedAt() {
        return this.PhoneConfirmedAt;
    }

    /**
     * Set <p>手机确认时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param PhoneConfirmedAt <p>手机确认时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setPhoneConfirmedAt(String PhoneConfirmedAt) {
        this.PhoneConfirmedAt = PhoneConfirmedAt;
    }

    /**
     * Get <p>用户首次确认时间</p> 
     * @return ConfirmedAt <p>用户首次确认时间</p>
     */
    public String getConfirmedAt() {
        return this.ConfirmedAt;
    }

    /**
     * Set <p>用户首次确认时间</p>
     * @param ConfirmedAt <p>用户首次确认时间</p>
     */
    public void setConfirmedAt(String ConfirmedAt) {
        this.ConfirmedAt = ConfirmedAt;
    }

    /**
     * Get <p>上次确认邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return ConfirmationSentAt <p>上次确认邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getConfirmationSentAt() {
        return this.ConfirmationSentAt;
    }

    /**
     * Set <p>上次确认邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param ConfirmationSentAt <p>上次确认邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setConfirmationSentAt(String ConfirmationSentAt) {
        this.ConfirmationSentAt = ConfirmationSentAt;
    }

    /**
     * Get <p>上次恢复邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return RecoverySentAt <p>上次恢复邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getRecoverySentAt() {
        return this.RecoverySentAt;
    }

    /**
     * Set <p>上次恢复邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param RecoverySentAt <p>上次恢复邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setRecoverySentAt(String RecoverySentAt) {
        this.RecoverySentAt = RecoverySentAt;
    }

    /**
     * Get <p>上次邮箱变更邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return EmailChangeSentAt <p>上次邮箱变更邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getEmailChangeSentAt() {
        return this.EmailChangeSentAt;
    }

    /**
     * Set <p>上次邮箱变更邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param EmailChangeSentAt <p>上次邮箱变更邮件发送时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setEmailChangeSentAt(String EmailChangeSentAt) {
        this.EmailChangeSentAt = EmailChangeSentAt;
    }

    /**
     * Get <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p> 
     * @return AppMetadata <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p>
     */
    public String getAppMetadata() {
        return this.AppMetadata;
    }

    /**
     * Set <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p>
     * @param AppMetadata <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p>
     */
    public void setAppMetadata(String AppMetadata) {
        this.AppMetadata = AppMetadata;
    }

    /**
     * Get <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p> 
     * @return UserMetadata <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p>
     */
    public String getUserMetadata() {
        return this.UserMetadata;
    }

    /**
     * Set <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p>
     * @param UserMetadata <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p>
     */
    public void setUserMetadata(String UserMetadata) {
        this.UserMetadata = UserMetadata;
    }

    /**
     * Get <p>封禁截止时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return BannedUntil <p>封禁截止时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getBannedUntil() {
        return this.BannedUntil;
    }

    /**
     * Set <p>封禁截止时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param BannedUntil <p>封禁截止时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setBannedUntil(String BannedUntil) {
        this.BannedUntil = BannedUntil;
    }

    /**
     * Get <p>是否匿名用户</p> 
     * @return IsAnonymous <p>是否匿名用户</p>
     */
    public Boolean getIsAnonymous() {
        return this.IsAnonymous;
    }

    /**
     * Set <p>是否匿名用户</p>
     * @param IsAnonymous <p>是否匿名用户</p>
     */
    public void setIsAnonymous(Boolean IsAnonymous) {
        this.IsAnonymous = IsAnonymous;
    }

    /**
     * Get <p>是否SSO用户</p> 
     * @return IsSsoUser <p>是否SSO用户</p>
     */
    public Boolean getIsSsoUser() {
        return this.IsSsoUser;
    }

    /**
     * Set <p>是否SSO用户</p>
     * @param IsSsoUser <p>是否SSO用户</p>
     */
    public void setIsSsoUser(Boolean IsSsoUser) {
        this.IsSsoUser = IsSsoUser;
    }

    /**
     * Get <p>创建时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return CreatedAt <p>创建时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>创建时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param CreatedAt <p>创建时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>更新时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return UpdatedAt <p>更新时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>更新时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param UpdatedAt <p>更新时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return LastSignInAt <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getLastSignInAt() {
        return this.LastSignInAt;
    }

    /**
     * Set <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param LastSignInAt <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setLastSignInAt(String LastSignInAt) {
        this.LastSignInAt = LastSignInAt;
    }

    /**
     * Get <p>软删除时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p> 
     * @return DeletedAt <p>软删除时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public String getDeletedAt() {
        return this.DeletedAt;
    }

    /**
     * Set <p>软删除时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     * @param DeletedAt <p>软删除时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
     */
    public void setDeletedAt(String DeletedAt) {
        this.DeletedAt = DeletedAt;
    }

    /**
     * Get <p>用户的身份（登录方式）列表，一个用户可绑定多个 identity。</p> 
     * @return Identities <p>用户的身份（登录方式）列表，一个用户可绑定多个 identity。</p>
     */
    public AuthIdentity [] getIdentities() {
        return this.Identities;
    }

    /**
     * Set <p>用户的身份（登录方式）列表，一个用户可绑定多个 identity。</p>
     * @param Identities <p>用户的身份（登录方式）列表，一个用户可绑定多个 identity。</p>
     */
    public void setIdentities(AuthIdentity [] Identities) {
        this.Identities = Identities;
    }

    public AuthUser() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AuthUser(AuthUser source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.AUD != null) {
            this.AUD = new String(source.AUD);
        }
        if (source.Role != null) {
            this.Role = new String(source.Role);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.EmailConfirmedAt != null) {
            this.EmailConfirmedAt = new String(source.EmailConfirmedAt);
        }
        if (source.Phone != null) {
            this.Phone = new String(source.Phone);
        }
        if (source.PhoneConfirmedAt != null) {
            this.PhoneConfirmedAt = new String(source.PhoneConfirmedAt);
        }
        if (source.ConfirmedAt != null) {
            this.ConfirmedAt = new String(source.ConfirmedAt);
        }
        if (source.ConfirmationSentAt != null) {
            this.ConfirmationSentAt = new String(source.ConfirmationSentAt);
        }
        if (source.RecoverySentAt != null) {
            this.RecoverySentAt = new String(source.RecoverySentAt);
        }
        if (source.EmailChangeSentAt != null) {
            this.EmailChangeSentAt = new String(source.EmailChangeSentAt);
        }
        if (source.AppMetadata != null) {
            this.AppMetadata = new String(source.AppMetadata);
        }
        if (source.UserMetadata != null) {
            this.UserMetadata = new String(source.UserMetadata);
        }
        if (source.BannedUntil != null) {
            this.BannedUntil = new String(source.BannedUntil);
        }
        if (source.IsAnonymous != null) {
            this.IsAnonymous = new Boolean(source.IsAnonymous);
        }
        if (source.IsSsoUser != null) {
            this.IsSsoUser = new Boolean(source.IsSsoUser);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.LastSignInAt != null) {
            this.LastSignInAt = new String(source.LastSignInAt);
        }
        if (source.DeletedAt != null) {
            this.DeletedAt = new String(source.DeletedAt);
        }
        if (source.Identities != null) {
            this.Identities = new AuthIdentity[source.Identities.length];
            for (int i = 0; i < source.Identities.length; i++) {
                this.Identities[i] = new AuthIdentity(source.Identities[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "AUD", this.AUD);
        this.setParamSimple(map, prefix + "Role", this.Role);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "EmailConfirmedAt", this.EmailConfirmedAt);
        this.setParamSimple(map, prefix + "Phone", this.Phone);
        this.setParamSimple(map, prefix + "PhoneConfirmedAt", this.PhoneConfirmedAt);
        this.setParamSimple(map, prefix + "ConfirmedAt", this.ConfirmedAt);
        this.setParamSimple(map, prefix + "ConfirmationSentAt", this.ConfirmationSentAt);
        this.setParamSimple(map, prefix + "RecoverySentAt", this.RecoverySentAt);
        this.setParamSimple(map, prefix + "EmailChangeSentAt", this.EmailChangeSentAt);
        this.setParamSimple(map, prefix + "AppMetadata", this.AppMetadata);
        this.setParamSimple(map, prefix + "UserMetadata", this.UserMetadata);
        this.setParamSimple(map, prefix + "BannedUntil", this.BannedUntil);
        this.setParamSimple(map, prefix + "IsAnonymous", this.IsAnonymous);
        this.setParamSimple(map, prefix + "IsSsoUser", this.IsSsoUser);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamSimple(map, prefix + "LastSignInAt", this.LastSignInAt);
        this.setParamSimple(map, prefix + "DeletedAt", this.DeletedAt);
        this.setParamArrayObj(map, prefix + "Identities.", this.Identities);

    }
}

