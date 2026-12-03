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

public class ModelPerfConfig extends AbstractModel {

    /**
    * 压测配置名称，对应 PerformanceEvaluationConfig.Name
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
    * 各指标选定的并发
    */
    @SerializedName("MetricConcurrencyConfigList")
    @Expose
    private MetricConcurrencyConfig [] MetricConcurrencyConfigList;

    /**
     * Get 压测配置名称，对应 PerformanceEvaluationConfig.Name 
     * @return ConfigName 压测配置名称，对应 PerformanceEvaluationConfig.Name
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set 压测配置名称，对应 PerformanceEvaluationConfig.Name
     * @param ConfigName 压测配置名称，对应 PerformanceEvaluationConfig.Name
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    /**
     * Get 各指标选定的并发 
     * @return MetricConcurrencyConfigList 各指标选定的并发
     */
    public MetricConcurrencyConfig [] getMetricConcurrencyConfigList() {
        return this.MetricConcurrencyConfigList;
    }

    /**
     * Set 各指标选定的并发
     * @param MetricConcurrencyConfigList 各指标选定的并发
     */
    public void setMetricConcurrencyConfigList(MetricConcurrencyConfig [] MetricConcurrencyConfigList) {
        this.MetricConcurrencyConfigList = MetricConcurrencyConfigList;
    }

    public ModelPerfConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelPerfConfig(ModelPerfConfig source) {
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
        if (source.MetricConcurrencyConfigList != null) {
            this.MetricConcurrencyConfigList = new MetricConcurrencyConfig[source.MetricConcurrencyConfigList.length];
            for (int i = 0; i < source.MetricConcurrencyConfigList.length; i++) {
                this.MetricConcurrencyConfigList[i] = new MetricConcurrencyConfig(source.MetricConcurrencyConfigList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);
        this.setParamArrayObj(map, prefix + "MetricConcurrencyConfigList.", this.MetricConcurrencyConfigList);

    }
}

