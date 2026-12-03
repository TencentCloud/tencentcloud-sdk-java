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

public class ObjectiveEvaluation extends AbstractModel {

    /**
    * 任务ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 评测名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 进度
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Progress")
    @Expose
    private Float Progress;

    /**
    * 状态
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    *  失败原因
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * 创建时间
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 计费与资源
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Resources")
    @Expose
    private ResourceInfo Resources;

    /**
    * 资源类型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * 资源组名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroupName")
    @Expose
    private String ResourceGroupName;

    /**
    * 错误码
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * 计费信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BillingInfo")
    @Expose
    private String BillingInfo;

    /**
    * 计费状态
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessStatus")
    @Expose
    private String BusinessStatus;

    /**
    * 评测的模型列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Models")
    @Expose
    private EvalModel [] Models;

    /**
    * 评测集
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Datasets")
    @Expose
    private SimpleCFSConfig [] Datasets;

    /**
    * 评测的开源数据集
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationSuites")
    @Expose
    private String [] EvaluationSuites;

    /**
    * 标签
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * 资源组类型
    */
    @SerializedName("ResourceGroupSWType")
    @Expose
    private String ResourceGroupSWType;

    /**
    * 已运行时长（秒）
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * 部署类型
    */
    @SerializedName("DeployType")
    @Expose
    private String DeployType;

    /**
    * 单副本下的实例数，仅在部署类型为DIST时生效，默认1
    */
    @SerializedName("InstancePerReplicas")
    @Expose
    private Long InstancePerReplicas;

    /**
    * Uin
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * SubUin
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * SubUinName
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * Region
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * 评测进度详情
    */
    @SerializedName("Events")
    @Expose
    private ObjevalEvent [] Events;

    /**
    * 后付费资源信息
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * TRAIN
    */
    @SerializedName("CreateSource")
    @Expose
    private String CreateSource;

    /**
    * 评测进度
    */
    @SerializedName("JudgingProgress")
    @Expose
    private Float JudgingProgress;

    /**
    * 模型第一个评测集完成的时间
    */
    @SerializedName("FirstCompletionTime")
    @Expose
    private String FirstCompletionTime;

    /**
    * 评测模式
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * 评测脚本资源
    */
    @SerializedName("JobResource")
    @Expose
    private EvaluationResource JobResource;

    /**
    * 评测模板，当 Mode == EVALUATION_TEMPLATE 时返回
    */
    @SerializedName("EvaluationTemplate")
    @Expose
    private EvaluationTemplate EvaluationTemplate;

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
    * 同逻辑任务下全部 execution 摘要；仅当列表请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ExecutionRecords")
    @Expose
    private ExecutionRecord [] ExecutionRecords;

    /**
    * <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p>
    */
    @SerializedName("ResourceSupplyAttribute")
    @Expose
    private ResourceSupplyAttribute ResourceSupplyAttribute;

