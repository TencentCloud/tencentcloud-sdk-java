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

public class PerformanceEvaluation extends AbstractModel {

    /**
    * <p>任务ID</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>任务名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>模型配置</p>
    */
    @SerializedName("Models")
    @Expose
    private EvalModel [] Models;

    /**
    * <p>任务描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>压测配置</p>
    */
    @SerializedName("PerformanceEvaluationConfigList")
    @Expose
    private PerformanceEvaluationConfig [] PerformanceEvaluationConfigList;

    /**
    * <p>任务资源</p>
    */
    @SerializedName("JobResource")
    @Expose
    private EvaluationResource JobResource;

    /**
    * <p>评测配置模版ID</p>
    */
    @SerializedName("EvaluationTemplateId")
    @Expose
    private String EvaluationTemplateId;

    /**
    * <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 评测失败</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>运行时长</p><p>单位：秒</p>
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * <p>失败原因</p>
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * <p>失败错误码</p>
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>创建时间</p><p>参数格式：2026-04-23 12:23:10</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间</p><p>参数格式：2026-04-23 12:23:10</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>评测事件详情</p>
    */
    @SerializedName("Events")
    @Expose
    private ObjevalEvent [] Events;

    /**
    * <p>日志查询参数</p>
    */
    @SerializedName("LogParams")
    @Expose
    private LogParam [] LogParams;

    /**
    * <p>用户uin</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>用户subuin</p>
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * <p>用户subuin名称</p>
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>评测模式</p><p>枚举值：</p><ul><li>EVALUATION_TEMPLATE：  从评测模板创建</li></ul>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>计费详情</p>
    */
    @SerializedName("BillingInfo")
    @Expose
    private String BillingInfo;

    /**
    * <p>计费状态</p>
    */
    @SerializedName("BusinessStatus")
    @Expose
    private String BusinessStatus;

    /**
    * 逻辑任务 ID；CAM / 标签资源 ID，规则与 TaskId 一致
    */
    @SerializedName("MainTaskId")
    @Expose
    private String MainTaskId;

    /**
    * 逻辑任务内的执行序号，从 1 开始
    */
    @SerializedName("ExecutionSeq")
    @Expose
    private Long ExecutionSeq;

    /**
    * 本次 execution 进入终态的时间，RFC3339；未终态时为空
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * 是否为该逻辑任务下最新 execution（冗余展示字段）
    */
    @SerializedName("IsLatest")
    @Expose
    private Boolean IsLatest;

