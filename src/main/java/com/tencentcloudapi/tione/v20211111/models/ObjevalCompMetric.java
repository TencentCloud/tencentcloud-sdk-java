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

public class ObjevalCompMetric extends AbstractModel {

    /**
    * 当前数据是哪个任务评出来的（ID）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 当前数据是哪个任务评出来的（任务名）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * 当前数据是任务的哪个模型评出来的：行名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Model")
    @Expose
    private EvalModel Model;

    /**
    * 当前数据是任务的哪个开源数据集评出来的：列名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSuite")
    @Expose
    private String EvaluationSuite;

    /**
    * 当前数据的值
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
     * Get 当前数据是哪个任务评出来的（ID）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId 当前数据是哪个任务评出来的（ID）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 当前数据是哪个任务评出来的（ID）
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId 当前数据是哪个任务评出来的（ID）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 当前数据是哪个任务评出来的（任务名）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskName 当前数据是哪个任务评出来的（任务名）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set 当前数据是哪个任务评出来的（任务名）
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskName 当前数据是哪个任务评出来的（任务名）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get 当前数据是任务的哪个模型评出来的：行名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Model 当前数据是任务的哪个模型评出来的：行名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel getModel() {
        return this.Model;
    }

    /**
     * Set 当前数据是任务的哪个模型评出来的：行名
注意：此字段可能返回 null，表示取不到有效值。
     * @param Model 当前数据是任务的哪个模型评出来的：行名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModel(EvalModel Model) {
        this.Model = Model;
    }

    /**
     * Get 当前数据是任务的哪个开源数据集评出来的：列名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSuite 当前数据是任务的哪个开源数据集评出来的：列名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEvaluationSuite() {
        return this.EvaluationSuite;
    }

    /**
     * Set 当前数据是任务的哪个开源数据集评出来的：列名
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSuite 当前数据是任务的哪个开源数据集评出来的：列名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSuite(String EvaluationSuite) {
        this.EvaluationSuite = EvaluationSuite;
    }

    /**
     * Get 当前数据的值
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Value 当前数据的值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set 当前数据的值
注意：此字段可能返回 null，表示取不到有效值。
     * @param Value 当前数据的值
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    public ObjevalCompMetric() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjevalCompMetric(ObjevalCompMetric source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.Model != null) {
            this.Model = new EvalModel(source.Model);
        }
        if (source.EvaluationSuite != null) {
            this.EvaluationSuite = new String(source.EvaluationSuite);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "EvaluationSuite", this.EvaluationSuite);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

