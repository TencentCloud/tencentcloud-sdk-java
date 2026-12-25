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

public class ResourceGroupJobInfo extends AbstractModel {

    /**
    * <p>任务类型</p>
    */
    @SerializedName("TaskType")
    @Expose
    private String TaskType;

    /**
    * <p>任务 ID</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>任务名称</p>
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>任务运行实例ID</p>
    */
    @SerializedName("TaskInstanceId")
    @Expose
    private String TaskInstanceId;

    /**
    * <p>占用资源的时长，单位秒</p>
    */
    @SerializedName("RunningSeconds")
    @Expose
    private Long RunningSeconds;

    /**
    * <p>资源配置信息</p>
    */
    @SerializedName("TaskResourceInfos")
    @Expose
    private TaskResourceInfo [] TaskResourceInfos;

    /**
    * <p>排队序号</p>
    */
    @SerializedName("WaitingQueueIndex")
    @Expose
    private Long WaitingQueueIndex;

    /**
    * <p>任务开始排队时间</p>
    */
    @SerializedName("StartScheduleTime")
    @Expose
    private String StartScheduleTime;

    /**
    * <p>排队时长</p>
    */
    @SerializedName("PendingSeconds")
    @Expose
    private Long PendingSeconds;

    /**
    * <p>用户UIN</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>子账号UIN</p>
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * <p>子账号名称</p>
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * <p>资源组节点信息</p>
    */
    @SerializedName("InstanceSet")
    @Expose
    private ResourceInstanceInfo [] InstanceSet;

    /**
    * <p>标签信息</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>工作空间信息</p>
    */
    @SerializedName("WorkspaceBriefInfo")
    @Expose
    private WorkspaceBriefInfo WorkspaceBriefInfo;

    /**
    * <p>源头任务ID</p>
    */
    @SerializedName("OriginalTaskId")
    @Expose
    private String OriginalTaskId;

    /**
    * <p>任务运行优先级 0-9（0 为最高），默认值为5</p>
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
     * Get <p>任务类型</p> 
     * @return TaskType <p>任务类型</p>
     */
    public String getTaskType() {
        return this.TaskType;
    }

    /**
     * Set <p>任务类型</p>
     * @param TaskType <p>任务类型</p>
     */
    public void setTaskType(String TaskType) {
        this.TaskType = TaskType;
    }

    /**
     * Get <p>任务 ID</p> 
     * @return TaskId <p>任务 ID</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务 ID</p>
     * @param TaskId <p>任务 ID</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>任务名称</p> 
     * @return TaskName <p>任务名称</p>
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>任务名称</p>
     * @param TaskName <p>任务名称</p>
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>任务运行实例ID</p> 
     * @return TaskInstanceId <p>任务运行实例ID</p>
     */
    public String getTaskInstanceId() {
        return this.TaskInstanceId;
    }

    /**
     * Set <p>任务运行实例ID</p>
     * @param TaskInstanceId <p>任务运行实例ID</p>
     */
    public void setTaskInstanceId(String TaskInstanceId) {
        this.TaskInstanceId = TaskInstanceId;
    }

    /**
     * Get <p>占用资源的时长，单位秒</p> 
     * @return RunningSeconds <p>占用资源的时长，单位秒</p>
     */
    public Long getRunningSeconds() {
        return this.RunningSeconds;
    }

    /**
     * Set <p>占用资源的时长，单位秒</p>
     * @param RunningSeconds <p>占用资源的时长，单位秒</p>
     */
    public void setRunningSeconds(Long RunningSeconds) {
        this.RunningSeconds = RunningSeconds;
    }

    /**
     * Get <p>资源配置信息</p> 
     * @return TaskResourceInfos <p>资源配置信息</p>
     */
    public TaskResourceInfo [] getTaskResourceInfos() {
        return this.TaskResourceInfos;
    }

    /**
     * Set <p>资源配置信息</p>
     * @param TaskResourceInfos <p>资源配置信息</p>
     */
    public void setTaskResourceInfos(TaskResourceInfo [] TaskResourceInfos) {
        this.TaskResourceInfos = TaskResourceInfos;
    }

    /**
     * Get <p>排队序号</p> 
     * @return WaitingQueueIndex <p>排队序号</p>
     */
    public Long getWaitingQueueIndex() {
        return this.WaitingQueueIndex;
    }

    /**
     * Set <p>排队序号</p>
     * @param WaitingQueueIndex <p>排队序号</p>
     */
    public void setWaitingQueueIndex(Long WaitingQueueIndex) {
        this.WaitingQueueIndex = WaitingQueueIndex;
    }

    /**
     * Get <p>任务开始排队时间</p> 
     * @return StartScheduleTime <p>任务开始排队时间</p>
     */
    public String getStartScheduleTime() {
        return this.StartScheduleTime;
    }

    /**
     * Set <p>任务开始排队时间</p>
     * @param StartScheduleTime <p>任务开始排队时间</p>
     */
    public void setStartScheduleTime(String StartScheduleTime) {
        this.StartScheduleTime = StartScheduleTime;
    }

    /**
     * Get <p>排队时长</p> 
     * @return PendingSeconds <p>排队时长</p>
     */
    public Long getPendingSeconds() {
        return this.PendingSeconds;
    }

    /**
     * Set <p>排队时长</p>
     * @param PendingSeconds <p>排队时长</p>
     */
    public void setPendingSeconds(Long PendingSeconds) {
        this.PendingSeconds = PendingSeconds;
    }

