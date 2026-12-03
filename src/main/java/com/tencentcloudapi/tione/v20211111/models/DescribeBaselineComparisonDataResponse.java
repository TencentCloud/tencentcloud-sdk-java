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

public class DescribeBaselineComparisonDataResponse extends AbstractModel {

    /**
    * 按评测类型分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测集置顶
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSets")
    @Expose
    private BaselineComparisonEvaluationSetOption [] EvaluationSets;

    /**
    * 全部已选基线在上述评测集和指标上的原始值 雷达图、柱状图、基准模型差值和效果聚合指标由前端计算，后端不保存选择
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetricPoints")
    @Expose
    private ComparisonMetricPoint [] MetricPoints;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 按评测类型分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测集置顶
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSets 按评测类型分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测集置顶
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BaselineComparisonEvaluationSetOption [] getEvaluationSets() {
        return this.EvaluationSets;
    }

    /**
     * Set 按评测类型分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测集置顶
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSets 按评测类型分组返回，QUALITY 在前、EFFICIENCY 在后，组内共同评测集置顶
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSets(BaselineComparisonEvaluationSetOption [] EvaluationSets) {
        this.EvaluationSets = EvaluationSets;
    }

    /**
     * Get 全部已选基线在上述评测集和指标上的原始值 雷达图、柱状图、基准模型差值和效果聚合指标由前端计算，后端不保存选择
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetricPoints 全部已选基线在上述评测集和指标上的原始值 雷达图、柱状图、基准模型差值和效果聚合指标由前端计算，后端不保存选择
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonMetricPoint [] getMetricPoints() {
        return this.MetricPoints;
    }

    /**
     * Set 全部已选基线在上述评测集和指标上的原始值 雷达图、柱状图、基准模型差值和效果聚合指标由前端计算，后端不保存选择
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetricPoints 全部已选基线在上述评测集和指标上的原始值 雷达图、柱状图、基准模型差值和效果聚合指标由前端计算，后端不保存选择
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetricPoints(ComparisonMetricPoint [] MetricPoints) {
        this.MetricPoints = MetricPoints;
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

    public DescribeBaselineComparisonDataResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBaselineComparisonDataResponse(DescribeBaselineComparisonDataResponse source) {
        if (source.EvaluationSets != null) {
            this.EvaluationSets = new BaselineComparisonEvaluationSetOption[source.EvaluationSets.length];
            for (int i = 0; i < source.EvaluationSets.length; i++) {
                this.EvaluationSets[i] = new BaselineComparisonEvaluationSetOption(source.EvaluationSets[i]);
            }
        }
        if (source.MetricPoints != null) {
            this.MetricPoints = new ComparisonMetricPoint[source.MetricPoints.length];
            for (int i = 0; i < source.MetricPoints.length; i++) {
                this.MetricPoints[i] = new ComparisonMetricPoint(source.MetricPoints[i]);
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
        this.setParamArrayObj(map, prefix + "EvaluationSets.", this.EvaluationSets);
        this.setParamArrayObj(map, prefix + "MetricPoints.", this.MetricPoints);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

