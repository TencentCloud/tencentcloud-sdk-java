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

public class MemoryEvolutionTodo extends AbstractModel {

    /**
    * <p>进化记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvolutionId")
    @Expose
    private String EvolutionId;

    /**
    * <p>整体状态：GENERATING（生成中）/ PENDING_REVIEW（待审）/ SUBMITTING（提交中）/ SUCCEEDED（成功）/ REJECTED（已驳回）/ FAILED（失败）/ EXPIRED（已过期）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>审核状态：PENDING（待审核）/ APPROVED（已通过）/ PARTIALLY_APPROVED（部分通过）/ REJECTED（已驳回）/ INVALID（已失效）。由 Status 与审批记录派生，不适用时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReviewStatus")
    @Expose
    private String ReviewStatus;

    /**
    * <p>生效状态：APPLYING（生效中）/ EFFECTIVE（已生效）/ PARTIALLY_EFFECTIVE（部分生效，暂无数据来源，现阶段不会出现）/ FAILED（生效失败）。不适用时不返回；调用方对未知取值需兜底</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EffectStatus")
    @Expose
    private String EffectStatus;

    /**
    * <p>这一轮的变更总数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChangeCount")
    @Expose
    private Long ChangeCount;

    /**
    * <p>被单条驳回（本轮不发布）的变更数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RejectedChangeCount")
    @Expose
    private Long RejectedChangeCount;

    /**
    * <p>还没选边的冲突组数（被单条驳回的变更不计）。大于 0 时不能批准</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UnconfirmedConflictGroupCount")
    @Expose
    private Long UnconfirmedConflictGroupCount;

    /**
    * <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExpiredTime")
    @Expose
    private String ExpiredTime;

    /**
    * <p>Agent 业务 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * <p>Agent 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AgentName")
    @Expose
    private String AgentName;

    /**
    * <p>Agent 版本 ID（十进制字符串）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * <p>版本名称，如 prod-3</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VersionName")
    @Expose
    private String VersionName;

    /**
     * Get <p>进化记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvolutionId <p>进化记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEvolutionId() {
        return this.EvolutionId;
    }

    /**
     * Set <p>进化记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvolutionId <p>进化记录 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvolutionId(String EvolutionId) {
        this.EvolutionId = EvolutionId;
    }

    /**
     * Get <p>整体状态：GENERATING（生成中）/ PENDING_REVIEW（待审）/ SUBMITTING（提交中）/ SUCCEEDED（成功）/ REJECTED（已驳回）/ FAILED（失败）/ EXPIRED（已过期）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>整体状态：GENERATING（生成中）/ PENDING_REVIEW（待审）/ SUBMITTING（提交中）/ SUCCEEDED（成功）/ REJECTED（已驳回）/ FAILED（失败）/ EXPIRED（已过期）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>整体状态：GENERATING（生成中）/ PENDING_REVIEW（待审）/ SUBMITTING（提交中）/ SUCCEEDED（成功）/ REJECTED（已驳回）/ FAILED（失败）/ EXPIRED（已过期）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>整体状态：GENERATING（生成中）/ PENDING_REVIEW（待审）/ SUBMITTING（提交中）/ SUCCEEDED（成功）/ REJECTED（已驳回）/ FAILED（失败）/ EXPIRED（已过期）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>审核状态：PENDING（待审核）/ APPROVED（已通过）/ PARTIALLY_APPROVED（部分通过）/ REJECTED（已驳回）/ INVALID（已失效）。由 Status 与审批记录派生，不适用时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReviewStatus <p>审核状态：PENDING（待审核）/ APPROVED（已通过）/ PARTIALLY_APPROVED（部分通过）/ REJECTED（已驳回）/ INVALID（已失效）。由 Status 与审批记录派生，不适用时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReviewStatus() {
        return this.ReviewStatus;
    }

    /**
     * Set <p>审核状态：PENDING（待审核）/ APPROVED（已通过）/ PARTIALLY_APPROVED（部分通过）/ REJECTED（已驳回）/ INVALID（已失效）。由 Status 与审批记录派生，不适用时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReviewStatus <p>审核状态：PENDING（待审核）/ APPROVED（已通过）/ PARTIALLY_APPROVED（部分通过）/ REJECTED（已驳回）/ INVALID（已失效）。由 Status 与审批记录派生，不适用时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReviewStatus(String ReviewStatus) {
        this.ReviewStatus = ReviewStatus;
    }

    /**
     * Get <p>生效状态：APPLYING（生效中）/ EFFECTIVE（已生效）/ PARTIALLY_EFFECTIVE（部分生效，暂无数据来源，现阶段不会出现）/ FAILED（生效失败）。不适用时不返回；调用方对未知取值需兜底</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EffectStatus <p>生效状态：APPLYING（生效中）/ EFFECTIVE（已生效）/ PARTIALLY_EFFECTIVE（部分生效，暂无数据来源，现阶段不会出现）/ FAILED（生效失败）。不适用时不返回；调用方对未知取值需兜底</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEffectStatus() {
        return this.EffectStatus;
    }

    /**
     * Set <p>生效状态：APPLYING（生效中）/ EFFECTIVE（已生效）/ PARTIALLY_EFFECTIVE（部分生效，暂无数据来源，现阶段不会出现）/ FAILED（生效失败）。不适用时不返回；调用方对未知取值需兜底</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EffectStatus <p>生效状态：APPLYING（生效中）/ EFFECTIVE（已生效）/ PARTIALLY_EFFECTIVE（部分生效，暂无数据来源，现阶段不会出现）/ FAILED（生效失败）。不适用时不返回；调用方对未知取值需兜底</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEffectStatus(String EffectStatus) {
        this.EffectStatus = EffectStatus;
    }

    /**
     * Get <p>这一轮的变更总数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChangeCount <p>这一轮的变更总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getChangeCount() {
        return this.ChangeCount;
    }

    /**
     * Set <p>这一轮的变更总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChangeCount <p>这一轮的变更总数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChangeCount(Long ChangeCount) {
        this.ChangeCount = ChangeCount;
    }

    /**
     * Get <p>被单条驳回（本轮不发布）的变更数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RejectedChangeCount <p>被单条驳回（本轮不发布）的变更数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRejectedChangeCount() {
        return this.RejectedChangeCount;
    }

    /**
     * Set <p>被单条驳回（本轮不发布）的变更数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RejectedChangeCount <p>被单条驳回（本轮不发布）的变更数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRejectedChangeCount(Long RejectedChangeCount) {
        this.RejectedChangeCount = RejectedChangeCount;
    }

    /**
     * Get <p>还没选边的冲突组数（被单条驳回的变更不计）。大于 0 时不能批准</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UnconfirmedConflictGroupCount <p>还没选边的冲突组数（被单条驳回的变更不计）。大于 0 时不能批准</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUnconfirmedConflictGroupCount() {
        return this.UnconfirmedConflictGroupCount;
    }

    /**
     * Set <p>还没选边的冲突组数（被单条驳回的变更不计）。大于 0 时不能批准</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UnconfirmedConflictGroupCount <p>还没选边的冲突组数（被单条驳回的变更不计）。大于 0 时不能批准</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUnconfirmedConflictGroupCount(Long UnconfirmedConflictGroupCount) {
        this.UnconfirmedConflictGroupCount = UnconfirmedConflictGroupCount;
    }

    /**
     * Get <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedTime <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedTime <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    /**
     * Get <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExpiredTime <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExpiredTime() {
        return this.ExpiredTime;
    }

    /**
     * Set <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExpiredTime <p>到期时间（RFC3339，UTC），估算值：创建时间 + 72 小时</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpiredTime(String ExpiredTime) {
        this.ExpiredTime = ExpiredTime;
    }

    /**
     * Get <p>Agent 业务 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentId <p>Agent 业务 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentId() {
        return this.AgentId;
    }

    /**
     * Set <p>Agent 业务 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentId <p>Agent 业务 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentId(String AgentId) {
        this.AgentId = AgentId;
    }

    /**
     * Get <p>Agent 名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AgentName <p>Agent 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAgentName() {
        return this.AgentName;
    }

    /**
     * Set <p>Agent 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AgentName <p>Agent 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAgentName(String AgentName) {
        this.AgentName = AgentName;
    }

    /**
     * Get <p>Agent 版本 ID（十进制字符串）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VersionId <p>Agent 版本 ID（十进制字符串）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>Agent 版本 ID（十进制字符串）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VersionId <p>Agent 版本 ID（十进制字符串）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get <p>版本名称，如 prod-3</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VersionName <p>版本名称，如 prod-3</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVersionName() {
        return this.VersionName;
    }

    /**
     * Set <p>版本名称，如 prod-3</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VersionName <p>版本名称，如 prod-3</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVersionName(String VersionName) {
        this.VersionName = VersionName;
    }

    public MemoryEvolutionTodo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEvolutionTodo(MemoryEvolutionTodo source) {
        if (source.EvolutionId != null) {
            this.EvolutionId = new String(source.EvolutionId);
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
        if (source.ChangeCount != null) {
            this.ChangeCount = new Long(source.ChangeCount);
        }
        if (source.RejectedChangeCount != null) {
            this.RejectedChangeCount = new Long(source.RejectedChangeCount);
        }
        if (source.UnconfirmedConflictGroupCount != null) {
            this.UnconfirmedConflictGroupCount = new Long(source.UnconfirmedConflictGroupCount);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.ExpiredTime != null) {
            this.ExpiredTime = new String(source.ExpiredTime);
        }
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.AgentName != null) {
            this.AgentName = new String(source.AgentName);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.VersionName != null) {
            this.VersionName = new String(source.VersionName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvolutionId", this.EvolutionId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ReviewStatus", this.ReviewStatus);
        this.setParamSimple(map, prefix + "EffectStatus", this.EffectStatus);
        this.setParamSimple(map, prefix + "ChangeCount", this.ChangeCount);
        this.setParamSimple(map, prefix + "RejectedChangeCount", this.RejectedChangeCount);
        this.setParamSimple(map, prefix + "UnconfirmedConflictGroupCount", this.UnconfirmedConflictGroupCount);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "ExpiredTime", this.ExpiredTime);
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "AgentName", this.AgentName);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "VersionName", this.VersionName);

    }
}

