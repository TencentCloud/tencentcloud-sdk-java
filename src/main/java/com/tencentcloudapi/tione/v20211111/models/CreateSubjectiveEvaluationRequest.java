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

public class CreateSubjectiveEvaluationRequest extends AbstractModel {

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
    * <p>评测输出配置</p>
    */
    @SerializedName("Output")
    @Expose
    private EvaluationOutput Output;

    /**
    * <p>资源组纳管/托管类型</p>
    */
    @SerializedName("ResourceGroupSWType")
    @Expose
    private String ResourceGroupSWType;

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
     * Get <p>评测输出配置</p> 
     * @return Output <p>评测输出配置</p>
     */
    public EvaluationOutput getOutput() {
        return this.Output;
    }

    /**
     * Set <p>评测输出配置</p>
     * @param Output <p>评测输出配置</p>
     */
    public void setOutput(EvaluationOutput Output) {
        this.Output = Output;
    }

    /**
     * Get <p>资源组纳管/托管类型</p> 
     * @return ResourceGroupSWType <p>资源组纳管/托管类型</p>
     */
    public String getResourceGroupSWType() {
        return this.ResourceGroupSWType;
    }

    /**
     * Set <p>资源组纳管/托管类型</p>
     * @param ResourceGroupSWType <p>资源组纳管/托管类型</p>
     */
    public void setResourceGroupSWType(String ResourceGroupSWType) {
        this.ResourceGroupSWType = ResourceGroupSWType;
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

    public CreateSubjectiveEvaluationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateSubjectiveEvaluationRequest(CreateSubjectiveEvaluationRequest source) {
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
        if (source.Output != null) {
            this.Output = new EvaluationOutput(source.Output);
        }
        if (source.ResourceGroupSWType != null) {
            this.ResourceGroupSWType = new String(source.ResourceGroupSWType);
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
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "ResourceGroupName", this.ResourceGroupName);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "InputDatasets.", this.InputDatasets);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamObj(map, prefix + "Output.", this.Output);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);

    }
}

