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

public class DescribeObjectiveEvaluationsResponse extends AbstractModel {

    /**
    * 总数
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 评测列表
    */
    @SerializedName("Evaluations")
    @Expose
    private ObjectiveEvaluation [] Evaluations;

    /**
    * 权限范围内的顶部逻辑任务统计，不受当前列表筛选和分页影响
    */
    @SerializedName("Statistics")
    @Expose
    private EvaluationTaskStatistics Statistics;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 总数 
     * @return TotalCount 总数
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 总数
     * @param TotalCount 总数
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 评测列表 
     * @return Evaluations 评测列表
     */
    public ObjectiveEvaluation [] getEvaluations() {
        return this.Evaluations;
    }

    /**
     * Set 评测列表
     * @param Evaluations 评测列表
     */
    public void setEvaluations(ObjectiveEvaluation [] Evaluations) {
        this.Evaluations = Evaluations;
    }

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

    public DescribeObjectiveEvaluationsResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeObjectiveEvaluationsResponse(DescribeObjectiveEvaluationsResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.Evaluations != null) {
            this.Evaluations = new ObjectiveEvaluation[source.Evaluations.length];
            for (int i = 0; i < source.Evaluations.length; i++) {
                this.Evaluations[i] = new ObjectiveEvaluation(source.Evaluations[i]);
            }
        }
        if (source.Statistics != null) {
            this.Statistics = new EvaluationTaskStatistics(source.Statistics);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "Evaluations.", this.Evaluations);
        this.setParamObj(map, prefix + "Statistics.", this.Statistics);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

