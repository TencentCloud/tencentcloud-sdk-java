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
package com.tencentcloudapi.tse.v20201207.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NetworkAccessControl extends AbstractModel {

    /**
    * 访问模式：Whitelist|Blacklist
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * 白名单列表
    */
    @SerializedName("CidrWhiteList")
    @Expose
    private String [] CidrWhiteList;

    /**
    * 黑名单列表
    */
    @SerializedName("CidrBlackList")
    @Expose
    private String [] CidrBlackList;

    /**
    * 访问策略来源：GlobalConfig / Custom。Describe 回填；Modify 入参不传默认 Custom。
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccessControlSource")
    @Expose
    private String AccessControlSource;

    /**
    * 全局配置ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GlobalConfigId")
    @Expose
    private String GlobalConfigId;

    /**
    * 引用配置名（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
    * 引用配置的 Type（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigType")
    @Expose
    private String ConfigType;

    /**
    * 同步状态：pushing / synced / failed（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * 同步失败原因（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SyncMessage")
    @Expose
    private String SyncMessage;

    /**
     * Get 访问模式：Whitelist|Blacklist 
     * @return Mode 访问模式：Whitelist|Blacklist
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set 访问模式：Whitelist|Blacklist
     * @param Mode 访问模式：Whitelist|Blacklist
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get 白名单列表 
     * @return CidrWhiteList 白名单列表
     */
    public String [] getCidrWhiteList() {
        return this.CidrWhiteList;
    }

    /**
     * Set 白名单列表
     * @param CidrWhiteList 白名单列表
     */
    public void setCidrWhiteList(String [] CidrWhiteList) {
        this.CidrWhiteList = CidrWhiteList;
    }

    /**
     * Get 黑名单列表 
     * @return CidrBlackList 黑名单列表
     */
    public String [] getCidrBlackList() {
        return this.CidrBlackList;
    }

    /**
     * Set 黑名单列表
     * @param CidrBlackList 黑名单列表
     */
    public void setCidrBlackList(String [] CidrBlackList) {
        this.CidrBlackList = CidrBlackList;
    }

    /**
     * Get 访问策略来源：GlobalConfig / Custom。Describe 回填；Modify 入参不传默认 Custom。
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccessControlSource 访问策略来源：GlobalConfig / Custom。Describe 回填；Modify 入参不传默认 Custom。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAccessControlSource() {
        return this.AccessControlSource;
    }

    /**
     * Set 访问策略来源：GlobalConfig / Custom。Describe 回填；Modify 入参不传默认 Custom。
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccessControlSource 访问策略来源：GlobalConfig / Custom。Describe 回填；Modify 入参不传默认 Custom。
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccessControlSource(String AccessControlSource) {
        this.AccessControlSource = AccessControlSource;
    }

    /**
     * Get 全局配置ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GlobalConfigId 全局配置ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGlobalConfigId() {
        return this.GlobalConfigId;
    }

    /**
     * Set 全局配置ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param GlobalConfigId 全局配置ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGlobalConfigId(String GlobalConfigId) {
        this.GlobalConfigId = GlobalConfigId;
    }

    /**
     * Get 引用配置名（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigName 引用配置名（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set 引用配置名（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigName 引用配置名（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    /**
     * Get 引用配置的 Type（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigType 引用配置的 Type（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigType() {
        return this.ConfigType;
    }

    /**
     * Set 引用配置的 Type（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigType 引用配置的 Type（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigType(String ConfigType) {
        this.ConfigType = ConfigType;
    }

    /**
     * Get 同步状态：pushing / synced / failed（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SyncStatus 同步状态：pushing / synced / failed（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set 同步状态：pushing / synced / failed（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param SyncStatus 同步状态：pushing / synced / failed（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get 同步失败原因（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SyncMessage 同步失败原因（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSyncMessage() {
        return this.SyncMessage;
    }

    /**
     * Set 同步失败原因（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param SyncMessage 同步失败原因（Describe 回填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSyncMessage(String SyncMessage) {
        this.SyncMessage = SyncMessage;
    }

    public NetworkAccessControl() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NetworkAccessControl(NetworkAccessControl source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.CidrWhiteList != null) {
            this.CidrWhiteList = new String[source.CidrWhiteList.length];
            for (int i = 0; i < source.CidrWhiteList.length; i++) {
                this.CidrWhiteList[i] = new String(source.CidrWhiteList[i]);
            }
        }
        if (source.CidrBlackList != null) {
            this.CidrBlackList = new String[source.CidrBlackList.length];
            for (int i = 0; i < source.CidrBlackList.length; i++) {
                this.CidrBlackList[i] = new String(source.CidrBlackList[i]);
            }
        }
        if (source.AccessControlSource != null) {
            this.AccessControlSource = new String(source.AccessControlSource);
        }
        if (source.GlobalConfigId != null) {
            this.GlobalConfigId = new String(source.GlobalConfigId);
        }
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
        if (source.ConfigType != null) {
            this.ConfigType = new String(source.ConfigType);
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
        if (source.SyncMessage != null) {
            this.SyncMessage = new String(source.SyncMessage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamArraySimple(map, prefix + "CidrWhiteList.", this.CidrWhiteList);
        this.setParamArraySimple(map, prefix + "CidrBlackList.", this.CidrBlackList);
        this.setParamSimple(map, prefix + "AccessControlSource", this.AccessControlSource);
        this.setParamSimple(map, prefix + "GlobalConfigId", this.GlobalConfigId);
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);
        this.setParamSimple(map, prefix + "ConfigType", this.ConfigType);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SyncMessage", this.SyncMessage);

    }
}