    /**
    * 资源所属工作空间 ID，默认空间为 "0"
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
     * Get 任务ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId 任务ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 任务ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId 任务ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 评测名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 评测名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 进度
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Progress 进度
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getProgress() {
        return this.Progress;
    }

    /**
     * Set 进度
注意：此字段可能返回 null，表示取不到有效值。
     * @param Progress 进度
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProgress(Float Progress) {
        this.Progress = Progress;
    }

    /**
     * Get 状态
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status 状态
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 状态
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status 状态
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get  失败原因
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureReason  失败原因
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set  失败原因
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureReason  失败原因
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get 创建时间
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime 创建时间
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 计费与资源
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChargeType 计费与资源
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set 计费与资源
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChargeType 计费与资源
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroupId 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroupId 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Resources 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     * @param Resources 计费与资源 
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResources(ResourceInfo Resources) {
        this.Resources = Resources;
    }

    /**
     * Get 资源类型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceType 资源类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set 资源类型
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceType 资源类型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get 资源组名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroupName 资源组名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceGroupName() {
        return this.ResourceGroupName;
    }

    /**
     * Set 资源组名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroupName 资源组名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroupName(String ResourceGroupName) {
        this.ResourceGroupName = ResourceGroupName;
    }

    /**
     * Get 错误码
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureCode 错误码
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set 错误码
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureCode 错误码
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get 计费信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BillingInfo 计费信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBillingInfo() {
        return this.BillingInfo;
    }

    /**
     * Set 计费信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param BillingInfo 计费信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBillingInfo(String BillingInfo) {
        this.BillingInfo = BillingInfo;
    }

    /**
     * Get 计费状态
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessStatus 计费状态
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBusinessStatus() {
        return this.BusinessStatus;
    }

    /**
     * Set 计费状态
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessStatus 计费状态
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessStatus(String BusinessStatus) {
        this.BusinessStatus = BusinessStatus;
    }

    /**
     * Get 评测的模型列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models 评测的模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel [] getModels() {
        return this.Models;
    }

    /**
     * Set 评测的模型列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models 评测的模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModels(EvalModel [] Models) {
        this.Models = Models;
    }

    /**
     * Get 评测集
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Datasets 评测集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleCFSConfig [] getDatasets() {
        return this.Datasets;
    }

    /**
     * Set 评测集
注意：此字段可能返回 null，表示取不到有效值。
     * @param Datasets 评测集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasets(SimpleCFSConfig [] Datasets) {
        this.Datasets = Datasets;
    }

    /**
     * Get 评测的开源数据集
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationSuites 评测的开源数据集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getEvaluationSuites() {
        return this.EvaluationSuites;
    }

    /**
     * Set 评测的开源数据集
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationSuites 评测的开源数据集
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationSuites(String [] EvaluationSuites) {
        this.EvaluationSuites = EvaluationSuites;
    }

    /**
     * Get 标签
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags 标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags 标签
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 资源组类型 
     * @return ResourceGroupSWType 资源组类型
     */
    public String getResourceGroupSWType() {
        return this.ResourceGroupSWType;
    }

    /**
     * Set 资源组类型
     * @param ResourceGroupSWType 资源组类型
     */
    public void setResourceGroupSWType(String ResourceGroupSWType) {
        this.ResourceGroupSWType = ResourceGroupSWType;
    }

    /**
     * Get 已运行时长（秒） 
     * @return DurationInSeconds 已运行时长（秒）
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set 已运行时长（秒）
     * @param DurationInSeconds 已运行时长（秒）
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get 部署类型 
     * @return DeployType 部署类型
     */
    public String getDeployType() {
        return this.DeployType;
    }

    /**
     * Set 部署类型
     * @param DeployType 部署类型
     */
    public void setDeployType(String DeployType) {
        this.DeployType = DeployType;
    }

    /**
     * Get 单副本下的实例数，仅在部署类型为DIST时生效，默认1 
     * @return InstancePerReplicas 单副本下的实例数，仅在部署类型为DIST时生效，默认1
     */
    public Long getInstancePerReplicas() {
        return this.InstancePerReplicas;
    }

    /**
     * Set 单副本下的实例数，仅在部署类型为DIST时生效，默认1
     * @param InstancePerReplicas 单副本下的实例数，仅在部署类型为DIST时生效，默认1
     */
    public void setInstancePerReplicas(Long InstancePerReplicas) {
        this.InstancePerReplicas = InstancePerReplicas;
    }

    /**
     * Get Uin 
     * @return Uin Uin
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set Uin
     * @param Uin Uin
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get SubUin 
     * @return SubUin SubUin
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set SubUin
     * @param SubUin SubUin
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get SubUinName 
     * @return SubUinName SubUinName
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set SubUinName
     * @param SubUinName SubUinName
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get Region 
     * @return Region Region
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set Region
     * @param Region Region
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get 评测进度详情 
     * @return Events 评测进度详情
     */
    public ObjevalEvent [] getEvents() {
        return this.Events;
    }

