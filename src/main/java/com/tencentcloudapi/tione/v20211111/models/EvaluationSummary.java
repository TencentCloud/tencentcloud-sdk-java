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

public class EvaluationSummary extends AbstractModel {

    /**
    * 任务id
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 评测类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationType")
    @Expose
    private String EvaluationType;

    /**
    * 创建时间
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 客观评测指标
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ObjectiveMetrics")
    @Expose
    private ObjectiveMetric [] ObjectiveMetrics;

    /**
    * 主观评测指标
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubjectiveMetrics")
    @Expose
    private SubjectiveMetric [] SubjectiveMetrics;

    /**
    * 评测名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
     * Get 任务id
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId 任务id
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 任务id
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId 任务id
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 评测类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationType 评测类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEvaluationType() {
        return this.EvaluationType;
    }

    /**
     * Set 评测类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationType 评测类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationType(String EvaluationType) {
        this.EvaluationType = EvaluationType;
    }

    /**
     * Get 创建时间
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 客观评测指标
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ObjectiveMetrics 客观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ObjectiveMetric [] getObjectiveMetrics() {
        return this.ObjectiveMetrics;
    }

    /**
     * Set 客观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     * @param ObjectiveMetrics 客观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setObjectiveMetrics(ObjectiveMetric [] ObjectiveMetrics) {
        this.ObjectiveMetrics = ObjectiveMetrics;
    }

    /**
     * Get 主观评测指标
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubjectiveMetrics 主观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SubjectiveMetric [] getSubjectiveMetrics() {
        return this.SubjectiveMetrics;
    }

    /**
     * Set 主观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubjectiveMetrics 主观评测指标
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubjectiveMetrics(SubjectiveMetric [] SubjectiveMetrics) {
        this.SubjectiveMetrics = SubjectiveMetrics;
    }

    /**
     * Get 评测名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskName 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskName 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    public EvaluationSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationSummary(EvaluationSummary source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.EvaluationType != null) {
            this.EvaluationType = new String(source.EvaluationType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ObjectiveMetrics != null) {
            this.ObjectiveMetrics = new ObjectiveMetric[source.ObjectiveMetrics.length];
            for (int i = 0; i < source.ObjectiveMetrics.length; i++) {
                this.ObjectiveMetrics[i] = new ObjectiveMetric(source.ObjectiveMetrics[i]);
            }
        }
        if (source.SubjectiveMetrics != null) {
            this.SubjectiveMetrics = new SubjectiveMetric[source.SubjectiveMetrics.length];
            for (int i = 0; i < source.SubjectiveMetrics.length; i++) {
                this.SubjectiveMetrics[i] = new SubjectiveMetric(source.SubjectiveMetrics[i]);
            }
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "EvaluationType", this.EvaluationType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArrayObj(map, prefix + "ObjectiveMetrics.", this.ObjectiveMetrics);
        this.setParamArrayObj(map, prefix + "SubjectiveMetrics.", this.SubjectiveMetrics);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);

    }
}

