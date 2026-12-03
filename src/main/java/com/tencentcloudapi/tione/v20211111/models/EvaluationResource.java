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

public class EvaluationResource extends AbstractModel {

    /**
    * 计费与资源
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * 计费与资源 
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * 资源组名称
    */
    @SerializedName("ResourceGroupName")
    @Expose
    private String ResourceGroupName;

    /**
    * 计费与资源 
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
    * 后付费资源信息
    */
    @SerializedName("InstanceTypeAlias")
    @Expose
    private String InstanceTypeAlias;

    /**
    * 单副本下的实例数，仅在部署类型为DIST时生效，默认1
    */
    @SerializedName("InstancePerReplicas")
    @Expose
    private Long InstancePerReplicas;

    /**
    * 部署类型
    */
    @SerializedName("DeployType")
    @Expose
    private String DeployType;

    /**
    * 资源组类型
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
     * Get 计费与资源 
     * @return ChargeType 计费与资源
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set 计费与资源
     * @param ChargeType 计费与资源
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get 计费与资源  
     * @return ResourceGroupId 计费与资源 
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set 计费与资源 
     * @param ResourceGroupId 计费与资源 
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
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
     * Get 计费与资源  
     * @return Resources 计费与资源 
     */
    public ResourceInfo getResources() {
        return this.Resources;
    }

    /**
     * Set 计费与资源 
     * @param Resources 计费与资源 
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

    public EvaluationResource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationResource(EvaluationResource source) {
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.ResourceGroupName != null) {
            this.ResourceGroupName = new String(source.ResourceGroupName);
        }
        if (source.Resources != null) {
            this.Resources = new ResourceInfo(source.Resources);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.InstanceTypeAlias != null) {
            this.InstanceTypeAlias = new String(source.InstanceTypeAlias);
        }
        if (source.InstancePerReplicas != null) {
            this.InstancePerReplicas = new Long(source.InstancePerReplicas);
        }
        if (source.DeployType != null) {
            this.DeployType = new String(source.DeployType);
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
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "ResourceGroupName", this.ResourceGroupName);
        this.setParamObj(map, prefix + "Resources.", this.Resources);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "InstanceTypeAlias", this.InstanceTypeAlias);
        this.setParamSimple(map, prefix + "InstancePerReplicas", this.InstancePerReplicas);
        this.setParamSimple(map, prefix + "DeployType", this.DeployType);
        this.setParamSimple(map, prefix + "ResourceGroupSWType", this.ResourceGroupSWType);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);

    }
}

