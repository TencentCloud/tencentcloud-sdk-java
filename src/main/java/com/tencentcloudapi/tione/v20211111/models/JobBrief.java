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

public class JobBrief extends AbstractModel {

    /**
    * <p>任务ID</p>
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
    * <p>任务类型</p>
    */
    @SerializedName("TaskType")
    @Expose
    private String TaskType;

    /**
    * <p>任务状态</p>
    */
    @SerializedName("TaskStatus")
    @Expose
    private String TaskStatus;

    /**
    * <p>任务创建者子账号UIN</p>
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * <p>任务创建者子账号名称</p>
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * <p>启动时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>任务占用的资源信息</p>
    */
    @SerializedName("TaskResourceInfos")
    @Expose
    private TaskResourceInfo [] TaskResourceInfos;

    /**
    * <p>任务调度到的节点信息</p>
    */
    @SerializedName("InstanceSet")
    @Expose
    private ResourceInstanceInfo [] InstanceSet;

    /**
    * <p>任务启动的Pod名</p>
    */
    @SerializedName("PodNames")
    @Expose
    private String [] PodNames;

    /**
     * Get <p>任务ID</p> 
     * @return TaskId <p>任务ID</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务ID</p>
     * @param TaskId <p>任务ID</p>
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
     * Get <p>任务状态</p> 
     * @return TaskStatus <p>任务状态</p>
     */
    public String getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>任务状态</p>
     * @param TaskStatus <p>任务状态</p>
     */
    public void setTaskStatus(String TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>任务创建者子账号UIN</p> 
     * @return SubUin <p>任务创建者子账号UIN</p>
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>任务创建者子账号UIN</p>
     * @param SubUin <p>任务创建者子账号UIN</p>
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>任务创建者子账号名称</p> 
     * @return SubUinName <p>任务创建者子账号名称</p>
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set <p>任务创建者子账号名称</p>
     * @param SubUinName <p>任务创建者子账号名称</p>
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get <p>启动时间</p> 
     * @return StartTime <p>启动时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>启动时间</p>
     * @param StartTime <p>启动时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>任务占用的资源信息</p> 
     * @return TaskResourceInfos <p>任务占用的资源信息</p>
     */
    public TaskResourceInfo [] getTaskResourceInfos() {
        return this.TaskResourceInfos;
    }

    /**
     * Set <p>任务占用的资源信息</p>
     * @param TaskResourceInfos <p>任务占用的资源信息</p>
     */
    public void setTaskResourceInfos(TaskResourceInfo [] TaskResourceInfos) {
        this.TaskResourceInfos = TaskResourceInfos;
    }

    /**
     * Get <p>任务调度到的节点信息</p> 
     * @return InstanceSet <p>任务调度到的节点信息</p>
     */
    public ResourceInstanceInfo [] getInstanceSet() {
        return this.InstanceSet;
    }

    /**
     * Set <p>任务调度到的节点信息</p>
     * @param InstanceSet <p>任务调度到的节点信息</p>
     */
    public void setInstanceSet(ResourceInstanceInfo [] InstanceSet) {
        this.InstanceSet = InstanceSet;
    }

    /**
     * Get <p>任务启动的Pod名</p> 
     * @return PodNames <p>任务启动的Pod名</p>
     */
    public String [] getPodNames() {
        return this.PodNames;
    }

    /**
     * Set <p>任务启动的Pod名</p>
     * @param PodNames <p>任务启动的Pod名</p>
     */
    public void setPodNames(String [] PodNames) {
        this.PodNames = PodNames;
    }

    public JobBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public JobBrief(JobBrief source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.TaskType != null) {
            this.TaskType = new String(source.TaskType);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new String(source.TaskStatus);
        }
        if (source.SubUin != null) {
            this.SubUin = new String(source.SubUin);
        }
        if (source.SubUinName != null) {
            this.SubUinName = new String(source.SubUinName);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.TaskResourceInfos != null) {
            this.TaskResourceInfos = new TaskResourceInfo[source.TaskResourceInfos.length];
            for (int i = 0; i < source.TaskResourceInfos.length; i++) {
                this.TaskResourceInfos[i] = new TaskResourceInfo(source.TaskResourceInfos[i]);
            }
        }
        if (source.InstanceSet != null) {
            this.InstanceSet = new ResourceInstanceInfo[source.InstanceSet.length];
            for (int i = 0; i < source.InstanceSet.length; i++) {
                this.InstanceSet[i] = new ResourceInstanceInfo(source.InstanceSet[i]);
            }
        }
        if (source.PodNames != null) {
            this.PodNames = new String[source.PodNames.length];
            for (int i = 0; i < source.PodNames.length; i++) {
                this.PodNames[i] = new String(source.PodNames[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "TaskType", this.TaskType);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamArrayObj(map, prefix + "TaskResourceInfos.", this.TaskResourceInfos);
        this.setParamArrayObj(map, prefix + "InstanceSet.", this.InstanceSet);
        this.setParamArraySimple(map, prefix + "PodNames.", this.PodNames);

    }
}

