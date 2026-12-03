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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class JudgedMetric extends AbstractModel {

    /**
    * <p>指标名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>指标值</p>
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * <p>值是否无效</p>
    */
    @SerializedName("IsInvalid")
    @Expose
    private Boolean IsInvalid;

    /**
    * <p>单位</p>
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
     * Get <p>指标名</p> 
     * @return Name <p>指标名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>指标名</p>
     * @param Name <p>指标名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>指标值</p> 
     * @return Value <p>指标值</p>
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set <p>指标值</p>
     * @param Value <p>指标值</p>
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get <p>值是否无效</p> 
     * @return IsInvalid <p>值是否无效</p>
     */
    public Boolean getIsInvalid() {
        return this.IsInvalid;
    }

    /**
     * Set <p>值是否无效</p>
     * @param IsInvalid <p>值是否无效</p>
     */
    public void setIsInvalid(Boolean IsInvalid) {
        this.IsInvalid = IsInvalid;
    }

    /**
     * Get <p>单位</p> 
     * @return Unit <p>单位</p>
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>单位</p>
     * @param Unit <p>单位</p>
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    public JudgedMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgedMetric(JudgedMetric source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.IsInvalid != null) {
            this.IsInvalid = new Boolean(source.IsInvalid);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "IsInvalid", this.IsInvalid);
        this.setParamSimple(map, prefix + "Unit", this.Unit);

    }
}

