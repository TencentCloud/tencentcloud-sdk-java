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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class StartSandboxInstanceRequest extends AbstractModel {

    /**
    * <p>沙箱工具 ID，与 ToolName 至少有一个要填</p>
    */
    @SerializedName("ToolId")
    @Expose
    private String ToolId;

    /**
    * <p>沙箱工具名称，与 ToolId 至少有一个要填</p>
    */
    @SerializedName("ToolName")
    @Expose
    private String ToolName;

    /**
    * <p>待克隆的源沙箱 ID</p>
    */
    @SerializedName("SourceInstanceId")
    @Expose
    private String SourceInstanceId;

    /**
    * <p>待启动的沙箱快照 ID</p>
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * <p>超时时间，超过这个时间就自动回收实例。支持格式：5m、300s、1h 等，默认 5m。最小 30s，最大 24h</p>
    */
    @SerializedName("Timeout")
    @Expose
    private String Timeout;

    /**
    * <p>幂等性 Token，长度不超过 64 字符</p>
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

    /**
    * <p>沙箱实例存储挂载配置</p>
    */
    @SerializedName("MountOptions")
    @Expose
    private MountOption [] MountOptions;

    /**
    * <p>沙箱实例自定义配置</p>
    */
    @SerializedName("CustomConfiguration")
    @Expose
    private CustomConfiguration CustomConfiguration;

    /**
    * <p>沙箱访问认证模式</p><p>枚举值：</p><ul><li>DEFAULT： 默认，即TOKEN认证</li><li>TOKEN： Token认证，即所有端口访问都需携带Token</li><li>NONE： 免认证，即所有端口访问无需携带Token</li><li>PUBLIC： 公开模式，即ENVD管理端口（49983）访问需携带Token，其他端口无需携带Token</li></ul><p>默认值：DEFAULT</p>
    */
    @SerializedName("AuthMode")
    @Expose
    private String AuthMode;

    /**
    * <p>沙箱元数据</p>
    */
    @SerializedName("Metadata")
    @Expose
    private MetadataVar [] Metadata;

    /**
    * <p>启动沙箱实例时追加挂载规则，仅支持 volume、cfs、cos、image</p>
    */
    @SerializedName("StorageMounts")
    @Expose
    private StorageMount [] StorageMounts;

    /**
    * <p>实例启动模式。DEFAULT：使用原有同步创建流程，为默认值；WAIT_UNTIL_HEALTHY：使用持久化后台创建流程，受理后可能返回 STARTING，需查询实例状态确认最终结果，当前仅支持WAA沙箱和GPU沙箱。</p>
    */
    @SerializedName("StartMode")
    @Expose
    private String StartMode;

    /**
    * <p>桌面电脑环境类沙箱配置</p>
    */
    @SerializedName("ComputerConfiguration")
    @Expose
    private ComputerConfiguration ComputerConfiguration;

    /**
    * <p>指定配额组</p>
    */
    @SerializedName("QuotaGroupId")
    @Expose
    private String QuotaGroupId;

    /**
     * Get <p>沙箱工具 ID，与 ToolName 至少有一个要填</p> 
     * @return ToolId <p>沙箱工具 ID，与 ToolName 至少有一个要填</p>
     */
    public String getToolId() {
        return this.ToolId;
    }

    /**
     * Set <p>沙箱工具 ID，与 ToolName 至少有一个要填</p>
     * @param ToolId <p>沙箱工具 ID，与 ToolName 至少有一个要填</p>
     */
    public void setToolId(String ToolId) {
        this.ToolId = ToolId;
    }

    /**
     * Get <p>沙箱工具名称，与 ToolId 至少有一个要填</p> 
     * @return ToolName <p>沙箱工具名称，与 ToolId 至少有一个要填</p>
     */
    public String getToolName() {
        return this.ToolName;
    }

    /**
     * Set <p>沙箱工具名称，与 ToolId 至少有一个要填</p>
     * @param ToolName <p>沙箱工具名称，与 ToolId 至少有一个要填</p>
     */
    public void setToolName(String ToolName) {
        this.ToolName = ToolName;
    }

    /**
     * Get <p>待克隆的源沙箱 ID</p> 
     * @return SourceInstanceId <p>待克隆的源沙箱 ID</p>
     */
    public String getSourceInstanceId() {
        return this.SourceInstanceId;
    }

    /**
     * Set <p>待克隆的源沙箱 ID</p>
     * @param SourceInstanceId <p>待克隆的源沙箱 ID</p>
     */
    public void setSourceInstanceId(String SourceInstanceId) {
        this.SourceInstanceId = SourceInstanceId;
    }

    /**
     * Get <p>待启动的沙箱快照 ID</p> 
     * @return SnapshotId <p>待启动的沙箱快照 ID</p>
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set <p>待启动的沙箱快照 ID</p>
     * @param SnapshotId <p>待启动的沙箱快照 ID</p>
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get <p>超时时间，超过这个时间就自动回收实例。支持格式：5m、300s、1h 等，默认 5m。最小 30s，最大 24h</p> 
     * @return Timeout <p>超时时间，超过这个时间就自动回收实例。支持格式：5m、300s、1h 等，默认 5m。最小 30s，最大 24h</p>
     */
    public String getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>超时时间，超过这个时间就自动回收实例。支持格式：5m、300s、1h 等，默认 5m。最小 30s，最大 24h</p>
     * @param Timeout <p>超时时间，超过这个时间就自动回收实例。支持格式：5m、300s、1h 等，默认 5m。最小 30s，最大 24h</p>
     */
    public void setTimeout(String Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>幂等性 Token，长度不超过 64 字符</p> 
     * @return ClientToken <p>幂等性 Token，长度不超过 64 字符</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>幂等性 Token，长度不超过 64 字符</p>
     * @param ClientToken <p>幂等性 Token，长度不超过 64 字符</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    /**
     * Get <p>沙箱实例存储挂载配置</p> 
     * @return MountOptions <p>沙箱实例存储挂载配置</p>
     */
    public MountOption [] getMountOptions() {
        return this.MountOptions;
    }

    /**
     * Set <p>沙箱实例存储挂载配置</p>
     * @param MountOptions <p>沙箱实例存储挂载配置</p>
     */
    public void setMountOptions(MountOption [] MountOptions) {
        this.MountOptions = MountOptions;
    }

    /**
     * Get <p>沙箱实例自定义配置</p> 
     * @return CustomConfiguration <p>沙箱实例自定义配置</p>
     */
    public CustomConfiguration getCustomConfiguration() {
        return this.CustomConfiguration;
    }

    /**
     * Set <p>沙箱实例自定义配置</p>
     * @param CustomConfiguration <p>沙箱实例自定义配置</p>
     */
    public void setCustomConfiguration(CustomConfiguration CustomConfiguration) {
        this.CustomConfiguration = CustomConfiguration;
    }

    /**
     * Get <p>沙箱访问认证模式</p><p>枚举值：</p><ul><li>DEFAULT： 默认，即TOKEN认证</li><li>TOKEN： Token认证，即所有端口访问都需携带Token</li><li>NONE： 免认证，即所有端口访问无需携带Token</li><li>PUBLIC： 公开模式，即ENVD管理端口（49983）访问需携带Token，其他端口无需携带Token</li></ul><p>默认值：DEFAULT</p> 
     * @return AuthMode <p>沙箱访问认证模式</p><p>枚举值：</p><ul><li>DEFAULT： 默认，即TOKEN认证</li><li>TOKEN： Token认证，即所有端口访问都需携带Token</li><li>NONE： 免认证，即所有端口访问无需携带Token</li><li>PUBLIC： 公开模式，即ENVD管理端口（49983）访问需携带Token，其他端口无需携带Token</li></ul><p>默认值：DEFAULT</p>
     */
    public String getAuthMode() {
        return this.AuthMode;
    }

    /**
     * Set <p>沙箱访问认证模式</p><p>枚举值：</p><ul><li>DEFAULT： 默认，即TOKEN认证</li><li>TOKEN： Token认证，即所有端口访问都需携带Token</li><li>NONE： 免认证，即所有端口访问无需携带Token</li><li>PUBLIC： 公开模式，即ENVD管理端口（49983）访问需携带Token，其他端口无需携带Token</li></ul><p>默认值：DEFAULT</p>
     * @param AuthMode <p>沙箱访问认证模式</p><p>枚举值：</p><ul><li>DEFAULT： 默认，即TOKEN认证</li><li>TOKEN： Token认证，即所有端口访问都需携带Token</li><li>NONE： 免认证，即所有端口访问无需携带Token</li><li>PUBLIC： 公开模式，即ENVD管理端口（49983）访问需携带Token，其他端口无需携带Token</li></ul><p>默认值：DEFAULT</p>
     */
    public void setAuthMode(String AuthMode) {
        this.AuthMode = AuthMode;
    }

    /**
     * Get <p>沙箱元数据</p> 
     * @return Metadata <p>沙箱元数据</p>
     */
    public MetadataVar [] getMetadata() {
        return this.Metadata;
    }

    /**
     * Set <p>沙箱元数据</p>
     * @param Metadata <p>沙箱元数据</p>
     */
    public void setMetadata(MetadataVar [] Metadata) {
        this.Metadata = Metadata;
    }

    /**
     * Get <p>启动沙箱实例时追加挂载规则，仅支持 volume、cfs、cos、image</p> 
     * @return StorageMounts <p>启动沙箱实例时追加挂载规则，仅支持 volume、cfs、cos、image</p>
     */
    public StorageMount [] getStorageMounts() {
        return this.StorageMounts;
    }

    /**
     * Set <p>启动沙箱实例时追加挂载规则，仅支持 volume、cfs、cos、image</p>
     * @param StorageMounts <p>启动沙箱实例时追加挂载规则，仅支持 volume、cfs、cos、image</p>
     */
    public void setStorageMounts(StorageMount [] StorageMounts) {
        this.StorageMounts = StorageMounts;
    }

    /**
     * Get <p>实例启动模式。DEFAULT：使用原有同步创建流程，为默认值；WAIT_UNTIL_HEALTHY：使用持久化后台创建流程，受理后可能返回 STARTING，需查询实例状态确认最终结果，当前仅支持WAA沙箱和GPU沙箱。</p> 
     * @return StartMode <p>实例启动模式。DEFAULT：使用原有同步创建流程，为默认值；WAIT_UNTIL_HEALTHY：使用持久化后台创建流程，受理后可能返回 STARTING，需查询实例状态确认最终结果，当前仅支持WAA沙箱和GPU沙箱。</p>
     */
    public String getStartMode() {
        return this.StartMode;
    }

    /**
     * Set <p>实例启动模式。DEFAULT：使用原有同步创建流程，为默认值；WAIT_UNTIL_HEALTHY：使用持久化后台创建流程，受理后可能返回 STARTING，需查询实例状态确认最终结果，当前仅支持WAA沙箱和GPU沙箱。</p>
     * @param StartMode <p>实例启动模式。DEFAULT：使用原有同步创建流程，为默认值；WAIT_UNTIL_HEALTHY：使用持久化后台创建流程，受理后可能返回 STARTING，需查询实例状态确认最终结果，当前仅支持WAA沙箱和GPU沙箱。</p>
     */
    public void setStartMode(String StartMode) {
        this.StartMode = StartMode;
    }

    /**
     * Get <p>桌面电脑环境类沙箱配置</p> 
     * @return ComputerConfiguration <p>桌面电脑环境类沙箱配置</p>
     */
    public ComputerConfiguration getComputerConfiguration() {
        return this.ComputerConfiguration;
    }

    /**
     * Set <p>桌面电脑环境类沙箱配置</p>
     * @param ComputerConfiguration <p>桌面电脑环境类沙箱配置</p>
     */
    public void setComputerConfiguration(ComputerConfiguration ComputerConfiguration) {
        this.ComputerConfiguration = ComputerConfiguration;
    }

    /**
     * Get <p>指定配额组</p> 
     * @return QuotaGroupId <p>指定配额组</p>
     */
    public String getQuotaGroupId() {
        return this.QuotaGroupId;
    }

    /**
     * Set <p>指定配额组</p>
     * @param QuotaGroupId <p>指定配额组</p>
     */
    public void setQuotaGroupId(String QuotaGroupId) {
        this.QuotaGroupId = QuotaGroupId;
    }

    public StartSandboxInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public StartSandboxInstanceRequest(StartSandboxInstanceRequest source) {
        if (source.ToolId != null) {
            this.ToolId = new String(source.ToolId);
        }
        if (source.ToolName != null) {
            this.ToolName = new String(source.ToolName);
        }
        if (source.SourceInstanceId != null) {
            this.SourceInstanceId = new String(source.SourceInstanceId);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.Timeout != null) {
            this.Timeout = new String(source.Timeout);
        }
        if (source.ClientToken != null) {
            this.ClientToken = new String(source.ClientToken);
        }
        if (source.MountOptions != null) {
            this.MountOptions = new MountOption[source.MountOptions.length];
            for (int i = 0; i < source.MountOptions.length; i++) {
                this.MountOptions[i] = new MountOption(source.MountOptions[i]);
            }
        }
        if (source.CustomConfiguration != null) {
            this.CustomConfiguration = new CustomConfiguration(source.CustomConfiguration);
        }
        if (source.AuthMode != null) {
            this.AuthMode = new String(source.AuthMode);
        }
        if (source.Metadata != null) {
            this.Metadata = new MetadataVar[source.Metadata.length];
            for (int i = 0; i < source.Metadata.length; i++) {
                this.Metadata[i] = new MetadataVar(source.Metadata[i]);
            }
        }
        if (source.StorageMounts != null) {
            this.StorageMounts = new StorageMount[source.StorageMounts.length];
            for (int i = 0; i < source.StorageMounts.length; i++) {
                this.StorageMounts[i] = new StorageMount(source.StorageMounts[i]);
            }
        }
        if (source.StartMode != null) {
            this.StartMode = new String(source.StartMode);
        }
        if (source.ComputerConfiguration != null) {
            this.ComputerConfiguration = new ComputerConfiguration(source.ComputerConfiguration);
        }
        if (source.QuotaGroupId != null) {
            this.QuotaGroupId = new String(source.QuotaGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ToolId", this.ToolId);
        this.setParamSimple(map, prefix + "ToolName", this.ToolName);
        this.setParamSimple(map, prefix + "SourceInstanceId", this.SourceInstanceId);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);
        this.setParamArrayObj(map, prefix + "MountOptions.", this.MountOptions);
        this.setParamObj(map, prefix + "CustomConfiguration.", this.CustomConfiguration);
        this.setParamSimple(map, prefix + "AuthMode", this.AuthMode);
        this.setParamArrayObj(map, prefix + "Metadata.", this.Metadata);
        this.setParamArrayObj(map, prefix + "StorageMounts.", this.StorageMounts);
        this.setParamSimple(map, prefix + "StartMode", this.StartMode);
        this.setParamObj(map, prefix + "ComputerConfiguration.", this.ComputerConfiguration);
        this.setParamSimple(map, prefix + "QuotaGroupId", this.QuotaGroupId);

    }
}