    /**
     * Set 评测进度详情
     * @param Events 评测进度详情
     */
    public void setEvents(ObjevalEvent [] Events) {
        this.Events = Events;
    }

    /**
     * Get 后付费资源信息 
     * @return InstanceTypeAlias 后付费资源信息
     */
    public String getInstanceTypeAlias() {
        return this.InstanceTypeAlias;
    }

    /**
     * Set 后付费资源信息
     * @param InstanceTypeAlias 后付费资源信息
     */
    public void setInstanceTypeAlias(String InstanceTypeAlias) {
        this.InstanceTypeAlias = InstanceTypeAlias;
    }

    /**
     * Get TRAIN 
     * @return CreateSource TRAIN
     */
    public String getCreateSource() {
        return this.CreateSource;
    }

    /**
     * Set TRAIN
     * @param CreateSource TRAIN
     */
    public void setCreateSource(String CreateSource) {
        this.CreateSource = CreateSource;
    }

    /**
     * Get 评测进度 
     * @return JudgingProgress 评测进度
     */
    public Float getJudgingProgress() {
        return this.JudgingProgress;
    }

    /**
     * Set 评测进度
     * @param JudgingProgress 评测进度
     */
    public void setJudgingProgress(Float JudgingProgress) {
        this.JudgingProgress = JudgingProgress;
    }

    /**
     * Get 模型第一个评测集完成的时间 
     * @return FirstCompletionTime 模型第一个评测集完成的时间
     */
    public String getFirstCompletionTime() {
        return this.FirstCompletionTime;
    }

    /**
     * Set 模型第一个评测集完成的时间
     * @param FirstCompletionTime 模型第一个评测集完成的时间
     */
    public void setFirstCompletionTime(String FirstCompletionTime) {
        this.FirstCompletionTime = FirstCompletionTime;
    }

    /**
     * Get 评测模式 
     * @return Mode 评测模式
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set 评测模式
     * @param Mode 评测模式
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get 评测脚本资源 
     * @return JobResource 评测脚本资源
     */
    public EvaluationResource getJobResource() {
        return this.JobResource;
    }

    /**
     * Set 评测脚本资源
     * @param JobResource 评测脚本资源
     */
    public void setJobResource(EvaluationResource JobResource) {
        this.JobResource = JobResource;
    }

    /**
     * Get 评测模板，当 Mode == EVALUATION_TEMPLATE 时返回 
     * @return EvaluationTemplate 评测模板，当 Mode == EVALUATION_TEMPLATE 时返回
     */
    public EvaluationTemplate getEvaluationTemplate() {
        return this.EvaluationTemplate;
    }