    /**
     * Get <p>用户UIN</p> 
     * @return Uin <p>用户UIN</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>用户UIN</p>
     * @param Uin <p>用户UIN</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>子账号UIN</p> 
     * @return SubUin <p>子账号UIN</p>
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>子账号UIN</p>
     * @param SubUin <p>子账号UIN</p>
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>子账号名称</p> 
     * @return SubUinName <p>子账号名称</p>
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set <p>子账号名称</p>
     * @param SubUinName <p>子账号名称</p>
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get <p>资源组节点信息</p> 
     * @return InstanceSet <p>资源组节点信息</p>
     */
    public ResourceInstanceInfo [] getInstanceSet() {
        return this.InstanceSet;
    }

    /**
     * Set <p>资源组节点信息</p>
     * @param InstanceSet <p>资源组节点信息</p>
     */
    public void setInstanceSet(ResourceInstanceInfo [] InstanceSet) {
        this.InstanceSet = InstanceSet;
    }

    /**
     * Get <p>标签信息</p> 
     * @return Tags <p>标签信息</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签信息</p>
     * @param Tags <p>标签信息</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>工作空间信息</p> 
     * @return WorkspaceBriefInfo <p>工作空间信息</p>
     */
    public WorkspaceBriefInfo getWorkspaceBriefInfo() {
        return this.WorkspaceBriefInfo;
    }

    /**
     * Set <p>工作空间信息</p>
     * @param WorkspaceBriefInfo <p>工作空间信息</p>
     */
    public void setWorkspaceBriefInfo(WorkspaceBriefInfo WorkspaceBriefInfo) {
        this.WorkspaceBriefInfo = WorkspaceBriefInfo;
    }

    /**
     * Get <p>源头任务ID</p> 
     * @return OriginalTaskId <p>源头任务ID</p>
     */
    public String getOriginalTaskId() {
        return this.OriginalTaskId;
    }

    /**
     * Set <p>源头任务ID</p>
     * @param OriginalTaskId <p>源头任务ID</p>
     */
    public void setOriginalTaskId(String OriginalTaskId) {
        this.OriginalTaskId = OriginalTaskId;
    }

    /**
     * Get <p>任务运行优先级 0-9（0 为最高），默认值为5</p> 
     * @return Priority <p>任务运行优先级 0-9（0 为最高），默认值为5</p>
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set <p>任务运行优先级 0-9（0 为最高），默认值为5</p>
     * @param Priority <p>任务运行优先级 0-9（0 为最高），默认值为5</p>
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    public ResourceGroupJobInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResourceGroupJobInfo(ResourceGroupJobInfo source) {
        if (source.TaskType != null) {
            this.TaskType = new String(source.TaskType);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.TaskInstanceId != null) {
            this.TaskInstanceId = new String(source.TaskInstanceId);
        }
        if (source.RunningSeconds != null) {
            this.RunningSeconds = new Long(source.RunningSeconds);
        }
        if (source.TaskResourceInfos != null) {
            this.TaskResourceInfos = new TaskResourceInfo[source.TaskResourceInfos.length];
            for (int i = 0; i < source.TaskResourceInfos.length; i++) {
                this.TaskResourceInfos[i] = new TaskResourceInfo(source.TaskResourceInfos[i]);
            }
        }
        if (source.WaitingQueueIndex != null) {
            this.WaitingQueueIndex = new Long(source.WaitingQueueIndex);
        }
        if (source.StartScheduleTime != null) {
            this.StartScheduleTime = new String(source.StartScheduleTime);
        }
        if (source.PendingSeconds != null) {
            this.PendingSeconds = new Long(source.PendingSeconds);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.SubUin != null) {
            this.SubUin = new String(source.SubUin);
        }
        if (source.SubUinName != null) {
            this.SubUinName = new String(source.SubUinName);
        }
        if (source.InstanceSet != null) {
            this.InstanceSet = new ResourceInstanceInfo[source.InstanceSet.length];
            for (int i = 0; i < source.InstanceSet.length; i++) {
                this.InstanceSet[i] = new ResourceInstanceInfo(source.InstanceSet[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.WorkspaceBriefInfo != null) {
            this.WorkspaceBriefInfo = new WorkspaceBriefInfo(source.WorkspaceBriefInfo);
        }
        if (source.OriginalTaskId != null) {
            this.OriginalTaskId = new String(source.OriginalTaskId);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskType", this.TaskType);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "TaskInstanceId", this.TaskInstanceId);
        this.setParamSimple(map, prefix + "RunningSeconds", this.RunningSeconds);
        this.setParamArrayObj(map, prefix + "TaskResourceInfos.", this.TaskResourceInfos);
        this.setParamSimple(map, prefix + "WaitingQueueIndex", this.WaitingQueueIndex);
        this.setParamSimple(map, prefix + "StartScheduleTime", this.StartScheduleTime);
        this.setParamSimple(map, prefix + "PendingSeconds", this.PendingSeconds);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamArrayObj(map, prefix + "InstanceSet.", this.InstanceSet);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "WorkspaceBriefInfo.", this.WorkspaceBriefInfo);
        this.setParamSimple(map, prefix + "OriginalTaskId", this.OriginalTaskId);
        this.setParamSimple(map, prefix + "Priority", this.Priority);

    }
}

