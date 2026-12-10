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

public class MemoryEditStatus extends AbstractModel {

    /**
    * <p>对话修改状态：QUEUED（排队）/ RUNNING（处理中）/ SUCCEEDED（完成）/ NO_CHANGE（无需修改，合法结果而非失败）/ FAILED（失败）/ NEEDS_REVIEW（待核对）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>失败原因，仅 FAILED / NEEDS_REVIEW 返回：DREAM_UNAVAILABLE / RATE_LIMITED / TASK_FAILED / RECEIPT_EXPIRED / SUBMIT_INTERRUPTED</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * <p>写入的条目数，仅 SUCCEEDED / NO_CHANGE 返回；0 是合法值（字段缺失与 0 含义不同）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EntriesWritten")
    @Expose
    private Long EntriesWritten;

    /**
    * <p>指令的前 100 个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstructionDigest")
    @Expose
    private String InstructionDigest;

    /**
    * <p>操作人</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Operator")
    @Expose
    private MemberRef Operator;

    /**
    * <p>创建时间（RFC3339，UTC）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * <p>结束时间（RFC3339，UTC），未结束不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FinishedTime")
    @Expose
    private String FinishedTime;

    /**
     * Get <p>对话修改状态：QUEUED（排队）/ RUNNING（处理中）/ SUCCEEDED（完成）/ NO_CHANGE（无需修改，合法结果而非失败）/ FAILED（失败）/ NEEDS_REVIEW（待核对）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>对话修改状态：QUEUED（排队）/ RUNNING（处理中）/ SUCCEEDED（完成）/ NO_CHANGE（无需修改，合法结果而非失败）/ FAILED（失败）/ NEEDS_REVIEW（待核对）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>对话修改状态：QUEUED（排队）/ RUNNING（处理中）/ SUCCEEDED（完成）/ NO_CHANGE（无需修改，合法结果而非失败）/ FAILED（失败）/ NEEDS_REVIEW（待核对）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>对话修改状态：QUEUED（排队）/ RUNNING（处理中）/ SUCCEEDED（完成）/ NO_CHANGE（无需修改，合法结果而非失败）/ FAILED（失败）/ NEEDS_REVIEW（待核对）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>失败原因，仅 FAILED / NEEDS_REVIEW 返回：DREAM_UNAVAILABLE / RATE_LIMITED / TASK_FAILED / RECEIPT_EXPIRED / SUBMIT_INTERRUPTED</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureReason <p>失败原因，仅 FAILED / NEEDS_REVIEW 返回：DREAM_UNAVAILABLE / RATE_LIMITED / TASK_FAILED / RECEIPT_EXPIRED / SUBMIT_INTERRUPTED</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>失败原因，仅 FAILED / NEEDS_REVIEW 返回：DREAM_UNAVAILABLE / RATE_LIMITED / TASK_FAILED / RECEIPT_EXPIRED / SUBMIT_INTERRUPTED</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureReason <p>失败原因，仅 FAILED / NEEDS_REVIEW 返回：DREAM_UNAVAILABLE / RATE_LIMITED / TASK_FAILED / RECEIPT_EXPIRED / SUBMIT_INTERRUPTED</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get <p>写入的条目数，仅 SUCCEEDED / NO_CHANGE 返回；0 是合法值（字段缺失与 0 含义不同）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EntriesWritten <p>写入的条目数，仅 SUCCEEDED / NO_CHANGE 返回；0 是合法值（字段缺失与 0 含义不同）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEntriesWritten() {
        return this.EntriesWritten;
    }

    /**
     * Set <p>写入的条目数，仅 SUCCEEDED / NO_CHANGE 返回；0 是合法值（字段缺失与 0 含义不同）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EntriesWritten <p>写入的条目数，仅 SUCCEEDED / NO_CHANGE 返回；0 是合法值（字段缺失与 0 含义不同）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEntriesWritten(Long EntriesWritten) {
        this.EntriesWritten = EntriesWritten;
    }

    /**
     * Get <p>指令的前 100 个字符</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstructionDigest <p>指令的前 100 个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstructionDigest() {
        return this.InstructionDigest;
    }

    /**
     * Set <p>指令的前 100 个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstructionDigest <p>指令的前 100 个字符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstructionDigest(String InstructionDigest) {
        this.InstructionDigest = InstructionDigest;
    }

    /**
     * Get <p>操作人</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Operator <p>操作人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MemberRef getOperator() {
        return this.Operator;
    }

    /**
     * Set <p>操作人</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Operator <p>操作人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOperator(MemberRef Operator) {
        this.Operator = Operator;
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
     * Get <p>结束时间（RFC3339，UTC），未结束不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FinishedTime <p>结束时间（RFC3339，UTC），未结束不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFinishedTime() {
        return this.FinishedTime;
    }

    /**
     * Set <p>结束时间（RFC3339，UTC），未结束不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FinishedTime <p>结束时间（RFC3339，UTC），未结束不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFinishedTime(String FinishedTime) {
        this.FinishedTime = FinishedTime;
    }

    public MemoryEditStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryEditStatus(MemoryEditStatus source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.EntriesWritten != null) {
            this.EntriesWritten = new Long(source.EntriesWritten);
        }
        if (source.InstructionDigest != null) {
            this.InstructionDigest = new String(source.InstructionDigest);
        }
        if (source.Operator != null) {
            this.Operator = new MemberRef(source.Operator);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.FinishedTime != null) {
            this.FinishedTime = new String(source.FinishedTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "EntriesWritten", this.EntriesWritten);
        this.setParamSimple(map, prefix + "InstructionDigest", this.InstructionDigest);
        this.setParamObj(map, prefix + "Operator.", this.Operator);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "FinishedTime", this.FinishedTime);

    }
}

