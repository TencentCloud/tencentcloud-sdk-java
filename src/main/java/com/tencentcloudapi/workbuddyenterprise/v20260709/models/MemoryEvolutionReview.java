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

public class MemoryEvolutionReview extends AbstractModel {

    /**
    * 审批 ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReviewId")
    @Expose
    private String ReviewId;

    /**
    * 审批决定：APPROVE / REJECT
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Decision")
    @Expose
    private String Decision;

    /**
    * 审批理由
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
    * 审批人
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Reviewer")
    @Expose
    private MemberRef Reviewer;

    /**
    * 这次审批的最终结果：SUCCEEDED / REJECTED / FAILED / NEEDS_REVIEW；跟踪中为空串
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Result")
    @Expose
    private String Result;

    /**
    * 审批时间（RFC3339，UTC）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
     * Get 审批 ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReviewId 审批 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReviewId() {
        return this.ReviewId;
    }

    /**
     * Set 审批 ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReviewId 审批 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReviewId(String ReviewId) {
        this.ReviewId = ReviewId;
    }

    /**
     * Get 审批决定：APPROVE / REJECT
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Decision 审批决定：APPROVE / REJECT
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDecision() {
        return this.Decision;
    }

    /**
     * Set 审批决定：APPROVE / REJECT
注意：此字段可能返回 null，表示取不到有效值。
     * @param Decision 审批决定：APPROVE / REJECT
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDecision(String Decision) {
        this.Decision = Decision;
    }

    /**
     * Get 审批理由
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Reason 审批理由
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set 审批理由
注意：此字段可能返回 null，表示取不到有效值。
     * @param Reason 审批理由
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    /**
     * Get 审批人
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Reviewer 审批人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemberRef getReviewer() {
        return this.Reviewer;
    }

    /**
     * Set 审批人
注意：此字段可能返回 null，表示取不到有效值。
     * @param Reviewer 审批人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReviewer(MemberRef Reviewer) {
        this.Reviewer = Reviewer;
    }

    /**
     * Get 这次审批的最终结果：SUCCEEDED / REJECTED / FAILED / NEEDS_REVIEW；跟踪中为空串
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Result 这次审批的最终结果：SUCCEEDED / REJECTED / FAILED / NEEDS_REVIEW；跟踪中为空串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResult() {
        return this.Result;
    }

    /**
     * Set 这次审批的最终结果：SUCCEEDED / REJECTED / FAILED / NEEDS_REVIEW；跟踪中为空串
注意：此字段可能返回 null，表示取不到有效值。
     * @param Result 这次审批的最终结果：SUCCEEDED / REJECTED / FAILED / NEEDS_REVIEW；跟踪中为空串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResult(String Result) {
        this.Result = Result;
    }

    /**
     * Get 审批时间（RFC3339，UTC）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedTime 审批时间（RFC3339，UTC）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set 审批时间（RFC3339，UTC）
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedTime 审批时间（RFC3339，UTC）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
    }

    public MemoryEvolutionReview() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEvolutionReview(MemoryEvolutionReview source) {
        if (source.ReviewId != null) {
            this.ReviewId = new String(source.ReviewId);
        }
        if (source.Decision != null) {
            this.Decision = new String(source.Decision);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
        if (source.Reviewer != null) {
            this.Reviewer = new MemberRef(source.Reviewer);
        }
        if (source.Result != null) {
            this.Result = new String(source.Result);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ReviewId", this.ReviewId);
        this.setParamSimple(map, prefix + "Decision", this.Decision);
        this.setParamSimple(map, prefix + "Reason", this.Reason);
        this.setParamObj(map, prefix + "Reviewer.", this.Reviewer);
        this.setParamSimple(map, prefix + "Result", this.Result);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);

    }
}

