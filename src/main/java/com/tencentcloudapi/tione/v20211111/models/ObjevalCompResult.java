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

public class ObjevalCompResult extends AbstractModel {

    /**
    * 当前是哪个指标对应的数据
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

    /**
    * 客观评测对比表格数据点
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ObjevalCompMetrics")
    @Expose
    private ObjevalCompMetric [] ObjevalCompMetrics;

    /**
     * Get 当前是哪个指标对应的数据
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricName 当前是哪个指标对应的数据
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set 当前是哪个指标对应的数据
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricName 当前是哪个指标对应的数据
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    /**
     * Get 客观评测对比表格数据点
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ObjevalCompMetrics 客观评测对比表格数据点
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ObjevalCompMetric [] getObjevalCompMetrics() {
        return this.ObjevalCompMetrics;
    }

    /**
     * Set 客观评测对比表格数据点
注意：此字段可能返回 null，表示取不到有效值。
     * @param ObjevalCompMetrics 客观评测对比表格数据点
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setObjevalCompMetrics(ObjevalCompMetric [] ObjevalCompMetrics) {
        this.ObjevalCompMetrics = ObjevalCompMetrics;
    }

    public ObjevalCompResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjevalCompResult(ObjevalCompResult source) {
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
        if (source.ObjevalCompMetrics != null) {
            this.ObjevalCompMetrics = new ObjevalCompMetric[source.ObjevalCompMetrics.length];
            for (int i = 0; i < source.ObjevalCompMetrics.length; i++) {
                this.ObjevalCompMetrics[i] = new ObjevalCompMetric(source.ObjevalCompMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);
        this.setParamArrayObj(map, prefix + "ObjevalCompMetrics.", this.ObjevalCompMetrics);

    }
}

