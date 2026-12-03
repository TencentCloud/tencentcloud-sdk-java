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

public class ComparisonTaskResult extends AbstractModel {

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
    * 该执行记录中的模型下标，从 0 开始，与请求原样对应
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
    * 该下标对应的模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 按评测项组织的指标结果
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSetResults")
    @Expose
    private ComparisonEvaluationSetResult [] EvaluationSetResults;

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
     * Get 该执行记录中的模型下标，从 0 开始，与请求原样对应 
     * @return ModelIndex 该执行记录中的模型下标，从 0 开始，与请求原样对应
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 该执行记录中的模型下标，从 0 开始，与请求原样对应
     * @param ModelIndex 该执行记录中的模型下标，从 0 开始，与请求原样对应
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    /**
     * Get 该下标对应的模型身份 
     * @return Model 该下标对应的模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 该下标对应的模型身份
     * @param Model 该下标对应的模型身份
     */
    public void setModel(ComparisonModelIdentity Model) {
        this.Model = Model;
    }

    /**
     * Get 按评测项组织的指标结果
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSetResults 按评测项组织的指标结果
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonEvaluationSetResult [] getEvaluationSetResults() {
        return this.EvaluationSetResults;
    }

    /**
     * Set 按评测项组织的指标结果
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSetResults 按评测项组织的指标结果
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSetResults(ComparisonEvaluationSetResult [] EvaluationSetResults) {
        this.EvaluationSetResults = EvaluationSetResults;
    }

    public ComparisonTaskResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonTaskResult(ComparisonTaskResult source) {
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
        if (source.EvaluationSetResults != null) {
            this.EvaluationSetResults = new ComparisonEvaluationSetResult[source.EvaluationSetResults.length];
            for (int i = 0; i < source.EvaluationSetResults.length; i++) {
                this.EvaluationSetResults[i] = new ComparisonEvaluationSetResult(source.EvaluationSetResults[i]);
            }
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
        this.setParamArrayObj(map, prefix + "EvaluationSetResults.", this.EvaluationSetResults);

    }
}

