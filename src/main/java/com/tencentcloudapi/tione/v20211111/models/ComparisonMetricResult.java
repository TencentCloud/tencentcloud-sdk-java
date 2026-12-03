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

public class ComparisonMetricResult extends AbstractModel {

    /**
    * 指标名称
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * 指标值；IsInvalid 为 true 时是零值，不能当作真实值 0
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * 指标单位；性能指标按既有约定含在指标名中，此时为空
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * 值是否缺失 true: 请求的指标在结果中不存在，或性能结果文件缺失，Value 为零值 false: Value 是结果中的真实值
    */
    @SerializedName("IsInvalid")
    @Expose
    private Boolean IsInvalid;

    /**
     * Get 指标名称 
     * @return MetricName 指标名称
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set 指标名称
     * @param MetricName 指标名称
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get 指标值；IsInvalid 为 true 时是零值，不能当作真实值 0 
     * @return Value 指标值；IsInvalid 为 true 时是零值，不能当作真实值 0
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set 指标值；IsInvalid 为 true 时是零值，不能当作真实值 0
     * @param Value 指标值；IsInvalid 为 true 时是零值，不能当作真实值 0
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get 指标单位；性能指标按既有约定含在指标名中，此时为空 
     * @return Unit 指标单位；性能指标按既有约定含在指标名中，此时为空
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set 指标单位；性能指标按既有约定含在指标名中，此时为空
     * @param Unit 指标单位；性能指标按既有约定含在指标名中，此时为空
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get 值是否缺失 true: 请求的指标在结果中不存在，或性能结果文件缺失，Value 为零值 false: Value 是结果中的真实值 
     * @return IsInvalid 值是否缺失 true: 请求的指标在结果中不存在，或性能结果文件缺失，Value 为零值 false: Value 是结果中的真实值
     */
    public Boolean getIsInvalid() {
        return this.IsInvalid;
    }

    /**
     * Set 值是否缺失 true: 请求的指标在结果中不存在，或性能结果文件缺失，Value 为零值 false: Value 是结果中的真实值
     * @param IsInvalid 值是否缺失 true: 请求的指标在结果中不存在，或性能结果文件缺失，Value 为零值 false: Value 是结果中的真实值
     */
    public void setIsInvalid(Boolean IsInvalid) {
        this.IsInvalid = IsInvalid;
    }

    public ComparisonMetricResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonMetricResult(ComparisonMetricResult source) {
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.IsInvalid != null) {
            this.IsInvalid = new Boolean(source.IsInvalid);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "IsInvalid", this.IsInvalid);

    }
}

