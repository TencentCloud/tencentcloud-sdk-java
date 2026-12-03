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

public class DescribeObjectiveEvaluationResponse extends AbstractModel {

    /**
    * <p>模型</p>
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
    * <p>评测名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>日志查询参数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogParams")
    @Expose
    private LogParam [] LogParams;

    /**
    * <p>标签</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>计费</p>
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>资源</p>
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * <p>预付费资源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Resources")
    @Expose
    private ResourceInfo Resources;

    /**
    * <p>资源类型</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>资源组名称</p>
    */
    @SerializedName("ResourceGroupName")
    @Expose
    private String ResourceGroupName;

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
    * <p>纳管类型信息</p>
    */
    @SerializedName("ResourceGroupSWType")
    @Expose
    private String ResourceGroupSWType;

    /**
    * <p>创建时间，RFC3339</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>后付费资源信息</p>
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * <p>TRAIN</p>
    */
    @SerializedName("CreateSource")
    @Expose
    private String CreateSource;

    /**
    * <p>评测任务创建时的版本，决定评测任务可展示的内容</p>
    */
    @SerializedName("Functionality")
    @Expose
    private String Functionality;

    /**
    * <p>模型-评测集详细状态，同ObjevalEvent</p>
    */
    @SerializedName("DetailedStatuses")
    @Expose
    private EvaluationModelDetailedStatus [] DetailedStatuses;

    /**
    * <p>评测模式</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>评测脚本资源</p>
    */
    @SerializedName("JobResource")
    @Expose
    private EvaluationResource JobResource;

    /**
    * <p>评测模板</p>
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
    * 当前 execution 序号
    */
    @SerializedName("ExecutionSeq")
    @Expose
    private Long ExecutionSeq;

    /**
    * 当前 execution 进入终态的时间，RFC3339
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * 当前 execution 是否为最新
    */
    @SerializedName("IsLatest")
    @Expose
    private Boolean IsLatest;

    /**
    * 同逻辑任务下全部 execution，按 ExecutionSeq 降序（最新在前），供详情页切换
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
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>模型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models <p>模型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>模型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models <p>模型</p>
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
     * Get <p>评测名称</p> 
     * @return Name <p>评测名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>评测名称</p>
     * @param Name <p>评测名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>状态</p> 
     * @return Status <p>状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态</p>
     * @param Status <p>状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>日志查询参数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogParams <p>日志查询参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public LogParam [] getLogParams() {
        return this.LogParams;
    }

    /**
     * Set <p>日志查询参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogParams <p>日志查询参数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogParams(LogParam [] LogParams) {
        this.LogParams = LogParams;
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
     * Get <p>描述</p> 
     * @return Description <p>描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述</p>
     * @param Description <p>描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>计费</p> 
     * @return ChargeType <p>计费</p>
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>计费</p>
     * @param ChargeType <p>计费</p>
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>资源</p> 
     * @return ResourceGroupId <p>资源</p>
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>资源</p>
     * @param ResourceGroupId <p>资源</p>
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get <p>预付费资源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Resources <p>预付费资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set <p>预付费资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Resources <p>预付费资源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResources(ResourceInfo Resources) {
        this.Resources = Resources;
    }

    /**
     * Get <p>资源类型</p> 
     * @return InstanceType <p>资源类型</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>资源类型</p>
     * @param InstanceType <p>资源类型</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>资源组名称</p> 
     * @return ResourceGroupName <p>资源组名称</p>
     */
    public String getResourceGroupName() {
        return this.ResourceGroupName;
    }

