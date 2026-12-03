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

public class ComparisonEvaluationSetResult extends AbstractModel {

    /**
    * 该组指标所属的评测项
    */
    @SerializedName("EvaluationSet")
    @Expose
    private ComparisonEvaluationSetKey EvaluationSet;

    /**
    * 该评测项下的指标取值
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Metrics")
    @Expose
    private ComparisonMetricResult [] Metrics;

    /**
     * Get 该组指标所属的评测项 
     * @return EvaluationSet 该组指标所属的评测项
     */
    public ComparisonEvaluationSetKey getEvaluationSet() {
        return this.EvaluationSet;
    }

    /**
     * Set 该组指标所属的评测项
     * @param EvaluationSet 该组指标所属的评测项
     */
    public void setEvaluationSet(ComparisonEvaluationSetKey EvaluationSet) {
        this.EvaluationSet = EvaluationSet;
    }

    /**
     * Get 该评测项下的指标取值
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Metrics 该评测项下的指标取值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonMetricResult [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set 该评测项下的指标取值
注意：此字段可能返回 null，表示取不到有效值。
     * @param Metrics 该评测项下的指标取值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetrics(ComparisonMetricResult [] Metrics) {
        this.Metrics = Metrics;
    }

    public ComparisonEvaluationSetResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonEvaluationSetResult(ComparisonEvaluationSetResult source) {
        if (source.EvaluationSet != null) {
            this.EvaluationSet = new ComparisonEvaluationSetKey(source.EvaluationSet);
        }
        if (source.Metrics != null) {
            this.Metrics = new ComparisonMetricResult[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new ComparisonMetricResult(source.Metrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "EvaluationSet.", this.EvaluationSet);
        this.setParamArrayObj(map, prefix + "Metrics.", this.Metrics);

    }
}

