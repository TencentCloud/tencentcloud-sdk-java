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

public class DescribeJudgedDatumRequest extends AbstractModel {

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
    * <p>评测集索引，从1开始</p>
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * <p>Name: Status     // - ALL:全部     // - FAILED:失败     // - SUCCEEDED:成功</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>第几条（由于是offset故从0开始）</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>评测指标分数范围筛选条件</p>
    */
    @SerializedName("MetricScoreRangeFilter")
    @Expose
    private MetricScoreRange MetricScoreRangeFilter;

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
     * Get <p>评测集索引，从1开始</p> 
     * @return DatasetIndex <p>评测集索引，从1开始</p>
     */
    public Long getDatasetIndex() {
        return this.DatasetIndex;
    }

    /**
     * Set <p>评测集索引，从1开始</p>
     * @param DatasetIndex <p>评测集索引，从1开始</p>
     */
    public void setDatasetIndex(Long DatasetIndex) {
        this.DatasetIndex = DatasetIndex;
    }

    /**
     * Get <p>Name: Status     // - ALL:全部     // - FAILED:失败     // - SUCCEEDED:成功</p> 
     * @return Filters <p>Name: Status     // - ALL:全部     // - FAILED:失败     // - SUCCEEDED:成功</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Name: Status     // - ALL:全部     // - FAILED:失败     // - SUCCEEDED:成功</p>
     * @param Filters <p>Name: Status     // - ALL:全部     // - FAILED:失败     // - SUCCEEDED:成功</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>第几条（由于是offset故从0开始）</p> 
     * @return Offset <p>第几条（由于是offset故从0开始）</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>第几条（由于是offset故从0开始）</p>
     * @param Offset <p>第几条（由于是offset故从0开始）</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>评测指标分数范围筛选条件</p> 
     * @return MetricScoreRangeFilter <p>评测指标分数范围筛选条件</p>
     */
    public MetricScoreRange getMetricScoreRangeFilter() {
        return this.MetricScoreRangeFilter;
    }

    /**
     * Set <p>评测指标分数范围筛选条件</p>
     * @param MetricScoreRangeFilter <p>评测指标分数范围筛选条件</p>
     */
    public void setMetricScoreRangeFilter(MetricScoreRange MetricScoreRangeFilter) {
        this.MetricScoreRangeFilter = MetricScoreRangeFilter;
    }

    public DescribeJudgedDatumRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJudgedDatumRequest(DescribeJudgedDatumRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.MetricScoreRangeFilter != null) {
            this.MetricScoreRangeFilter = new MetricScoreRange(source.MetricScoreRangeFilter);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamObj(map, prefix + "MetricScoreRangeFilter.", this.MetricScoreRangeFilter);

    }
}

