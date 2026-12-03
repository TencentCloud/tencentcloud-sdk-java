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

public class EvaluationSetBaseline extends AbstractModel {

    /**
    * 评测项ID
    */
    @SerializedName("EvaluationSetId")
    @Expose
    private String EvaluationSetId;

    /**
    * 评测项名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 基线指标列表，至少1个元素；每个元素的名称不重复，且名称集合等于对应评测项的Dataset.MetricNames
    */
    @SerializedName("BaselineMetricList")
    @Expose
    private BaselineMetric [] BaselineMetricList;

    /**
    * 压测配置名称，取 PerformanceEvaluationConfig.Name 性能基线用于区分同一评测项下的多组压测配置，例如“并发10-短文本”和“并发50-长文本” 【后端校验】1. Category 为 EFFICIENCY 以外的基线必须为空; 2. 历史性能基线为空时按空配置参与对比
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
     * Get 评测项ID 
     * @return EvaluationSetId 评测项ID
     */
    public String getEvaluationSetId() {
        return this.EvaluationSetId;
    }

    /**
     * Set 评测项ID
     * @param EvaluationSetId 评测项ID
     */
    public void setEvaluationSetId(String EvaluationSetId) {
        this.EvaluationSetId = EvaluationSetId;
    }

    /**
     * Get 评测项名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头 
     * @return Name 评测项名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 评测项名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     * @param Name 评测项名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 基线指标列表，至少1个元素；每个元素的名称不重复，且名称集合等于对应评测项的Dataset.MetricNames 
     * @return BaselineMetricList 基线指标列表，至少1个元素；每个元素的名称不重复，且名称集合等于对应评测项的Dataset.MetricNames
     */
    public BaselineMetric [] getBaselineMetricList() {
        return this.BaselineMetricList;
    }

    /**
     * Set 基线指标列表，至少1个元素；每个元素的名称不重复，且名称集合等于对应评测项的Dataset.MetricNames
     * @param BaselineMetricList 基线指标列表，至少1个元素；每个元素的名称不重复，且名称集合等于对应评测项的Dataset.MetricNames
     */
    public void setBaselineMetricList(BaselineMetric [] BaselineMetricList) {
        this.BaselineMetricList = BaselineMetricList;
    }

    /**
     * Get 压测配置名称，取 PerformanceEvaluationConfig.Name 性能基线用于区分同一评测项下的多组压测配置，例如“并发10-短文本”和“并发50-长文本” 【后端校验】1. Category 为 EFFICIENCY 以外的基线必须为空; 2. 历史性能基线为空时按空配置参与对比 
     * @return ConfigName 压测配置名称，取 PerformanceEvaluationConfig.Name 性能基线用于区分同一评测项下的多组压测配置，例如“并发10-短文本”和“并发50-长文本” 【后端校验】1. Category 为 EFFICIENCY 以外的基线必须为空; 2. 历史性能基线为空时按空配置参与对比
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set 压测配置名称，取 PerformanceEvaluationConfig.Name 性能基线用于区分同一评测项下的多组压测配置，例如“并发10-短文本”和“并发50-长文本” 【后端校验】1. Category 为 EFFICIENCY 以外的基线必须为空; 2. 历史性能基线为空时按空配置参与对比
     * @param ConfigName 压测配置名称，取 PerformanceEvaluationConfig.Name 性能基线用于区分同一评测项下的多组压测配置，例如“并发10-短文本”和“并发50-长文本” 【后端校验】1. Category 为 EFFICIENCY 以外的基线必须为空; 2. 历史性能基线为空时按空配置参与对比
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    public EvaluationSetBaseline() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationSetBaseline(EvaluationSetBaseline source) {
        if (source.EvaluationSetId != null) {
            this.EvaluationSetId = new String(source.EvaluationSetId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.BaselineMetricList != null) {
            this.BaselineMetricList = new BaselineMetric[source.BaselineMetricList.length];
            for (int i = 0; i < source.BaselineMetricList.length; i++) {
                this.BaselineMetricList[i] = new BaselineMetric(source.BaselineMetricList[i]);
            }
        }
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationSetId", this.EvaluationSetId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "BaselineMetricList.", this.BaselineMetricList);
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);

    }
}

