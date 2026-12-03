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

public class ComparisonEvaluationSetSelection extends AbstractModel {

    /**
    * 评测项键；其中 Category 必须与执行记录的评测类别一致，否则报参数错误
    */
    @SerializedName("EvaluationSet")
    @Expose
    private ComparisonEvaluationSetKey EvaluationSet;

    /**
    * 该评测项下要查询的指标名称；只返回请求指标与该评测项候选指标的交集
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricNames")
    @Expose
    private String [] MetricNames;

    /**
     * Get 评测项键；其中 Category 必须与执行记录的评测类别一致，否则报参数错误 
     * @return EvaluationSet 评测项键；其中 Category 必须与执行记录的评测类别一致，否则报参数错误
     */
    public ComparisonEvaluationSetKey getEvaluationSet() {
        return this.EvaluationSet;
    }

    /**
     * Set 评测项键；其中 Category 必须与执行记录的评测类别一致，否则报参数错误
     * @param EvaluationSet 评测项键；其中 Category 必须与执行记录的评测类别一致，否则报参数错误
     */
    public void setEvaluationSet(ComparisonEvaluationSetKey EvaluationSet) {
        this.EvaluationSet = EvaluationSet;
    }

    /**
     * Get 该评测项下要查询的指标名称；只返回请求指标与该评测项候选指标的交集
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricNames 该评测项下要查询的指标名称；只返回请求指标与该评测项候选指标的交集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getMetricNames() {
        return this.MetricNames;
    }

    /**
     * Set 该评测项下要查询的指标名称；只返回请求指标与该评测项候选指标的交集
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricNames 该评测项下要查询的指标名称；只返回请求指标与该评测项候选指标的交集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricNames(String [] MetricNames) {
        this.MetricNames = MetricNames;
    }

    public ComparisonEvaluationSetSelection() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonEvaluationSetSelection(ComparisonEvaluationSetSelection source) {
        if (source.EvaluationSet != null) {
            this.EvaluationSet = new ComparisonEvaluationSetKey(source.EvaluationSet);
        }
        if (source.MetricNames != null) {
            this.MetricNames = new String[source.MetricNames.length];
            for (int i = 0; i < source.MetricNames.length; i++) {
                this.MetricNames[i] = new String(source.MetricNames[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "EvaluationSet.", this.EvaluationSet);
        this.setParamArraySimple(map, prefix + "MetricNames.", this.MetricNames);

    }
}

