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

public class ModifyAuthUserRequest extends AbstractModel {

    /**
    * <p>环境id</p>
    */
    @SerializedName("EnvId")
    @Expose
    private String EnvId;

    /**
    * <p>用户UUID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>邮箱(可选)</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>手机号(可选)</p>
    */
    @SerializedName("Phone")
    @Expose
    private String Phone;

    /**
    * <p>密码(可选)</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>直接标记邮箱已确认</p>
    */
    @SerializedName("EmailConfirm")
    @Expose
    private Boolean EmailConfirm;

    /**
    * <p>直接标记手机已确认</p>
    */
    @SerializedName("PhoneConfirm")
    @Expose
    private Boolean PhoneConfirm;

    /**
    * <p>用户自定义资料。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;username&quot;:&quot;alice&quot;}</p>
    */
    @SerializedName("UserMetadata")
    @Expose
    private String UserMetadata;

    /**
    * <p>管理员维度metadata(用户不可改)。因云API不支持对象类型，此处传 JSON 字符串，如 {&quot;role&quot;:&quot;admin&quot;}</p>
    */
    @SerializedName("AppMetadata")
    @Expose
    private String AppMetadata;

    /**
    * <p>封禁时长：&quot;876000h&quot;=永久封禁；&quot;none&quot;=解封。最大 32 字符。</p>
    */
    @SerializedName("BanDuration")
    @Expose
    private String BanDuration;

    /**
     * Get <p>环境id</p> 
     * @return EnvId <p>环境id</p>
     */
    public String getEnvId() {
        return this.EnvId;
    }

    /**
     * Set <p>环境id</p>
     * @param EnvId <p>环境id</p>
     */
    public void setEnvId(String EnvId) {
        this.EnvId = EnvId;
    }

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
     * Get <p>邮箱(可选)</p> 
     * @return Email <p>邮箱(可选)</p>
     */
    public String getEmail() {
        return this.Email;
    }

    /**
     * Set <p>邮箱(可选)</p>
     * @param Email <p>邮箱(可选)</p>
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * Get <p>手机号(可选)</p> 
     * @return Phone <p>手机号(可选)</p>
     */
    public String getPhone() {
        return this.Phone;
    }

    /**
     * Set <p>手机号(可选)</p>
     * @param Phone <p>手机号(可选)</p>
     */
    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    /**
     * Get <p>密码(可选)</p> 
     * @return Password <p>密码(可选)</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>密码(可选)</p>
     * @param Password <p>密码(可选)</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>直接标记邮箱已确认</p> 
     * @return EmailConfirm <p>直接标记邮箱已确认</p>
     */
    public Boolean getEmailConfirm() {
        return this.EmailConfirm;
    }

    /**
     * Set <p>直接标记邮箱已确认</p>
     * @param EmailConfirm <p>直接标记邮箱已确认</p>
     */
    public void setEmailConfirm(Boolean EmailConfirm) {
        this.EmailConfirm = EmailConfirm;
    }

    /**
     * Get <p>直接标记手机已确认</p> 
     * @return PhoneConfirm <p>直接标记手机已确认</p>
     */
    public Boolean getPhoneConfirm() {
        return this.PhoneConfirm;
    }

    /**
     * Set <p>直接标记手机已确认</p>
     * @param PhoneConfirm <p>直接标记手机已确认</p>
     */
    public void setPhoneConfirm(Boolean PhoneConfirm) {
        this.PhoneConfirm = PhoneConfirm;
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
     * Get <p>封禁时长：&quot;876000h&quot;=永久封禁；&quot;none&quot;=解封。最大 32 字符。</p> 
     * @return BanDuration <p>封禁时长：&quot;876000h&quot;=永久封禁；&quot;none&quot;=解封。最大 32 字符。</p>
     */
    public String getBanDuration() {
        return this.BanDuration;
    }

    /**
     * Set <p>封禁时长：&quot;876000h&quot;=永久封禁；&quot;none&quot;=解封。最大 32 字符。</p>
     * @param BanDuration <p>封禁时长：&quot;876000h&quot;=永久封禁；&quot;none&quot;=解封。最大 32 字符。</p>
     */
    public void setBanDuration(String BanDuration) {
        this.BanDuration = BanDuration;
    }

    public ModifyAuthUserRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAuthUserRequest(ModifyAuthUserRequest source) {
        if (source.EnvId != null) {
            this.EnvId = new String(source.EnvId);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.Phone != null) {
            this.Phone = new String(source.Phone);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.EmailConfirm != null) {
            this.EmailConfirm = new Boolean(source.EmailConfirm);
        }
        if (source.PhoneConfirm != null) {
            this.PhoneConfirm = new Boolean(source.PhoneConfirm);
        }
        if (source.UserMetadata != null) {
            this.UserMetadata = new String(source.UserMetadata);
        }
        if (source.AppMetadata != null) {
            this.AppMetadata = new String(source.AppMetadata);
        }
        if (source.BanDuration != null) {
            this.BanDuration = new String(source.BanDuration);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnvId", this.EnvId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "Phone", this.Phone);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "EmailConfirm", this.EmailConfirm);
        this.setParamSimple(map, prefix + "PhoneConfirm", this.PhoneConfirm);
        this.setParamSimple(map, prefix + "UserMetadata", this.UserMetadata);
        this.setParamSimple(map, prefix + "AppMetadata", this.AppMetadata);
        this.setParamSimple(map, prefix + "BanDuration", this.BanDuration);

    }
}

