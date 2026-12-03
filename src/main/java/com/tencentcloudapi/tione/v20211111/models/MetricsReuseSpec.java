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

public class MetricsReuseSpec extends AbstractModel {

    /**
    * 评测ID
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 评测名称
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * 被复用的模型名称
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 被复用的数据集名称
    */
    @SerializedName("DatasetName")
    @Expose
    private String DatasetName;

    /**
    * 用户复用的指标
    */
    @SerializedName("Attachments")
    @Expose
    private EvaluationEventAttachment [] Attachments;

    /**
    * 性能评测复用：复用该任务下该模型的哪个压测配置（PerformanceEvaluationConfig.Name）的全部结果
    */
    @SerializedName("PerformanceEvaluationConfigName")
    @Expose
    private String PerformanceEvaluationConfigName;

    /**
     * Get 评测ID 
     * @return TaskId 评测ID
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 评测ID
     * @param TaskId 评测ID
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 评测名称 
     * @return TaskName 评测名称
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set 评测名称
     * @param TaskName 评测名称
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get 被复用的模型名称 
     * @return ModelName 被复用的模型名称
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 被复用的模型名称
     * @param ModelName 被复用的模型名称
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 被复用的数据集名称 
     * @return DatasetName 被复用的数据集名称
     */
    public String getDatasetName() {
        return this.DatasetName;
    }

    /**
     * Set 被复用的数据集名称
     * @param DatasetName 被复用的数据集名称
     */
    public void setDatasetName(String DatasetName) {
        this.DatasetName = DatasetName;
    }

    /**
     * Get 用户复用的指标 
     * @return Attachments 用户复用的指标
     */
    public EvaluationEventAttachment [] getAttachments() {
        return this.Attachments;
    }

    /**
     * Set 用户复用的指标
     * @param Attachments 用户复用的指标
     */
    public void setAttachments(EvaluationEventAttachment [] Attachments) {
        this.Attachments = Attachments;
    }

    /**
     * Get 性能评测复用：复用该任务下该模型的哪个压测配置（PerformanceEvaluationConfig.Name）的全部结果 
     * @return PerformanceEvaluationConfigName 性能评测复用：复用该任务下该模型的哪个压测配置（PerformanceEvaluationConfig.Name）的全部结果
     */
    public String getPerformanceEvaluationConfigName() {
        return this.PerformanceEvaluationConfigName;
    }

    /**
     * Set 性能评测复用：复用该任务下该模型的哪个压测配置（PerformanceEvaluationConfig.Name）的全部结果
     * @param PerformanceEvaluationConfigName 性能评测复用：复用该任务下该模型的哪个压测配置（PerformanceEvaluationConfig.Name）的全部结果
     */
    public void setPerformanceEvaluationConfigName(String PerformanceEvaluationConfigName) {
        this.PerformanceEvaluationConfigName = PerformanceEvaluationConfigName;
    }

    public MetricsReuseSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MetricsReuseSpec(MetricsReuseSpec source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.DatasetName != null) {
            this.DatasetName = new String(source.DatasetName);
        }
        if (source.Attachments != null) {
            this.Attachments = new EvaluationEventAttachment[source.Attachments.length];
            for (int i = 0; i < source.Attachments.length; i++) {
                this.Attachments[i] = new EvaluationEventAttachment(source.Attachments[i]);
            }
        }
        if (source.PerformanceEvaluationConfigName != null) {
            this.PerformanceEvaluationConfigName = new String(source.PerformanceEvaluationConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "DatasetName", this.DatasetName);
        this.setParamArrayObj(map, prefix + "Attachments.", this.Attachments);
        this.setParamSimple(map, prefix + "PerformanceEvaluationConfigName", this.PerformanceEvaluationConfigName);

    }
}

