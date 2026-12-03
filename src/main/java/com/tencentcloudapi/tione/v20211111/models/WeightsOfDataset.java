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

public class WeightsOfDataset extends AbstractModel {

    /**
    * 评测集索引，从1开始
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * 该评测集分数占整体分数的权重
    */
    @SerializedName("Weight")
    @Expose
    private Float Weight;

    /**
    * 指标的名称和权重
    */
    @SerializedName("MetricsWeights")
    @Expose
    private WeightOfMetric [] MetricsWeights;

    /**
     * Get 评测集索引，从1开始 
     * @return DatasetIndex 评测集索引，从1开始
     */
    public Long getDatasetIndex() {
        return this.DatasetIndex;
    }

    /**
     * Set 评测集索引，从1开始
     * @param DatasetIndex 评测集索引，从1开始
     */
    public void setDatasetIndex(Long DatasetIndex) {
        this.DatasetIndex = DatasetIndex;
    }

    /**
     * Get 该评测集分数占整体分数的权重 
     * @return Weight 该评测集分数占整体分数的权重
     */
    public Float getWeight() {
        return this.Weight;
    }

    /**
     * Set 该评测集分数占整体分数的权重
     * @param Weight 该评测集分数占整体分数的权重
     */
    public void setWeight(Float Weight) {
        this.Weight = Weight;
    }

    /**
     * Get 指标的名称和权重 
     * @return MetricsWeights 指标的名称和权重
     */
    public WeightOfMetric [] getMetricsWeights() {
        return this.MetricsWeights;
    }

    /**
     * Set 指标的名称和权重
     * @param MetricsWeights 指标的名称和权重
     */
    public void setMetricsWeights(WeightOfMetric [] MetricsWeights) {
        this.MetricsWeights = MetricsWeights;
    }

    public WeightsOfDataset() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WeightsOfDataset(WeightsOfDataset source) {
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.Weight != null) {
            this.Weight = new Float(source.Weight);
        }
        if (source.MetricsWeights != null) {
            this.MetricsWeights = new WeightOfMetric[source.MetricsWeights.length];
            for (int i = 0; i < source.MetricsWeights.length; i++) {
                this.MetricsWeights[i] = new WeightOfMetric(source.MetricsWeights[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamArrayObj(map, prefix + "MetricsWeights.", this.MetricsWeights);

    }
}

