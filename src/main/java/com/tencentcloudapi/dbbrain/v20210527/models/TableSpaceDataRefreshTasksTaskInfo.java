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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TableSpaceDataRefreshTasksTaskInfo extends AbstractModel {

    /**
    * <p>AsyncRequestId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AsyncRequestId")
    @Expose
    private Long AsyncRequestId;

    /**
    * <p>InstanceId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>TaskStatus（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>底层 task_item 状态，仅 mysql TableSpace 会基于该字段做 TaskStatus 兜底。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InternalTaskStatus")
    @Expose
    private String InternalTaskStatus;

    /**
    * <p>Progress（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Progress")
    @Expose
    private Long Progress;

    /**
    * <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>Item（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Item")
    @Expose
    private String Item;

    /**
     * Get <p>AsyncRequestId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AsyncRequestId <p>AsyncRequestId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAsyncRequestId() {
        return this.AsyncRequestId;
    }

    /**
     * Set <p>AsyncRequestId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AsyncRequestId <p>AsyncRequestId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAsyncRequestId(Long AsyncRequestId) {
        this.AsyncRequestId = AsyncRequestId;
    }

    /**
     * Get <p>InstanceId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceId <p>InstanceId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>InstanceId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceId <p>InstanceId（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>TaskStatus（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskStatus <p>TaskStatus（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>TaskStatus（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskStatus <p>TaskStatus（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>底层 task_item 状态，仅 mysql TableSpace 会基于该字段做 TaskStatus 兜底。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InternalTaskStatus <p>底层 task_item 状态，仅 mysql TableSpace 会基于该字段做 TaskStatus 兜底。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInternalTaskStatus() {
        return this.InternalTaskStatus;
    }

    /**
     * Set <p>底层 task_item 状态，仅 mysql TableSpace 会基于该字段做 TaskStatus 兜底。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InternalTaskStatus <p>底层 task_item 状态，仅 mysql TableSpace 会基于该字段做 TaskStatus 兜底。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInternalTaskStatus(String InternalTaskStatus) {
        this.InternalTaskStatus = InternalTaskStatus;
    }

    /**
     * Get <p>Progress（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Progress <p>Progress（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>Progress（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Progress <p>Progress（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProgress(Long Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StartTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StartTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EndTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EndTime <p>格式：yyyy-MM-dd HH:mm:ss。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Item（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Item <p>Item（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getItem() {
        return this.Item;
    }

    /**
     * Set <p>Item（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Item <p>Item（字段详细说明待补充）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItem(String Item) {
        this.Item = Item;
    }

    public TableSpaceDataRefreshTasksTaskInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TableSpaceDataRefreshTasksTaskInfo(TableSpaceDataRefreshTasksTaskInfo source) {
        if (source.AsyncRequestId != null) {
            this.AsyncRequestId = new Long(source.AsyncRequestId);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.InternalTaskStatus != null) {
            this.InternalTaskStatus = new String(source.InternalTaskStatus);
        }
        if (source.Progress != null) {
            this.Progress = new Long(source.Progress);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Item != null) {
            this.Item = new String(source.Item);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AsyncRequestId", this.AsyncRequestId);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamSimple(map, prefix + "InternalTaskStatus", this.InternalTaskStatus);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Item", this.Item);

    }
}

