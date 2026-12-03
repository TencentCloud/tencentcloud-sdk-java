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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SaleParam extends AbstractModel {

    /**
    * <p>售卖参数标识</p>
    */
    @SerializedName("ParamKey")
    @Expose
    private String ParamKey;

    /**
    * <p>售卖参数的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ParamKeyName")
    @Expose
    private String ParamKeyName;

    /**
    * <p>参数 Id</p>
    */
    @SerializedName("ParamId")
    @Expose
    private String ParamId;

    /**
    * <p>参数值 Id</p>
    */
    @SerializedName("ParamValueId")
    @Expose
    private String ParamValueId;

    /**
    * <p>售卖参数值，当ParamType=Quant时，该值有可能为Null</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ParamValue")
    @Expose
    private String ParamValue;

    /**
    * <p>售卖参数值的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ParamValueName")
    @Expose
    private String ParamValueName;

    /**
    * <p>售卖参数的类型，目前支持枚举类Enum/数量类Quant</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ParamType")
    @Expose
    private String ParamType;

    /**
    * <p>模块ID</p>
    */
    @SerializedName("ModuleId")
    @Expose
    private String ModuleId;

    /**
    * <p>模块key</p>
    */
    @SerializedName("ModuleKey")
    @Expose
    private String ModuleKey;

    /**
    * <p>模块名称</p>
    */
    @SerializedName("ModuleName")
    @Expose
    private String ModuleName;

    /**
    * <p>规格单位</p>
    */
    @SerializedName("ParamUnit")
    @Expose
    private String ParamUnit;

    /**
     * Get <p>售卖参数标识</p> 
     * @return ParamKey <p>售卖参数标识</p>
     */
    public String getParamKey() {
        return this.ParamKey;
    }

    /**
     * Set <p>售卖参数标识</p>
     * @param ParamKey <p>售卖参数标识</p>
     */
    public void setParamKey(String ParamKey) {
        this.ParamKey = ParamKey;
    }

    /**
     * Get <p>售卖参数的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ParamKeyName <p>售卖参数的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getParamKeyName() {
        return this.ParamKeyName;
    }

    /**
     * Set <p>售卖参数的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ParamKeyName <p>售卖参数的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setParamKeyName(String ParamKeyName) {
        this.ParamKeyName = ParamKeyName;
    }

    /**
     * Get <p>参数 Id</p> 
     * @return ParamId <p>参数 Id</p>
     */
    public String getParamId() {
        return this.ParamId;
    }

    /**
     * Set <p>参数 Id</p>
     * @param ParamId <p>参数 Id</p>
     */
    public void setParamId(String ParamId) {
        this.ParamId = ParamId;
    }

    /**
     * Get <p>参数值 Id</p> 
     * @return ParamValueId <p>参数值 Id</p>
     */
    public String getParamValueId() {
        return this.ParamValueId;
    }

    /**
     * Set <p>参数值 Id</p>
     * @param ParamValueId <p>参数值 Id</p>
     */
    public void setParamValueId(String ParamValueId) {
        this.ParamValueId = ParamValueId;
    }

    /**
     * Get <p>售卖参数值，当ParamType=Quant时，该值有可能为Null</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ParamValue <p>售卖参数值，当ParamType=Quant时，该值有可能为Null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getParamValue() {
        return this.ParamValue;
    }

    /**
     * Set <p>售卖参数值，当ParamType=Quant时，该值有可能为Null</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ParamValue <p>售卖参数值，当ParamType=Quant时，该值有可能为Null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setParamValue(String ParamValue) {
        this.ParamValue = ParamValue;
    }

    /**
     * Get <p>售卖参数值的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ParamValueName <p>售卖参数值的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getParamValueName() {
        return this.ParamValueName;
    }

    /**
     * Set <p>售卖参数值的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ParamValueName <p>售卖参数值的展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setParamValueName(String ParamValueName) {
        this.ParamValueName = ParamValueName;
    }

    /**
     * Get <p>售卖参数的类型，目前支持枚举类Enum/数量类Quant</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ParamType <p>售卖参数的类型，目前支持枚举类Enum/数量类Quant</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getParamType() {
        return this.ParamType;
    }

    /**
     * Set <p>售卖参数的类型，目前支持枚举类Enum/数量类Quant</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ParamType <p>售卖参数的类型，目前支持枚举类Enum/数量类Quant</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setParamType(String ParamType) {
        this.ParamType = ParamType;
    }

    /**
     * Get <p>模块ID</p> 
     * @return ModuleId <p>模块ID</p>
     */
    public String getModuleId() {
        return this.ModuleId;
    }

    /**
     * Set <p>模块ID</p>
     * @param ModuleId <p>模块ID</p>
     */
    public void setModuleId(String ModuleId) {
        this.ModuleId = ModuleId;
    }

    /**
     * Get <p>模块key</p> 
     * @return ModuleKey <p>模块key</p>
     */
    public String getModuleKey() {
        return this.ModuleKey;
    }

    /**
     * Set <p>模块key</p>
     * @param ModuleKey <p>模块key</p>
     */
    public void setModuleKey(String ModuleKey) {
        this.ModuleKey = ModuleKey;
    }

    /**
     * Get <p>模块名称</p> 
     * @return ModuleName <p>模块名称</p>
     */
    public String getModuleName() {
        return this.ModuleName;
    }

    /**
     * Set <p>模块名称</p>
     * @param ModuleName <p>模块名称</p>
     */
    public void setModuleName(String ModuleName) {
        this.ModuleName = ModuleName;
    }

    /**
     * Get <p>规格单位</p> 
     * @return ParamUnit <p>规格单位</p>
     */
    public String getParamUnit() {
        return this.ParamUnit;
    }

    /**
     * Set <p>规格单位</p>
     * @param ParamUnit <p>规格单位</p>
     */
    public void setParamUnit(String ParamUnit) {
        this.ParamUnit = ParamUnit;
    }

    public SaleParam() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SaleParam(SaleParam source) {
        if (source.ParamKey != null) {
            this.ParamKey = new String(source.ParamKey);
        }
        if (source.ParamKeyName != null) {
            this.ParamKeyName = new String(source.ParamKeyName);
        }
        if (source.ParamId != null) {
            this.ParamId = new String(source.ParamId);
        }
        if (source.ParamValueId != null) {
            this.ParamValueId = new String(source.ParamValueId);
        }
        if (source.ParamValue != null) {
            this.ParamValue = new String(source.ParamValue);
        }
        if (source.ParamValueName != null) {
            this.ParamValueName = new String(source.ParamValueName);
        }
        if (source.ParamType != null) {
            this.ParamType = new String(source.ParamType);
        }
        if (source.ModuleId != null) {
            this.ModuleId = new String(source.ModuleId);
        }
        if (source.ModuleKey != null) {
            this.ModuleKey = new String(source.ModuleKey);
        }
        if (source.ModuleName != null) {
            this.ModuleName = new String(source.ModuleName);
        }
        if (source.ParamUnit != null) {
            this.ParamUnit = new String(source.ParamUnit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ParamKey", this.ParamKey);
        this.setParamSimple(map, prefix + "ParamKeyName", this.ParamKeyName);
        this.setParamSimple(map, prefix + "ParamId", this.ParamId);
        this.setParamSimple(map, prefix + "ParamValueId", this.ParamValueId);
        this.setParamSimple(map, prefix + "ParamValue", this.ParamValue);
        this.setParamSimple(map, prefix + "ParamValueName", this.ParamValueName);
        this.setParamSimple(map, prefix + "ParamType", this.ParamType);
        this.setParamSimple(map, prefix + "ModuleId", this.ModuleId);
        this.setParamSimple(map, prefix + "ModuleKey", this.ModuleKey);
        this.setParamSimple(map, prefix + "ModuleName", this.ModuleName);
        this.setParamSimple(map, prefix + "ParamUnit", this.ParamUnit);

    }
}

