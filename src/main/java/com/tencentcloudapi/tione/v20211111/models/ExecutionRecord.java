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

public class ExecutionRecord extends AbstractModel {

    /**
    * 执行记录 ID（execution id）；切换详情及调用具体能力时使用
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 逻辑任务内的执行序号，从 1 开始
    */
    @SerializedName("ExecutionSeq")
    @Expose
    private Long ExecutionSeq;

    /**
    * 本次执行创建/启动时间，RFC3339
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 本次执行进入终态的时间，RFC3339；未终态时为空
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * 本次执行状态，枚举值与同类型列表项 Status 一致
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 是否为该逻辑任务下最新 execution（冗余展示字段）
    */
    @SerializedName("IsLatest")
    @Expose
    private Boolean IsLatest;

    /**
     * Get 执行记录 ID（execution id）；切换详情及调用具体能力时使用 
     * @return TaskId 执行记录 ID（execution id）；切换详情及调用具体能力时使用
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 执行记录 ID（execution id）；切换详情及调用具体能力时使用
     * @param TaskId 执行记录 ID（execution id）；切换详情及调用具体能力时使用
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 逻辑任务内的执行序号，从 1 开始 
     * @return ExecutionSeq 逻辑任务内的执行序号，从 1 开始
     */
    public Long getExecutionSeq() {
        return this.ExecutionSeq;
    }

    /**
     * Set 逻辑任务内的执行序号，从 1 开始
     * @param ExecutionSeq 逻辑任务内的执行序号，从 1 开始
     */
    public void setExecutionSeq(Long ExecutionSeq) {
        this.ExecutionSeq = ExecutionSeq;
    }

    /**
     * Get 本次执行创建/启动时间，RFC3339 
     * @return CreateTime 本次执行创建/启动时间，RFC3339
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 本次执行创建/启动时间，RFC3339
     * @param CreateTime 本次执行创建/启动时间，RFC3339
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 本次执行进入终态的时间，RFC3339；未终态时为空 
     * @return EndTime 本次执行进入终态的时间，RFC3339；未终态时为空
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set 本次执行进入终态的时间，RFC3339；未终态时为空
     * @param EndTime 本次执行进入终态的时间，RFC3339；未终态时为空
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get 本次执行状态，枚举值与同类型列表项 Status 一致 
     * @return Status 本次执行状态，枚举值与同类型列表项 Status 一致
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 本次执行状态，枚举值与同类型列表项 Status 一致
     * @param Status 本次执行状态，枚举值与同类型列表项 Status 一致
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 是否为该逻辑任务下最新 execution（冗余展示字段） 
     * @return IsLatest 是否为该逻辑任务下最新 execution（冗余展示字段）
     */
    public Boolean getIsLatest() {
        return this.IsLatest;
    }

    /**
     * Set 是否为该逻辑任务下最新 execution（冗余展示字段）
     * @param IsLatest 是否为该逻辑任务下最新 execution（冗余展示字段）
     */
    public void setIsLatest(Boolean IsLatest) {
        this.IsLatest = IsLatest;
    }

    public ExecutionRecord() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExecutionRecord(ExecutionRecord source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ExecutionSeq != null) {
            this.ExecutionSeq = new Long(source.ExecutionSeq);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.IsLatest != null) {
            this.IsLatest = new Boolean(source.IsLatest);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);

    }
}

