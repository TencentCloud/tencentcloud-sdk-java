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

public class CreatePartitionQueueRequest extends AbstractModel {

    /**
    * <p>分区编码</p>
    */
    @SerializedName("PartitionCode")
    @Expose
    private String PartitionCode;

    /**
    * <p>资源规格列表，定义队列的资源类型及大小范围</p>
    */
    @SerializedName("ResourceUsages")
    @Expose
    private ResourceUsage [] ResourceUsages;

    /**
    * <p>队列类型：1-独占型，2-共享型</p>
    */
    @SerializedName("QueueType")
    @Expose
    private Long QueueType;

    /**
    * <p>队列编码（不可变 code）：透传时按 RFC1123 校验并作为队列的固定标识；未透传时系统自动生成（格式 dlc-rg-xxxxxxxx）。落库后不可修改</p>
    */
    @SerializedName("QueueName")
    @Expose
    private String QueueName;

    /**
    * <p>队列别名（显示名）：用户可见、可修改；未提供时等于最终 QueueName。可与其它队列重复</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>队列描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>创建同时开通混合弹性（可选，仅 true 生效）：开通后队列可按需弹性扩容，超出包月配额部分按量计费。仅独占型（QueueType=1）且单一标准 CU 计费项的队列允许开通，共享型携带返回 InvalidParameterValue.HybridQueueNotExclusive</p>
    */
    @SerializedName("HybridElasticEnabled")
    @Expose
    private Boolean HybridElasticEnabled;

    /**
    * <p>混合弹性上限（CU，可选）：HybridElasticEnabled=true 时必传；须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu</p>
    */
    @SerializedName("MaxElasticCu")
    @Expose
    private Long MaxElasticCu;

    /**
     * Get <p>分区编码</p> 
     * @return PartitionCode <p>分区编码</p>
     */
    public String getPartitionCode() {
        return this.PartitionCode;
    }

    /**
     * Set <p>分区编码</p>
     * @param PartitionCode <p>分区编码</p>
     */
    public void setPartitionCode(String PartitionCode) {
        this.PartitionCode = PartitionCode;
    }

    /**
     * Get <p>资源规格列表，定义队列的资源类型及大小范围</p> 
     * @return ResourceUsages <p>资源规格列表，定义队列的资源类型及大小范围</p>
     */
    public ResourceUsage [] getResourceUsages() {
        return this.ResourceUsages;
    }

    /**
     * Set <p>资源规格列表，定义队列的资源类型及大小范围</p>
     * @param ResourceUsages <p>资源规格列表，定义队列的资源类型及大小范围</p>
     */
    public void setResourceUsages(ResourceUsage [] ResourceUsages) {
        this.ResourceUsages = ResourceUsages;
    }

    /**
     * Get <p>队列类型：1-独占型，2-共享型</p> 
     * @return QueueType <p>队列类型：1-独占型，2-共享型</p>
     */
    public Long getQueueType() {
        return this.QueueType;
    }

    /**
     * Set <p>队列类型：1-独占型，2-共享型</p>
     * @param QueueType <p>队列类型：1-独占型，2-共享型</p>
     */
    public void setQueueType(Long QueueType) {
        this.QueueType = QueueType;
    }

    /**
     * Get <p>队列编码（不可变 code）：透传时按 RFC1123 校验并作为队列的固定标识；未透传时系统自动生成（格式 dlc-rg-xxxxxxxx）。落库后不可修改</p> 
     * @return QueueName <p>队列编码（不可变 code）：透传时按 RFC1123 校验并作为队列的固定标识；未透传时系统自动生成（格式 dlc-rg-xxxxxxxx）。落库后不可修改</p>
     */
    public String getQueueName() {
        return this.QueueName;
    }

    /**
     * Set <p>队列编码（不可变 code）：透传时按 RFC1123 校验并作为队列的固定标识；未透传时系统自动生成（格式 dlc-rg-xxxxxxxx）。落库后不可修改</p>
     * @param QueueName <p>队列编码（不可变 code）：透传时按 RFC1123 校验并作为队列的固定标识；未透传时系统自动生成（格式 dlc-rg-xxxxxxxx）。落库后不可修改</p>
     */
    public void setQueueName(String QueueName) {
        this.QueueName = QueueName;
    }

