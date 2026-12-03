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

public class ComparisonTaskOption extends AbstractModel {

    /**
    * 执行记录ID
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 该执行记录所属的逻辑任务ID
    */
    @SerializedName("MainTaskId")
    @Expose
    private String MainTaskId;

    /**
    * 是该 TaskId 中的模型下标，从 0 开始 同一模型在不同 execution 中的下标可以不同，前端必须原样回传，不能跨 execution 复用 与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * 该执行记录中这个下标对应的模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 该执行记录使用的评测模板ID
    */
    @SerializedName("EvaluationTemplateId")
    @Expose
    private String EvaluationTemplateId;

    /**
    * 评测模板名称快照，查不到时为空，由前端退回展示模板ID
    */
    @SerializedName("EvaluationTemplateName")
    @Expose
    private String EvaluationTemplateName;

    /**
    * 任务名称
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * 执行记录结束时间
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * 逻辑任务内的执行序号，从 1 开始
    */
    @SerializedName("ExecutionSeq")
    @Expose
    private Long ExecutionSeq;

    /**
     * Get 执行记录ID 
     * @return TaskId 执行记录ID
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 执行记录ID
     * @param TaskId 执行记录ID
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 该执行记录所属的逻辑任务ID 
     * @return MainTaskId 该执行记录所属的逻辑任务ID
     */
    public String getMainTaskId() {
        return this.MainTaskId;
    }

    /**
     * Set 该执行记录所属的逻辑任务ID
     * @param MainTaskId 该执行记录所属的逻辑任务ID
     */
    public void setMainTaskId(String MainTaskId) {
        this.MainTaskId = MainTaskId;
    }

    /**
     * Get 是该 TaskId 中的模型下标，从 0 开始 同一模型在不同 execution 中的下标可以不同，前端必须原样回传，不能跨 execution 复用 与其它接口响应中从 1 开始的 ModelIndex 不是同一口径 
     * @return ModelIndex 是该 TaskId 中的模型下标，从 0 开始 同一模型在不同 execution 中的下标可以不同，前端必须原样回传，不能跨 execution 复用 与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 是该 TaskId 中的模型下标，从 0 开始 同一模型在不同 execution 中的下标可以不同，前端必须原样回传，不能跨 execution 复用 与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     * @param ModelIndex 是该 TaskId 中的模型下标，从 0 开始 同一模型在不同 execution 中的下标可以不同，前端必须原样回传，不能跨 execution 复用 与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    /**
     * Get 该执行记录中这个下标对应的模型身份 
     * @return Model 该执行记录中这个下标对应的模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 该执行记录中这个下标对应的模型身份
     * @param Model 该执行记录中这个下标对应的模型身份
     */
    public void setModel(ComparisonModelIdentity Model) {
        this.Model = Model;
    }

    /**
     * Get 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测 
     * @return Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     * @param Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 该执行记录使用的评测模板ID 
     * @return EvaluationTemplateId 该执行记录使用的评测模板ID
     */
    public String getEvaluationTemplateId() {
        return this.EvaluationTemplateId;
    }

    /**
     * Set 该执行记录使用的评测模板ID
     * @param EvaluationTemplateId 该执行记录使用的评测模板ID
     */
    public void setEvaluationTemplateId(String EvaluationTemplateId) {
        this.EvaluationTemplateId = EvaluationTemplateId;
    }

    /**
     * Get 评测模板名称快照，查不到时为空，由前端退回展示模板ID 
     * @return EvaluationTemplateName 评测模板名称快照，查不到时为空，由前端退回展示模板ID
     */
    public String getEvaluationTemplateName() {
        return this.EvaluationTemplateName;
    }

    /**
     * Set 评测模板名称快照，查不到时为空，由前端退回展示模板ID
     * @param EvaluationTemplateName 评测模板名称快照，查不到时为空，由前端退回展示模板ID
     */
    public void setEvaluationTemplateName(String EvaluationTemplateName) {
        this.EvaluationTemplateName = EvaluationTemplateName;
    }

    /**
     * Get 任务名称 
     * @return TaskName 任务名称
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set 任务名称
     * @param TaskName 任务名称
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get 执行记录结束时间 
     * @return EndTime 执行记录结束时间
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set 执行记录结束时间
     * @param EndTime 执行记录结束时间
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get 逻辑任务内的执行序号，从 1 开始 
     * @return ExecutionSeq 逻辑任务内的执行序号，从 1 开始
     */
    public Long getExecutionSeq() {
        return this.ExecutionSeq;
    }

    /**
     * Set 逻辑任务内的执行序号，从 1 开始
     * @param ExecutionSeq 逻辑任务内的执行序号，从 1 开始
     */
    public void setExecutionSeq(Long ExecutionSeq) {
        this.ExecutionSeq = ExecutionSeq;
    }

    public ComparisonTaskOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonTaskOption(ComparisonTaskOption source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.MainTaskId != null) {
            this.MainTaskId = new String(source.MainTaskId);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.EvaluationTemplateId != null) {
            this.EvaluationTemplateId = new String(source.EvaluationTemplateId);
        }
        if (source.EvaluationTemplateName != null) {
            this.EvaluationTemplateName = new String(source.EvaluationTemplateName);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ExecutionSeq != null) {
            this.ExecutionSeq = new Long(source.ExecutionSeq);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamSimple(map, prefix + "EvaluationTemplateId", this.EvaluationTemplateId);
        this.setParamSimple(map, prefix + "EvaluationTemplateName", this.EvaluationTemplateName);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);

    }
}

