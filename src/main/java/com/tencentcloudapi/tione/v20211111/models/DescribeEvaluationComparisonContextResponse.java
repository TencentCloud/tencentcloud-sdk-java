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

public class DescribeEvaluationComparisonContextResponse extends AbstractModel {

    /**
    * 各模型身份关联的评测模板清单
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelTemplates")
    @Expose
    private ComparisonModelTemplates [] ModelTemplates;

    /**
    * 按模型身份、评测类别和评测模板划分的对比分组
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskGroups")
    @Expose
    private ComparisonTaskGroup [] TaskGroups;

    /**
    * 评测项选项，只针对各分组的 CurrentTask 计算 按评测类别分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测项置顶
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSets")
    @Expose
    private ComparisonEvaluationSetOption [] EvaluationSets;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 各模型身份关联的评测模板清单
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelTemplates 各模型身份关联的评测模板清单
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonModelTemplates [] getModelTemplates() {
        return this.ModelTemplates;
    }

    /**
     * Set 各模型身份关联的评测模板清单
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelTemplates 各模型身份关联的评测模板清单
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelTemplates(ComparisonModelTemplates [] ModelTemplates) {
        this.ModelTemplates = ModelTemplates;
    }

    /**
     * Get 按模型身份、评测类别和评测模板划分的对比分组
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskGroups 按模型身份、评测类别和评测模板划分的对比分组
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonTaskGroup [] getTaskGroups() {
        return this.TaskGroups;
    }

    /**
     * Set 按模型身份、评测类别和评测模板划分的对比分组
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskGroups 按模型身份、评测类别和评测模板划分的对比分组
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskGroups(ComparisonTaskGroup [] TaskGroups) {
        this.TaskGroups = TaskGroups;
    }

    /**
     * Get 评测项选项，只针对各分组的 CurrentTask 计算 按评测类别分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测项置顶
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSets 评测项选项，只针对各分组的 CurrentTask 计算 按评测类别分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测项置顶
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonEvaluationSetOption [] getEvaluationSets() {
        return this.EvaluationSets;
    }

    /**
     * Set 评测项选项，只针对各分组的 CurrentTask 计算 按评测类别分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测项置顶
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSets 评测项选项，只针对各分组的 CurrentTask 计算 按评测类别分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测项置顶
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSets(ComparisonEvaluationSetOption [] EvaluationSets) {
        this.EvaluationSets = EvaluationSets;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeEvaluationComparisonContextResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationComparisonContextResponse(DescribeEvaluationComparisonContextResponse source) {
        if (source.ModelTemplates != null) {
            this.ModelTemplates = new ComparisonModelTemplates[source.ModelTemplates.length];
            for (int i = 0; i < source.ModelTemplates.length; i++) {
                this.ModelTemplates[i] = new ComparisonModelTemplates(source.ModelTemplates[i]);
            }
        }
        if (source.TaskGroups != null) {
            this.TaskGroups = new ComparisonTaskGroup[source.TaskGroups.length];
            for (int i = 0; i < source.TaskGroups.length; i++) {
                this.TaskGroups[i] = new ComparisonTaskGroup(source.TaskGroups[i]);
            }
        }
        if (source.EvaluationSets != null) {
            this.EvaluationSets = new ComparisonEvaluationSetOption[source.EvaluationSets.length];
            for (int i = 0; i < source.EvaluationSets.length; i++) {
                this.EvaluationSets[i] = new ComparisonEvaluationSetOption(source.EvaluationSets[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ModelTemplates.", this.ModelTemplates);
        this.setParamArrayObj(map, prefix + "TaskGroups.", this.TaskGroups);
        this.setParamArrayObj(map, prefix + "EvaluationSets.", this.EvaluationSets);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

