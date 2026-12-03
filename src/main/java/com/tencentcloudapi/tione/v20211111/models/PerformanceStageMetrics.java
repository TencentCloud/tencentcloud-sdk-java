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

public class PerformanceStageMetrics extends AbstractModel {

    /**
    * <p>并发数</p>
    */
    @SerializedName("Concurrency")
    @Expose
    private Long Concurrency;

    /**
    * <p>评测配置并发阶段下标</p>
    */
    @SerializedName("StageIndex")
    @Expose
    private Long StageIndex;

    /**
    * <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 失败</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>性能指标列表</p>
    */
    @SerializedName("Metrics")
    @Expose
    private JudgedMetric [] Metrics;

    /**
    * <p>时序数据</p>
    */
    @SerializedName("TimeSeriesMetrics")
    @Expose
    private PerformanceTimeSeriesPoint [] TimeSeriesMetrics;

    /**
    * <p>负载阶段</p>
    */
    @SerializedName("Load")
    @Expose
    private Float Load;

    /**
    * <p>开始时间</p><p>参数格式：2026-04-23 12:23:10</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>结束时间</p><p>参数格式：2026-04-23 12:23:10</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
     * Get <p>并发数</p> 
     * @return Concurrency <p>并发数</p>
     */
    public Long getConcurrency() {
        return this.Concurrency;
    }

    /**
     * Set <p>并发数</p>
     * @param Concurrency <p>并发数</p>
     */
    public void setConcurrency(Long Concurrency) {
        this.Concurrency = Concurrency;
    }

    /**
     * Get <p>评测配置并发阶段下标</p> 
     * @return StageIndex <p>评测配置并发阶段下标</p>
     */
    public Long getStageIndex() {
        return this.StageIndex;
    }

    /**
     * Set <p>评测配置并发阶段下标</p>
     * @param StageIndex <p>评测配置并发阶段下标</p>
     */
    public void setStageIndex(Long StageIndex) {
        this.StageIndex = StageIndex;
    }

    /**
     * Get <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 失败</li></ul> 
     * @return Status <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 失败</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 失败</li></ul>
     * @param Status <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 失败</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>性能指标列表</p> 
     * @return Metrics <p>性能指标列表</p>
     */
    public JudgedMetric [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set <p>性能指标列表</p>
     * @param Metrics <p>性能指标列表</p>
     */
    public void setMetrics(JudgedMetric [] Metrics) {
        this.Metrics = Metrics;
    }

    /**
     * Get <p>时序数据</p> 
     * @return TimeSeriesMetrics <p>时序数据</p>
     */
    public PerformanceTimeSeriesPoint [] getTimeSeriesMetrics() {
        return this.TimeSeriesMetrics;
    }

    /**
     * Set <p>时序数据</p>
     * @param TimeSeriesMetrics <p>时序数据</p>
     */
    public void setTimeSeriesMetrics(PerformanceTimeSeriesPoint [] TimeSeriesMetrics) {
        this.TimeSeriesMetrics = TimeSeriesMetrics;
    }

    /**
     * Get <p>负载阶段</p> 
     * @return Load <p>负载阶段</p>
     */
    public Float getLoad() {
        return this.Load;
    }

    /**
     * Set <p>负载阶段</p>
     * @param Load <p>负载阶段</p>
     */
    public void setLoad(Float Load) {
        this.Load = Load;
    }

    /**
     * Get <p>开始时间</p><p>参数格式：2026-04-23 12:23:10</p> 
     * @return StartTime <p>开始时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间</p><p>参数格式：2026-04-23 12:23:10</p>
     * @param StartTime <p>开始时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间</p><p>参数格式：2026-04-23 12:23:10</p> 
     * @return EndTime <p>结束时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间</p><p>参数格式：2026-04-23 12:23:10</p>
     * @param EndTime <p>结束时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    public PerformanceStageMetrics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceStageMetrics(PerformanceStageMetrics source) {
        if (source.Concurrency != null) {
            this.Concurrency = new Long(source.Concurrency);
        }
        if (source.StageIndex != null) {
            this.StageIndex = new Long(source.StageIndex);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Metrics != null) {
            this.Metrics = new JudgedMetric[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new JudgedMetric(source.Metrics[i]);
            }
        }
        if (source.TimeSeriesMetrics != null) {
            this.TimeSeriesMetrics = new PerformanceTimeSeriesPoint[source.TimeSeriesMetrics.length];
            for (int i = 0; i < source.TimeSeriesMetrics.length; i++) {
                this.TimeSeriesMetrics[i] = new PerformanceTimeSeriesPoint(source.TimeSeriesMetrics[i]);
            }
        }
        if (source.Load != null) {
            this.Load = new Float(source.Load);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Concurrency", this.Concurrency);
        this.setParamSimple(map, prefix + "StageIndex", this.StageIndex);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Metrics.", this.Metrics);
        this.setParamArrayObj(map, prefix + "TimeSeriesMetrics.", this.TimeSeriesMetrics);
        this.setParamSimple(map, prefix + "Load", this.Load);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

