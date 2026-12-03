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

public class AggregatedMetric extends AbstractModel {

    /**
    * 聚合指标名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 聚合方式
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * 聚合指标所包含的评测指标
    */
    @SerializedName("DetailedMetrics")
    @Expose
    private DetailedMetric [] DetailedMetrics;

    /**
     * Get 聚合指标名称 
     * @return Name 聚合指标名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 聚合指标名称
     * @param Name 聚合指标名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 聚合方式 
     * @return Method 聚合方式
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set 聚合方式
     * @param Method 聚合方式
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get 聚合指标所包含的评测指标 
     * @return DetailedMetrics 聚合指标所包含的评测指标
     */
    public DetailedMetric [] getDetailedMetrics() {
        return this.DetailedMetrics;
    }

    /**
     * Set 聚合指标所包含的评测指标
     * @param DetailedMetrics 聚合指标所包含的评测指标
     */
    public void setDetailedMetrics(DetailedMetric [] DetailedMetrics) {
        this.DetailedMetrics = DetailedMetrics;
    }

    public AggregatedMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AggregatedMetric(AggregatedMetric source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.DetailedMetrics != null) {
            this.DetailedMetrics = new DetailedMetric[source.DetailedMetrics.length];
            for (int i = 0; i < source.DetailedMetrics.length; i++) {
                this.DetailedMetrics[i] = new DetailedMetric(source.DetailedMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamArrayObj(map, prefix + "DetailedMetrics.", this.DetailedMetrics);

    }
}

