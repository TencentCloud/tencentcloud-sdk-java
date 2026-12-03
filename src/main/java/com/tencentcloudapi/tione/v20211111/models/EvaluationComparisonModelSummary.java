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

public class EvaluationComparisonModelSummary extends AbstractModel {

    /**
    * 模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 该模型身份出现过的评测类别，去重
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Categories")
    @Expose
    private String [] Categories;

    /**
    * 按 MainTaskId 去重后的逻辑任务数
    */
    @SerializedName("TaskCount")
    @Expose
    private Long TaskCount;

    /**
    * latest execution 状态为 COMPLETED 的逻辑任务数
    */
    @SerializedName("CompletedTaskCount")
    @Expose
    private Long CompletedTaskCount;

    /**
    * 该模型身份下已完成执行记录的最近结束时间
    */
    @SerializedName("LatestEvaluationTime")
    @Expose
    private String LatestEvaluationTime;

    /**
    * 该模型身份关联过的评测模板，按评测类别加模板ID去重，名称取最近一次快照
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Templates")
    @Expose
    private ComparisonTemplateBrief [] Templates;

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
     * Get 该模型身份出现过的评测类别，去重
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Categories 该模型身份出现过的评测类别，去重
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getCategories() {
        return this.Categories;
    }

    /**
     * Set 该模型身份出现过的评测类别，去重
注意：此字段可能返回 null，表示取不到有效值。
     * @param Categories 该模型身份出现过的评测类别，去重
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCategories(String [] Categories) {
        this.Categories = Categories;
    }

    /**
     * Get 按 MainTaskId 去重后的逻辑任务数 
     * @return TaskCount 按 MainTaskId 去重后的逻辑任务数
     */
    public Long getTaskCount() {
        return this.TaskCount;
    }

    /**
     * Set 按 MainTaskId 去重后的逻辑任务数
     * @param TaskCount 按 MainTaskId 去重后的逻辑任务数
     */
    public void setTaskCount(Long TaskCount) {
        this.TaskCount = TaskCount;
    }

    /**
     * Get latest execution 状态为 COMPLETED 的逻辑任务数 
     * @return CompletedTaskCount latest execution 状态为 COMPLETED 的逻辑任务数
     */
    public Long getCompletedTaskCount() {
        return this.CompletedTaskCount;
    }

    /**
     * Set latest execution 状态为 COMPLETED 的逻辑任务数
     * @param CompletedTaskCount latest execution 状态为 COMPLETED 的逻辑任务数
     */
    public void setCompletedTaskCount(Long CompletedTaskCount) {
        this.CompletedTaskCount = CompletedTaskCount;
    }

    /**
     * Get 该模型身份下已完成执行记录的最近结束时间 
     * @return LatestEvaluationTime 该模型身份下已完成执行记录的最近结束时间
     */
    public String getLatestEvaluationTime() {
        return this.LatestEvaluationTime;
    }

    /**
     * Set 该模型身份下已完成执行记录的最近结束时间
     * @param LatestEvaluationTime 该模型身份下已完成执行记录的最近结束时间
     */
    public void setLatestEvaluationTime(String LatestEvaluationTime) {
        this.LatestEvaluationTime = LatestEvaluationTime;
    }

    /**
     * Get 该模型身份关联过的评测模板，按评测类别加模板ID去重，名称取最近一次快照
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Templates 该模型身份关联过的评测模板，按评测类别加模板ID去重，名称取最近一次快照
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonTemplateBrief [] getTemplates() {
        return this.Templates;
    }

    /**
     * Set 该模型身份关联过的评测模板，按评测类别加模板ID去重，名称取最近一次快照
注意：此字段可能返回 null，表示取不到有效值。
     * @param Templates 该模型身份关联过的评测模板，按评测类别加模板ID去重，名称取最近一次快照
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTemplates(ComparisonTemplateBrief [] Templates) {
        this.Templates = Templates;
    }

    public EvaluationComparisonModelSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationComparisonModelSummary(EvaluationComparisonModelSummary source) {
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.Categories != null) {
            this.Categories = new String[source.Categories.length];
            for (int i = 0; i < source.Categories.length; i++) {
                this.Categories[i] = new String(source.Categories[i]);
            }
        }
        if (source.TaskCount != null) {
            this.TaskCount = new Long(source.TaskCount);
        }
        if (source.CompletedTaskCount != null) {
            this.CompletedTaskCount = new Long(source.CompletedTaskCount);
        }
        if (source.LatestEvaluationTime != null) {
            this.LatestEvaluationTime = new String(source.LatestEvaluationTime);
        }
        if (source.Templates != null) {
            this.Templates = new ComparisonTemplateBrief[source.Templates.length];
            for (int i = 0; i < source.Templates.length; i++) {
                this.Templates[i] = new ComparisonTemplateBrief(source.Templates[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArraySimple(map, prefix + "Categories.", this.Categories);
        this.setParamSimple(map, prefix + "TaskCount", this.TaskCount);
        this.setParamSimple(map, prefix + "CompletedTaskCount", this.CompletedTaskCount);
        this.setParamSimple(map, prefix + "LatestEvaluationTime", this.LatestEvaluationTime);
        this.setParamArrayObj(map, prefix + "Templates.", this.Templates);

    }
}

