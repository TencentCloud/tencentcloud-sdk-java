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

public class ComparisonCurrentTaskSelection extends AbstractModel {

    /**
    * 模型身份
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
    * 评测模板ID，与模型身份、评测类别共同定位一个对比分组
    */
    @SerializedName("EvaluationTemplateId")
    @Expose
    private String EvaluationTemplateId;

    /**
    * 该分组使用的执行记录ID；必须落在该分组的候选执行记录里，否则报参数错误
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 必须使用 Context 为当前 TaskId 返回的值，从 0 开始
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
     * Get 模型身份 
     * @return Model 模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 模型身份
     * @param Model 模型身份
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
     * Get 评测模板ID，与模型身份、评测类别共同定位一个对比分组 
     * @return EvaluationTemplateId 评测模板ID，与模型身份、评测类别共同定位一个对比分组
     */
    public String getEvaluationTemplateId() {
        return this.EvaluationTemplateId;
    }

    /**
     * Set 评测模板ID，与模型身份、评测类别共同定位一个对比分组
     * @param EvaluationTemplateId 评测模板ID，与模型身份、评测类别共同定位一个对比分组
     */
    public void setEvaluationTemplateId(String EvaluationTemplateId) {
        this.EvaluationTemplateId = EvaluationTemplateId;
    }

    /**
     * Get 该分组使用的执行记录ID；必须落在该分组的候选执行记录里，否则报参数错误 
     * @return TaskId 该分组使用的执行记录ID；必须落在该分组的候选执行记录里，否则报参数错误
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 该分组使用的执行记录ID；必须落在该分组的候选执行记录里，否则报参数错误
     * @param TaskId 该分组使用的执行记录ID；必须落在该分组的候选执行记录里，否则报参数错误
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 必须使用 Context 为当前 TaskId 返回的值，从 0 开始 
     * @return ModelIndex 必须使用 Context 为当前 TaskId 返回的值，从 0 开始
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 必须使用 Context 为当前 TaskId 返回的值，从 0 开始
     * @param ModelIndex 必须使用 Context 为当前 TaskId 返回的值，从 0 开始
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    public ComparisonCurrentTaskSelection() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonCurrentTaskSelection(ComparisonCurrentTaskSelection source) {
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.EvaluationTemplateId != null) {
            this.EvaluationTemplateId = new String(source.EvaluationTemplateId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamSimple(map, prefix + "EvaluationTemplateId", this.EvaluationTemplateId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);

    }
}

