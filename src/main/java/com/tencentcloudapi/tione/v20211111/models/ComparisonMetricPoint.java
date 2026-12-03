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

public class ComparisonMetricPoint extends AbstractModel {

    /**
    * 该指标点来自哪条基线
    */
    @SerializedName("BaselineId")
    @Expose
    private String BaselineId;

    /**
    * 该基线的模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 该指标点所属的评测项
    */
    @SerializedName("EvaluationSet")
    @Expose
    private ComparisonEvaluationSetKey EvaluationSet;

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
    * 指标单位，基线对比中恒为空，单位按既有约定包含在 MetricName 中
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * 值是否缺失 true: 该基线在这个评测集下没有这个指标，Value 为零值，不能当作真实值 0 false: Value 是基线中保存的真实值
    */
    @SerializedName("IsInvalid")
    @Expose
    private Boolean IsInvalid;

    /**
     * Get 该指标点来自哪条基线 
     * @return BaselineId 该指标点来自哪条基线
     */
    public String getBaselineId() {
        return this.BaselineId;
    }

    /**
     * Set 该指标点来自哪条基线
     * @param BaselineId 该指标点来自哪条基线
     */
    public void setBaselineId(String BaselineId) {
        this.BaselineId = BaselineId;
    }

    /**
     * Get 该基线的模型身份 
     * @return Model 该基线的模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 该基线的模型身份
     * @param Model 该基线的模型身份
     */
    public void setModel(ComparisonModelIdentity Model) {
        this.Model = Model;
    }

    /**
     * Get 该指标点所属的评测项 
     * @return EvaluationSet 该指标点所属的评测项
     */
    public ComparisonEvaluationSetKey getEvaluationSet() {
        return this.EvaluationSet;
    }

    /**
     * Set 该指标点所属的评测项
     * @param EvaluationSet 该指标点所属的评测项
     */
    public void setEvaluationSet(ComparisonEvaluationSetKey EvaluationSet) {
        this.EvaluationSet = EvaluationSet;
    }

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
     * Get 指标单位，基线对比中恒为空，单位按既有约定包含在 MetricName 中 
     * @return Unit 指标单位，基线对比中恒为空，单位按既有约定包含在 MetricName 中
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set 指标单位，基线对比中恒为空，单位按既有约定包含在 MetricName 中
     * @param Unit 指标单位，基线对比中恒为空，单位按既有约定包含在 MetricName 中
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get 值是否缺失 true: 该基线在这个评测集下没有这个指标，Value 为零值，不能当作真实值 0 false: Value 是基线中保存的真实值 
     * @return IsInvalid 值是否缺失 true: 该基线在这个评测集下没有这个指标，Value 为零值，不能当作真实值 0 false: Value 是基线中保存的真实值
     */
    public Boolean getIsInvalid() {
        return this.IsInvalid;
    }

    /**
     * Set 值是否缺失 true: 该基线在这个评测集下没有这个指标，Value 为零值，不能当作真实值 0 false: Value 是基线中保存的真实值
     * @param IsInvalid 值是否缺失 true: 该基线在这个评测集下没有这个指标，Value 为零值，不能当作真实值 0 false: Value 是基线中保存的真实值
     */
    public void setIsInvalid(Boolean IsInvalid) {
        this.IsInvalid = IsInvalid;
    }

    public ComparisonMetricPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonMetricPoint(ComparisonMetricPoint source) {
        if (source.BaselineId != null) {
            this.BaselineId = new String(source.BaselineId);
        }
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.EvaluationSet != null) {
            this.EvaluationSet = new ComparisonEvaluationSetKey(source.EvaluationSet);
        }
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
        this.setParamSimple(map, prefix + "BaselineId", this.BaselineId);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamObj(map, prefix + "EvaluationSet.", this.EvaluationSet);
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "IsInvalid", this.IsInvalid);

    }
}

