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

public class DescribeAgentMemoryEvolutionResponse extends AbstractModel {

    /**
    * <p>进化记录 ID</p>
    */
    @SerializedName("EvolutionId")
    @Expose
    private String EvolutionId;

    /**
    * <p>版本名称</p>
    */
    @SerializedName("VersionName")
    @Expose
    private String VersionName;

    /**
    * <p>整体状态，取值同 MemoryEvolution.Status</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>审核状态，取值同 MemoryEvolution.ReviewStatus；不适用时不返回</p>
    */
    @SerializedName("ReviewStatus")
    @Expose
    private String ReviewStatus;

    /**
    * <p>生效状态，取值同 MemoryEvolution.EffectStatus；不适用时不返回</p>
    */
    @SerializedName("EffectStatus")
    @Expose
    private String EffectStatus;

    /**
    * <p>创建时间（RFC3339，UTC）</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
    */
    @SerializedName("ExpiredTime")
    @Expose
    private String ExpiredTime;

    /**
    * <p>还没选边的冲突组数（被单条驳回的变更不计）</p>
    */
    @SerializedName("UnconfirmedConflictGroupCount")
    @Expose
    private Long UnconfirmedConflictGroupCount;

    /**
    * <p>被单条驳回的变更数</p>
    */
    @SerializedName("RejectedChangeCount")
    @Expose
    private Long RejectedChangeCount;

    /**
    * <p>变更总数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>变更列表（分页后）；有冲突组的变更排在最前</p>
    */
    @SerializedName("ChangeSet")
    @Expose
    private MemoryEvolutionChange [] ChangeSet;

    /**
    * <p>为 true 表示变更暂时读取失败（只会出现在已结束的记录上），不能当作“这一轮没有变更”</p>
    */
    @SerializedName("ChangesUnavailable")
    @Expose
    private Boolean ChangesUnavailable;

    /**
    * <p>审批历史，最近的在前；空为 []</p>
    */
    @SerializedName("ReviewHistorySet")
    @Expose
    private MemoryEvolutionReview [] ReviewHistorySet;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>进化记录 ID</p> 
     * @return EvolutionId <p>进化记录 ID</p>
     */
    public String getEvolutionId() {
        return this.EvolutionId;
    }

    /**
     * Set <p>进化记录 ID</p>
     * @param EvolutionId <p>进化记录 ID</p>
     */
    public void setEvolutionId(String EvolutionId) {
        this.EvolutionId = EvolutionId;
    }

    /**
     * Get <p>版本名称</p> 
     * @return VersionName <p>版本名称</p>
     */
    public String getVersionName() {
        return this.VersionName;
    }

    /**
     * Set <p>版本名称</p>
     * @param VersionName <p>版本名称</p>
     */
    public void setVersionName(String VersionName) {
        this.VersionName = VersionName;
    }

    /**
     * Get <p>整体状态，取值同 MemoryEvolution.Status</p> 
     * @return Status <p>整体状态，取值同 MemoryEvolution.Status</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>整体状态，取值同 MemoryEvolution.Status</p>
     * @param Status <p>整体状态，取值同 MemoryEvolution.Status</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>审核状态，取值同 MemoryEvolution.ReviewStatus；不适用时不返回</p> 
     * @return ReviewStatus <p>审核状态，取值同 MemoryEvolution.ReviewStatus；不适用时不返回</p>
     */
    public String getReviewStatus() {
        return this.ReviewStatus;
    }

    /**
     * Set <p>审核状态，取值同 MemoryEvolution.ReviewStatus；不适用时不返回</p>
     * @param ReviewStatus <p>审核状态，取值同 MemoryEvolution.ReviewStatus；不适用时不返回</p>
     */
    public void setReviewStatus(String ReviewStatus) {
        this.ReviewStatus = ReviewStatus;
    }

    /**
     * Get <p>生效状态，取值同 MemoryEvolution.EffectStatus；不适用时不返回</p> 
     * @return EffectStatus <p>生效状态，取值同 MemoryEvolution.EffectStatus；不适用时不返回</p>
     */
    public String getEffectStatus() {
        return this.EffectStatus;
    }

    /**
     * Set <p>生效状态，取值同 MemoryEvolution.EffectStatus；不适用时不返回</p>
     * @param EffectStatus <p>生效状态，取值同 MemoryEvolution.EffectStatus；不适用时不返回</p>
     */
    public void setEffectStatus(String EffectStatus) {
        this.EffectStatus = EffectStatus;
    }

    /**
     * Get <p>创建时间（RFC3339，UTC）</p> 
     * @return CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间（RFC3339，UTC）</p>
     * @param CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p> 
     * @return ExpiredTime <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
     */
    public String getExpiredTime() {
        return this.ExpiredTime;
    }

    /**
     * Set <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
     * @param ExpiredTime <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
     */
    public void setExpiredTime(String ExpiredTime) {
        this.ExpiredTime = ExpiredTime;
    }

    /**
     * Get <p>还没选边的冲突组数（被单条驳回的变更不计）</p> 
     * @return UnconfirmedConflictGroupCount <p>还没选边的冲突组数（被单条驳回的变更不计）</p>
     */
    public Long getUnconfirmedConflictGroupCount() {
        return this.UnconfirmedConflictGroupCount;
    }

    /**
     * Set <p>还没选边的冲突组数（被单条驳回的变更不计）</p>
     * @param UnconfirmedConflictGroupCount <p>还没选边的冲突组数（被单条驳回的变更不计）</p>
     */
    public void setUnconfirmedConflictGroupCount(Long UnconfirmedConflictGroupCount) {
        this.UnconfirmedConflictGroupCount = UnconfirmedConflictGroupCount;
    }

