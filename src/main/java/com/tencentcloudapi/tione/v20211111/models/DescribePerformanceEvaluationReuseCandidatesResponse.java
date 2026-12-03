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

public class DescribePerformanceEvaluationReuseCandidatesResponse extends AbstractModel {

    /**
    * 命中的逻辑任务总数（MainTaskId 去重后）
    */
    @SerializedName("TotalTaskCount")
    @Expose
    private Long TotalTaskCount;

    /**
    * 按压测配置名称聚合的逻辑任务数量（字段名沿用通用结构）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CountsByDataset")
    @Expose
    private EvaluationCountByDataset [] CountsByDataset;

    /**
    * 当前页的 execution 候选，供用户选择具体 execution 复用
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Candidates")
    @Expose
    private PerformanceEvaluationReuseCandidate [] Candidates;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 命中的逻辑任务总数（MainTaskId 去重后） 
     * @return TotalTaskCount 命中的逻辑任务总数（MainTaskId 去重后）
     */
    public Long getTotalTaskCount() {
        return this.TotalTaskCount;
    }

    /**
     * Set 命中的逻辑任务总数（MainTaskId 去重后）
     * @param TotalTaskCount 命中的逻辑任务总数（MainTaskId 去重后）
     */
    public void setTotalTaskCount(Long TotalTaskCount) {
        this.TotalTaskCount = TotalTaskCount;
    }

    /**
     * Get 按压测配置名称聚合的逻辑任务数量（字段名沿用通用结构）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CountsByDataset 按压测配置名称聚合的逻辑任务数量（字段名沿用通用结构）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvaluationCountByDataset [] getCountsByDataset() {
        return this.CountsByDataset;
    }

    /**
     * Set 按压测配置名称聚合的逻辑任务数量（字段名沿用通用结构）
注意：此字段可能返回 null，表示取不到有效值。
     * @param CountsByDataset 按压测配置名称聚合的逻辑任务数量（字段名沿用通用结构）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCountsByDataset(EvaluationCountByDataset [] CountsByDataset) {
        this.CountsByDataset = CountsByDataset;
    }

    /**
     * Get 当前页的 execution 候选，供用户选择具体 execution 复用
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Candidates 当前页的 execution 候选，供用户选择具体 execution 复用
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PerformanceEvaluationReuseCandidate [] getCandidates() {
        return this.Candidates;
    }

    /**
     * Set 当前页的 execution 候选，供用户选择具体 execution 复用
注意：此字段可能返回 null，表示取不到有效值。
     * @param Candidates 当前页的 execution 候选，供用户选择具体 execution 复用
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCandidates(PerformanceEvaluationReuseCandidate [] Candidates) {
        this.Candidates = Candidates;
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

    public DescribePerformanceEvaluationReuseCandidatesResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribePerformanceEvaluationReuseCandidatesResponse(DescribePerformanceEvaluationReuseCandidatesResponse source) {
        if (source.TotalTaskCount != null) {
            this.TotalTaskCount = new Long(source.TotalTaskCount);
        }
        if (source.CountsByDataset != null) {
            this.CountsByDataset = new EvaluationCountByDataset[source.CountsByDataset.length];
            for (int i = 0; i < source.CountsByDataset.length; i++) {
                this.CountsByDataset[i] = new EvaluationCountByDataset(source.CountsByDataset[i]);
            }
        }
        if (source.Candidates != null) {
            this.Candidates = new PerformanceEvaluationReuseCandidate[source.Candidates.length];
            for (int i = 0; i < source.Candidates.length; i++) {
                this.Candidates[i] = new PerformanceEvaluationReuseCandidate(source.Candidates[i]);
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
        this.setParamSimple(map, prefix + "TotalTaskCount", this.TotalTaskCount);
        this.setParamArrayObj(map, prefix + "CountsByDataset.", this.CountsByDataset);
        this.setParamArrayObj(map, prefix + "Candidates.", this.Candidates);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

