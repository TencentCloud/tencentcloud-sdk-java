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

public class DescribeEvaluationComparisonModelListResponse extends AbstractModel {

    /**
    * 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响
    */
    @SerializedName("Statistics")
    @Expose
    private EvaluationTaskStatistics Statistics;

    /**
    * 筛选后去重的模型身份总数
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 模型列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Models")
    @Expose
    private EvaluationComparisonModelSummary [] Models;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响 
     * @return Statistics 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响
     */
    public EvaluationTaskStatistics getStatistics() {
        return this.Statistics;
    }

    /**
     * Set 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响
     * @param Statistics 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响
     */
    public void setStatistics(EvaluationTaskStatistics Statistics) {
        this.Statistics = Statistics;
    }

    /**
     * Get 筛选后去重的模型身份总数 
     * @return TotalCount 筛选后去重的模型身份总数
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 筛选后去重的模型身份总数
     * @param TotalCount 筛选后去重的模型身份总数
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 模型列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvaluationComparisonModelSummary [] getModels() {
        return this.Models;
    }

    /**
     * Set 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModels(EvaluationComparisonModelSummary [] Models) {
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

    public DescribeEvaluationComparisonModelListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationComparisonModelListResponse(DescribeEvaluationComparisonModelListResponse source) {
        if (source.Statistics != null) {
            this.Statistics = new EvaluationTaskStatistics(source.Statistics);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.Models != null) {
            this.Models = new EvaluationComparisonModelSummary[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new EvaluationComparisonModelSummary(source.Models[i]);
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
        this.setParamObj(map, prefix + "Statistics.", this.Statistics);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

