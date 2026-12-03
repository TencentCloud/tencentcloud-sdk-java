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

public class SubjectiveEvaluation extends AbstractModel {

    /**
    * <p>任务ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>评测名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>进度</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Progress")
    @Expose
    private Float Progress;

    /**
    * <p>状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>失败原因</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Resources")
    @Expose
    private ResourceInfo Resources;

    /**
    * <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>资源组名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceGroupName")
    @Expose
    private String ResourceGroupName;

    /**
    * <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>计费信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BillingInfo")
    @Expose
    private String BillingInfo;

    /**
    * <p>计费状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BusinessStatus")
    @Expose
    private String BusinessStatus;

    /**
    * <p>评测的模型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Models")
    @Expose
    private EvalModel [] Models;

    /**
    * <p>评测集</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Datasets")
    @Expose
    private SimpleCFSConfig [] Datasets;

    /**
    * <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>资源组类型</p>
    */
    @SerializedName("ResourceGroupSWType")
    @Expose
    private String ResourceGroupSWType;

    /**
    * <p>部署类型</p>
    */
    @SerializedName("DeployType")
    @Expose
    private String DeployType;

    /**
    * <p>单副本下的实例数，仅在部署类型为DIST时生效，默认1</p>
    */
    @SerializedName("InstancePerReplicas")
    @Expose
    private Long InstancePerReplicas;

    /**
    * <p>Uin</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>SubUin</p>
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * <p>SubUinName</p>
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * <p>Region</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>后付费资源信息</p>
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * <p>已运行时长（秒）</p>
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * <p>估算剩余时长<br>如果EndTime存在且不为空，则 DurationInSeconds := time.Now() - StartTime<br>否则为估算剩余时长</p>
    */
    @SerializedName("RemainingDurationInSeconds")
    @Expose
    private Long RemainingDurationInSeconds;

    /**
    * <p>评测进度详情</p>
    */
    @SerializedName("Events")
    @Expose
    private ObjevalEvent [] Events;

