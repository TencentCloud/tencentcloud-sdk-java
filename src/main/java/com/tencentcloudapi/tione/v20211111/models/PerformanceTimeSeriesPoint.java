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

public class PerformanceTimeSeriesPoint extends AbstractModel {

    /**
    * 数据点时间戳，RFC3339 格式，如 `2026-04-01T10:00:30+08:00`
    */
    @SerializedName("Timestamp")
    @Expose
    private String Timestamp;

    /**
    * 距离评测开始的秒数
    */
    @SerializedName("ElapsedSeconds")
    @Expose
    private Long ElapsedSeconds;

    /**
    * 该时刻的各项指标值
    */
    @SerializedName("Metrics")
    @Expose
    private JudgedMetric [] Metrics;

    /**
     * Get 数据点时间戳，RFC3339 格式，如 `2026-04-01T10:00:30+08:00` 
     * @return Timestamp 数据点时间戳，RFC3339 格式，如 `2026-04-01T10:00:30+08:00`
     */
    public String getTimestamp() {
        return this.Timestamp;
    }

    /**
     * Set 数据点时间戳，RFC3339 格式，如 `2026-04-01T10:00:30+08:00`
     * @param Timestamp 数据点时间戳，RFC3339 格式，如 `2026-04-01T10:00:30+08:00`
     */
    public void setTimestamp(String Timestamp) {
        this.Timestamp = Timestamp;
    }

    /**
     * Get 距离评测开始的秒数 
     * @return ElapsedSeconds 距离评测开始的秒数
     */
    public Long getElapsedSeconds() {
        return this.ElapsedSeconds;
    }

    /**
     * Set 距离评测开始的秒数
     * @param ElapsedSeconds 距离评测开始的秒数
     */
    public void setElapsedSeconds(Long ElapsedSeconds) {
        this.ElapsedSeconds = ElapsedSeconds;
    }

    /**
     * Get 该时刻的各项指标值 
     * @return Metrics 该时刻的各项指标值
     */
    public JudgedMetric [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set 该时刻的各项指标值
     * @param Metrics 该时刻的各项指标值
     */
    public void setMetrics(JudgedMetric [] Metrics) {
        this.Metrics = Metrics;
    }

    public PerformanceTimeSeriesPoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceTimeSeriesPoint(PerformanceTimeSeriesPoint source) {
        if (source.Timestamp != null) {
            this.Timestamp = new String(source.Timestamp);
        }
        if (source.ElapsedSeconds != null) {
            this.ElapsedSeconds = new Long(source.ElapsedSeconds);
        }
        if (source.Metrics != null) {
            this.Metrics = new JudgedMetric[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new JudgedMetric(source.Metrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Timestamp", this.Timestamp);
        this.setParamSimple(map, prefix + "ElapsedSeconds", this.ElapsedSeconds);
        this.setParamArrayObj(map, prefix + "Metrics.", this.Metrics);

    }
}