    /**
     * Set <p>资源组名称</p>
     * @param ResourceGroupName <p>资源组名称</p>
     */
    public void setResourceGroupName(String ResourceGroupName) {
        this.ResourceGroupName = ResourceGroupName;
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
     * Get <p>纳管类型信息</p> 
     * @return ResourceGroupSWType <p>纳管类型信息</p>
     */
    public String getResourceGroupSWType() {
        return this.ResourceGroupSWType;
    }

    /**
     * Set <p>纳管类型信息</p>
     * @param ResourceGroupSWType <p>纳管类型信息</p>
     */
    public void setResourceGroupSWType(String ResourceGroupSWType) {
        this.ResourceGroupSWType = ResourceGroupSWType;
    }

    /**
     * Get <p>创建时间，RFC3339</p> 
     * @return CreateTime <p>创建时间，RFC3339</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间，RFC3339</p>
     * @param CreateTime <p>创建时间，RFC3339</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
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
     * Get <p>TRAIN</p> 
     * @return CreateSource <p>TRAIN</p>
     */
    public String getCreateSource() {
        return this.CreateSource;
    }

    /**
     * Set <p>TRAIN</p>
     * @param CreateSource <p>TRAIN</p>
     */
    public void setCreateSource(String CreateSource) {
        this.CreateSource = CreateSource;
    }

    /**
     * Get <p>评测任务创建时的版本，决定评测任务可展示的内容</p> 
     * @return Functionality <p>评测任务创建时的版本，决定评测任务可展示的内容</p>
     */
    public String getFunctionality() {
        return this.Functionality;
    }

    /**
     * Set <p>评测任务创建时的版本，决定评测任务可展示的内容</p>
     * @param Functionality <p>评测任务创建时的版本，决定评测任务可展示的内容</p>
     */
    public void setFunctionality(String Functionality) {
        this.Functionality = Functionality;
    }

    /**
     * Get <p>模型-评测集详细状态，同ObjevalEvent</p> 
     * @return DetailedStatuses <p>模型-评测集详细状态，同ObjevalEvent</p>
     */
    public EvaluationModelDetailedStatus [] getDetailedStatuses() {
        return this.DetailedStatuses;
    }

    /**
     * Set <p>模型-评测集详细状态，同ObjevalEvent</p>
     * @param DetailedStatuses <p>模型-评测集详细状态，同ObjevalEvent</p>
     */
    public void setDetailedStatuses(EvaluationModelDetailedStatus [] DetailedStatuses) {
        this.DetailedStatuses = DetailedStatuses;
    }

    /**
     * Get <p>评测模式</p> 
     * @return Mode <p>评测模式</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>评测模式</p>
     * @param Mode <p>评测模式</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>评测脚本资源</p> 
     * @return JobResource <p>评测脚本资源</p>
     */
    public EvaluationResource getJobResource() {
        return this.JobResource;
    }

    /**
     * Set <p>评测脚本资源</p>
     * @param JobResource <p>评测脚本资源</p>
     */
    public void setJobResource(EvaluationResource JobResource) {
        this.JobResource = JobResource;
    }

    /**
     * Get <p>评测模板</p> 
     * @return EvaluationTemplate <p>评测模板</p>
     */
    public EvaluationTemplate getEvaluationTemplate() {
        return this.EvaluationTemplate;
    }

    /**
     * Set <p>评测模板</p>
     * @param EvaluationTemplate <p>评测模板</p>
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
     * Get 当前 execution 序号 
     * @return ExecutionSeq 当前 execution 序号
     */
    public Long getExecutionSeq() {
        return this.ExecutionSeq;
    }

    /**
     * Set 当前 execution 序号
     * @param ExecutionSeq 当前 execution 序号
     */
    public void setExecutionSeq(Long ExecutionSeq) {
        this.ExecutionSeq = ExecutionSeq;
    }

    /**
     * Get 当前 execution 进入终态的时间，RFC3339 
     * @return EndTime 当前 execution 进入终态的时间，RFC3339
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set 当前 execution 进入终态的时间，RFC3339
     * @param EndTime 当前 execution 进入终态的时间，RFC3339
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get 当前 execution 是否为最新 
     * @return IsLatest 当前 execution 是否为最新
     */
    public Boolean getIsLatest() {
        return this.IsLatest;
    }

    /**
     * Set 当前 execution 是否为最新
     * @param IsLatest 当前 execution 是否为最新
     */
    public void setIsLatest(Boolean IsLatest) {
        this.IsLatest = IsLatest;
    }

    /**
     * Get 同逻辑任务下全部 execution，按 ExecutionSeq 降序（最新在前），供详情页切换
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ExecutionRecords 同逻辑任务下全部 execution，按 ExecutionSeq 降序（最新在前），供详情页切换
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ExecutionRecord [] getExecutionRecords() {
        return this.ExecutionRecords;
    }

    /**
     * Set 同逻辑任务下全部 execution，按 ExecutionSeq 降序（最新在前），供详情页切换
注意：此字段可能返回 null，表示取不到有效值。
     * @param ExecutionRecords 同逻辑任务下全部 execution，按 ExecutionSeq 降序（最新在前），供详情页切换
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
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeObjectiveEvaluationResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeObjectiveEvaluationResponse(DescribeObjectiveEvaluationResponse source) {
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
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.LogParams != null) {
            this.LogParams = new LogParam[source.LogParams.length];
            for (int i = 0; i < source.LogParams.length; i++) {
                this.LogParams[i] = new LogParam(source.LogParams[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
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
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.CreateSource != null) {
            this.CreateSource = new String(source.CreateSource);
        }
        if (source.Functionality != null) {
            this.Functionality = new String(source.Functionality);
        }
        if (source.DetailedStatuses != null) {
            this.DetailedStatuses = new EvaluationModelDetailedStatus[source.DetailedStatuses.length];
            for (int i = 0; i < source.DetailedStatuses.length; i++) {
                this.DetailedStatuses[i] = new EvaluationModelDetailedStatus(source.DetailedStatuses[i]);
            }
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
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "Datasets.", this.Datasets);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "LogParams.", this.LogParams);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "ResourceGroupName", this.ResourceGroupName);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamSimple(map, prefix + "CreateSource", this.CreateSource);
        this.setParamSimple(map, prefix + "Functionality", this.Functionality);
        this.setParamArrayObj(map, prefix + "DetailedStatuses.", this.DetailedStatuses);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "JobResource.", this.JobResource);
        this.setParamObj(map, prefix + "EvaluationTemplate.", this.EvaluationTemplate);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "ExecutionRecords.", this.ExecutionRecords);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

