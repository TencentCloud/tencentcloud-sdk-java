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

public class DescribeJudgedDatumScoringDetailRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 任务ID
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 选择的模型的名称
    */
    @SerializedName("ModelNames")
    @Expose
    private String [] ModelNames;

    /**
    * 评测集索引，从1开始
    */
    @SerializedName("DatasetIndex")
    @Expose
    private Long DatasetIndex;

    /**
    * 该条数据是第几条，从1开始
    */
    @SerializedName("DatumIndex")
    @Expose
    private Long DatumIndex;

    /**
    * 评测指标名
    */
    @SerializedName("MetricName")
    @Expose
    private String MetricName;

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
     * Get 任务ID 
     * @return TaskId 任务ID
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 任务ID
     * @param TaskId 任务ID
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 选择的模型的名称 
     * @return ModelNames 选择的模型的名称
     */
    public String [] getModelNames() {
        return this.ModelNames;
    }

    /**
     * Set 选择的模型的名称
     * @param ModelNames 选择的模型的名称
     */
    public void setModelNames(String [] ModelNames) {
        this.ModelNames = ModelNames;
    }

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
     * Get 该条数据是第几条，从1开始 
     * @return DatumIndex 该条数据是第几条，从1开始
     */
    public Long getDatumIndex() {
        return this.DatumIndex;
    }

    /**
     * Set 该条数据是第几条，从1开始
     * @param DatumIndex 该条数据是第几条，从1开始
     */
    public void setDatumIndex(Long DatumIndex) {
        this.DatumIndex = DatumIndex;
    }

    /**
     * Get 评测指标名 
     * @return MetricName 评测指标名
     */
    public String getMetricName() {
        return this.MetricName;
    }

    /**
     * Set 评测指标名
     * @param MetricName 评测指标名
     */
    public void setMetricName(String MetricName) {
        this.MetricName = MetricName;
    }

    public DescribeJudgedDatumScoringDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJudgedDatumScoringDetailRequest(DescribeJudgedDatumScoringDetailRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ModelNames != null) {
            this.ModelNames = new String[source.ModelNames.length];
            for (int i = 0; i < source.ModelNames.length; i++) {
                this.ModelNames[i] = new String(source.ModelNames[i]);
            }
        }
        if (source.DatasetIndex != null) {
            this.DatasetIndex = new Long(source.DatasetIndex);
        }
        if (source.DatumIndex != null) {
            this.DatumIndex = new Long(source.DatumIndex);
        }
        if (source.MetricName != null) {
            this.MetricName = new String(source.MetricName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamArraySimple(map, prefix + "ModelNames.", this.ModelNames);
        this.setParamSimple(map, prefix + "DatasetIndex", this.DatasetIndex);
        this.setParamSimple(map, prefix + "DatumIndex", this.DatumIndex);
        this.setParamSimple(map, prefix + "MetricName", this.MetricName);

    }
}

