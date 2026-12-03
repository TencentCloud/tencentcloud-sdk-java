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

public class JudgedMetricAndWeight extends AbstractModel {

    /**
    * 模型在该数据集下的一个评测指标
    */
    @SerializedName("Metric")
    @Expose
    private JudgedMetric Metric;

    /**
    * 该指标的权重
    */
    @SerializedName("Weight")
    @Expose
    private Float Weight;

    /**
     * Get 模型在该数据集下的一个评测指标 
     * @return Metric 模型在该数据集下的一个评测指标
     */
    public JudgedMetric getMetric() {
        return this.Metric;
    }

    /**
     * Set 模型在该数据集下的一个评测指标
     * @param Metric 模型在该数据集下的一个评测指标
     */
    public void setMetric(JudgedMetric Metric) {
        this.Metric = Metric;
    }

    /**
     * Get 该指标的权重 
     * @return Weight 该指标的权重
     */
    public Float getWeight() {
        return this.Weight;
    }

    /**
     * Set 该指标的权重
     * @param Weight 该指标的权重
     */
    public void setWeight(Float Weight) {
        this.Weight = Weight;
    }

    public JudgedMetricAndWeight() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JudgedMetricAndWeight(JudgedMetricAndWeight source) {
        if (source.Metric != null) {
            this.Metric = new JudgedMetric(source.Metric);
        }
        if (source.Weight != null) {
            this.Weight = new Float(source.Weight);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Metric.", this.Metric);
        this.setParamSimple(map, prefix + "Weight", this.Weight);

    }
}

