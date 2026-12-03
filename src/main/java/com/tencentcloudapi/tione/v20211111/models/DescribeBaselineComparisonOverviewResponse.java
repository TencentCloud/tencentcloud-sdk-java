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

public class DescribeBaselineComparisonOverviewResponse extends AbstractModel {

    /**
    * 去重后的模型身份数
    */
    @SerializedName("ModelCount")
    @Expose
    private Long ModelCount;

    /**
    * 可对比基线数
    */
    @SerializedName("BaselineCount")
    @Expose
    private Long BaselineCount;

    /**
    * 去重后的评测集键数
    */
    @SerializedName("EvaluationSetCount")
    @Expose
    private Long EvaluationSetCount;

    /**
    * 去重后的评测集键加指标名组合数，同名指标分属不同评测集时分别计数
    */
    @SerializedName("MetricCount")
    @Expose
    private Long MetricCount;

    /**
    * 按模型身份聚合的基线摘要，按模型名称、供应商、版本、卡型升序
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Models")
    @Expose
    private BaselineComparisonModelSummary [] Models;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 去重后的模型身份数 
     * @return ModelCount 去重后的模型身份数
     */
    public Long getModelCount() {
        return this.ModelCount;
    }

    /**
     * Set 去重后的模型身份数
     * @param ModelCount 去重后的模型身份数
     */
    public void setModelCount(Long ModelCount) {
        this.ModelCount = ModelCount;
    }

    /**
     * Get 可对比基线数 
     * @return BaselineCount 可对比基线数
     */
    public Long getBaselineCount() {
        return this.BaselineCount;
    }

    /**
     * Set 可对比基线数
     * @param BaselineCount 可对比基线数
     */
    public void setBaselineCount(Long BaselineCount) {
        this.BaselineCount = BaselineCount;
    }

    /**
     * Get 去重后的评测集键数 
     * @return EvaluationSetCount 去重后的评测集键数
     */
    public Long getEvaluationSetCount() {
        return this.EvaluationSetCount;
    }

    /**
     * Set 去重后的评测集键数
     * @param EvaluationSetCount 去重后的评测集键数
     */
    public void setEvaluationSetCount(Long EvaluationSetCount) {
        this.EvaluationSetCount = EvaluationSetCount;
    }

    /**
     * Get 去重后的评测集键加指标名组合数，同名指标分属不同评测集时分别计数 
     * @return MetricCount 去重后的评测集键加指标名组合数，同名指标分属不同评测集时分别计数
     */
    public Long getMetricCount() {
        return this.MetricCount;
    }

    /**
     * Set 去重后的评测集键加指标名组合数，同名指标分属不同评测集时分别计数
     * @param MetricCount 去重后的评测集键加指标名组合数，同名指标分属不同评测集时分别计数
     */
    public void setMetricCount(Long MetricCount) {
        this.MetricCount = MetricCount;
    }

    /**
     * Get 按模型身份聚合的基线摘要，按模型名称、供应商、版本、卡型升序
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models 按模型身份聚合的基线摘要，按模型名称、供应商、版本、卡型升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BaselineComparisonModelSummary [] getModels() {
        return this.Models;
    }

    /**
     * Set 按模型身份聚合的基线摘要，按模型名称、供应商、版本、卡型升序
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models 按模型身份聚合的基线摘要，按模型名称、供应商、版本、卡型升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModels(BaselineComparisonModelSummary [] Models) {
        this.Models = Models;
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

    public DescribeBaselineComparisonOverviewResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBaselineComparisonOverviewResponse(DescribeBaselineComparisonOverviewResponse source) {
        if (source.ModelCount != null) {
            this.ModelCount = new Long(source.ModelCount);
        }
        if (source.BaselineCount != null) {
            this.BaselineCount = new Long(source.BaselineCount);
        }
        if (source.EvaluationSetCount != null) {
            this.EvaluationSetCount = new Long(source.EvaluationSetCount);
        }
        if (source.MetricCount != null) {
            this.MetricCount = new Long(source.MetricCount);
        }
        if (source.Models != null) {
            this.Models = new BaselineComparisonModelSummary[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new BaselineComparisonModelSummary(source.Models[i]);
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
        this.setParamSimple(map, prefix + "ModelCount", this.ModelCount);
        this.setParamSimple(map, prefix + "BaselineCount", this.BaselineCount);
        this.setParamSimple(map, prefix + "EvaluationSetCount", this.EvaluationSetCount);
        this.setParamSimple(map, prefix + "MetricCount", this.MetricCount);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

