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

public class MemoryImportStatus extends AbstractModel {

    /**
    * <p>导入 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImportId")
    @Expose
    private String ImportId;

    /**
    * <p>导入状态：RUNNING（处理中）/ SUCCEEDED（全部成功）/ PARTIAL_FAILED（部分段失败或未提交）/ FAILED（全部失败）/ NEEDS_REVIEW（待核对）。进入终态时概览已刷新（刷新重试用尽的情况除外）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>切分后的总段数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SegmentCount")
    @Expose
    private Long SegmentCount;

    /**
    * <p>已提交给平台的段数；小于 SegmentCount 说明提交中途失败</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SubmittedCount")
    @Expose
    private Long SubmittedCount;

    /**
    * <p>平台处理成功的段数。不等于写入的条目数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SucceededCount")
    @Expose
    private Long SucceededCount;

    /**
    * <p>平台处理失败的段数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailedCount")
    @Expose
    private Long FailedCount;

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
     * Get <p>导入 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImportId <p>导入 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getImportId() {
        return this.ImportId;
    }

    /**
     * Set <p>导入 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImportId <p>导入 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImportId(String ImportId) {
        this.ImportId = ImportId;
    }

    /**
     * Get <p>导入状态：RUNNING（处理中）/ SUCCEEDED（全部成功）/ PARTIAL_FAILED（部分段失败或未提交）/ FAILED（全部失败）/ NEEDS_REVIEW（待核对）。进入终态时概览已刷新（刷新重试用尽的情况除外）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>导入状态：RUNNING（处理中）/ SUCCEEDED（全部成功）/ PARTIAL_FAILED（部分段失败或未提交）/ FAILED（全部失败）/ NEEDS_REVIEW（待核对）。进入终态时概览已刷新（刷新重试用尽的情况除外）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>导入状态：RUNNING（处理中）/ SUCCEEDED（全部成功）/ PARTIAL_FAILED（部分段失败或未提交）/ FAILED（全部失败）/ NEEDS_REVIEW（待核对）。进入终态时概览已刷新（刷新重试用尽的情况除外）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>导入状态：RUNNING（处理中）/ SUCCEEDED（全部成功）/ PARTIAL_FAILED（部分段失败或未提交）/ FAILED（全部失败）/ NEEDS_REVIEW（待核对）。进入终态时概览已刷新（刷新重试用尽的情况除外）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>切分后的总段数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SegmentCount <p>切分后的总段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSegmentCount() {
        return this.SegmentCount;
    }

    /**
     * Set <p>切分后的总段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SegmentCount <p>切分后的总段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSegmentCount(Long SegmentCount) {
        this.SegmentCount = SegmentCount;
    }

    /**
     * Get <p>已提交给平台的段数；小于 SegmentCount 说明提交中途失败</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SubmittedCount <p>已提交给平台的段数；小于 SegmentCount 说明提交中途失败</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSubmittedCount() {
        return this.SubmittedCount;
    }

    /**
     * Set <p>已提交给平台的段数；小于 SegmentCount 说明提交中途失败</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SubmittedCount <p>已提交给平台的段数；小于 SegmentCount 说明提交中途失败</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSubmittedCount(Long SubmittedCount) {
        this.SubmittedCount = SubmittedCount;
    }

    /**
     * Get <p>平台处理成功的段数。不等于写入的条目数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SucceededCount <p>平台处理成功的段数。不等于写入的条目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSucceededCount() {
        return this.SucceededCount;
    }

    /**
     * Set <p>平台处理成功的段数。不等于写入的条目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SucceededCount <p>平台处理成功的段数。不等于写入的条目数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSucceededCount(Long SucceededCount) {
        this.SucceededCount = SucceededCount;
    }

    /**
     * Get <p>平台处理失败的段数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailedCount <p>平台处理失败的段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getFailedCount() {
        return this.FailedCount;
    }

    /**
     * Set <p>平台处理失败的段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailedCount <p>平台处理失败的段数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailedCount(Long FailedCount) {
        this.FailedCount = FailedCount;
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

    public MemoryImportStatus() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemoryImportStatus(MemoryImportStatus source) {
        if (source.ImportId != null) {
            this.ImportId = new String(source.ImportId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.SegmentCount != null) {
            this.SegmentCount = new Long(source.SegmentCount);
        }
        if (source.SubmittedCount != null) {
            this.SubmittedCount = new Long(source.SubmittedCount);
        }
        if (source.SucceededCount != null) {
            this.SucceededCount = new Long(source.SucceededCount);
        }
        if (source.FailedCount != null) {
            this.FailedCount = new Long(source.FailedCount);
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
        this.setParamSimple(map, prefix + "ImportId", this.ImportId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "SegmentCount", this.SegmentCount);
        this.setParamSimple(map, prefix + "SubmittedCount", this.SubmittedCount);
        this.setParamSimple(map, prefix + "SucceededCount", this.SucceededCount);
        this.setParamSimple(map, prefix + "FailedCount", this.FailedCount);
        this.setParamObj(map, prefix + "Operator.", this.Operator);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "FinishedTime", this.FinishedTime);

    }
}

