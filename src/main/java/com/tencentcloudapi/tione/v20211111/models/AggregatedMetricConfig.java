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

public class AggregatedMetricConfig extends AbstractModel {

    /**
    * 聚合指标配置Id
    */
    @SerializedName("AggregatedMetricConfigId")
    @Expose
    private String AggregatedMetricConfigId;

    /**
    * 聚合指标配置名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 聚合指标
    */
    @SerializedName("AggregatedMetrics")
    @Expose
    private AggregatedMetric [] AggregatedMetrics;

    /**
     * Get 聚合指标配置Id 
     * @return AggregatedMetricConfigId 聚合指标配置Id
     */
    public String getAggregatedMetricConfigId() {
        return this.AggregatedMetricConfigId;
    }

    /**
     * Set 聚合指标配置Id
     * @param AggregatedMetricConfigId 聚合指标配置Id
     */
    public void setAggregatedMetricConfigId(String AggregatedMetricConfigId) {
        this.AggregatedMetricConfigId = AggregatedMetricConfigId;
    }

    /**
     * Get 聚合指标配置名称 
     * @return Name 聚合指标配置名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 聚合指标配置名称
     * @param Name 聚合指标配置名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 聚合指标 
     * @return AggregatedMetrics 聚合指标
     */
    public AggregatedMetric [] getAggregatedMetrics() {
        return this.AggregatedMetrics;
    }

    /**
     * Set 聚合指标
     * @param AggregatedMetrics 聚合指标
     */
    public void setAggregatedMetrics(AggregatedMetric [] AggregatedMetrics) {
        this.AggregatedMetrics = AggregatedMetrics;
    }

    public AggregatedMetricConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AggregatedMetricConfig(AggregatedMetricConfig source) {
        if (source.AggregatedMetricConfigId != null) {
            this.AggregatedMetricConfigId = new String(source.AggregatedMetricConfigId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.AggregatedMetrics != null) {
            this.AggregatedMetrics = new AggregatedMetric[source.AggregatedMetrics.length];
            for (int i = 0; i < source.AggregatedMetrics.length; i++) {
                this.AggregatedMetrics[i] = new AggregatedMetric(source.AggregatedMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AggregatedMetricConfigId", this.AggregatedMetricConfigId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "AggregatedMetrics.", this.AggregatedMetrics);

    }
}

