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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ApiKeyListItem extends AbstractModel {

    /**
    * <p>API Key ID</p>
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * <p>应用ID</p>
    */
    @SerializedName("ApplicationId")
    @Expose
    private String ApplicationId;

    /**
    * <p>API Key名称</p>
    */
    @SerializedName("ApiKeyName")
    @Expose
    private String ApiKeyName;

    /**
    * <p>状态：1启用，0禁用</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>API Key掩码</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>创建者子账号Uin</p>
    */
    @SerializedName("SubUin")
    @Expose
    private Long SubUin;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>最近使用时间（Unix时间戳）</p>
    */
    @SerializedName("LastUsedTime")
    @Expose
    private Long LastUsedTime;

    /**
    * <p>创建时间（Unix时间戳）</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
     * Get <p>API Key ID</p> 
     * @return ApiKeyId <p>API Key ID</p>
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set <p>API Key ID</p>
     * @param ApiKeyId <p>API Key ID</p>
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get <p>应用ID</p> 
     * @return ApplicationId <p>应用ID</p>
     */
    public String getApplicationId() {
        return this.ApplicationId;
    }

    /**
     * Set <p>应用ID</p>
     * @param ApplicationId <p>应用ID</p>
     */
    public void setApplicationId(String ApplicationId) {
        this.ApplicationId = ApplicationId;
    }

    /**
     * Get <p>API Key名称</p> 
     * @return ApiKeyName <p>API Key名称</p>
     */
    public String getApiKeyName() {
        return this.ApiKeyName;
    }

    /**
     * Set <p>API Key名称</p>
     * @param ApiKeyName <p>API Key名称</p>
     */
    public void setApiKeyName(String ApiKeyName) {
        this.ApiKeyName = ApiKeyName;
    }

    /**
     * Get <p>状态：1启用，0禁用</p> 
     * @return Status <p>状态：1启用，0禁用</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态：1启用，0禁用</p>
     * @param Status <p>状态：1启用，0禁用</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>API Key掩码</p> 
     * @return ApiKey <p>API Key掩码</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>API Key掩码</p>
     * @param ApiKey <p>API Key掩码</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>创建者子账号Uin</p> 
     * @return SubUin <p>创建者子账号Uin</p>
     */
    public Long getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>创建者子账号Uin</p>
     * @param SubUin <p>创建者子账号Uin</p>
     */
    public void setSubUin(Long SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>地域</p> 
     * @return Region <p>地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
     * @param Region <p>地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>最近使用时间（Unix时间戳）</p> 
     * @return LastUsedTime <p>最近使用时间（Unix时间戳）</p>
     */
    public Long getLastUsedTime() {
        return this.LastUsedTime;
    }

    /**
     * Set <p>最近使用时间（Unix时间戳）</p>
     * @param LastUsedTime <p>最近使用时间（Unix时间戳）</p>
     */
    public void setLastUsedTime(Long LastUsedTime) {
        this.LastUsedTime = LastUsedTime;
    }

    /**
     * Get <p>创建时间（Unix时间戳）</p> 
     * @return CreateTime <p>创建时间（Unix时间戳）</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间（Unix时间戳）</p>
     * @param CreateTime <p>创建时间（Unix时间戳）</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间（Unix时间戳）</p> 
     * @return UpdateTime <p>更新时间（Unix时间戳）</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间（Unix时间戳）</p>
     * @param UpdateTime <p>更新时间（Unix时间戳）</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public ApiKeyListItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ApiKeyListItem(ApiKeyListItem source) {
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.ApplicationId != null) {
            this.ApplicationId = new String(source.ApplicationId);
        }
        if (source.ApiKeyName != null) {
            this.ApiKeyName = new String(source.ApiKeyName);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.SubUin != null) {
            this.SubUin = new Long(source.SubUin);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.LastUsedTime != null) {
            this.LastUsedTime = new Long(source.LastUsedTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "ApplicationId", this.ApplicationId);
        this.setParamSimple(map, prefix + "ApiKeyName", this.ApiKeyName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "LastUsedTime", this.LastUsedTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

