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

public class ComparisonTaskSelection extends AbstractModel {

    /**
    * 执行记录ID
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 必须原样使用 Context 为当前 TaskId 返回的值，不能由前端计算或跨 execution 复用 从 0 开始，与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * 该模型要查询的评测项与指标范围
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSetSelections")
    @Expose
    private ComparisonEvaluationSetSelection [] EvaluationSetSelections;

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
     * Get 必须原样使用 Context 为当前 TaskId 返回的值，不能由前端计算或跨 execution 复用 从 0 开始，与其它接口响应中从 1 开始的 ModelIndex 不是同一口径 
     * @return ModelIndex 必须原样使用 Context 为当前 TaskId 返回的值，不能由前端计算或跨 execution 复用 从 0 开始，与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 必须原样使用 Context 为当前 TaskId 返回的值，不能由前端计算或跨 execution 复用 从 0 开始，与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     * @param ModelIndex 必须原样使用 Context 为当前 TaskId 返回的值，不能由前端计算或跨 execution 复用 从 0 开始，与其它接口响应中从 1 开始的 ModelIndex 不是同一口径
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    /**
     * Get 该模型要查询的评测项与指标范围
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSetSelections 该模型要查询的评测项与指标范围
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonEvaluationSetSelection [] getEvaluationSetSelections() {
        return this.EvaluationSetSelections;
    }

    /**
     * Set 该模型要查询的评测项与指标范围
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSetSelections 该模型要查询的评测项与指标范围
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSetSelections(ComparisonEvaluationSetSelection [] EvaluationSetSelections) {
        this.EvaluationSetSelections = EvaluationSetSelections;
    }

    public ComparisonTaskSelection() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonTaskSelection(ComparisonTaskSelection source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
        if (source.EvaluationSetSelections != null) {
            this.EvaluationSetSelections = new ComparisonEvaluationSetSelection[source.EvaluationSetSelections.length];
            for (int i = 0; i < source.EvaluationSetSelections.length; i++) {
                this.EvaluationSetSelections[i] = new ComparisonEvaluationSetSelection(source.EvaluationSetSelections[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);
        this.setParamArrayObj(map, prefix + "EvaluationSetSelections.", this.EvaluationSetSelections);

    }
}

