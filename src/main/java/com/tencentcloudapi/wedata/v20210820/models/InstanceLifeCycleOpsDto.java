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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InstanceLifeCycleOpsDto extends AbstractModel {

    /**
    * <p>任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>任务名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>数据时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CurRunDate")
    @Expose
    private String CurRunDate;

    /**
    * <p>实例生命次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LifeRound")
    @Expose
    private Long LifeRound;

    /**
    * <p>运行类型 重跑/补录/周期/非周期</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RunType")
    @Expose
    private String RunType;

    /**
    * <p>重跑次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tries")
    @Expose
    private Long Tries;

    /**
    * <p>实例生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceLifeDetailDtoList")
    @Expose
    private InstanceLifeDetailDto [] InstanceLifeDetailDtoList;

    /**
    * <p>Runner运行状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RunnerState")
    @Expose
    private String RunnerState;

    /**
    * <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorDesc")
    @Expose
    private String ErrorDesc;

    /**
    * <p>错误告警级别</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorCodeLevel")
    @Expose
    private String ErrorCodeLevel;

    /**
    * <p>实例日志简略信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceLogListOpsDto")
    @Expose
    private InstanceLogInfo InstanceLogListOpsDto;

    /**
    * <p>实例状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceState")
    @Expose
    private String InstanceState;

    /**
    * <p>调度运行方式, 0: 周期调度, 1: 空跑调度</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ScheduleRunType")
    @Expose
    private Long ScheduleRunType;

    /**
    * <p>统一执行平台，下发执行Id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExecutionJobId")
    @Expose
    private String ExecutionJobId;

    /**
    * <p>实例运行类型: 0: 普通运行, 1: 空跑运行</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceRunType")
    @Expose
    private Long InstanceRunType;

    /**
    * <p>实例当前总生命周期数</p>
    */
    @SerializedName("TotalLifeRound")
    @Expose
    private Long TotalLifeRound;

    /**
    * <p>任务类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskType")
    @Expose
    private TaskTypeOpsDto TaskType;

    /**
    * <p>资源组id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroup")
    @Expose
    private String ResourceGroup;

    /**
    * <p>Serverless 资源规格（CU）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ServerlessResourceSpec")
    @Expose
    private String ServerlessResourceSpec;

    /**
    * <p>Serverless 镜像 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ServerlessImageId")
    @Expose
    private String ServerlessImageId;

    /**
    * <p>Serverless 镜像名称，按镜像 ID 查询执行平台最新值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ServerlessImageName")
    @Expose
    private String ServerlessImageName;

    /**
     * Get <p>任务id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId <p>任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId <p>任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>任务名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskName <p>任务名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>任务名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskName <p>任务名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>数据时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CurRunDate <p>数据时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCurRunDate() {
        return this.CurRunDate;
    }

    /**
     * Set <p>数据时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CurRunDate <p>数据时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCurRunDate(String CurRunDate) {
        this.CurRunDate = CurRunDate;
    }

    /**
     * Get <p>实例生命次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LifeRound <p>实例生命次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getLifeRound() {
        return this.LifeRound;
    }

    /**
     * Set <p>实例生命次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LifeRound <p>实例生命次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLifeRound(Long LifeRound) {
        this.LifeRound = LifeRound;
    }

    /**
     * Get <p>运行类型 重跑/补录/周期/非周期</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RunType <p>运行类型 重跑/补录/周期/非周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRunType() {
        return this.RunType;
    }

    /**
     * Set <p>运行类型 重跑/补录/周期/非周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RunType <p>运行类型 重跑/补录/周期/非周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunType(String RunType) {
        this.RunType = RunType;
    }

    /**
     * Get <p>重跑次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tries <p>重跑次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTries() {
        return this.Tries;
    }

    /**
     * Set <p>重跑次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tries <p>重跑次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTries(Long Tries) {
        this.Tries = Tries;
    }

    /**
     * Get <p>实例生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceLifeDetailDtoList <p>实例生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public InstanceLifeDetailDto [] getInstanceLifeDetailDtoList() {
        return this.InstanceLifeDetailDtoList;
    }

    /**
     * Set <p>实例生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceLifeDetailDtoList <p>实例生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceLifeDetailDtoList(InstanceLifeDetailDto [] InstanceLifeDetailDtoList) {
        this.InstanceLifeDetailDtoList = InstanceLifeDetailDtoList;
    }

    /**
     * Get <p>Runner运行状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RunnerState <p>Runner运行状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRunnerState() {
        return this.RunnerState;
    }

    /**
     * Set <p>Runner运行状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RunnerState <p>Runner运行状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunnerState(String RunnerState) {
        this.RunnerState = RunnerState;
    }

    /**
     * Get <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorDesc <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getErrorDesc() {
        return this.ErrorDesc;
    }

    /**
     * Set <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorDesc <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorDesc(String ErrorDesc) {
        this.ErrorDesc = ErrorDesc;
    }

    /**
     * Get <p>错误告警级别</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorCodeLevel <p>错误告警级别</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getErrorCodeLevel() {
        return this.ErrorCodeLevel;
    }

    /**
     * Set <p>错误告警级别</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorCodeLevel <p>错误告警级别</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorCodeLevel(String ErrorCodeLevel) {
        this.ErrorCodeLevel = ErrorCodeLevel;
    }

    /**
     * Get <p>实例日志简略信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceLogListOpsDto <p>实例日志简略信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public InstanceLogInfo getInstanceLogListOpsDto() {
        return this.InstanceLogListOpsDto;
    }

    /**
     * Set <p>实例日志简略信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceLogListOpsDto <p>实例日志简略信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceLogListOpsDto(InstanceLogInfo InstanceLogListOpsDto) {
        this.InstanceLogListOpsDto = InstanceLogListOpsDto;
    }

    /**
     * Get <p>实例状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceState <p>实例状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceState() {
        return this.InstanceState;
    }

    /**
     * Set <p>实例状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceState <p>实例状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceState(String InstanceState) {
        this.InstanceState = InstanceState;
    }

    /**
     * Get <p>调度运行方式, 0: 周期调度, 1: 空跑调度</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ScheduleRunType <p>调度运行方式, 0: 周期调度, 1: 空跑调度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getScheduleRunType() {
        return this.ScheduleRunType;
    }

    /**
     * Set <p>调度运行方式, 0: 周期调度, 1: 空跑调度</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ScheduleRunType <p>调度运行方式, 0: 周期调度, 1: 空跑调度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScheduleRunType(Long ScheduleRunType) {
        this.ScheduleRunType = ScheduleRunType;
    }

    /**
     * Get <p>统一执行平台，下发执行Id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExecutionJobId <p>统一执行平台，下发执行Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getExecutionJobId() {
        return this.ExecutionJobId;
    }

    /**
     * Set <p>统一执行平台，下发执行Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExecutionJobId <p>统一执行平台，下发执行Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExecutionJobId(String ExecutionJobId) {
        this.ExecutionJobId = ExecutionJobId;
    }

    /**
     * Get <p>实例运行类型: 0: 普通运行, 1: 空跑运行</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceRunType <p>实例运行类型: 0: 普通运行, 1: 空跑运行</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getInstanceRunType() {
        return this.InstanceRunType;
    }

    /**
     * Set <p>实例运行类型: 0: 普通运行, 1: 空跑运行</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceRunType <p>实例运行类型: 0: 普通运行, 1: 空跑运行</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceRunType(Long InstanceRunType) {
        this.InstanceRunType = InstanceRunType;
    }

    /**
     * Get <p>实例当前总生命周期数</p> 
     * @return TotalLifeRound <p>实例当前总生命周期数</p>
     */
    public Long getTotalLifeRound() {
        return this.TotalLifeRound;
    }

    /**
     * Set <p>实例当前总生命周期数</p>
     * @param TotalLifeRound <p>实例当前总生命周期数</p>
     */
    public void setTotalLifeRound(Long TotalLifeRound) {
        this.TotalLifeRound = TotalLifeRound;
    }

    /**
     * Get <p>任务类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskType <p>任务类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TaskTypeOpsDto getTaskType() {
        return this.TaskType;
    }

    /**
     * Set <p>任务类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskType <p>任务类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskType(TaskTypeOpsDto TaskType) {
        this.TaskType = TaskType;
    }

    /**
     * Get <p>资源组id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroup <p>资源组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceGroup() {
        return this.ResourceGroup;
    }

    /**
     * Set <p>资源组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroup <p>资源组id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroup(String ResourceGroup) {
        this.ResourceGroup = ResourceGroup;
    }

    /**
     * Get <p>Serverless 资源规格（CU）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ServerlessResourceSpec <p>Serverless 资源规格（CU）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getServerlessResourceSpec() {
        return this.ServerlessResourceSpec;
    }

    /**
     * Set <p>Serverless 资源规格（CU）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ServerlessResourceSpec <p>Serverless 资源规格（CU）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServerlessResourceSpec(String ServerlessResourceSpec) {
        this.ServerlessResourceSpec = ServerlessResourceSpec;
    }

    /**
     * Get <p>Serverless 镜像 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ServerlessImageId <p>Serverless 镜像 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getServerlessImageId() {
        return this.ServerlessImageId;
    }

    /**
     * Set <p>Serverless 镜像 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ServerlessImageId <p>Serverless 镜像 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServerlessImageId(String ServerlessImageId) {
        this.ServerlessImageId = ServerlessImageId;
    }

    /**
     * Get <p>Serverless 镜像名称，按镜像 ID 查询执行平台最新值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ServerlessImageName <p>Serverless 镜像名称，按镜像 ID 查询执行平台最新值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getServerlessImageName() {
        return this.ServerlessImageName;
    }

    /**
     * Set <p>Serverless 镜像名称，按镜像 ID 查询执行平台最新值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ServerlessImageName <p>Serverless 镜像名称，按镜像 ID 查询执行平台最新值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setServerlessImageName(String ServerlessImageName) {
        this.ServerlessImageName = ServerlessImageName;
    }

    public InstanceLifeCycleOpsDto() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceLifeCycleOpsDto(InstanceLifeCycleOpsDto source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.CurRunDate != null) {
            this.CurRunDate = new String(source.CurRunDate);
        }
        if (source.LifeRound != null) {
            this.LifeRound = new Long(source.LifeRound);
        }
        if (source.RunType != null) {
            this.RunType = new String(source.RunType);
        }
        if (source.Tries != null) {
            this.Tries = new Long(source.Tries);
        }
        if (source.InstanceLifeDetailDtoList != null) {
            this.InstanceLifeDetailDtoList = new InstanceLifeDetailDto[source.InstanceLifeDetailDtoList.length];
            for (int i = 0; i < source.InstanceLifeDetailDtoList.length; i++) {
                this.InstanceLifeDetailDtoList[i] = new InstanceLifeDetailDto(source.InstanceLifeDetailDtoList[i]);
            }
        }
        if (source.RunnerState != null) {
            this.RunnerState = new String(source.RunnerState);
        }
        if (source.ErrorDesc != null) {
            this.ErrorDesc = new String(source.ErrorDesc);
        }
        if (source.ErrorCodeLevel != null) {
            this.ErrorCodeLevel = new String(source.ErrorCodeLevel);
        }
        if (source.InstanceLogListOpsDto != null) {
            this.InstanceLogListOpsDto = new InstanceLogInfo(source.InstanceLogListOpsDto);
        }
        if (source.InstanceState != null) {
            this.InstanceState = new String(source.InstanceState);
        }
        if (source.ScheduleRunType != null) {
            this.ScheduleRunType = new Long(source.ScheduleRunType);
        }
        if (source.ExecutionJobId != null) {
            this.ExecutionJobId = new String(source.ExecutionJobId);
        }
        if (source.InstanceRunType != null) {
            this.InstanceRunType = new Long(source.InstanceRunType);
        }
        if (source.TotalLifeRound != null) {
            this.TotalLifeRound = new Long(source.TotalLifeRound);
        }
        if (source.TaskType != null) {
            this.TaskType = new TaskTypeOpsDto(source.TaskType);
        }
        if (source.ResourceGroup != null) {
            this.ResourceGroup = new String(source.ResourceGroup);
        }
        if (source.ServerlessResourceSpec != null) {
            this.ServerlessResourceSpec = new String(source.ServerlessResourceSpec);
        }
        if (source.ServerlessImageId != null) {
            this.ServerlessImageId = new String(source.ServerlessImageId);
        }
        if (source.ServerlessImageName != null) {
            this.ServerlessImageName = new String(source.ServerlessImageName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "CurRunDate", this.CurRunDate);
        this.setParamSimple(map, prefix + "LifeRound", this.LifeRound);
        this.setParamSimple(map, prefix + "RunType", this.RunType);
        this.setParamSimple(map, prefix + "Tries", this.Tries);
        this.setParamArrayObj(map, prefix + "InstanceLifeDetailDtoList.", this.InstanceLifeDetailDtoList);
        this.setParamSimple(map, prefix + "RunnerState", this.RunnerState);
        this.setParamSimple(map, prefix + "ErrorDesc", this.ErrorDesc);
        this.setParamSimple(map, prefix + "ErrorCodeLevel", this.ErrorCodeLevel);
        this.setParamObj(map, prefix + "InstanceLogListOpsDto.", this.InstanceLogListOpsDto);
        this.setParamSimple(map, prefix + "InstanceState", this.InstanceState);
        this.setParamSimple(map, prefix + "ScheduleRunType", this.ScheduleRunType);
        this.setParamSimple(map, prefix + "ExecutionJobId", this.ExecutionJobId);
        this.setParamSimple(map, prefix + "InstanceRunType", this.InstanceRunType);
        this.setParamSimple(map, prefix + "TotalLifeRound", this.TotalLifeRound);
        this.setParamObj(map, prefix + "TaskType.", this.TaskType);
        this.setParamSimple(map, prefix + "ResourceGroup", this.ResourceGroup);
        this.setParamSimple(map, prefix + "ServerlessResourceSpec", this.ServerlessResourceSpec);
        this.setParamSimple(map, prefix + "ServerlessImageId", this.ServerlessImageId);
        this.setParamSimple(map, prefix + "ServerlessImageName", this.ServerlessImageName);

    }
}

