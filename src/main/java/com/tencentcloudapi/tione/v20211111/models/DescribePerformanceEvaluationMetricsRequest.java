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

public class DescribePerformanceEvaluationMetricsRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>任务ID</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 为 true 时跳过时序数据，响应不返回 TimeSeriesMetrics
    */
    @SerializedName("SkipTimeSeriesMetrics")
    @Expose
    private Boolean SkipTimeSeriesMetrics;

    /**
    * 为 true 时结合各配置的 ObservedMetrics 过滤，只返回被观察的指标； 某配置 ObservedMetrics 为空时该配置不过滤（返回全量）
    */
    @SerializedName("FilterObservedMetrics")
    @Expose
    private Boolean FilterObservedMetrics;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>任务ID</p> 
     * @return TaskId <p>任务ID</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务ID</p>
     * @param TaskId <p>任务ID</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 为 true 时跳过时序数据，响应不返回 TimeSeriesMetrics 
     * @return SkipTimeSeriesMetrics 为 true 时跳过时序数据，响应不返回 TimeSeriesMetrics
     */
    public Boolean getSkipTimeSeriesMetrics() {
        return this.SkipTimeSeriesMetrics;
    }

    /**
     * Set 为 true 时跳过时序数据，响应不返回 TimeSeriesMetrics
     * @param SkipTimeSeriesMetrics 为 true 时跳过时序数据，响应不返回 TimeSeriesMetrics
     */
    public void setSkipTimeSeriesMetrics(Boolean SkipTimeSeriesMetrics) {
        this.SkipTimeSeriesMetrics = SkipTimeSeriesMetrics;
    }

    /**
     * Get 为 true 时结合各配置的 ObservedMetrics 过滤，只返回被观察的指标； 某配置 ObservedMetrics 为空时该配置不过滤（返回全量） 
     * @return FilterObservedMetrics 为 true 时结合各配置的 ObservedMetrics 过滤，只返回被观察的指标； 某配置 ObservedMetrics 为空时该配置不过滤（返回全量）
     */
    public Boolean getFilterObservedMetrics() {
        return this.FilterObservedMetrics;
    }

    /**
     * Set 为 true 时结合各配置的 ObservedMetrics 过滤，只返回被观察的指标； 某配置 ObservedMetrics 为空时该配置不过滤（返回全量）
     * @param FilterObservedMetrics 为 true 时结合各配置的 ObservedMetrics 过滤，只返回被观察的指标； 某配置 ObservedMetrics 为空时该配置不过滤（返回全量）
     */
    public void setFilterObservedMetrics(Boolean FilterObservedMetrics) {
        this.FilterObservedMetrics = FilterObservedMetrics;
    }

    public DescribePerformanceEvaluationMetricsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePerformanceEvaluationMetricsRequest(DescribePerformanceEvaluationMetricsRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.SkipTimeSeriesMetrics != null) {
            this.SkipTimeSeriesMetrics = new Boolean(source.SkipTimeSeriesMetrics);
        }
        if (source.FilterObservedMetrics != null) {
            this.FilterObservedMetrics = new Boolean(source.FilterObservedMetrics);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "SkipTimeSeriesMetrics", this.SkipTimeSeriesMetrics);
        this.setParamSimple(map, prefix + "FilterObservedMetrics", this.FilterObservedMetrics);

    }
}

