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

public class DescribeSubjectiveEvaluationResponse extends AbstractModel {

    /**
    * 模型与标注、得分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelProgress")
    @Expose
    private ModelProgress [] ModelProgress;

    /**
    * 评测集及其对应推理结果信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasetAndResults")
    @Expose
    private DatasetWithResults [] DatasetAndResults;

    /**
    * 评测名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 评测状态
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 日志查询参数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogParams")
    @Expose
    private LogParam [] LogParams;

    /**
    * 标签
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * 描述
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 计费
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * 资源
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * 预付费资源
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Resources")
    @Expose
    private ResourceInfo Resources;

    /**
    * 资源类型
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * 资源组名称
    */
    @SerializedName("ResourceGroupName")
    @Expose
    private String ResourceGroupName;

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
    * 模型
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
    * 纳管类型信息
    */
    @SerializedName("ResourceGroupSWType")
    @Expose
    private String ResourceGroupSWType;

    /**
    * 创建时间，RFC3339
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 后付费资源信息
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * 评测输出配置
    */
    @SerializedName("Output")
    @Expose
    private EvaluationOutput Output;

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
     * Get 模型与标注、得分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelProgress 模型与标注、得分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ModelProgress [] getModelProgress() {
        return this.ModelProgress;
    }

    /**
     * Set 模型与标注、得分
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelProgress 模型与标注、得分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelProgress(ModelProgress [] ModelProgress) {
        this.ModelProgress = ModelProgress;
    }

    /**
     * Get 评测集及其对应推理结果信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasetAndResults 评测集及其对应推理结果信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DatasetWithResults [] getDatasetAndResults() {
        return this.DatasetAndResults;
    }

    /**
     * Set 评测集及其对应推理结果信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasetAndResults 评测集及其对应推理结果信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasetAndResults(DatasetWithResults [] DatasetAndResults) {
        this.DatasetAndResults = DatasetAndResults;
    }

    /**
     * Get 评测名称 
     * @return Name 评测名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 评测名称
     * @param Name 评测名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 评测状态 
     * @return Status 评测状态
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 评测状态
     * @param Status 评测状态
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 日志查询参数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogParams 日志查询参数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public LogParam [] getLogParams() {
        return this.LogParams;
    }

    /**
     * Set 日志查询参数
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogParams 日志查询参数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogParams(LogParam [] LogParams) {
        this.LogParams = LogParams;
    }

    /**
     * Get 标签 
     * @return Tags 标签
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签
     * @param Tags 标签
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 描述 
     * @return Description 描述
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 描述
     * @param Description 描述
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 计费 
     * @return ChargeType 计费
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set 计费
     * @param ChargeType 计费
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get 资源 
     * @return ResourceGroupId 资源
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 资源
     * @param ResourceGroupId 资源
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get 预付费资源
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Resources 预付费资源
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set 预付费资源
注意：此字段可能返回 null，表示取不到有效值。
     * @param Resources 预付费资源
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResources(ResourceInfo Resources) {
        this.Resources = Resources;
    }

    /**
     * Get 资源类型 
     * @return InstanceType 资源类型
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set 资源类型
     * @param InstanceType 资源类型
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get 资源组名称 
     * @return ResourceGroupName 资源组名称
     */
    public String getResourceGroupName() {
        return this.ResourceGroupName;
    }

    /**
     * Set 资源组名称
     * @param ResourceGroupName 资源组名称
     */
    public void setResourceGroupName(String ResourceGroupName) {
        this.ResourceGroupName = ResourceGroupName;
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
     * Get 模型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models 模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvalModel [] getModels() {
        return this.Models;
    }

    /**
     * Set 模型
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models 模型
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
     * Get 纳管类型信息 
     * @return ResourceGroupSWType 纳管类型信息
     */
    public String getResourceGroupSWType() {
        return this.ResourceGroupSWType;
    }

    /**
     * Set 纳管类型信息
     * @param ResourceGroupSWType 纳管类型信息
     */
    public void setResourceGroupSWType(String ResourceGroupSWType) {
        this.ResourceGroupSWType = ResourceGroupSWType;
    }

    /**
     * Get 创建时间，RFC3339 
     * @return CreateTime 创建时间，RFC3339
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间，RFC3339
     * @param CreateTime 创建时间，RFC3339
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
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
     * Get 评测输出配置 
     * @return Output 评测输出配置
     */
    public EvaluationOutput getOutput() {
        return this.Output;
    }

    /**
     * Set 评测输出配置
     * @param Output 评测输出配置
     */
    public void setOutput(EvaluationOutput Output) {
        this.Output = Output;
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

    public DescribeSubjectiveEvaluationResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeSubjectiveEvaluationResponse(DescribeSubjectiveEvaluationResponse source) {
        if (source.ModelProgress != null) {
            this.ModelProgress = new ModelProgress[source.ModelProgress.length];
            for (int i = 0; i < source.ModelProgress.length; i++) {
                this.ModelProgress[i] = new ModelProgress(source.ModelProgress[i]);
            }
        }
        if (source.DatasetAndResults != null) {
            this.DatasetAndResults = new DatasetWithResults[source.DatasetAndResults.length];
            for (int i = 0; i < source.DatasetAndResults.length; i++) {
                this.DatasetAndResults[i] = new DatasetWithResults(source.DatasetAndResults[i]);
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
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.Output != null) {
            this.Output = new EvaluationOutput(source.Output);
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
        this.setParamArrayObj(map, prefix + "ModelProgress.", this.ModelProgress);
        this.setParamArrayObj(map, prefix + "DatasetAndResults.", this.DatasetAndResults);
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
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamArrayObj(map, prefix + "Datasets.", this.Datasets);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamObj(map, prefix + "Output.", this.Output);
        this.setParamSimple(map, prefix + "MainTaskId", this.MainTaskId);
        this.setParamSimple(map, prefix + "ExecutionSeq", this.ExecutionSeq);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "IsLatest", this.IsLatest);
        this.setParamArrayObj(map, prefix + "ExecutionRecords.", this.ExecutionRecords);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