    /**
    * 同逻辑任务下全部 execution 摘要；详情接口返回，列表仅当请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExecutionRecords")
    @Expose
    private ExecutionRecord [] ExecutionRecords;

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
     * @return Name <p>任务名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>任务名称</p>
     * @param Name <p>任务名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>模型配置</p> 
     * @return Models <p>模型配置</p>
     */
    public EvalModel [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>模型配置</p>
     * @param Models <p>模型配置</p>
     */
    public void setModels(EvalModel [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>任务描述</p> 
     * @return Description <p>任务描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>任务描述</p>
     * @param Description <p>任务描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>压测配置</p> 
     * @return PerformanceEvaluationConfigList <p>压测配置</p>
     */
    public PerformanceEvaluationConfig [] getPerformanceEvaluationConfigList() {
        return this.PerformanceEvaluationConfigList;
    }

    /**
     * Set <p>压测配置</p>
     * @param PerformanceEvaluationConfigList <p>压测配置</p>
     */
    public void setPerformanceEvaluationConfigList(PerformanceEvaluationConfig [] PerformanceEvaluationConfigList) {
        this.PerformanceEvaluationConfigList = PerformanceEvaluationConfigList;
    }

    /**
     * Get <p>任务资源</p> 
     * @return JobResource <p>任务资源</p>
     */
    public EvaluationResource getJobResource() {
        return this.JobResource;
    }

    /**
     * Set <p>任务资源</p>
     * @param JobResource <p>任务资源</p>
     */
    public void setJobResource(EvaluationResource JobResource) {
        this.JobResource = JobResource;
    }

    /**
     * Get <p>评测配置模版ID</p> 
     * @return EvaluationTemplateId <p>评测配置模版ID</p>
     */
    public String getEvaluationTemplateId() {
        return this.EvaluationTemplateId;
    }

    /**
     * Set <p>评测配置模版ID</p>
     * @param EvaluationTemplateId <p>评测配置模版ID</p>
     */
    public void setEvaluationTemplateId(String EvaluationTemplateId) {
        this.EvaluationTemplateId = EvaluationTemplateId;
    }

    /**
     * Get <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 评测失败</li></ul> 
     * @return Status <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 评测失败</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 评测失败</li></ul>
     * @param Status <p>评测状态</p><p>枚举值：</p><ul><li>FAILED： 评测失败</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>运行时长</p><p>单位：秒</p> 
     * @return DurationInSeconds <p>运行时长</p><p>单位：秒</p>
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set <p>运行时长</p><p>单位：秒</p>
     * @param DurationInSeconds <p>运行时长</p><p>单位：秒</p>
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get <p>失败原因</p> 
     * @return FailureReason <p>失败原因</p>
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>失败原因</p>
     * @param FailureReason <p>失败原因</p>
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get <p>失败错误码</p> 
     * @return FailureCode <p>失败错误码</p>
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>失败错误码</p>
     * @param FailureCode <p>失败错误码</p>
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>创建时间</p><p>参数格式：2026-04-23 12:23:10</p> 
     * @return CreateTime <p>创建时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p><p>参数格式：2026-04-23 12:23:10</p>
     * @param CreateTime <p>创建时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间</p><p>参数格式：2026-04-23 12:23:10</p> 
     * @return UpdateTime <p>更新时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p><p>参数格式：2026-04-23 12:23:10</p>
     * @param UpdateTime <p>更新时间</p><p>参数格式：2026-04-23 12:23:10</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>评测事件详情</p> 
     * @return Events <p>评测事件详情</p>
     */
    public ObjevalEvent [] getEvents() {
        return this.Events;
    }

    /**
     * Set <p>评测事件详情</p>
     * @param Events <p>评测事件详情</p>
     */
    public void setEvents(ObjevalEvent [] Events) {
        this.Events = Events;
    }

    /**
     * Get <p>日志查询参数</p> 
     * @return LogParams <p>日志查询参数</p>
     */
    public LogParam [] getLogParams() {
        return this.LogParams;
    }

    /**
     * Set <p>日志查询参数</p>
     * @param LogParams <p>日志查询参数</p>
     */
    public void setLogParams(LogParam [] LogParams) {
        this.LogParams = LogParams;
    }

    /**
     * Get <p>用户uin</p> 
     * @return Uin <p>用户uin</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>用户uin</p>
     * @param Uin <p>用户uin</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>用户subuin</p> 
     * @return SubUin <p>用户subuin</p>
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>用户subuin</p>
     * @param SubUin <p>用户subuin</p>
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>用户subuin名称</p> 
     * @return SubUinName <p>用户subuin名称</p>
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set <p>用户subuin名称</p>
     * @param SubUinName <p>用户subuin名称</p>
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get <p>地域</p> 
     * @return Region <p>地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
     * @param Region <p>地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>评测模式</p><p>枚举值：</p><ul><li>EVALUATION_TEMPLATE：  从评测模板创建</li></ul> 
     * @return Mode <p>评测模式</p><p>枚举值：</p><ul><li>EVALUATION_TEMPLATE：  从评测模板创建</li></ul>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>评测模式</p><p>枚举值：</p><ul><li>EVALUATION_TEMPLATE：  从评测模板创建</li></ul>
     * @param Mode <p>评测模式</p><p>枚举值：</p><ul><li>EVALUATION_TEMPLATE：  从评测模板创建</li></ul>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>计费详情</p> 
     * @return BillingInfo <p>计费详情</p>
     */
    public String getBillingInfo() {
        return this.BillingInfo;
    }

    /**
     * Set <p>计费详情</p>
     * @param BillingInfo <p>计费详情</p>
     */
    public void setBillingInfo(String BillingInfo) {
        this.BillingInfo = BillingInfo;
    }

    /**
     * Get <p>计费状态</p> 
     * @return BusinessStatus <p>计费状态</p>
     */
    public String getBusinessStatus() {
        return this.BusinessStatus;
    }

    /**
     * Set <p>计费状态</p>
     * @param BusinessStatus <p>计费状态</p>
     */
    public void setBusinessStatus(String BusinessStatus) {
        this.BusinessStatus = BusinessStatus;
    }

    /**
     * Get 逻辑任务 ID；CAM / 标签资源 ID，规则与 TaskId 一致 
     * @return MainTaskId 逻辑任务 ID；CAM / 标签资源 ID，规则与 TaskId 一致
     */
    public String getMainTaskId() {
        return this.MainTaskId;
    }

    /**
     * Set 逻辑任务 ID；CAM / 标签资源 ID，规则与 TaskId 一致
     * @param MainTaskId 逻辑任务 ID；CAM / 标签资源 ID，规则与 TaskId 一致
     */
    public void setMainTaskId(String MainTaskId) {
        this.MainTaskId = MainTaskId;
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
     * Get 本次 execution 进入终态的时间，RFC3339；未终态时为空 
     * @return EndTime 本次 execution 进入终态的时间，RFC3339；未终态时为空
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set 本次 execution 进入终态的时间，RFC3339；未终态时为空
     * @param EndTime 本次 execution 进入终态的时间，RFC3339；未终态时为空
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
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

    /**
     * Get 同逻辑任务下全部 execution 摘要；详情接口返回，列表仅当请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExecutionRecords 同逻辑任务下全部 execution 摘要；详情接口返回，列表仅当请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ExecutionRecord [] getExecutionRecords() {
        return this.ExecutionRecords;
    }

    /**
     * Set 同逻辑任务下全部 execution 摘要；详情接口返回，列表仅当请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExecutionRecords 同逻辑任务下全部 execution 摘要；详情接口返回，列表仅当请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExecutionRecords(ExecutionRecord [] ExecutionRecords) {
        this.ExecutionRecords = ExecutionRecords;
    }

    public PerformanceEvaluation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceEvaluation(PerformanceEvaluation source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Models != null) {
            this.Models = new EvalModel[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new EvalModel(source.Models[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.PerformanceEvaluationConfigList != null) {
            this.PerformanceEvaluationConfigList = new PerformanceEvaluationConfig[source.PerformanceEvaluationConfigList.length];
            for (int i = 0; i < source.PerformanceEvaluationConfigList.length; i++) {
                this.PerformanceEvaluationConfigList[i] = new PerformanceEvaluationConfig(source.PerformanceEvaluationConfigList[i]);
            }
        }
        if (source.JobResource != null) {
            this.JobResource = new EvaluationResource(source.JobResource);
        }
        if (source.EvaluationTemplateId != null) {
            this.EvaluationTemplateId = new String(source.EvaluationTemplateId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Events != null) {
            this.Events = new ObjevalEvent[source.Events.length];
            for (int i = 0; i < source.Events.length; i++) {
                this.Events[i] = new ObjevalEvent(source.Events[i]);
            }
        }
        if (source.LogParams != null) {
            this.LogParams = new LogParam[source.LogParams.length];
            for (int i = 0; i < source.LogParams.length; i++) {
                this.LogParams[i] = new LogParam(source.LogParams[i]);
            }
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
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.BillingInfo != null) {
            this.BillingInfo = new String(source.BillingInfo);
        }
        if (source.BusinessStatus != null) {
            this.BusinessStatus = new String(source.BusinessStatus);
        }
        if (source.MainTaskId != null) {
            this.MainTaskId = new String(source.MainTaskId);
        }
        if (source.ExecutionSeq != null) {
            this.ExecutionSeq = new Long(source.ExecutionSeq);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.IsLatest != null) {
            this.IsLatest = new Boolean(source.IsLatest);
        }
        if (source.ExecutionRecords != null) {
            this.ExecutionRecords = new ExecutionRecord[source.ExecutionRecords.length];
            for (int i = 0; i < source.ExecutionRecords.length; i++) {
                this.ExecutionRecords[i] = new ExecutionRecord(source.ExecutionRecords[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "PerformanceEvaluationConfigList.", this.PerformanceEvaluationConfigList);
        this.setParamObj(map, prefix + "JobResource.", this.JobResource);
        this.setParamSimple(map, prefix + "EvaluationTemplateId", this.EvaluationTemplateId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArrayObj(map, prefix + "Events.", this.Events);
        this.setParamArrayObj(map, prefix + "LogParams.", this.LogParams);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "BillingInfo", this.BillingInfo);
        this.setParamSimple(map, prefix + "BusinessStatus", this.BusinessStatus);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "ExecutionRecords.", this.ExecutionRecords);

    }
}

