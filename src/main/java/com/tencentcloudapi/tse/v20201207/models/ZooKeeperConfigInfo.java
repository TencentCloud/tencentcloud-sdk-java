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

public class ZooKeeperConfigInfo extends AbstractModel {

    /**
    * 参数名称
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
    * 当前运行参数值
    */
    @SerializedName("CurrentValue")
    @Expose
    private String CurrentValue;

    /**
    * 配置的类型说明	
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigType")
    @Expose
    private String ConfigType;

    /**
    * 配置类型的限制描述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConfigTypeLimit")
    @Expose
    private String ConfigTypeLimit;

    /**
    * 默认运行参数值
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultValue")
    @Expose
    private String DefaultValue;

    /**
    * 参数描述说明
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

    /**
    * true表示只读，不支持修改
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReadOnly")
    @Expose
    private Boolean ReadOnly;

    /**
    * 对应的分组:zoo、sasl、env
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * 依赖的配置项，需要同时满足
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DependencyConfigs")
    @Expose
    private String DependencyConfigs;

    /**
    * 分组中文显示名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GroupNameDesc")
    @Expose
    private String GroupNameDesc;

    /**
     * Get 参数名称 
     * @return ConfigName 参数名称
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set 参数名称
     * @param ConfigName 参数名称
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    /**
     * Get 当前运行参数值 
     * @return CurrentValue 当前运行参数值
     */
    public String getCurrentValue() {
        return this.CurrentValue;
    }

    /**
     * Set 当前运行参数值
     * @param CurrentValue 当前运行参数值
     */
    public void setCurrentValue(String CurrentValue) {
        this.CurrentValue = CurrentValue;
    }

    /**
     * Get 配置的类型说明	
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigType 配置的类型说明	
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigType() {
        return this.ConfigType;
    }

    /**
     * Set 配置的类型说明	
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigType 配置的类型说明	
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigType(String ConfigType) {
        this.ConfigType = ConfigType;
    }

    /**
     * Get 配置类型的限制描述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConfigTypeLimit 配置类型的限制描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConfigTypeLimit() {
        return this.ConfigTypeLimit;
    }

    /**
     * Set 配置类型的限制描述
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConfigTypeLimit 配置类型的限制描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConfigTypeLimit(String ConfigTypeLimit) {
        this.ConfigTypeLimit = ConfigTypeLimit;
    }

    /**
     * Get 默认运行参数值
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultValue 默认运行参数值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDefaultValue() {
        return this.DefaultValue;
    }

    /**
     * Set 默认运行参数值
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultValue 默认运行参数值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultValue(String DefaultValue) {
        this.DefaultValue = DefaultValue;
    }

    /**
     * Get 参数描述说明
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Desc 参数描述说明
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set 参数描述说明
注意：此字段可能返回 null，表示取不到有效值。
     * @param Desc 参数描述说明
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
    }

    /**
     * Get true表示只读，不支持修改
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReadOnly true表示只读，不支持修改
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getReadOnly() {
        return this.ReadOnly;
    }

    /**
     * Set true表示只读，不支持修改
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReadOnly true表示只读，不支持修改
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReadOnly(Boolean ReadOnly) {
        this.ReadOnly = ReadOnly;
    }

    /**
     * Get 对应的分组:zoo、sasl、env
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GroupName 对应的分组:zoo、sasl、env
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set 对应的分组:zoo、sasl、env
注意：此字段可能返回 null，表示取不到有效值。
     * @param GroupName 对应的分组:zoo、sasl、env
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get 依赖的配置项，需要同时满足
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DependencyConfigs 依赖的配置项，需要同时满足
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDependencyConfigs() {
        return this.DependencyConfigs;
    }

    /**
     * Set 依赖的配置项，需要同时满足
注意：此字段可能返回 null，表示取不到有效值。
     * @param DependencyConfigs 依赖的配置项，需要同时满足
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDependencyConfigs(String DependencyConfigs) {
        this.DependencyConfigs = DependencyConfigs;
    }

    /**
     * Get 分组中文显示名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GroupNameDesc 分组中文显示名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGroupNameDesc() {
        return this.GroupNameDesc;
    }

    /**
     * Set 分组中文显示名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param GroupNameDesc 分组中文显示名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGroupNameDesc(String GroupNameDesc) {
        this.GroupNameDesc = GroupNameDesc;
    }

    public ZooKeeperConfigInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ZooKeeperConfigInfo(ZooKeeperConfigInfo source) {
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
        if (source.CurrentValue != null) {
            this.CurrentValue = new String(source.CurrentValue);
        }
        if (source.ConfigType != null) {
            this.ConfigType = new String(source.ConfigType);
        }
        if (source.ConfigTypeLimit != null) {
            this.ConfigTypeLimit = new String(source.ConfigTypeLimit);
        }
        if (source.DefaultValue != null) {
            this.DefaultValue = new String(source.DefaultValue);
        }
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.ReadOnly != null) {
            this.ReadOnly = new Boolean(source.ReadOnly);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.DependencyConfigs != null) {
            this.DependencyConfigs = new String(source.DependencyConfigs);
        }
        if (source.GroupNameDesc != null) {
            this.GroupNameDesc = new String(source.GroupNameDesc);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);
        this.setParamSimple(map, prefix + "CurrentValue", this.CurrentValue);
        this.setParamSimple(map, prefix + "ConfigType", this.ConfigType);
        this.setParamSimple(map, prefix + "ConfigTypeLimit", this.ConfigTypeLimit);
        this.setParamSimple(map, prefix + "DefaultValue", this.DefaultValue);
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamSimple(map, prefix + "ReadOnly", this.ReadOnly);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "DependencyConfigs", this.DependencyConfigs);
        this.setParamSimple(map, prefix + "GroupNameDesc", this.GroupNameDesc);

    }
}

