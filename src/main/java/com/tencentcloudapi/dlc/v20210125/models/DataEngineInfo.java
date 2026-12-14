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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DataEngineInfo extends AbstractModel {

    /**
    * <p>DataEngine名称</p>
    */
    @SerializedName("DataEngineName")
    @Expose
    private String DataEngineName;

    /**
    * <p>引擎类型 spark/presto</p>
    */
    @SerializedName("EngineType")
    @Expose
    private String EngineType;

    /**
    * <p>集群资源类型 spark_private/presto_private/presto_cu/spark_cu</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private String ClusterType;

    /**
    * <p>引用ID</p>
    */
    @SerializedName("QuotaId")
    @Expose
    private String QuotaId;

    /**
    * <p>数据引擎状态  -2已删除 -1失败 0初始化中 1挂起 2运行中 3准备删除 4删除中</p>
    */
    @SerializedName("State")
    @Expose
    private Long State;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private Long CreateTime;

    /**
    * <p>更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>集群规格</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * <p>计费模式 0共享模式 1按量计费 2包年包月</p>
    */
    @SerializedName("Mode")
    @Expose
    private Long Mode;

    /**
    * <p>最小集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MinClusters")
    @Expose
    private Long MinClusters;

    /**
    * <p>最大集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaxClusters")
    @Expose
    private Long MaxClusters;

    /**
    * <p>是否自动恢复</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AutoResume")
    @Expose
    private Boolean AutoResume;

    /**
    * <p>自动恢复时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SpendAfter")
    @Expose
    private Long SpendAfter;

    /**
    * <p>集群网段</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CidrBlock")
    @Expose
    private String CidrBlock;

    /**
    * <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultDataEngine")
    @Expose
    private Boolean DefaultDataEngine;

    /**
    * <p>返回信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>引擎id</p>
    */
    @SerializedName("DataEngineId")
    @Expose
    private String DataEngineId;

    /**
    * <p>操作者</p>
    */
    @SerializedName("SubAccountUin")
    @Expose
    private String SubAccountUin;

    /**
    * <p>到期时间</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>隔离时间</p>
    */
    @SerializedName("IsolatedTime")
    @Expose
    private String IsolatedTime;

    /**
    * <p>冲正时间</p>
    */
    @SerializedName("ReversalTime")
    @Expose
    private String ReversalTime;

    /**
    * <p>用户名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserAlias")
    @Expose
    private String UserAlias;

    /**
    * <p>标签对集合</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TagList")
    @Expose
    private TagInfo [] TagList;

    /**
    * <p>引擎拥有的权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Permissions")
    @Expose
    private String [] Permissions;

    /**
    * <p>是否自定挂起集群：false（默认）：不自动挂起、true：自动挂起</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AutoSuspend")
    @Expose
    private Boolean AutoSuspend;

    /**
    * <p>定时启停集群策略：0（默认）：关闭定时策略、1：开启定时策略（注：定时启停策略与自动挂起策略互斥）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CrontabResumeSuspend")
    @Expose
    private Long CrontabResumeSuspend;

    /**
    * <p>定时启停策略，复杂类型：包含启停时间、挂起集群策略</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CrontabResumeSuspendStrategy")
    @Expose
    private CrontabResumeSuspendStrategy CrontabResumeSuspendStrategy;

    /**
    * <p>引擎执行任务类型，有效值：SQL/BATCH</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineExecType")
    @Expose
    private String EngineExecType;

    /**
    * <p>自动续费标志，0，初始状态，默认不自动续费，若用户有预付费不停服特权，自动续费。1：自动续费。2：明确不自动续费</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RenewFlag")
    @Expose
    private Long RenewFlag;

    /**
    * <p>集群自动挂起时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AutoSuspendTime")
    @Expose
    private Long AutoSuspendTime;

    /**
    * <p>网络连接配置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NetworkConnectionSet")
    @Expose
    private NetworkConnection [] NetworkConnectionSet;

    /**
    * <p>ui的跳转地址</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UiURL")
    @Expose
    private String UiURL;

    /**
    * <p>引擎的资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>集群镜像版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImageVersionId")
    @Expose
    private String ImageVersionId;

    /**
    * <p>集群镜像小版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ChildImageVersionId")
    @Expose
    private String ChildImageVersionId;

    /**
    * <p>集群镜像版本名字</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ImageVersionName")
    @Expose
    private String ImageVersionName;

    /**
    * <p>是否开启备集群</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StartStandbyCluster")
    @Expose
    private Boolean StartStandbyCluster;

    /**
    * <p>spark jar 包年包月集群是否开启弹性</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ElasticSwitch")
    @Expose
    private Boolean ElasticSwitch;

    /**
    * <p>spark jar 包年包月集群弹性上限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ElasticLimit")
    @Expose
    private Long ElasticLimit;

    /**
    * <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DefaultHouse")
    @Expose
    private Boolean DefaultHouse;

    /**
    * <p>单个集群任务最大并发数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
    * <p>任务排队上限时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TolerableQueueTime")
    @Expose
    private Long TolerableQueueTime;

    /**
    * <p>用户appid</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserAppId")
    @Expose
    private Long UserAppId;

    /**
    * <p>用户uin</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserUin")
    @Expose
    private String UserUin;

    /**
    * <p>SessionResourceTemplate</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SessionResourceTemplate")
    @Expose
    private SessionResourceTemplate SessionResourceTemplate;

    /**
    * <p>自动授权开关</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AutoAuthorization")
    @Expose
    private Boolean AutoAuthorization;

    /**
    * <p>引擎版本，支持Native/SuperSQL</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineGeneration")
    @Expose
    private String EngineGeneration;

    /**
    * <p>引擎详细类型，支持：SparkSQL/SparkBatch/PrestoSQL/Kyuubi</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineTypeDetail")
    @Expose
    private String EngineTypeDetail;

    /**
    * <p>引擎网络ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineNetworkId")
    @Expose
    private String EngineNetworkId;

    /**
    * <p>标准引擎关联的资源组个数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineResourceGroupCount")
    @Expose
    private Long EngineResourceGroupCount;

    /**
    * <p>引擎当前使用量（Cu）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineResourceUsedCU")
    @Expose
    private Long EngineResourceUsedCU;

    /**
    * <p>引擎的访问信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccessInfos")
    @Expose
    private AccessInfo [] AccessInfos;

    /**
    * <p>引擎所在网络名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineNetworkName")
    @Expose
    private String EngineNetworkName;

    /**
    * <p>是否使用预留池</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsPoolMode")
    @Expose
    private String IsPoolMode;

    /**
    * <p>是否支持AI，false: 不支持；true：支持</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsSupportAI")
    @Expose
    private Boolean IsSupportAI;

    /**
    * <p>网关id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>网关状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GatewayState")
    @Expose
    private Long GatewayState;

    /**
    * <p>是否能执行AI任务</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsAIGateway")
    @Expose
    private Boolean IsAIGateway;

    /**
    * <p>1:AI引擎，0:非AI引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsAIEngine")
    @Expose
    private Long IsAIEngine;

    /**
    * <p>引擎资源弹性伸缩策略</p>
    */
    @SerializedName("ScheduleElasticityConf")
    @Expose
    private ScheduleElasticityConf ScheduleElasticityConf;

    /**
    * <p>GPU 信息</p>
    */
    @SerializedName("GPUInfo")
    @Expose
    private GPUInfo GPUInfo;

    /**
    * <p>GPU 使用量</p>
    */
    @SerializedName("EngineResourceUsedGPU")
    @Expose
    private Long EngineResourceUsedGPU;

    /**
    * <p>GPU 总规格</p>
    */
    @SerializedName("GPUTotalSize")
    @Expose
    private Long GPUTotalSize;

    /**
    * <p>GPU 机型</p>
    */
    @SerializedName("InstanceModel")
    @Expose
    private String InstanceModel;

    /**
    * <p>节点数量</p>
    */
    @SerializedName("NodeNum")
    @Expose
    private Long NodeNum;

    /**
    * <p>引擎规格，包含负载弹性或分时弹性</p>
    */
    @SerializedName("SizeWithElastic")
    @Expose
    private Long SizeWithElastic;

    /**
    * <p>最大弹性值，包含负载弹性或分时弹性</p>
    */
    @SerializedName("MaxElasticSize")
    @Expose
    private Long MaxElasticSize;

    /**
    * <p>当前查询身份及地域的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
    */
    @SerializedName("EngineTenantType")
    @Expose
    private Long EngineTenantType;

    /**
    * <p>是否支持多租</p>
    */
    @SerializedName("SupportTccMultiTenant")
    @Expose
    private Boolean SupportTccMultiTenant;

    /**
     * Get <p>DataEngine名称</p> 
     * @return DataEngineName <p>DataEngine名称</p>
     */
    public String getDataEngineName() {
        return this.DataEngineName;
    }

    /**
     * Set <p>DataEngine名称</p>
     * @param DataEngineName <p>DataEngine名称</p>
     */
    public void setDataEngineName(String DataEngineName) {
        this.DataEngineName = DataEngineName;
    }

    /**
     * Get <p>引擎类型 spark/presto</p> 
     * @return EngineType <p>引擎类型 spark/presto</p>
     */
    public String getEngineType() {
        return this.EngineType;
    }

    /**
     * Set <p>引擎类型 spark/presto</p>
     * @param EngineType <p>引擎类型 spark/presto</p>
     */
    public void setEngineType(String EngineType) {
        this.EngineType = EngineType;
    }

    /**
     * Get <p>集群资源类型 spark_private/presto_private/presto_cu/spark_cu</p> 
     * @return ClusterType <p>集群资源类型 spark_private/presto_private/presto_cu/spark_cu</p>
     */
    public String getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>集群资源类型 spark_private/presto_private/presto_cu/spark_cu</p>
     * @param ClusterType <p>集群资源类型 spark_private/presto_private/presto_cu/spark_cu</p>
     */
    public void setClusterType(String ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>引用ID</p> 
     * @return QuotaId <p>引用ID</p>
     */
    public String getQuotaId() {
        return this.QuotaId;
    }

    /**
     * Set <p>引用ID</p>
     * @param QuotaId <p>引用ID</p>
     */
    public void setQuotaId(String QuotaId) {
        this.QuotaId = QuotaId;
    }

    /**
     * Get <p>数据引擎状态  -2已删除 -1失败 0初始化中 1挂起 2运行中 3准备删除 4删除中</p> 
     * @return State <p>数据引擎状态  -2已删除 -1失败 0初始化中 1挂起 2运行中 3准备删除 4删除中</p>
     */
    public Long getState() {
        return this.State;
    }

    /**
     * Set <p>数据引擎状态  -2已删除 -1失败 0初始化中 1挂起 2运行中 3准备删除 4删除中</p>
     * @param State <p>数据引擎状态  -2已删除 -1失败 0初始化中 1挂起 2运行中 3准备删除 4删除中</p>
     */
    public void setState(Long State) {
        this.State = State;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public Long getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(Long CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间</p> 
     * @return UpdateTime <p>更新时间</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
     * @param UpdateTime <p>更新时间</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>集群规格</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Size <p>集群规格</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set <p>集群规格</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Size <p>集群规格</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get <p>计费模式 0共享模式 1按量计费 2包年包月</p> 
     * @return Mode <p>计费模式 0共享模式 1按量计费 2包年包月</p>
     */
    public Long getMode() {
        return this.Mode;
    }

    /**
     * Set <p>计费模式 0共享模式 1按量计费 2包年包月</p>
     * @param Mode <p>计费模式 0共享模式 1按量计费 2包年包月</p>
     */
    public void setMode(Long Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>最小集群数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MinClusters <p>最小集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMinClusters() {
        return this.MinClusters;
    }

    /**
     * Set <p>最小集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MinClusters <p>最小集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMinClusters(Long MinClusters) {
        this.MinClusters = MinClusters;
    }

    /**
     * Get <p>最大集群数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaxClusters <p>最大集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMaxClusters() {
        return this.MaxClusters;
    }

    /**
     * Set <p>最大集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaxClusters <p>最大集群数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaxClusters(Long MaxClusters) {
        this.MaxClusters = MaxClusters;
    }

    /**
     * Get <p>是否自动恢复</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AutoResume <p>是否自动恢复</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getAutoResume() {
        return this.AutoResume;
    }

    /**
     * Set <p>是否自动恢复</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AutoResume <p>是否自动恢复</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAutoResume(Boolean AutoResume) {
        this.AutoResume = AutoResume;
    }

    /**
     * Get <p>自动恢复时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SpendAfter <p>自动恢复时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSpendAfter() {
        return this.SpendAfter;
    }

    /**
     * Set <p>自动恢复时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SpendAfter <p>自动恢复时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSpendAfter(Long SpendAfter) {
        this.SpendAfter = SpendAfter;
    }

    /**
     * Get <p>集群网段</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CidrBlock <p>集群网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCidrBlock() {
        return this.CidrBlock;
    }

    /**
     * Set <p>集群网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CidrBlock <p>集群网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCidrBlock(String CidrBlock) {
        this.CidrBlock = CidrBlock;
    }

    /**
     * Get <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultDataEngine <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getDefaultDataEngine() {
        return this.DefaultDataEngine;
    }

    /**
     * Set <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultDataEngine <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultDataEngine(Boolean DefaultDataEngine) {
        this.DefaultDataEngine = DefaultDataEngine;
    }

    /**
     * Get <p>返回信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Message <p>返回信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>返回信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Message <p>返回信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>引擎id</p> 
     * @return DataEngineId <p>引擎id</p>
     */
    public String getDataEngineId() {
        return this.DataEngineId;
    }

    /**
     * Set <p>引擎id</p>
     * @param DataEngineId <p>引擎id</p>
     */
    public void setDataEngineId(String DataEngineId) {
        this.DataEngineId = DataEngineId;
    }

    /**
     * Get <p>操作者</p> 
     * @return SubAccountUin <p>操作者</p>
     */
    public String getSubAccountUin() {
        return this.SubAccountUin;
    }

    /**
     * Set <p>操作者</p>
     * @param SubAccountUin <p>操作者</p>
     */
    public void setSubAccountUin(String SubAccountUin) {
        this.SubAccountUin = SubAccountUin;
    }

    /**
     * Get <p>到期时间</p> 
     * @return ExpireTime <p>到期时间</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>到期时间</p>
     * @param ExpireTime <p>到期时间</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>隔离时间</p> 
     * @return IsolatedTime <p>隔离时间</p>
     */
    public String getIsolatedTime() {
        return this.IsolatedTime;
    }

    /**
     * Set <p>隔离时间</p>
     * @param IsolatedTime <p>隔离时间</p>
     */
    public void setIsolatedTime(String IsolatedTime) {
        this.IsolatedTime = IsolatedTime;
    }

    /**
     * Get <p>冲正时间</p> 
     * @return ReversalTime <p>冲正时间</p>
     */
    public String getReversalTime() {
        return this.ReversalTime;
    }

    /**
     * Set <p>冲正时间</p>
     * @param ReversalTime <p>冲正时间</p>
     */
    public void setReversalTime(String ReversalTime) {
        this.ReversalTime = ReversalTime;
    }

    /**
     * Get <p>用户名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserAlias <p>用户名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserAlias() {
        return this.UserAlias;
    }

    /**
     * Set <p>用户名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserAlias <p>用户名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserAlias(String UserAlias) {
        this.UserAlias = UserAlias;
    }

    /**
     * Get <p>标签对集合</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TagList <p>标签对集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TagInfo [] getTagList() {
        return this.TagList;
    }

    /**
     * Set <p>标签对集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TagList <p>标签对集合</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTagList(TagInfo [] TagList) {
        this.TagList = TagList;
    }

    /**
     * Get <p>引擎拥有的权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Permissions <p>引擎拥有的权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getPermissions() {
        return this.Permissions;
    }

    /**
     * Set <p>引擎拥有的权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Permissions <p>引擎拥有的权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPermissions(String [] Permissions) {
        this.Permissions = Permissions;
    }

    /**
     * Get <p>是否自定挂起集群：false（默认）：不自动挂起、true：自动挂起</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AutoSuspend <p>是否自定挂起集群：false（默认）：不自动挂起、true：自动挂起</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getAutoSuspend() {
        return this.AutoSuspend;
    }

    /**
     * Set <p>是否自定挂起集群：false（默认）：不自动挂起、true：自动挂起</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AutoSuspend <p>是否自定挂起集群：false（默认）：不自动挂起、true：自动挂起</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAutoSuspend(Boolean AutoSuspend) {
        this.AutoSuspend = AutoSuspend;
    }

    /**
     * Get <p>定时启停集群策略：0（默认）：关闭定时策略、1：开启定时策略（注：定时启停策略与自动挂起策略互斥）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CrontabResumeSuspend <p>定时启停集群策略：0（默认）：关闭定时策略、1：开启定时策略（注：定时启停策略与自动挂起策略互斥）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCrontabResumeSuspend() {
        return this.CrontabResumeSuspend;
    }

    /**
     * Set <p>定时启停集群策略：0（默认）：关闭定时策略、1：开启定时策略（注：定时启停策略与自动挂起策略互斥）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CrontabResumeSuspend <p>定时启停集群策略：0（默认）：关闭定时策略、1：开启定时策略（注：定时启停策略与自动挂起策略互斥）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCrontabResumeSuspend(Long CrontabResumeSuspend) {
        this.CrontabResumeSuspend = CrontabResumeSuspend;
    }

    /**
     * Get <p>定时启停策略，复杂类型：包含启停时间、挂起集群策略</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CrontabResumeSuspendStrategy <p>定时启停策略，复杂类型：包含启停时间、挂起集群策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CrontabResumeSuspendStrategy getCrontabResumeSuspendStrategy() {
        return this.CrontabResumeSuspendStrategy;
    }

    /**
     * Set <p>定时启停策略，复杂类型：包含启停时间、挂起集群策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CrontabResumeSuspendStrategy <p>定时启停策略，复杂类型：包含启停时间、挂起集群策略</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCrontabResumeSuspendStrategy(CrontabResumeSuspendStrategy CrontabResumeSuspendStrategy) {
        this.CrontabResumeSuspendStrategy = CrontabResumeSuspendStrategy;
    }

    /**
     * Get <p>引擎执行任务类型，有效值：SQL/BATCH</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineExecType <p>引擎执行任务类型，有效值：SQL/BATCH</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineExecType() {
        return this.EngineExecType;
    }

    /**
     * Set <p>引擎执行任务类型，有效值：SQL/BATCH</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineExecType <p>引擎执行任务类型，有效值：SQL/BATCH</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineExecType(String EngineExecType) {
        this.EngineExecType = EngineExecType;
    }

    /**
     * Get <p>自动续费标志，0，初始状态，默认不自动续费，若用户有预付费不停服特权，自动续费。1：自动续费。2：明确不自动续费</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RenewFlag <p>自动续费标志，0，初始状态，默认不自动续费，若用户有预付费不停服特权，自动续费。1：自动续费。2：明确不自动续费</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRenewFlag() {
        return this.RenewFlag;
    }

    /**
     * Set <p>自动续费标志，0，初始状态，默认不自动续费，若用户有预付费不停服特权，自动续费。1：自动续费。2：明确不自动续费</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RenewFlag <p>自动续费标志，0，初始状态，默认不自动续费，若用户有预付费不停服特权，自动续费。1：自动续费。2：明确不自动续费</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRenewFlag(Long RenewFlag) {
        this.RenewFlag = RenewFlag;
    }

    /**
     * Get <p>集群自动挂起时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AutoSuspendTime <p>集群自动挂起时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAutoSuspendTime() {
        return this.AutoSuspendTime;
    }

    /**
     * Set <p>集群自动挂起时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AutoSuspendTime <p>集群自动挂起时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAutoSuspendTime(Long AutoSuspendTime) {
        this.AutoSuspendTime = AutoSuspendTime;
    }

    /**
     * Get <p>网络连接配置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NetworkConnectionSet <p>网络连接配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NetworkConnection [] getNetworkConnectionSet() {
        return this.NetworkConnectionSet;
    }

    /**
     * Set <p>网络连接配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NetworkConnectionSet <p>网络连接配置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNetworkConnectionSet(NetworkConnection [] NetworkConnectionSet) {
        this.NetworkConnectionSet = NetworkConnectionSet;
    }

    /**
     * Get <p>ui的跳转地址</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UiURL <p>ui的跳转地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUiURL() {
        return this.UiURL;
    }

    /**
     * Set <p>ui的跳转地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UiURL <p>ui的跳转地址</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUiURL(String UiURL) {
        this.UiURL = UiURL;
    }

    /**
     * Get <p>引擎的资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceType <p>引擎的资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>引擎的资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceType <p>引擎的资源类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>集群镜像版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImageVersionId <p>集群镜像版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getImageVersionId() {
        return this.ImageVersionId;
    }

    /**
     * Set <p>集群镜像版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImageVersionId <p>集群镜像版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImageVersionId(String ImageVersionId) {
        this.ImageVersionId = ImageVersionId;
    }

    /**
     * Get <p>集群镜像小版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ChildImageVersionId <p>集群镜像小版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getChildImageVersionId() {
        return this.ChildImageVersionId;
    }

    /**
     * Set <p>集群镜像小版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ChildImageVersionId <p>集群镜像小版本ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setChildImageVersionId(String ChildImageVersionId) {
        this.ChildImageVersionId = ChildImageVersionId;
    }

    /**
     * Get <p>集群镜像版本名字</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ImageVersionName <p>集群镜像版本名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getImageVersionName() {
        return this.ImageVersionName;
    }

    /**
     * Set <p>集群镜像版本名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ImageVersionName <p>集群镜像版本名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setImageVersionName(String ImageVersionName) {
        this.ImageVersionName = ImageVersionName;
    }

    /**
     * Get <p>是否开启备集群</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StartStandbyCluster <p>是否开启备集群</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getStartStandbyCluster() {
        return this.StartStandbyCluster;
    }

    /**
     * Set <p>是否开启备集群</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StartStandbyCluster <p>是否开启备集群</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStartStandbyCluster(Boolean StartStandbyCluster) {
        this.StartStandbyCluster = StartStandbyCluster;
    }

    /**
     * Get <p>spark jar 包年包月集群是否开启弹性</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ElasticSwitch <p>spark jar 包年包月集群是否开启弹性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getElasticSwitch() {
        return this.ElasticSwitch;
    }

    /**
     * Set <p>spark jar 包年包月集群是否开启弹性</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ElasticSwitch <p>spark jar 包年包月集群是否开启弹性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setElasticSwitch(Boolean ElasticSwitch) {
        this.ElasticSwitch = ElasticSwitch;
    }

    /**
     * Get <p>spark jar 包年包月集群弹性上限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ElasticLimit <p>spark jar 包年包月集群弹性上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getElasticLimit() {
        return this.ElasticLimit;
    }

    /**
     * Set <p>spark jar 包年包月集群弹性上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ElasticLimit <p>spark jar 包年包月集群弹性上限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setElasticLimit(Long ElasticLimit) {
        this.ElasticLimit = ElasticLimit;
    }

    /**
     * Get <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DefaultHouse <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getDefaultHouse() {
        return this.DefaultHouse;
    }

    /**
     * Set <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DefaultHouse <p>是否为默认引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDefaultHouse(Boolean DefaultHouse) {
        this.DefaultHouse = DefaultHouse;
    }

    /**
     * Get <p>单个集群任务最大并发数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaxConcurrency <p>单个集群任务最大并发数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set <p>单个集群任务最大并发数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaxConcurrency <p>单个集群任务最大并发数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    /**
     * Get <p>任务排队上限时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TolerableQueueTime <p>任务排队上限时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTolerableQueueTime() {
        return this.TolerableQueueTime;
    }

    /**
     * Set <p>任务排队上限时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TolerableQueueTime <p>任务排队上限时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTolerableQueueTime(Long TolerableQueueTime) {
        this.TolerableQueueTime = TolerableQueueTime;
    }

    /**
     * Get <p>用户appid</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserAppId <p>用户appid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getUserAppId() {
        return this.UserAppId;
    }

    /**
     * Set <p>用户appid</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserAppId <p>用户appid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserAppId(Long UserAppId) {
        this.UserAppId = UserAppId;
    }

    /**
     * Get <p>用户uin</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserUin <p>用户uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserUin() {
        return this.UserUin;
    }

    /**
     * Set <p>用户uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserUin <p>用户uin</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserUin(String UserUin) {
        this.UserUin = UserUin;
    }

    /**
     * Get <p>SessionResourceTemplate</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SessionResourceTemplate <p>SessionResourceTemplate</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionResourceTemplate getSessionResourceTemplate() {
        return this.SessionResourceTemplate;
    }

    /**
     * Set <p>SessionResourceTemplate</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SessionResourceTemplate <p>SessionResourceTemplate</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSessionResourceTemplate(SessionResourceTemplate SessionResourceTemplate) {
        this.SessionResourceTemplate = SessionResourceTemplate;
    }

    /**
     * Get <p>自动授权开关</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AutoAuthorization <p>自动授权开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getAutoAuthorization() {
        return this.AutoAuthorization;
    }

    /**
     * Set <p>自动授权开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AutoAuthorization <p>自动授权开关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAutoAuthorization(Boolean AutoAuthorization) {
        this.AutoAuthorization = AutoAuthorization;
    }

    /**
     * Get <p>引擎版本，支持Native/SuperSQL</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineGeneration <p>引擎版本，支持Native/SuperSQL</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineGeneration() {
        return this.EngineGeneration;
    }

    /**
     * Set <p>引擎版本，支持Native/SuperSQL</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineGeneration <p>引擎版本，支持Native/SuperSQL</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineGeneration(String EngineGeneration) {
        this.EngineGeneration = EngineGeneration;
    }

    /**
     * Get <p>引擎详细类型，支持：SparkSQL/SparkBatch/PrestoSQL/Kyuubi</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineTypeDetail <p>引擎详细类型，支持：SparkSQL/SparkBatch/PrestoSQL/Kyuubi</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineTypeDetail() {
        return this.EngineTypeDetail;
    }

    /**
     * Set <p>引擎详细类型，支持：SparkSQL/SparkBatch/PrestoSQL/Kyuubi</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineTypeDetail <p>引擎详细类型，支持：SparkSQL/SparkBatch/PrestoSQL/Kyuubi</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineTypeDetail(String EngineTypeDetail) {
        this.EngineTypeDetail = EngineTypeDetail;
    }

    /**
     * Get <p>引擎网络ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineNetworkId <p>引擎网络ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineNetworkId() {
        return this.EngineNetworkId;
    }

    /**
     * Set <p>引擎网络ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineNetworkId <p>引擎网络ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineNetworkId(String EngineNetworkId) {
        this.EngineNetworkId = EngineNetworkId;
    }

    /**
     * Get <p>标准引擎关联的资源组个数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineResourceGroupCount <p>标准引擎关联的资源组个数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEngineResourceGroupCount() {
        return this.EngineResourceGroupCount;
    }

    /**
     * Set <p>标准引擎关联的资源组个数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineResourceGroupCount <p>标准引擎关联的资源组个数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineResourceGroupCount(Long EngineResourceGroupCount) {
        this.EngineResourceGroupCount = EngineResourceGroupCount;
    }

    /**
     * Get <p>引擎当前使用量（Cu）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineResourceUsedCU <p>引擎当前使用量（Cu）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEngineResourceUsedCU() {
        return this.EngineResourceUsedCU;
    }

    /**
     * Set <p>引擎当前使用量（Cu）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineResourceUsedCU <p>引擎当前使用量（Cu）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineResourceUsedCU(Long EngineResourceUsedCU) {
        this.EngineResourceUsedCU = EngineResourceUsedCU;
    }

    /**
     * Get <p>引擎的访问信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccessInfos <p>引擎的访问信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AccessInfo [] getAccessInfos() {
        return this.AccessInfos;
    }

    /**
     * Set <p>引擎的访问信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccessInfos <p>引擎的访问信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccessInfos(AccessInfo [] AccessInfos) {
        this.AccessInfos = AccessInfos;
    }

    /**
     * Get <p>引擎所在网络名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineNetworkName <p>引擎所在网络名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineNetworkName() {
        return this.EngineNetworkName;
    }

    /**
     * Set <p>引擎所在网络名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineNetworkName <p>引擎所在网络名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineNetworkName(String EngineNetworkName) {
        this.EngineNetworkName = EngineNetworkName;
    }

    /**
     * Get <p>是否使用预留池</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsPoolMode <p>是否使用预留池</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getIsPoolMode() {
        return this.IsPoolMode;
    }

    /**
     * Set <p>是否使用预留池</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsPoolMode <p>是否使用预留池</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsPoolMode(String IsPoolMode) {
        this.IsPoolMode = IsPoolMode;
    }

    /**
     * Get <p>是否支持AI，false: 不支持；true：支持</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsSupportAI <p>是否支持AI，false: 不支持；true：支持</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsSupportAI() {
        return this.IsSupportAI;
    }

    /**
     * Set <p>是否支持AI，false: 不支持；true：支持</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsSupportAI <p>是否支持AI，false: 不支持；true：支持</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsSupportAI(Boolean IsSupportAI) {
        this.IsSupportAI = IsSupportAI;
    }

    /**
     * Get <p>网关id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GatewayId <p>网关id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GatewayId <p>网关id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>网关状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GatewayState <p>网关状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getGatewayState() {
        return this.GatewayState;
    }

    /**
     * Set <p>网关状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GatewayState <p>网关状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGatewayState(Long GatewayState) {
        this.GatewayState = GatewayState;
    }

    /**
     * Get <p>是否能执行AI任务</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsAIGateway <p>是否能执行AI任务</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsAIGateway() {
        return this.IsAIGateway;
    }

    /**
     * Set <p>是否能执行AI任务</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsAIGateway <p>是否能执行AI任务</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsAIGateway(Boolean IsAIGateway) {
        this.IsAIGateway = IsAIGateway;
    }

    /**
     * Get <p>1:AI引擎，0:非AI引擎</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsAIEngine <p>1:AI引擎，0:非AI引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getIsAIEngine() {
        return this.IsAIEngine;
    }

    /**
     * Set <p>1:AI引擎，0:非AI引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsAIEngine <p>1:AI引擎，0:非AI引擎</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsAIEngine(Long IsAIEngine) {
        this.IsAIEngine = IsAIEngine;
    }

    /**
     * Get <p>引擎资源弹性伸缩策略</p> 
     * @return ScheduleElasticityConf <p>引擎资源弹性伸缩策略</p>
     */
    public ScheduleElasticityConf getScheduleElasticityConf() {
        return this.ScheduleElasticityConf;
    }

    /**
     * Set <p>引擎资源弹性伸缩策略</p>
     * @param ScheduleElasticityConf <p>引擎资源弹性伸缩策略</p>
     */
    public void setScheduleElasticityConf(ScheduleElasticityConf ScheduleElasticityConf) {
        this.ScheduleElasticityConf = ScheduleElasticityConf;
    }

    /**
     * Get <p>GPU 信息</p> 
     * @return GPUInfo <p>GPU 信息</p>
     */
    public GPUInfo getGPUInfo() {
        return this.GPUInfo;
    }

    /**
     * Set <p>GPU 信息</p>
     * @param GPUInfo <p>GPU 信息</p>
     */
    public void setGPUInfo(GPUInfo GPUInfo) {
        this.GPUInfo = GPUInfo;
    }

    /**
     * Get <p>GPU 使用量</p> 
     * @return EngineResourceUsedGPU <p>GPU 使用量</p>
     */
    public Long getEngineResourceUsedGPU() {
        return this.EngineResourceUsedGPU;
    }

    /**
     * Set <p>GPU 使用量</p>
     * @param EngineResourceUsedGPU <p>GPU 使用量</p>
     */
    public void setEngineResourceUsedGPU(Long EngineResourceUsedGPU) {
        this.EngineResourceUsedGPU = EngineResourceUsedGPU;
    }

    /**
     * Get <p>GPU 总规格</p> 
     * @return GPUTotalSize <p>GPU 总规格</p>
     */
    public Long getGPUTotalSize() {
        return this.GPUTotalSize;
    }

    /**
     * Set <p>GPU 总规格</p>
     * @param GPUTotalSize <p>GPU 总规格</p>
     */
    public void setGPUTotalSize(Long GPUTotalSize) {
        this.GPUTotalSize = GPUTotalSize;
    }

    /**
     * Get <p>GPU 机型</p> 
     * @return InstanceModel <p>GPU 机型</p>
     */
    public String getInstanceModel() {
        return this.InstanceModel;
    }

    /**
     * Set <p>GPU 机型</p>
     * @param InstanceModel <p>GPU 机型</p>
     */
    public void setInstanceModel(String InstanceModel) {
        this.InstanceModel = InstanceModel;
    }

    /**
     * Get <p>节点数量</p> 
     * @return NodeNum <p>节点数量</p>
     */
    public Long getNodeNum() {
        return this.NodeNum;
    }

    /**
     * Set <p>节点数量</p>
     * @param NodeNum <p>节点数量</p>
     */
    public void setNodeNum(Long NodeNum) {
        this.NodeNum = NodeNum;
    }

    /**
     * Get <p>引擎规格，包含负载弹性或分时弹性</p> 
     * @return SizeWithElastic <p>引擎规格，包含负载弹性或分时弹性</p>
     */
    public Long getSizeWithElastic() {
        return this.SizeWithElastic;
    }

    /**
     * Set <p>引擎规格，包含负载弹性或分时弹性</p>
     * @param SizeWithElastic <p>引擎规格，包含负载弹性或分时弹性</p>
     */
    public void setSizeWithElastic(Long SizeWithElastic) {
        this.SizeWithElastic = SizeWithElastic;
    }

    /**
     * Get <p>最大弹性值，包含负载弹性或分时弹性</p> 
     * @return MaxElasticSize <p>最大弹性值，包含负载弹性或分时弹性</p>
     */
    public Long getMaxElasticSize() {
        return this.MaxElasticSize;
    }

    /**
     * Set <p>最大弹性值，包含负载弹性或分时弹性</p>
     * @param MaxElasticSize <p>最大弹性值，包含负载弹性或分时弹性</p>
     */
    public void setMaxElasticSize(Long MaxElasticSize) {
        this.MaxElasticSize = MaxElasticSize;
    }

    /**
     * Get <p>当前查询身份及地域的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul> 
     * @return EngineTenantType <p>当前查询身份及地域的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     */
    public Long getEngineTenantType() {
        return this.EngineTenantType;
    }

    /**
     * Set <p>当前查询身份及地域的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     * @param EngineTenantType <p>当前查询身份及地域的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     */
    public void setEngineTenantType(Long EngineTenantType) {
        this.EngineTenantType = EngineTenantType;
    }

    /**
     * Get <p>是否支持多租</p> 
     * @return SupportTccMultiTenant <p>是否支持多租</p>
     */
    public Boolean getSupportTccMultiTenant() {
        return this.SupportTccMultiTenant;
    }

    /**
     * Set <p>是否支持多租</p>
     * @param SupportTccMultiTenant <p>是否支持多租</p>
     */
    public void setSupportTccMultiTenant(Boolean SupportTccMultiTenant) {
        this.SupportTccMultiTenant = SupportTccMultiTenant;
    }

    public DataEngineInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DataEngineInfo(DataEngineInfo source) {
        if (source.DataEngineName != null) {
            this.DataEngineName = new String(source.DataEngineName);
        }
        if (source.EngineType != null) {
            this.EngineType = new String(source.EngineType);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new String(source.ClusterType);
        }
        if (source.QuotaId != null) {
            this.QuotaId = new String(source.QuotaId);
        }
        if (source.State != null) {
            this.State = new Long(source.State);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new Long(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.Mode != null) {
            this.Mode = new Long(source.Mode);
        }
        if (source.MinClusters != null) {
            this.MinClusters = new Long(source.MinClusters);
        }
        if (source.MaxClusters != null) {
            this.MaxClusters = new Long(source.MaxClusters);
        }
        if (source.AutoResume != null) {
            this.AutoResume = new Boolean(source.AutoResume);
        }
        if (source.SpendAfter != null) {
            this.SpendAfter = new Long(source.SpendAfter);
        }
        if (source.CidrBlock != null) {
            this.CidrBlock = new String(source.CidrBlock);
        }
        if (source.DefaultDataEngine != null) {
            this.DefaultDataEngine = new Boolean(source.DefaultDataEngine);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.DataEngineId != null) {
            this.DataEngineId = new String(source.DataEngineId);
        }
        if (source.SubAccountUin != null) {
            this.SubAccountUin = new String(source.SubAccountUin);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.IsolatedTime != null) {
            this.IsolatedTime = new String(source.IsolatedTime);
        }
        if (source.ReversalTime != null) {
            this.ReversalTime = new String(source.ReversalTime);
        }
        if (source.UserAlias != null) {
            this.UserAlias = new String(source.UserAlias);
        }
        if (source.TagList != null) {
            this.TagList = new TagInfo[source.TagList.length];
            for (int i = 0; i < source.TagList.length; i++) {
                this.TagList[i] = new TagInfo(source.TagList[i]);
            }
        }
        if (source.Permissions != null) {
            this.Permissions = new String[source.Permissions.length];
            for (int i = 0; i < source.Permissions.length; i++) {
                this.Permissions[i] = new String(source.Permissions[i]);
            }
        }
        if (source.AutoSuspend != null) {
            this.AutoSuspend = new Boolean(source.AutoSuspend);
        }
        if (source.CrontabResumeSuspend != null) {
            this.CrontabResumeSuspend = new Long(source.CrontabResumeSuspend);
        }
        if (source.CrontabResumeSuspendStrategy != null) {
            this.CrontabResumeSuspendStrategy = new CrontabResumeSuspendStrategy(source.CrontabResumeSuspendStrategy);
        }
        if (source.EngineExecType != null) {
            this.EngineExecType = new String(source.EngineExecType);
        }
        if (source.RenewFlag != null) {
            this.RenewFlag = new Long(source.RenewFlag);
        }
        if (source.AutoSuspendTime != null) {
            this.AutoSuspendTime = new Long(source.AutoSuspendTime);
        }
        if (source.NetworkConnectionSet != null) {
            this.NetworkConnectionSet = new NetworkConnection[source.NetworkConnectionSet.length];
            for (int i = 0; i < source.NetworkConnectionSet.length; i++) {
                this.NetworkConnectionSet[i] = new NetworkConnection(source.NetworkConnectionSet[i]);
            }
        }
        if (source.UiURL != null) {
            this.UiURL = new String(source.UiURL);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ImageVersionId != null) {
            this.ImageVersionId = new String(source.ImageVersionId);
        }
        if (source.ChildImageVersionId != null) {
            this.ChildImageVersionId = new String(source.ChildImageVersionId);
        }
        if (source.ImageVersionName != null) {
            this.ImageVersionName = new String(source.ImageVersionName);
        }
        if (source.StartStandbyCluster != null) {
            this.StartStandbyCluster = new Boolean(source.StartStandbyCluster);
        }
        if (source.ElasticSwitch != null) {
            this.ElasticSwitch = new Boolean(source.ElasticSwitch);
        }
        if (source.ElasticLimit != null) {
            this.ElasticLimit = new Long(source.ElasticLimit);
        }
        if (source.DefaultHouse != null) {
            this.DefaultHouse = new Boolean(source.DefaultHouse);
        }
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
        if (source.TolerableQueueTime != null) {
            this.TolerableQueueTime = new Long(source.TolerableQueueTime);
        }
        if (source.UserAppId != null) {
            this.UserAppId = new Long(source.UserAppId);
        }
        if (source.UserUin != null) {
            this.UserUin = new String(source.UserUin);
        }
        if (source.SessionResourceTemplate != null) {
            this.SessionResourceTemplate = new SessionResourceTemplate(source.SessionResourceTemplate);
        }
        if (source.AutoAuthorization != null) {
            this.AutoAuthorization = new Boolean(source.AutoAuthorization);
        }
        if (source.EngineGeneration != null) {
            this.EngineGeneration = new String(source.EngineGeneration);
        }
        if (source.EngineTypeDetail != null) {
            this.EngineTypeDetail = new String(source.EngineTypeDetail);
        }
        if (source.EngineNetworkId != null) {
            this.EngineNetworkId = new String(source.EngineNetworkId);
        }
        if (source.EngineResourceGroupCount != null) {
            this.EngineResourceGroupCount = new Long(source.EngineResourceGroupCount);
        }
        if (source.EngineResourceUsedCU != null) {
            this.EngineResourceUsedCU = new Long(source.EngineResourceUsedCU);
        }
        if (source.AccessInfos != null) {
            this.AccessInfos = new AccessInfo[source.AccessInfos.length];
            for (int i = 0; i < source.AccessInfos.length; i++) {
                this.AccessInfos[i] = new AccessInfo(source.AccessInfos[i]);
            }
        }
        if (source.EngineNetworkName != null) {
            this.EngineNetworkName = new String(source.EngineNetworkName);
        }
        if (source.IsPoolMode != null) {
            this.IsPoolMode = new String(source.IsPoolMode);
        }
        if (source.IsSupportAI != null) {
            this.IsSupportAI = new Boolean(source.IsSupportAI);
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.GatewayState != null) {
            this.GatewayState = new Long(source.GatewayState);
        }
        if (source.IsAIGateway != null) {
            this.IsAIGateway = new Boolean(source.IsAIGateway);
        }
        if (source.IsAIEngine != null) {
            this.IsAIEngine = new Long(source.IsAIEngine);
        }
        if (source.ScheduleElasticityConf != null) {
            this.ScheduleElasticityConf = new ScheduleElasticityConf(source.ScheduleElasticityConf);
        }
        if (source.GPUInfo != null) {
            this.GPUInfo = new GPUInfo(source.GPUInfo);
        }
        if (source.EngineResourceUsedGPU != null) {
            this.EngineResourceUsedGPU = new Long(source.EngineResourceUsedGPU);
        }
        if (source.GPUTotalSize != null) {
            this.GPUTotalSize = new Long(source.GPUTotalSize);
        }
        if (source.InstanceModel != null) {
            this.InstanceModel = new String(source.InstanceModel);
        }
        if (source.NodeNum != null) {
            this.NodeNum = new Long(source.NodeNum);
        }
        if (source.SizeWithElastic != null) {
            this.SizeWithElastic = new Long(source.SizeWithElastic);
        }
        if (source.MaxElasticSize != null) {
            this.MaxElasticSize = new Long(source.MaxElasticSize);
        }
        if (source.EngineTenantType != null) {
            this.EngineTenantType = new Long(source.EngineTenantType);
        }
        if (source.SupportTccMultiTenant != null) {
            this.SupportTccMultiTenant = new Boolean(source.SupportTccMultiTenant);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataEngineName", this.DataEngineName);
        this.setParamSimple(map, prefix + "EngineType", this.EngineType);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "QuotaId", this.QuotaId);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "MinClusters", this.MinClusters);
        this.setParamSimple(map, prefix + "MaxClusters", this.MaxClusters);
        this.setParamSimple(map, prefix + "AutoResume", this.AutoResume);
        this.setParamSimple(map, prefix + "SpendAfter", this.SpendAfter);
        this.setParamSimple(map, prefix + "CidrBlock", this.CidrBlock);
        this.setParamSimple(map, prefix + "DefaultDataEngine", this.DefaultDataEngine);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamSimple(map, prefix + "DataEngineId", this.DataEngineId);
        this.setParamSimple(map, prefix + "SubAccountUin", this.SubAccountUin);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "IsolatedTime", this.IsolatedTime);
        this.setParamSimple(map, prefix + "ReversalTime", this.ReversalTime);
        this.setParamSimple(map, prefix + "UserAlias", this.UserAlias);
        this.setParamArrayObj(map, prefix + "TagList.", this.TagList);
        this.setParamArraySimple(map, prefix + "Permissions.", this.Permissions);
        this.setParamSimple(map, prefix + "AutoSuspend", this.AutoSuspend);
        this.setParamSimple(map, prefix + "CrontabResumeSuspend", this.CrontabResumeSuspend);
        this.setParamObj(map, prefix + "CrontabResumeSuspendStrategy.", this.CrontabResumeSuspendStrategy);
        this.setParamSimple(map, prefix + "EngineExecType", this.EngineExecType);
        this.setParamSimple(map, prefix + "RenewFlag", this.RenewFlag);
        this.setParamSimple(map, prefix + "AutoSuspendTime", this.AutoSuspendTime);
        this.setParamArrayObj(map, prefix + "NetworkConnectionSet.", this.NetworkConnectionSet);
        this.setParamSimple(map, prefix + "UiURL", this.UiURL);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ImageVersionId", this.ImageVersionId);
        this.setParamSimple(map, prefix + "ChildImageVersionId", this.ChildImageVersionId);
        this.setParamSimple(map, prefix + "ImageVersionName", this.ImageVersionName);
        this.setParamSimple(map, prefix + "StartStandbyCluster", this.StartStandbyCluster);
        this.setParamSimple(map, prefix + "ElasticSwitch", this.ElasticSwitch);
        this.setParamSimple(map, prefix + "ElasticLimit", this.ElasticLimit);
        this.setParamSimple(map, prefix + "DefaultHouse", this.DefaultHouse);
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);
        this.setParamSimple(map, prefix + "TolerableQueueTime", this.TolerableQueueTime);
        this.setParamSimple(map, prefix + "UserAppId", this.UserAppId);
        this.setParamSimple(map, prefix + "UserUin", this.UserUin);
        this.setParamObj(map, prefix + "SessionResourceTemplate.", this.SessionResourceTemplate);
        this.setParamSimple(map, prefix + "AutoAuthorization", this.AutoAuthorization);
        this.setParamSimple(map, prefix + "EngineGeneration", this.EngineGeneration);
        this.setParamSimple(map, prefix + "EngineTypeDetail", this.EngineTypeDetail);
        this.setParamSimple(map, prefix + "EngineNetworkId", this.EngineNetworkId);
        this.setParamSimple(map, prefix + "EngineResourceGroupCount", this.EngineResourceGroupCount);
        this.setParamSimple(map, prefix + "EngineResourceUsedCU", this.EngineResourceUsedCU);
        this.setParamArrayObj(map, prefix + "AccessInfos.", this.AccessInfos);
        this.setParamSimple(map, prefix + "EngineNetworkName", this.EngineNetworkName);
        this.setParamSimple(map, prefix + "IsPoolMode", this.IsPoolMode);
        this.setParamSimple(map, prefix + "IsSupportAI", this.IsSupportAI);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "GatewayState", this.GatewayState);
        this.setParamSimple(map, prefix + "IsAIGateway", this.IsAIGateway);
        this.setParamSimple(map, prefix + "IsAIEngine", this.IsAIEngine);
        this.setParamObj(map, prefix + "ScheduleElasticityConf.", this.ScheduleElasticityConf);
        this.setParamObj(map, prefix + "GPUInfo.", this.GPUInfo);
        this.setParamSimple(map, prefix + "EngineResourceUsedGPU", this.EngineResourceUsedGPU);
        this.setParamSimple(map, prefix + "GPUTotalSize", this.GPUTotalSize);
        this.setParamSimple(map, prefix + "InstanceModel", this.InstanceModel);
        this.setParamSimple(map, prefix + "NodeNum", this.NodeNum);
        this.setParamSimple(map, prefix + "SizeWithElastic", this.SizeWithElastic);
        this.setParamSimple(map, prefix + "MaxElasticSize", this.MaxElasticSize);
        this.setParamSimple(map, prefix + "EngineTenantType", this.EngineTenantType);
        this.setParamSimple(map, prefix + "SupportTccMultiTenant", this.SupportTccMultiTenant);

    }
}