    /**
     * Get <p>被单条驳回的变更数</p> 
     * @return RejectedChangeCount <p>被单条驳回的变更数</p>
     */
    public Long getRejectedChangeCount() {
        return this.RejectedChangeCount;
    }

    /**
     * Set <p>被单条驳回的变更数</p>
     * @param RejectedChangeCount <p>被单条驳回的变更数</p>
     */
    public void setRejectedChangeCount(Long RejectedChangeCount) {
        this.RejectedChangeCount = RejectedChangeCount;
    }

    /**
     * Get <p>变更总数</p> 
     * @return TotalCount <p>变更总数</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>变更总数</p>
     * @param TotalCount <p>变更总数</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>变更列表（分页后）；有冲突组的变更排在最前</p> 
     * @return ChangeSet <p>变更列表（分页后）；有冲突组的变更排在最前</p>
     */
    public MemoryEvolutionChange [] getChangeSet() {
        return this.ChangeSet;
    }

    /**
     * Set <p>变更列表（分页后）；有冲突组的变更排在最前</p>
     * @param ChangeSet <p>变更列表（分页后）；有冲突组的变更排在最前</p>
     */
    public void setChangeSet(MemoryEvolutionChange [] ChangeSet) {
        this.ChangeSet = ChangeSet;
    }

    /**
     * Get <p>为 true 表示变更暂时读取失败（只会出现在已结束的记录上），不能当作“这一轮没有变更”</p> 
     * @return ChangesUnavailable <p>为 true 表示变更暂时读取失败（只会出现在已结束的记录上），不能当作“这一轮没有变更”</p>
     */
    public Boolean getChangesUnavailable() {
        return this.ChangesUnavailable;
    }

    /**
     * Set <p>为 true 表示变更暂时读取失败（只会出现在已结束的记录上），不能当作“这一轮没有变更”</p>
     * @param ChangesUnavailable <p>为 true 表示变更暂时读取失败（只会出现在已结束的记录上），不能当作“这一轮没有变更”</p>
     */
    public void setChangesUnavailable(Boolean ChangesUnavailable) {
        this.ChangesUnavailable = ChangesUnavailable;
    }

    /**
     * Get <p>审批历史，最近的在前；空为 []</p> 
     * @return ReviewHistorySet <p>审批历史，最近的在前；空为 []</p>
     */
    public MemoryEvolutionReview [] getReviewHistorySet() {
        return this.ReviewHistorySet;
    }

    /**
     * Set <p>审批历史，最近的在前；空为 []</p>
     * @param ReviewHistorySet <p>审批历史，最近的在前；空为 []</p>
     */
    public void setReviewHistorySet(MemoryEvolutionReview [] ReviewHistorySet) {
        this.ReviewHistorySet = ReviewHistorySet;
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

    public DescribeAgentMemoryEvolutionResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMemoryEvolutionResponse(DescribeAgentMemoryEvolutionResponse source) {
        if (source.EvolutionId != null) {
            this.EvolutionId = new String(source.EvolutionId);
        }
        if (source.VersionName != null) {
            this.VersionName = new String(source.VersionName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ReviewStatus != null) {
            this.ReviewStatus = new String(source.ReviewStatus);
        }
        if (source.EffectStatus != null) {
            this.EffectStatus = new String(source.EffectStatus);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.ExpiredTime != null) {
            this.ExpiredTime = new String(source.ExpiredTime);
        }
        if (source.UnconfirmedConflictGroupCount != null) {
            this.UnconfirmedConflictGroupCount = new Long(source.UnconfirmedConflictGroupCount);
        }
        if (source.RejectedChangeCount != null) {
            this.RejectedChangeCount = new Long(source.RejectedChangeCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ChangeSet != null) {
            this.ChangeSet = new MemoryEvolutionChange[source.ChangeSet.length];
            for (int i = 0; i < source.ChangeSet.length; i++) {
                this.ChangeSet[i] = new MemoryEvolutionChange(source.ChangeSet[i]);
            }
        }
        if (source.ChangesUnavailable != null) {
            this.ChangesUnavailable = new Boolean(source.ChangesUnavailable);
        }
        if (source.ReviewHistorySet != null) {
            this.ReviewHistorySet = new MemoryEvolutionReview[source.ReviewHistorySet.length];
            for (int i = 0; i < source.ReviewHistorySet.length; i++) {
                this.ReviewHistorySet[i] = new MemoryEvolutionReview(source.ReviewHistorySet[i]);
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
        this.setParamSimple(map, prefix + "EvolutionId", this.EvolutionId);
        this.setParamSimple(map, prefix + "VersionName", this.VersionName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ReviewStatus", this.ReviewStatus);
        this.setParamSimple(map, prefix + "EffectStatus", this.EffectStatus);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "ExpiredTime", this.ExpiredTime);
        this.setParamSimple(map, prefix + "UnconfirmedConflictGroupCount", this.UnconfirmedConflictGroupCount);
        this.setParamSimple(map, prefix + "RejectedChangeCount", this.RejectedChangeCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "ChangeSet.", this.ChangeSet);
        this.setParamSimple(map, prefix + "ChangesUnavailable", this.ChangesUnavailable);
        this.setParamArrayObj(map, prefix + "ReviewHistorySet.", this.ReviewHistorySet);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

