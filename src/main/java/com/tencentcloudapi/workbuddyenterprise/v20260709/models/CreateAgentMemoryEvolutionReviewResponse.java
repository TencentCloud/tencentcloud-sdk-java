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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAgentMemoryEvolutionReviewResponse extends AbstractModel {

    /**
    * 进化记录 ID
    */
    @SerializedName("EvolutionId")
    @Expose
    private String EvolutionId;

    /**
    * 审批 ID
    */
    @SerializedName("ReviewId")
    @Expose
    private String ReviewId;

    /**
    * 审批状态：受理时恒为 SUBMITTING（整轮驳回也一样，后台首次跟踪后变为 REJECTED）；命中 ClientToken 时是首次审批当前的状态，可能已是终态
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 发布的变更数，取自 kinfra 审批响应；响应没拿到时用最近一次拉全后的计数
    */
    @SerializedName("AcceptedChangeCount")
    @Expose
    private Long AcceptedChangeCount;

    /**
    * 未发布（被单条驳回）的变更数
    */
    @SerializedName("RejectedChangeCount")
    @Expose
    private Long RejectedChangeCount;

    /**
    * 审批人
    */
    @SerializedName("Reviewer")
    @Expose
    private MemberRef Reviewer;

    /**
    * 审批时间（RFC3339，UTC）
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 进化记录 ID 
     * @return EvolutionId 进化记录 ID
     */
    public String getEvolutionId() {
        return this.EvolutionId;
    }

    /**
     * Set 进化记录 ID
     * @param EvolutionId 进化记录 ID
     */
    public void setEvolutionId(String EvolutionId) {
        this.EvolutionId = EvolutionId;
    }

    /**
     * Get 审批 ID 
     * @return ReviewId 审批 ID
     */
    public String getReviewId() {
        return this.ReviewId;
    }

    /**
     * Set 审批 ID
     * @param ReviewId 审批 ID
     */
    public void setReviewId(String ReviewId) {
        this.ReviewId = ReviewId;
    }

    /**
     * Get 审批状态：受理时恒为 SUBMITTING（整轮驳回也一样，后台首次跟踪后变为 REJECTED）；命中 ClientToken 时是首次审批当前的状态，可能已是终态 
     * @return Status 审批状态：受理时恒为 SUBMITTING（整轮驳回也一样，后台首次跟踪后变为 REJECTED）；命中 ClientToken 时是首次审批当前的状态，可能已是终态
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 审批状态：受理时恒为 SUBMITTING（整轮驳回也一样，后台首次跟踪后变为 REJECTED）；命中 ClientToken 时是首次审批当前的状态，可能已是终态
     * @param Status 审批状态：受理时恒为 SUBMITTING（整轮驳回也一样，后台首次跟踪后变为 REJECTED）；命中 ClientToken 时是首次审批当前的状态，可能已是终态
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 发布的变更数，取自 kinfra 审批响应；响应没拿到时用最近一次拉全后的计数 
     * @return AcceptedChangeCount 发布的变更数，取自 kinfra 审批响应；响应没拿到时用最近一次拉全后的计数
     */
    public Long getAcceptedChangeCount() {
        return this.AcceptedChangeCount;
    }

    /**
     * Set 发布的变更数，取自 kinfra 审批响应；响应没拿到时用最近一次拉全后的计数
     * @param AcceptedChangeCount 发布的变更数，取自 kinfra 审批响应；响应没拿到时用最近一次拉全后的计数
     */
    public void setAcceptedChangeCount(Long AcceptedChangeCount) {
        this.AcceptedChangeCount = AcceptedChangeCount;
    }

    /**
     * Get 未发布（被单条驳回）的变更数 
     * @return RejectedChangeCount 未发布（被单条驳回）的变更数
     */
    public Long getRejectedChangeCount() {
        return this.RejectedChangeCount;
    }

    /**
     * Set 未发布（被单条驳回）的变更数
     * @param RejectedChangeCount 未发布（被单条驳回）的变更数
     */
    public void setRejectedChangeCount(Long RejectedChangeCount) {
        this.RejectedChangeCount = RejectedChangeCount;
    }

    /**
     * Get 审批人 
     * @return Reviewer 审批人
     */
    public MemberRef getReviewer() {
        return this.Reviewer;
    }

    /**
     * Set 审批人
     * @param Reviewer 审批人
     */
    public void setReviewer(MemberRef Reviewer) {
        this.Reviewer = Reviewer;
    }

    /**
     * Get 审批时间（RFC3339，UTC） 
     * @return CreatedTime 审批时间（RFC3339，UTC）
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set 审批时间（RFC3339，UTC）
     * @param CreatedTime 审批时间（RFC3339，UTC）
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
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

    public CreateAgentMemoryEvolutionReviewResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryEvolutionReviewResponse(CreateAgentMemoryEvolutionReviewResponse source) {
        if (source.EvolutionId != null) {
            this.EvolutionId = new String(source.EvolutionId);
        }
        if (source.ReviewId != null) {
            this.ReviewId = new String(source.ReviewId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.AcceptedChangeCount != null) {
            this.AcceptedChangeCount = new Long(source.AcceptedChangeCount);
        }
        if (source.RejectedChangeCount != null) {
            this.RejectedChangeCount = new Long(source.RejectedChangeCount);
        }
        if (source.Reviewer != null) {
            this.Reviewer = new MemberRef(source.Reviewer);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvolutionId", this.EvolutionId);
        this.setParamSimple(map, prefix + "ReviewId", this.ReviewId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "AcceptedChangeCount", this.AcceptedChangeCount);
        this.setParamSimple(map, prefix + "RejectedChangeCount", this.RejectedChangeCount);
        this.setParamObj(map, prefix + "Reviewer.", this.Reviewer);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

