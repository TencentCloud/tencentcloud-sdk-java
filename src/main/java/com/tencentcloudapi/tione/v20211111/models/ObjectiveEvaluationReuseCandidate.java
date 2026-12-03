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

public class ObjectiveEvaluationReuseCandidate extends AbstractModel {

    /**
    * 逻辑任务 ID
    */
    @SerializedName("MainTaskId")
    @Expose
    private String MainTaskId;

    /**
    * 执行记录 ID（execution id）
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 逻辑任务名称
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * 命中的模型名
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 命中的数据集名
    */
    @SerializedName("DatasetName")
    @Expose
    private String DatasetName;

    /**
    * execution 状态
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * execution 创建时间，RFC3339
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * execution 完成时间，RFC3339；未终态时为空
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * execution 序号
    */
    @SerializedName("ExecutionSeq")
    @Expose
    private Long ExecutionSeq;

    /**
    * 是否为当前逻辑任务的最新 execution
    */
    @SerializedName("IsLatest")
    @Expose
    private Boolean IsLatest;

    /**
    * 该 execution 在该模型和数据集下可复用的指标
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Attachments")
    @Expose
    private EvaluationEventAttachment [] Attachments;

    /**
     * Get 逻辑任务 ID 
     * @return MainTaskId 逻辑任务 ID
     */
    public String getMainTaskId() {
        return this.MainTaskId;
    }

    /**
     * Set 逻辑任务 ID
     * @param MainTaskId 逻辑任务 ID
     */
    public void setMainTaskId(String MainTaskId) {
        this.MainTaskId = MainTaskId;
    }

    /**
     * Get 执行记录 ID（execution id） 
     * @return TaskId 执行记录 ID（execution id）
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 执行记录 ID（execution id）
     * @param TaskId 执行记录 ID（execution id）
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 逻辑任务名称 
     * @return TaskName 逻辑任务名称
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set 逻辑任务名称
     * @param TaskName 逻辑任务名称
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get 命中的模型名 
     * @return ModelName 命中的模型名
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 命中的模型名
     * @param ModelName 命中的模型名
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 命中的数据集名 
     * @return DatasetName 命中的数据集名
     */
    public String getDatasetName() {
        return this.DatasetName;
    }

    /**
     * Set 命中的数据集名
     * @param DatasetName 命中的数据集名
     */
    public void setDatasetName(String DatasetName) {
        this.DatasetName = DatasetName;
    }

    /**
     * Get execution 状态 
     * @return Status execution 状态
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set execution 状态
     * @param Status execution 状态
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get execution 创建时间，RFC3339 
     * @return CreateTime execution 创建时间，RFC3339
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set execution 创建时间，RFC3339
     * @param CreateTime execution 创建时间，RFC3339
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get execution 完成时间，RFC3339；未终态时为空 
     * @return EndTime execution 完成时间，RFC3339；未终态时为空
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set execution 完成时间，RFC3339；未终态时为空
     * @param EndTime execution 完成时间，RFC3339；未终态时为空
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get execution 序号 
     * @return ExecutionSeq execution 序号
     */
    public Long getExecutionSeq() {
        return this.ExecutionSeq;
    }

    /**
     * Set execution 序号
     * @param ExecutionSeq execution 序号
     */
    public void setExecutionSeq(Long ExecutionSeq) {
        this.ExecutionSeq = ExecutionSeq;
    }

    /**
     * Get 是否为当前逻辑任务的最新 execution 
     * @return IsLatest 是否为当前逻辑任务的最新 execution
     */
    public Boolean getIsLatest() {
        return this.IsLatest;
    }

    /**
     * Set 是否为当前逻辑任务的最新 execution
     * @param IsLatest 是否为当前逻辑任务的最新 execution
     */
    public void setIsLatest(Boolean IsLatest) {
        this.IsLatest = IsLatest;
    }

    /**
     * Get 该 execution 在该模型和数据集下可复用的指标
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Attachments 该 execution 在该模型和数据集下可复用的指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvaluationEventAttachment [] getAttachments() {
        return this.Attachments;
    }

    /**
     * Set 该 execution 在该模型和数据集下可复用的指标
注意：此字段可能返回 null，表示取不到有效值。
     * @param Attachments 该 execution 在该模型和数据集下可复用的指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAttachments(EvaluationEventAttachment [] Attachments) {
        this.Attachments = Attachments;
    }

    public ObjectiveEvaluationReuseCandidate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjectiveEvaluationReuseCandidate(ObjectiveEvaluationReuseCandidate source) {
        if (source.MainTaskId != null) {
            this.MainTaskId = new String(source.MainTaskId);
        }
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
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ExecutionSeq != null) {
            this.ExecutionSeq = new Long(source.ExecutionSeq);
        }
        if (source.IsLatest != null) {
            this.IsLatest = new Boolean(source.IsLatest);
        }
        if (source.Attachments != null) {
            this.Attachments = new EvaluationEventAttachment[source.Attachments.length];
            for (int i = 0; i < source.Attachments.length; i++) {
                this.Attachments[i] = new EvaluationEventAttachment(source.Attachments[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "DatasetName", this.DatasetName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "Attachments.", this.Attachments);

    }
}