    /**
    * <p>模型第一个评测集完成的时间</p>
    */
    @SerializedName("FirstCompletionTime")
    @Expose
    private String FirstCompletionTime;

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
     * Get <p>任务ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId <p>任务ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>任务ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId <p>任务ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>评测名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>评测名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>评测名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>评测名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>进度</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Progress <p>进度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>进度</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Progress <p>进度</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProgress(Float Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>失败原因</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureReason <p>失败原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>失败原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureReason <p>失败原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChargeType <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChargeType <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroupId <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroupId <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Resources <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Resources <p>计费与资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResources(ResourceInfo Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceType <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceType <p>资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>资源组名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceGroupName <p>资源组名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceGroupName() {
        return this.ResourceGroupName;
    }

    /**
     * Set <p>资源组名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceGroupName <p>资源组名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceGroupName(String ResourceGroupName) {
        this.ResourceGroupName = ResourceGroupName;
    }

    /**
     * Get <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureCode <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureCode <p>错误码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>计费信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BillingInfo <p>计费信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBillingInfo() {
        return this.BillingInfo;
    }

    /**
     * Set <p>计费信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BillingInfo <p>计费信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBillingInfo(String BillingInfo) {
        this.BillingInfo = BillingInfo;
    }

    /**
     * Get <p>计费状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BusinessStatus <p>计费状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBusinessStatus() {
        return this.BusinessStatus;
    }

    /**
     * Set <p>计费状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BusinessStatus <p>计费状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBusinessStatus(String BusinessStatus) {
        this.BusinessStatus = BusinessStatus;
    }

    /**
     * Get <p>评测的模型列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models <p>评测的模型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>评测的模型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models <p>评测的模型列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModels(EvalModel [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>评测集</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Datasets <p>评测集</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleCFSConfig [] getDatasets() {
        return this.Datasets;
    }

    /**
     * Set <p>评测集</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Datasets <p>评测集</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasets(SimpleCFSConfig [] Datasets) {
        this.Datasets = Datasets;
    }

    /**
     * Get <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>资源组类型</p> 
     * @return ResourceGroupSWType <p>资源组类型</p>
     */
    public String getResourceGroupSWType() {
        return this.ResourceGroupSWType;
    }

    /**
     * Set <p>资源组类型</p>
     * @param ResourceGroupSWType <p>资源组类型</p>
     */
    public void setResourceGroupSWType(String ResourceGroupSWType) {
        this.ResourceGroupSWType = ResourceGroupSWType;
    }

    /**
     * Get <p>部署类型</p> 
     * @return DeployType <p>部署类型</p>
     */
    public String getDeployType() {
        return this.DeployType;
    }

    /**
     * Set <p>部署类型</p>
     * @param DeployType <p>部署类型</p>
     */
    public void setDeployType(String DeployType) {
        this.DeployType = DeployType;
    }

    /**
     * Get <p>单副本下的实例数，仅在部署类型为DIST时生效，默认1</p> 
     * @return InstancePerReplicas <p>单副本下的实例数，仅在部署类型为DIST时生效，默认1</p>
     */
    public Long getInstancePerReplicas() {
        return this.InstancePerReplicas;
    }

    /**
     * Set <p>单副本下的实例数，仅在部署类型为DIST时生效，默认1</p>
     * @param InstancePerReplicas <p>单副本下的实例数，仅在部署类型为DIST时生效，默认1</p>
     */
    public void setInstancePerReplicas(Long InstancePerReplicas) {
        this.InstancePerReplicas = InstancePerReplicas;
    }

    /**
     * Get <p>Uin</p> 
     * @return Uin <p>Uin</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>Uin</p>
     * @param Uin <p>Uin</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>SubUin</p> 
     * @return SubUin <p>SubUin</p>
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set <p>SubUin</p>
     * @param SubUin <p>SubUin</p>
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get <p>SubUinName</p> 
     * @return SubUinName <p>SubUinName</p>
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set <p>SubUinName</p>
     * @param SubUinName <p>SubUinName</p>
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get <p>Region</p> 
     * @return Region <p>Region</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>Region</p>
     * @param Region <p>Region</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>后付费资源信息</p> 
     * @return InstanceTypeAlias <p>后付费资源信息</p>
     */
    public String getInstanceTypeAlias() {
        return this.InstanceTypeAlias;
    }

    /**
     * Set <p>后付费资源信息</p>
     * @param InstanceTypeAlias <p>后付费资源信息</p>
     */
    public void setInstanceTypeAlias(String InstanceTypeAlias) {
        this.InstanceTypeAlias = InstanceTypeAlias;
    }

    /**
     * Get <p>已运行时长（秒）</p> 
     * @return DurationInSeconds <p>已运行时长（秒）</p>
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set <p>已运行时长（秒）</p>
     * @param DurationInSeconds <p>已运行时长（秒）</p>
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get <p>估算剩余时长<br>如果EndTime存在且不为空，则 DurationInSeconds := time.Now() - StartTime<br>否则为估算剩余时长</p> 
     * @return RemainingDurationInSeconds <p>估算剩余时长<br>如果EndTime存在且不为空，则 DurationInSeconds := time.Now() - StartTime<br>否则为估算剩余时长</p>
     */
    public Long getRemainingDurationInSeconds() {
        return this.RemainingDurationInSeconds;
    }

    /**
     * Set <p>估算剩余时长<br>如果EndTime存在且不为空，则 DurationInSeconds := time.Now() - StartTime<br>否则为估算剩余时长</p>
     * @param RemainingDurationInSeconds <p>估算剩余时长<br>如果EndTime存在且不为空，则 DurationInSeconds := time.Now() - StartTime<br>否则为估算剩余时长</p>
     */
    public void setRemainingDurationInSeconds(Long RemainingDurationInSeconds) {
        this.RemainingDurationInSeconds = RemainingDurationInSeconds;
    }

    /**
     * Get <p>评测进度详情</p> 
     * @return Events <p>评测进度详情</p>
     */
    public ObjevalEvent [] getEvents() {
        return this.Events;
    }

    /**
     * Set <p>评测进度详情</p>
     * @param Events <p>评测进度详情</p>
     */
    public void setEvents(ObjevalEvent [] Events) {
        this.Events = Events;
    }

    /**
     * Get <p>模型第一个评测集完成的时间</p> 
     * @return FirstCompletionTime <p>模型第一个评测集完成的时间</p>
     */
    public String getFirstCompletionTime() {
        return this.FirstCompletionTime;
    }

    /**
     * Set <p>模型第一个评测集完成的时间</p>
     * @param FirstCompletionTime <p>模型第一个评测集完成的时间</p>
     */
    public void setFirstCompletionTime(String FirstCompletionTime) {
        this.FirstCompletionTime = FirstCompletionTime;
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

    public SubjectiveEvaluation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubjectiveEvaluation(SubjectiveEvaluation source) {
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
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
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
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.RemainingDurationInSeconds != null) {
            this.RemainingDurationInSeconds = new Long(source.RemainingDurationInSeconds);
        }
        if (source.Events != null) {
            this.Events = new ObjevalEvent[source.Events.length];
            for (int i = 0; i < source.Events.length; i++) {
                this.Events[i] = new ObjevalEvent(source.Events[i]);
            }
        }
        if (source.FirstCompletionTime != null) {
            this.FirstCompletionTime = new String(source.FirstCompletionTime);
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
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamSimple(map, prefix + "RemainingDurationInSeconds", this.RemainingDurationInSeconds);
        this.setParamArrayObj(map, prefix + "Events.", this.Events);
        this.setParamSimple(map, prefix + "FirstCompletionTime", this.FirstCompletionTime);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "ExecutionRecords.", this.ExecutionRecords);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);

    }
}

