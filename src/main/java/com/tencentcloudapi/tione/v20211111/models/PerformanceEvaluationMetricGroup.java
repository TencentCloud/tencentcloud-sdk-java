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

public class PerformanceEvaluationMetricGroup extends AbstractModel {

    /**
    * 指标组名称，例如 `TTFT（首Token耗时）`
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 指标简介，包含指标名、介绍和指标单位
    */
    @SerializedName("MetricIntros")
    @Expose
    private MetricIntro [] MetricIntros;

    /**
     * Get 指标组名称，例如 `TTFT（首Token耗时）` 
     * @return Name 指标组名称，例如 `TTFT（首Token耗时）`
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 指标组名称，例如 `TTFT（首Token耗时）`
     * @param Name 指标组名称，例如 `TTFT（首Token耗时）`
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 指标简介，包含指标名、介绍和指标单位 
     * @return MetricIntros 指标简介，包含指标名、介绍和指标单位
     */
    public MetricIntro [] getMetricIntros() {
        return this.MetricIntros;
    }

    /**
     * Set 指标简介，包含指标名、介绍和指标单位
     * @param MetricIntros 指标简介，包含指标名、介绍和指标单位
     */
    public void setMetricIntros(MetricIntro [] MetricIntros) {
        this.MetricIntros = MetricIntros;
    }

    public PerformanceEvaluationMetricGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceEvaluationMetricGroup(PerformanceEvaluationMetricGroup source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.MetricIntros != null) {
            this.MetricIntros = new MetricIntro[source.MetricIntros.length];
            for (int i = 0; i < source.MetricIntros.length; i++) {
                this.MetricIntros[i] = new MetricIntro(source.MetricIntros[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "MetricIntros.", this.MetricIntros);

    }
}

