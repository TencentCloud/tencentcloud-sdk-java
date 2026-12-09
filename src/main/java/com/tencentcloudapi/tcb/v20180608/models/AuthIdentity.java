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

public class AuthIdentity extends AbstractModel {

    /**
    * <p>identity 记录自身的唯一 Id</p>
    */
    @SerializedName("IdentityId")
    @Expose
    private String IdentityId;

    /**
    * <p>Identity ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>用户UUID</p>
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * <p>提供商</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>Identity数据。因云API不支持对象类型，返回为 JSON 字符串</p>
    */
    @SerializedName("IdentityData")
    @Expose
    private String IdentityData;

    /**
    * <p>邮箱</p>
    */
    @SerializedName("Email")
    @Expose
    private String Email;

    /**
    * <p>最近登录时间(RFC3339, UTC+0, 格式 YYYY-MM-DDTHH:mm:ssZ)</p>
    */
    @SerializedName("LastSignInAt")
    @Expose
    private String LastSignInAt;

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
     * Get <p>identity 记录自身的唯一 Id</p> 
     * @return IdentityId <p>identity 记录自身的唯一 Id</p>
     */
    public String getIdentityId() {
        return this.IdentityId;
    }

    /**
     * Set <p>identity 记录自身的唯一 Id</p>
     * @param IdentityId <p>identity 记录自身的唯一 Id</p>
     */
    public void setIdentityId(String IdentityId) {
        this.IdentityId = IdentityId;
    }

    /**
     * Get <p>Identity ID</p> 
     * @return Id <p>Identity ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Identity ID</p>
     * @param Id <p>Identity ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>用户UUID</p> 
     * @return UserId <p>用户UUID</p>
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set <p>用户UUID</p>
     * @param UserId <p>用户UUID</p>
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get <p>提供商</p> 
     * @return Provider <p>提供商</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>提供商</p>
     * @param Provider <p>提供商</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>Identity数据。因云API不支持对象类型，返回为 JSON 字符串</p> 
     * @return IdentityData <p>Identity数据。因云API不支持对象类型，返回为 JSON 字符串</p>
     */
    public String getIdentityData() {
        return this.IdentityData;
    }

    /**
     * Set <p>Identity数据。因云API不支持对象类型，返回为 JSON 字符串</p>
     * @param IdentityData <p>Identity数据。因云API不支持对象类型，返回为 JSON 字符串</p>
     */
    public void setIdentityData(String IdentityData) {
        this.IdentityData = IdentityData;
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

    public AuthIdentity() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AuthIdentity(AuthIdentity source) {
        if (source.IdentityId != null) {
            this.IdentityId = new String(source.IdentityId);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.IdentityData != null) {
            this.IdentityData = new String(source.IdentityData);
        }
        if (source.Email != null) {
            this.Email = new String(source.Email);
        }
        if (source.LastSignInAt != null) {
            this.LastSignInAt = new String(source.LastSignInAt);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IdentityId", this.IdentityId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "IdentityData", this.IdentityData);
        this.setParamSimple(map, prefix + "Email", this.Email);
        this.setParamSimple(map, prefix + "LastSignInAt", this.LastSignInAt);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);

    }
}

