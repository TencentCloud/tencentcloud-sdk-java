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
package com.tencentcloudapi.adp.v20260520.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PluginParam extends AbstractModel {

    /**
    * <p>参数配置是否隐藏不可见</p>
    */
    @SerializedName("IsGlobalHidden")
    @Expose
    private Boolean IsGlobalHidden;

    /**
    * <p>参数是否必填</p>
    */
    @SerializedName("IsRequired")
    @Expose
    private Boolean IsRequired;

    /**
    * <p>参数名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>参数值</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>默认值配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultValueConfig")
    @Expose
    private ParamValueConfig DefaultValueConfig;

    /**
     * Get <p>参数配置是否隐藏不可见</p> 
     * @return IsGlobalHidden <p>参数配置是否隐藏不可见</p>
     */
    public Boolean getIsGlobalHidden() {
        return this.IsGlobalHidden;
    }

    /**
     * Set <p>参数配置是否隐藏不可见</p>
     * @param IsGlobalHidden <p>参数配置是否隐藏不可见</p>
     */
    public void setIsGlobalHidden(Boolean IsGlobalHidden) {
        this.IsGlobalHidden = IsGlobalHidden;
    }

    /**
     * Get <p>参数是否必填</p> 
     * @return IsRequired <p>参数是否必填</p>
     */
    public Boolean getIsRequired() {
        return this.IsRequired;
    }

    /**
     * Set <p>参数是否必填</p>
     * @param IsRequired <p>参数是否必填</p>
     */
    public void setIsRequired(Boolean IsRequired) {
        this.IsRequired = IsRequired;
    }

    /**
     * Get <p>参数名称</p> 
     * @return Name <p>参数名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>参数名称</p>
     * @param Name <p>参数名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>参数值</p> 
     * @return Value <p>参数值</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>参数值</p>
     * @param Value <p>参数值</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>默认值配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultValueConfig <p>默认值配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ParamValueConfig getDefaultValueConfig() {
        return this.DefaultValueConfig;
    }

    /**
     * Set <p>默认值配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultValueConfig <p>默认值配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultValueConfig(ParamValueConfig DefaultValueConfig) {
        this.DefaultValueConfig = DefaultValueConfig;
    }

    public PluginParam() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PluginParam(PluginParam source) {
        if (source.IsGlobalHidden != null) {
            this.IsGlobalHidden = new Boolean(source.IsGlobalHidden);
        }
        if (source.IsRequired != null) {
            this.IsRequired = new Boolean(source.IsRequired);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.DefaultValueConfig != null) {
            this.DefaultValueConfig = new ParamValueConfig(source.DefaultValueConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IsGlobalHidden", this.IsGlobalHidden);
        this.setParamSimple(map, prefix + "IsRequired", this.IsRequired);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamObj(map, prefix + "DefaultValueConfig.", this.DefaultValueConfig);

    }
}

