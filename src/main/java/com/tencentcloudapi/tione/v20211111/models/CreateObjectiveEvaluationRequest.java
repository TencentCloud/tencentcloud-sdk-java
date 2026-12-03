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

public class CreateObjectiveEvaluationRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>名称</p>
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
    * <p>描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>创建来源</p>
    */
    @SerializedName("CreateSource")
    @Expose
    private String CreateSource;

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
    * <p>标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>评测集</p>
    */
    @SerializedName("InputDatasets")
    @Expose
    private SimpleCFSConfig [] InputDatasets;

    /**
    * <p>后付费资源信息</p>
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * <p>草稿-&gt;任务需填写</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>评测模式</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>自定义评测模式评测集资源</p>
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
    * <p>评测次数</p>
    */
    @SerializedName("Repetition")
    @Expose
    private Long Repetition;

    /**
    * <p>资源供应属性；SupplyType: TIDE 潮汐 / SPOT 竞价 / 空</p>
    */
    @SerializedName("ResourceSupplyAttribute")
    @Expose
    private ResourceSupplyAttribute ResourceSupplyAttribute;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>名称</p> 
     * @return Name <p>名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称</p>
     * @param Name <p>名称</p>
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
     * Get <p>创建来源</p> 
     * @return CreateSource <p>创建来源</p>
     */
    public String getCreateSource() {
        return this.CreateSource;
    }

    /**
     * Set <p>创建来源</p>
     * @param CreateSource <p>创建来源</p>
     */
    public void setCreateSource(String CreateSource) {
        this.CreateSource = CreateSource;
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
     * @return Resources <p>预付费资源</p>
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set <p>预付费资源</p>
     * @param Resources <p>预付费资源</p>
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
     * Get <p>标签</p> 
     * @return Tags <p>标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签</p>
     * @param Tags <p>标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>评测集</p> 
     * @return InputDatasets <p>评测集</p>
     */
    public SimpleCFSConfig [] getInputDatasets() {
        return this.InputDatasets;
    }

    /**
     * Set <p>评测集</p>
     * @param InputDatasets <p>评测集</p>
     */
    public void setInputDatasets(SimpleCFSConfig [] InputDatasets) {
        this.InputDatasets = InputDatasets;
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
     * Get <p>草稿-&gt;任务需填写</p> 
     * @return TaskId <p>草稿-&gt;任务需填写</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>草稿-&gt;任务需填写</p>
     * @param TaskId <p>草稿-&gt;任务需填写</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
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
     * Get <p>自定义评测模式评测集资源</p> 
     * @return JobResource <p>自定义评测模式评测集资源</p>
     */
    public EvaluationResource getJobResource() {
        return this.JobResource;
    }

    /**
     * Set <p>自定义评测模式评测集资源</p>
     * @param JobResource <p>自定义评测模式评测集资源</p>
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
     * Get <p>评测次数</p> 
     * @return Repetition <p>评测次数</p>
     */
    public Long getRepetition() {
        return this.Repetition;
    }

    /**
     * Set <p>评测次数</p>
     * @param Repetition <p>评测次数</p>
     */
    public void setRepetition(Long Repetition) {
        this.Repetition = Repetition;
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

    public CreateObjectiveEvaluationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateObjectiveEvaluationRequest(CreateObjectiveEvaluationRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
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
        if (source.CreateSource != null) {
            this.CreateSource = new String(source.CreateSource);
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
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
        }
        if (source.DeployType != null) {
            this.DeployType = new String(source.DeployType);
        }
        if (source.InstancePerReplicas != null) {
            this.InstancePerReplicas = new Long(source.InstancePerReplicas);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.InputDatasets != null) {
            this.InputDatasets = new SimpleCFSConfig[source.InputDatasets.length];
            for (int i = 0; i < source.InputDatasets.length; i++) {
                this.InputDatasets[i] = new SimpleCFSConfig(source.InputDatasets[i]);
            }
        }
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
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
        if (source.Repetition != null) {
            this.Repetition = new Long(source.Repetition);
        }
        if (source.ResourceSupplyAttribute != null) {
            this.ResourceSupplyAttribute = new ResourceSupplyAttribute(source.ResourceSupplyAttribute);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "CreateSource", this.CreateSource);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "ResourceGroupName", this.ResourceGroupName);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "InputDatasets.", this.InputDatasets);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "JobResource.", this.JobResource);
        this.setParamObj(map, prefix + "EvaluationTemplate.", this.EvaluationTemplate);
        this.setParamSimple(map, prefix + "Repetition", this.Repetition);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);

    }
}

