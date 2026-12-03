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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyScheduleRequest extends AbstractModel {

    /**
    * <p>编排唯一标识。</p>
    */
    @SerializedName("ScheduleId")
    @Expose
    private Long ScheduleId;

    /**
    * <p>编排名称。</p>
    */
    @SerializedName("ScheduleName")
    @Expose
    private String ScheduleName;

    /**
    * <p>编排绑定的触发规则。</p>
    */
    @SerializedName("Trigger")
    @Expose
    private WorkflowTrigger Trigger;

    /**
    * <p>编排任务列表。<br>注意：内部不允许部分更新，如果需要更新需全量提交编排任务列表。</p>
    */
    @SerializedName("Activities")
    @Expose
    private Activity [] Activities;

    /**
    * <p>媒体处理的文件输出存储位置。</p>
    */
    @SerializedName("OutputStorage")
    @Expose
    private TaskOutputStorage OutputStorage;

    /**
    * <p>媒体处理生成的文件输出的目标目录，必须以 / 开头和结尾。<br>注意：如果设置为空，则表示取消老配置的OutputDir值。</p>
    */
    @SerializedName("OutputDir")
    @Expose
    private String OutputDir;

    /**
    * <p>任务的事件通知配置。</p>
    */
    @SerializedName("TaskNotifyConfig")
    @Expose
    private TaskNotifyConfig TaskNotifyConfig;

    /**
    * <p>资源ID，需要保证对应资源是开启状态。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get <p>编排唯一标识。</p> 
     * @return ScheduleId <p>编排唯一标识。</p>
     */
    public Long getScheduleId() {
        return this.ScheduleId;
    }

    /**
     * Set <p>编排唯一标识。</p>
     * @param ScheduleId <p>编排唯一标识。</p>
     */
    public void setScheduleId(Long ScheduleId) {
        this.ScheduleId = ScheduleId;
    }

    /**
     * Get <p>编排名称。</p> 
     * @return ScheduleName <p>编排名称。</p>
     */
    public String getScheduleName() {
        return this.ScheduleName;
    }

    /**
     * Set <p>编排名称。</p>
     * @param ScheduleName <p>编排名称。</p>
     */
    public void setScheduleName(String ScheduleName) {
        this.ScheduleName = ScheduleName;
    }

    /**
     * Get <p>编排绑定的触发规则。</p> 
     * @return Trigger <p>编排绑定的触发规则。</p>
     */
    public WorkflowTrigger getTrigger() {
        return this.Trigger;
    }

    /**
     * Set <p>编排绑定的触发规则。</p>
     * @param Trigger <p>编排绑定的触发规则。</p>
     */
    public void setTrigger(WorkflowTrigger Trigger) {
        this.Trigger = Trigger;
    }

    /**
     * Get <p>编排任务列表。<br>注意：内部不允许部分更新，如果需要更新需全量提交编排任务列表。</p> 
     * @return Activities <p>编排任务列表。<br>注意：内部不允许部分更新，如果需要更新需全量提交编排任务列表。</p>
     */
    public Activity [] getActivities() {
        return this.Activities;
    }

    /**
     * Set <p>编排任务列表。<br>注意：内部不允许部分更新，如果需要更新需全量提交编排任务列表。</p>
     * @param Activities <p>编排任务列表。<br>注意：内部不允许部分更新，如果需要更新需全量提交编排任务列表。</p>
     */
    public void setActivities(Activity [] Activities) {
        this.Activities = Activities;
    }

    /**
     * Get <p>媒体处理的文件输出存储位置。</p> 
     * @return OutputStorage <p>媒体处理的文件输出存储位置。</p>
     */
    public TaskOutputStorage getOutputStorage() {
        return this.OutputStorage;
    }

    /**
     * Set <p>媒体处理的文件输出存储位置。</p>
     * @param OutputStorage <p>媒体处理的文件输出存储位置。</p>
     */
    public void setOutputStorage(TaskOutputStorage OutputStorage) {
        this.OutputStorage = OutputStorage;
    }

    /**
     * Get <p>媒体处理生成的文件输出的目标目录，必须以 / 开头和结尾。<br>注意：如果设置为空，则表示取消老配置的OutputDir值。</p> 
     * @return OutputDir <p>媒体处理生成的文件输出的目标目录，必须以 / 开头和结尾。<br>注意：如果设置为空，则表示取消老配置的OutputDir值。</p>
     */
    public String getOutputDir() {
        return this.OutputDir;
    }

    /**
     * Set <p>媒体处理生成的文件输出的目标目录，必须以 / 开头和结尾。<br>注意：如果设置为空，则表示取消老配置的OutputDir值。</p>
     * @param OutputDir <p>媒体处理生成的文件输出的目标目录，必须以 / 开头和结尾。<br>注意：如果设置为空，则表示取消老配置的OutputDir值。</p>
     */
    public void setOutputDir(String OutputDir) {
        this.OutputDir = OutputDir;
    }

    /**
     * Get <p>任务的事件通知配置。</p> 
     * @return TaskNotifyConfig <p>任务的事件通知配置。</p>
     */
    public TaskNotifyConfig getTaskNotifyConfig() {
        return this.TaskNotifyConfig;
    }

    /**
     * Set <p>任务的事件通知配置。</p>
     * @param TaskNotifyConfig <p>任务的事件通知配置。</p>
     */
    public void setTaskNotifyConfig(TaskNotifyConfig TaskNotifyConfig) {
        this.TaskNotifyConfig = TaskNotifyConfig;
    }

    /**
     * Get <p>资源ID，需要保证对应资源是开启状态。</p> 
     * @return ResourceId <p>资源ID，需要保证对应资源是开启状态。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源ID，需要保证对应资源是开启状态。</p>
     * @param ResourceId <p>资源ID，需要保证对应资源是开启状态。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public ModifyScheduleRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyScheduleRequest(ModifyScheduleRequest source) {
        if (source.ScheduleId != null) {
            this.ScheduleId = new Long(source.ScheduleId);
        }
        if (source.ScheduleName != null) {
            this.ScheduleName = new String(source.ScheduleName);
        }
        if (source.Trigger != null) {
            this.Trigger = new WorkflowTrigger(source.Trigger);
        }
        if (source.Activities != null) {
            this.Activities = new Activity[source.Activities.length];
            for (int i = 0; i < source.Activities.length; i++) {
                this.Activities[i] = new Activity(source.Activities[i]);
            }
        }
        if (source.OutputStorage != null) {
            this.OutputStorage = new TaskOutputStorage(source.OutputStorage);
        }
        if (source.OutputDir != null) {
            this.OutputDir = new String(source.OutputDir);
        }
        if (source.TaskNotifyConfig != null) {
            this.TaskNotifyConfig = new TaskNotifyConfig(source.TaskNotifyConfig);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScheduleId", this.ScheduleId);
        this.setParamSimple(map, prefix + "ScheduleName", this.ScheduleName);
        this.setParamObj(map, prefix + "Trigger.", this.Trigger);
        this.setParamArrayObj(map, prefix + "Activities.", this.Activities);
        this.setParamObj(map, prefix + "OutputStorage.", this.OutputStorage);
        this.setParamSimple(map, prefix + "OutputDir", this.OutputDir);
        this.setParamObj(map, prefix + "TaskNotifyConfig.", this.TaskNotifyConfig);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