    /**
     * Set 评测模板，当 Mode == EVALUATION_TEMPLATE 时返回
     * @param EvaluationTemplate 评测模板，当 Mode == EVALUATION_TEMPLATE 时返回
     */
    public void setEvaluationTemplate(EvaluationTemplate EvaluationTemplate) {
        this.EvaluationTemplate = EvaluationTemplate;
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
     * Get 同逻辑任务下全部 execution 摘要；仅当列表请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExecutionRecords 同逻辑任务下全部 execution 摘要；仅当列表请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ExecutionRecord [] getExecutionRecords() {
        return this.ExecutionRecords;
    }

    /**
     * Set 同逻辑任务下全部 execution 摘要；仅当列表请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExecutionRecords 同逻辑任务下全部 execution 摘要；仅当列表请求 DetailLevel 为 RECORD_BRIEF 时返回，按 ExecutionSeq 降序（最新在前）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExecutionRecords(ExecutionRecord [] ExecutionRecords) {
        this.ExecutionRecords = ExecutionRecords;
    }

    /**
     * Get <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p> 
     * @return ResourceSupplyAttribute <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p>
     */
    public ResourceSupplyAttribute getResourceSupplyAttribute() {
        return this.ResourceSupplyAttribute;
    }

    /**
     * Set <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p>
     * @param ResourceSupplyAttribute <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p>
     */
    public void setResourceSupplyAttribute(ResourceSupplyAttribute ResourceSupplyAttribute) {
        this.ResourceSupplyAttribute = ResourceSupplyAttribute;
    }

    /**
     * Get 资源所属工作空间 ID，默认空间为 "0" 
     * @return TiProjectId 资源所属工作空间 ID，默认空间为 "0"
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set 资源所属工作空间 ID，默认空间为 "0"
     * @param TiProjectId 资源所属工作空间 ID，默认空间为 "0"
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    public ObjectiveEvaluation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ObjectiveEvaluation(ObjectiveEvaluation source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Progress != null) {
            this.Progress = new Float(source.Progress);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.Resources != null) {
            this.Resources = new ResourceInfo(source.Resources);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.ResourceGroupName != null) {
            this.ResourceGroupName = new String(source.ResourceGroupName);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.BillingInfo != null) {
            this.BillingInfo = new String(source.BillingInfo);
        }
        if (source.BusinessStatus != null) {
            this.BusinessStatus = new String(source.BusinessStatus);
        }
        if (source.Models != null) {
            this.Models = new EvalModel[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new EvalModel(source.Models[i]);
            }
        }
        if (source.Datasets != null) {
            this.Datasets = new SimpleCFSConfig[source.Datasets.length];
            for (int i = 0; i < source.Datasets.length; i++) {
                this.Datasets[i] = new SimpleCFSConfig(source.Datasets[i]);
            }
        }
        if (source.EvaluationSuites != null) {
            this.EvaluationSuites = new String[source.EvaluationSuites.length];
            for (int i = 0; i < source.EvaluationSuites.length; i++) {
                this.EvaluationSuites[i] = new String(source.EvaluationSuites[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.DeployType != null) {
            this.DeployType = new String(source.DeployType);
        }
        if (source.InstancePerReplicas != null) {
            this.InstancePerReplicas = new Long(source.InstancePerReplicas);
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
        if (source.Events != null) {
            this.Events = new ObjevalEvent[source.Events.length];
            for (int i = 0; i < source.Events.length; i++) {
                this.Events[i] = new ObjevalEvent(source.Events[i]);
            }
        }
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.CreateSource != null) {
            this.CreateSource = new String(source.CreateSource);
        }
        if (source.JudgingProgress != null) {
            this.JudgingProgress = new Float(source.JudgingProgress);
        }
        if (source.FirstCompletionTime != null) {
            this.FirstCompletionTime = new String(source.FirstCompletionTime);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.JobResource != null) {
            this.JobResource = new EvaluationResource(source.JobResource);
        }
        if (source.EvaluationTemplate != null) {
            this.EvaluationTemplate = new EvaluationTemplate(source.EvaluationTemplate);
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
        if (source.ResourceSupplyAttribute != null) {
            this.ResourceSupplyAttribute = new ResourceSupplyAttribute(source.ResourceSupplyAttribute);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "ResourceGroupName", this.ResourceGroupName);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "BillingInfo", this.BillingInfo);
        this.setParamSimple(map, prefix + "BusinessStatus", this.BusinessStatus);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "Datasets.", this.Datasets);
        this.setParamArraySimple(map, prefix + "EvaluationSuites.", this.EvaluationSuites);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamArrayObj(map, prefix + "Events.", this.Events);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamSimple(map, prefix + "CreateSource", this.CreateSource);
        this.setParamSimple(map, prefix + "JudgingProgress", this.JudgingProgress);
        this.setParamSimple(map, prefix + "FirstCompletionTime", this.FirstCompletionTime);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "JobResource.", this.JobResource);
        this.setParamObj(map, prefix + "EvaluationTemplate.", this.EvaluationTemplate);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "ExecutionRecords.", this.ExecutionRecords);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);

    }
}

