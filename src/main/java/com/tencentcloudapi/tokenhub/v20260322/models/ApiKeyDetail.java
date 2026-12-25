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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ApiKeyDetail extends AbstractModel {

    /**
    * <p>API 密钥 ID。</p>
    */
    @SerializedName("ApiKeyId")
    @Expose
    private String ApiKeyId;

    /**
    * <p>名称。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>API 密钥值。接口返回脱敏值</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>备注。</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>平台类型。当前支持填值：maas</p>
    */
    @SerializedName("Platform")
    @Expose
    private String Platform;

    /**
    * <p>主账号。</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>子账号。</p>
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * <p>状态。取值：enable（启用）、disable（禁用）。</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>绑定类型。取值：all（全部模型和服务）、model_all_endpoint_custom（全部模型+自定义服务）、model_custom_endpoint_all（自定义模型+全部服务）、model_custom_endpoint_custom（自定义模型+自定义服务）。</p>
    */
    @SerializedName("BindType")
    @Expose
    private String BindType;

    /**
    * <p>创建时间。格式：YYYY-MM-DD HH:mm:ss。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间。格式：YYYY-MM-DD HH:mm:ss。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>应用 ID。</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>是否可编辑。true 表示可编辑，false 表示不可编辑。</p>
    */
    @SerializedName("Editable")
    @Expose
    private Boolean Editable;

    /**
    * <p>绑定资源列表，区分 endpoint 和 model 类型。</p>
    */
    @SerializedName("BindingItems")
    @Expose
    private BindingItem [] BindingItems;

    /**
    * <p>IP 白名单列表。支持 IPv4 和 CIDR 格式。空数组表示不限制 IP。</p>
    */
    @SerializedName("IpWhitelist")
    @Expose
    private String [] IpWhitelist;

    /**
    * <p>当Platform为maas时该字段为空</p>
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * <p>Token 限额信息多维度列表。未配置限额时不返回该字段。</p>
    */
    @SerializedName("QuotaSet")
    @Expose
    private QuotaInfo [] QuotaSet;

    /**
    * <p>Token 限额状态。空字符串表示未配置任何限额包；active 表示已配置且当前可用；inactive 表示已配置但额度耗尽</p>
    */
    @SerializedName("QuotaStatus")
    @Expose
    private String QuotaStatus;

    /**
    * <p>所属企业空间 ID。</p>
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get <p>API 密钥 ID。</p> 
     * @return ApiKeyId <p>API 密钥 ID。</p>
     */
    public String getApiKeyId() {
        return this.ApiKeyId;
    }

    /**
     * Set <p>API 密钥 ID。</p>
     * @param ApiKeyId <p>API 密钥 ID。</p>
     */
    public void setApiKeyId(String ApiKeyId) {
        this.ApiKeyId = ApiKeyId;
    }

    /**
     * Get <p>名称。</p> 
     * @return Name <p>名称。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称。</p>
     * @param Name <p>名称。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>API 密钥值。接口返回脱敏值</p> 
     * @return ApiKey <p>API 密钥值。接口返回脱敏值</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>API 密钥值。接口返回脱敏值</p>
     * @param ApiKey <p>API 密钥值。接口返回脱敏值</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>备注。</p> 
     * @return Remark <p>备注。</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注。</p>
     * @param Remark <p>备注。</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>平台类型。当前支持填值：maas</p> 
     * @return Platform <p>平台类型。当前支持填值：maas</p>
     */
    public String getPlatform() {
        return this.Platform;
    }

    /**
     * Set <p>平台类型。当前支持填值：maas</p>
     * @param Platform <p>平台类型。当前支持填值：maas</p>
     */
    public void setPlatform(String Platform) {
        this.Platform = Platform;
    }

    /**
     * Get <p>主账号。</p> 
     * @return Uin <p>主账号。</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>主账号。</p>
     * @param Uin <p>主账号。</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>子账号。</p> 
     * @return SubUin <p>子账号。</p>
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>子账号。</p>
     * @param SubUin <p>子账号。</p>
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>状态。取值：enable（启用）、disable（禁用）。</p> 
     * @return Status <p>状态。取值：enable（启用）、disable（禁用）。</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态。取值：enable（启用）、disable（禁用）。</p>
     * @param Status <p>状态。取值：enable（启用）、disable（禁用）。</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>绑定类型。取值：all（全部模型和服务）、model_all_endpoint_custom（全部模型+自定义服务）、model_custom_endpoint_all（自定义模型+全部服务）、model_custom_endpoint_custom（自定义模型+自定义服务）。</p> 
     * @return BindType <p>绑定类型。取值：all（全部模型和服务）、model_all_endpoint_custom（全部模型+自定义服务）、model_custom_endpoint_all（自定义模型+全部服务）、model_custom_endpoint_custom（自定义模型+自定义服务）。</p>
     */
    public String getBindType() {
        return this.BindType;
    }

    /**
     * Set <p>绑定类型。取值：all（全部模型和服务）、model_all_endpoint_custom（全部模型+自定义服务）、model_custom_endpoint_all（自定义模型+全部服务）、model_custom_endpoint_custom（自定义模型+自定义服务）。</p>
     * @param BindType <p>绑定类型。取值：all（全部模型和服务）、model_all_endpoint_custom（全部模型+自定义服务）、model_custom_endpoint_all（自定义模型+全部服务）、model_custom_endpoint_custom（自定义模型+自定义服务）。</p>
     */
    public void setBindType(String BindType) {
        this.BindType = BindType;
    }

    /**
     * Get <p>创建时间。格式：YYYY-MM-DD HH:mm:ss。</p> 
     * @return CreateTime <p>创建时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     * @param CreateTime <p>创建时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间。格式：YYYY-MM-DD HH:mm:ss。</p> 
     * @return UpdateTime <p>更新时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     * @param UpdateTime <p>更新时间。格式：YYYY-MM-DD HH:mm:ss。</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>应用 ID。</p> 
     * @return AppId <p>应用 ID。</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>应用 ID。</p>
     * @param AppId <p>应用 ID。</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>是否可编辑。true 表示可编辑，false 表示不可编辑。</p> 
     * @return Editable <p>是否可编辑。true 表示可编辑，false 表示不可编辑。</p>
     */
    public Boolean getEditable() {
        return this.Editable;
    }

    /**
     * Set <p>是否可编辑。true 表示可编辑，false 表示不可编辑。</p>
     * @param Editable <p>是否可编辑。true 表示可编辑，false 表示不可编辑。</p>
     */
    public void setEditable(Boolean Editable) {
        this.Editable = Editable;
    }

    /**
     * Get <p>绑定资源列表，区分 endpoint 和 model 类型。</p> 
     * @return BindingItems <p>绑定资源列表，区分 endpoint 和 model 类型。</p>
     */
    public BindingItem [] getBindingItems() {
        return this.BindingItems;
    }

    /**
     * Set <p>绑定资源列表，区分 endpoint 和 model 类型。</p>
     * @param BindingItems <p>绑定资源列表，区分 endpoint 和 model 类型。</p>
     */
    public void setBindingItems(BindingItem [] BindingItems) {
        this.BindingItems = BindingItems;
    }

    /**
     * Get <p>IP 白名单列表。支持 IPv4 和 CIDR 格式。空数组表示不限制 IP。</p> 
     * @return IpWhitelist <p>IP 白名单列表。支持 IPv4 和 CIDR 格式。空数组表示不限制 IP。</p>
     */
    public String [] getIpWhitelist() {
        return this.IpWhitelist;
    }

    /**
     * Set <p>IP 白名单列表。支持 IPv4 和 CIDR 格式。空数组表示不限制 IP。</p>
     * @param IpWhitelist <p>IP 白名单列表。支持 IPv4 和 CIDR 格式。空数组表示不限制 IP。</p>
     */
    public void setIpWhitelist(String [] IpWhitelist) {
        this.IpWhitelist = IpWhitelist;
    }

    /**
     * Get <p>当Platform为maas时该字段为空</p> 
     * @return Creator <p>当Platform为maas时该字段为空</p>
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set <p>当Platform为maas时该字段为空</p>
     * @param Creator <p>当Platform为maas时该字段为空</p>
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get <p>Token 限额信息多维度列表。未配置限额时不返回该字段。</p> 
     * @return QuotaSet <p>Token 限额信息多维度列表。未配置限额时不返回该字段。</p>
     */
    public QuotaInfo [] getQuotaSet() {
        return this.QuotaSet;
    }

    /**
     * Set <p>Token 限额信息多维度列表。未配置限额时不返回该字段。</p>
     * @param QuotaSet <p>Token 限额信息多维度列表。未配置限额时不返回该字段。</p>
     */
    public void setQuotaSet(QuotaInfo [] QuotaSet) {
        this.QuotaSet = QuotaSet;
    }

    /**
     * Get <p>Token 限额状态。空字符串表示未配置任何限额包；active 表示已配置且当前可用；inactive 表示已配置但额度耗尽</p> 
     * @return QuotaStatus <p>Token 限额状态。空字符串表示未配置任何限额包；active 表示已配置且当前可用；inactive 表示已配置但额度耗尽</p>
     */
    public String getQuotaStatus() {
        return this.QuotaStatus;
    }

    /**
     * Set <p>Token 限额状态。空字符串表示未配置任何限额包；active 表示已配置且当前可用；inactive 表示已配置但额度耗尽</p>
     * @param QuotaStatus <p>Token 限额状态。空字符串表示未配置任何限额包；active 表示已配置且当前可用；inactive 表示已配置但额度耗尽</p>
     */
    public void setQuotaStatus(String QuotaStatus) {
        this.QuotaStatus = QuotaStatus;
    }

    /**
     * Get <p>所属企业空间 ID。</p> 
     * @return WorkspaceId <p>所属企业空间 ID。</p>
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set <p>所属企业空间 ID。</p>
     * @param WorkspaceId <p>所属企业空间 ID。</p>
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public ApiKeyDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ApiKeyDetail(ApiKeyDetail source) {
        if (source.ApiKeyId != null) {
            this.ApiKeyId = new String(source.ApiKeyId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.Platform != null) {
            this.Platform = new String(source.Platform);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.SubUin != null) {
            this.SubUin = new String(source.SubUin);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.BindType != null) {
            this.BindType = new String(source.BindType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.Editable != null) {
            this.Editable = new Boolean(source.Editable);
        }
        if (source.BindingItems != null) {
            this.BindingItems = new BindingItem[source.BindingItems.length];
            for (int i = 0; i < source.BindingItems.length; i++) {
                this.BindingItems[i] = new BindingItem(source.BindingItems[i]);
            }
        }
        if (source.IpWhitelist != null) {
            this.IpWhitelist = new String[source.IpWhitelist.length];
            for (int i = 0; i < source.IpWhitelist.length; i++) {
                this.IpWhitelist[i] = new String(source.IpWhitelist[i]);
            }
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.QuotaSet != null) {
            this.QuotaSet = new QuotaInfo[source.QuotaSet.length];
            for (int i = 0; i < source.QuotaSet.length; i++) {
                this.QuotaSet[i] = new QuotaInfo(source.QuotaSet[i]);
            }
        }
        if (source.QuotaStatus != null) {
            this.QuotaStatus = new String(source.QuotaStatus);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ApiKeyId", this.ApiKeyId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "Platform", this.Platform);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "BindType", this.BindType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Editable", this.Editable);
        this.setParamArrayObj(map, prefix + "BindingItems.", this.BindingItems);
        this.setParamArraySimple(map, prefix + "IpWhitelist.", this.IpWhitelist);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamArrayObj(map, prefix + "QuotaSet.", this.QuotaSet);
        this.setParamSimple(map, prefix + "QuotaStatus", this.QuotaStatus);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