    /**
     * Get <p>队列别名（显示名）：用户可见、可修改；未提供时等于最终 QueueName。可与其它队列重复</p> 
     * @return Alias <p>队列别名（显示名）：用户可见、可修改；未提供时等于最终 QueueName。可与其它队列重复</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>队列别名（显示名）：用户可见、可修改；未提供时等于最终 QueueName。可与其它队列重复</p>
     * @param Alias <p>队列别名（显示名）：用户可见、可修改；未提供时等于最终 QueueName。可与其它队列重复</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>队列描述</p> 
     * @return Description <p>队列描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>队列描述</p>
     * @param Description <p>队列描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>创建同时开通混合弹性（可选，仅 true 生效）：开通后队列可按需弹性扩容，超出包月配额部分按量计费。仅独占型（QueueType=1）且单一标准 CU 计费项的队列允许开通，共享型携带返回 InvalidParameterValue.HybridQueueNotExclusive</p> 
     * @return HybridElasticEnabled <p>创建同时开通混合弹性（可选，仅 true 生效）：开通后队列可按需弹性扩容，超出包月配额部分按量计费。仅独占型（QueueType=1）且单一标准 CU 计费项的队列允许开通，共享型携带返回 InvalidParameterValue.HybridQueueNotExclusive</p>
     */
    public Boolean getHybridElasticEnabled() {
        return this.HybridElasticEnabled;
    }

    /**
     * Set <p>创建同时开通混合弹性（可选，仅 true 生效）：开通后队列可按需弹性扩容，超出包月配额部分按量计费。仅独占型（QueueType=1）且单一标准 CU 计费项的队列允许开通，共享型携带返回 InvalidParameterValue.HybridQueueNotExclusive</p>
     * @param HybridElasticEnabled <p>创建同时开通混合弹性（可选，仅 true 生效）：开通后队列可按需弹性扩容，超出包月配额部分按量计费。仅独占型（QueueType=1）且单一标准 CU 计费项的队列允许开通，共享型携带返回 InvalidParameterValue.HybridQueueNotExclusive</p>
     */
    public void setHybridElasticEnabled(Boolean HybridElasticEnabled) {
        this.HybridElasticEnabled = HybridElasticEnabled;
    }

    /**
     * Get <p>混合弹性上限（CU，可选）：HybridElasticEnabled=true 时必传；须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu</p> 
     * @return MaxElasticCu <p>混合弹性上限（CU，可选）：HybridElasticEnabled=true 时必传；须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu</p>
     */
    public Long getMaxElasticCu() {
        return this.MaxElasticCu;
    }

    /**
     * Set <p>混合弹性上限（CU，可选）：HybridElasticEnabled=true 时必传；须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu</p>
     * @param MaxElasticCu <p>混合弹性上限（CU，可选）：HybridElasticEnabled=true 时必传；须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu</p>
     */
    public void setMaxElasticCu(Long MaxElasticCu) {
        this.MaxElasticCu = MaxElasticCu;
    }

    public CreatePartitionQueueRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreatePartitionQueueRequest(CreatePartitionQueueRequest source) {
        if (source.PartitionCode != null) {
            this.PartitionCode = new String(source.PartitionCode);
        }
        if (source.ResourceUsages != null) {
            this.ResourceUsages = new ResourceUsage[source.ResourceUsages.length];
            for (int i = 0; i < source.ResourceUsages.length; i++) {
                this.ResourceUsages[i] = new ResourceUsage(source.ResourceUsages[i]);
            }
        }
        if (source.QueueType != null) {
            this.QueueType = new Long(source.QueueType);
        }
        if (source.QueueName != null) {
            this.QueueName = new String(source.QueueName);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.HybridElasticEnabled != null) {
            this.HybridElasticEnabled = new Boolean(source.HybridElasticEnabled);
        }
        if (source.MaxElasticCu != null) {
            this.MaxElasticCu = new Long(source.MaxElasticCu);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PartitionCode", this.PartitionCode);
        this.setParamArrayObj(map, prefix + "ResourceUsages.", this.ResourceUsages);
        this.setParamSimple(map, prefix + "QueueType", this.QueueType);
        this.setParamSimple(map, prefix + "QueueName", this.QueueName);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "HybridElasticEnabled", this.HybridElasticEnabled);
        this.setParamSimple(map, prefix + "MaxElasticCu", this.MaxElasticCu);

    }
}

