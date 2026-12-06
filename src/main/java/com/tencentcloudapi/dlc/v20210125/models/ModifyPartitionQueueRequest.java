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

public class ModifyPartitionQueueRequest extends AbstractModel {

    /**
    * <p>资源队列ID</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>分区编码</p>
    */
    @SerializedName("PartitionCode")
    @Expose
    private String PartitionCode;

    /**
    * <p>队列编码（不可变 code）：可选。传入时作为与 Id 定位记录的一致性校验键，传入值必须与队列当前 QueueName 一致，不参与更新；携带混合弹性参数（HybridElasticEnabled 或 MaxElasticCu）时必传，否则返回 InvalidParameterValue.QueueNameRequiredForHybridElastic</p>
    */
    @SerializedName("QueueName")
    @Expose
    private String QueueName;

    /**
    * <p>队列别名（显示名）：透传时更新，未透传时保持不变。可与其它队列重复</p>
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
    * <p>资源规格列表，定义队列的资源类型及大小范围。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
    */
    @SerializedName("ResourceUsages")
    @Expose
    private ResourceUsage [] ResourceUsages;

    /**
    * <p>队列类型：1-独占型，2-共享型。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
    */
    @SerializedName("QueueType")
    @Expose
    private Long QueueType;

    /**
    * <p>队列混合弹性上限（CU，可选）：HybridElasticEnabled=true（开通）时必传；只传本字段（不传开关）时仅已开通混合弹性的队列允许修改。须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu。仅传 MaxElasticCu（不传 QueueType / ResourceUsages / HybridElasticEnabled）时只更新上限，不触发队列配额刷新；已有弹性量高于新上限时不会被立即缩减，由后续缩容决策自然回落</p>
    */
    @SerializedName("MaxElasticCu")
    @Expose
    private Long MaxElasticCu;

    /**
    * <p>混合弹性开关（可选）：true=开通混合弹性（须同时传 MaxElasticCu；身份已存在直接生效，否则首开下单，ON 状态队列幂等更新上限）；false=关闭（停止该队列的扩容信号，已有弹性量与机器由缩容自然回落，计量上报不受影响；待回调状态拒绝）。开关操作必须是纯弹性请求：不得与 QueueType / ResourceUsages / Alias / Description 同传。仅独占型非 default 队列允许携带混合弹性参数</p>
    */
    @SerializedName("HybridElasticEnabled")
    @Expose
    private Boolean HybridElasticEnabled;

    /**
     * Get <p>资源队列ID</p> 
     * @return Id <p>资源队列ID</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>资源队列ID</p>
     * @param Id <p>资源队列ID</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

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
     * Get <p>队列编码（不可变 code）：可选。传入时作为与 Id 定位记录的一致性校验键，传入值必须与队列当前 QueueName 一致，不参与更新；携带混合弹性参数（HybridElasticEnabled 或 MaxElasticCu）时必传，否则返回 InvalidParameterValue.QueueNameRequiredForHybridElastic</p> 
     * @return QueueName <p>队列编码（不可变 code）：可选。传入时作为与 Id 定位记录的一致性校验键，传入值必须与队列当前 QueueName 一致，不参与更新；携带混合弹性参数（HybridElasticEnabled 或 MaxElasticCu）时必传，否则返回 InvalidParameterValue.QueueNameRequiredForHybridElastic</p>
     */
    public String getQueueName() {
        return this.QueueName;
    }

    /**
     * Set <p>队列编码（不可变 code）：可选。传入时作为与 Id 定位记录的一致性校验键，传入值必须与队列当前 QueueName 一致，不参与更新；携带混合弹性参数（HybridElasticEnabled 或 MaxElasticCu）时必传，否则返回 InvalidParameterValue.QueueNameRequiredForHybridElastic</p>
     * @param QueueName <p>队列编码（不可变 code）：可选。传入时作为与 Id 定位记录的一致性校验键，传入值必须与队列当前 QueueName 一致，不参与更新；携带混合弹性参数（HybridElasticEnabled 或 MaxElasticCu）时必传，否则返回 InvalidParameterValue.QueueNameRequiredForHybridElastic</p>
     */
    public void setQueueName(String QueueName) {
        this.QueueName = QueueName;
    }

    /**
     * Get <p>队列别名（显示名）：透传时更新，未透传时保持不变。可与其它队列重复</p> 
     * @return Alias <p>队列别名（显示名）：透传时更新，未透传时保持不变。可与其它队列重复</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>队列别名（显示名）：透传时更新，未透传时保持不变。可与其它队列重复</p>
     * @param Alias <p>队列别名（显示名）：透传时更新，未透传时保持不变。可与其它队列重复</p>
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
     * Get <p>资源规格列表，定义队列的资源类型及大小范围。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p> 
     * @return ResourceUsages <p>资源规格列表，定义队列的资源类型及大小范围。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     */
    public ResourceUsage [] getResourceUsages() {
        return this.ResourceUsages;
    }

    /**
     * Set <p>资源规格列表，定义队列的资源类型及大小范围。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     * @param ResourceUsages <p>资源规格列表，定义队列的资源类型及大小范围。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     */
    public void setResourceUsages(ResourceUsage [] ResourceUsages) {
        this.ResourceUsages = ResourceUsages;
    }

    /**
     * Get <p>队列类型：1-独占型，2-共享型。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p> 
     * @return QueueType <p>队列类型：1-独占型，2-共享型。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     */
    public Long getQueueType() {
        return this.QueueType;
    }

    /**
     * Set <p>队列类型：1-独占型，2-共享型。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     * @param QueueType <p>队列类型：1-独占型，2-共享型。条件必填：修改配额或队列类型时必传；仅修改弹性上限（只传 MaxElasticCu）时可省略</p>
     */
    public void setQueueType(Long QueueType) {
        this.QueueType = QueueType;
    }

    /**
     * Get <p>队列混合弹性上限（CU，可选）：HybridElasticEnabled=true（开通）时必传；只传本字段（不传开关）时仅已开通混合弹性的队列允许修改。须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu。仅传 MaxElasticCu（不传 QueueType / ResourceUsages / HybridElasticEnabled）时只更新上限，不触发队列配额刷新；已有弹性量高于新上限时不会被立即缩减，由后续缩容决策自然回落</p> 
     * @return MaxElasticCu <p>队列混合弹性上限（CU，可选）：HybridElasticEnabled=true（开通）时必传；只传本字段（不传开关）时仅已开通混合弹性的队列允许修改。须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu。仅传 MaxElasticCu（不传 QueueType / ResourceUsages / HybridElasticEnabled）时只更新上限，不触发队列配额刷新；已有弹性量高于新上限时不会被立即缩减，由后续缩容决策自然回落</p>
     */
    public Long getMaxElasticCu() {
        return this.MaxElasticCu;
    }

    /**
     * Set <p>队列混合弹性上限（CU，可选）：HybridElasticEnabled=true（开通）时必传；只传本字段（不传开关）时仅已开通混合弹性的队列允许修改。须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu。仅传 MaxElasticCu（不传 QueueType / ResourceUsages / HybridElasticEnabled）时只更新上限，不触发队列配额刷新；已有弹性量高于新上限时不会被立即缩减，由后续缩容决策自然回落</p>
     * @param MaxElasticCu <p>队列混合弹性上限（CU，可选）：HybridElasticEnabled=true（开通）时必传；只传本字段（不传开关）时仅已开通混合弹性的队列允许修改。须大于 0、为采购对齐单元的整数倍且不超过全局护栏 hybrid_elastic_max_cu。仅传 MaxElasticCu（不传 QueueType / ResourceUsages / HybridElasticEnabled）时只更新上限，不触发队列配额刷新；已有弹性量高于新上限时不会被立即缩减，由后续缩容决策自然回落</p>
     */
    public void setMaxElasticCu(Long MaxElasticCu) {
        this.MaxElasticCu = MaxElasticCu;
    }

    /**
     * Get <p>混合弹性开关（可选）：true=开通混合弹性（须同时传 MaxElasticCu；身份已存在直接生效，否则首开下单，ON 状态队列幂等更新上限）；false=关闭（停止该队列的扩容信号，已有弹性量与机器由缩容自然回落，计量上报不受影响；待回调状态拒绝）。开关操作必须是纯弹性请求：不得与 QueueType / ResourceUsages / Alias / Description 同传。仅独占型非 default 队列允许携带混合弹性参数</p> 
     * @return HybridElasticEnabled <p>混合弹性开关（可选）：true=开通混合弹性（须同时传 MaxElasticCu；身份已存在直接生效，否则首开下单，ON 状态队列幂等更新上限）；false=关闭（停止该队列的扩容信号，已有弹性量与机器由缩容自然回落，计量上报不受影响；待回调状态拒绝）。开关操作必须是纯弹性请求：不得与 QueueType / ResourceUsages / Alias / Description 同传。仅独占型非 default 队列允许携带混合弹性参数</p>
     */
    public Boolean getHybridElasticEnabled() {
        return this.HybridElasticEnabled;
    }

    /**
     * Set <p>混合弹性开关（可选）：true=开通混合弹性（须同时传 MaxElasticCu；身份已存在直接生效，否则首开下单，ON 状态队列幂等更新上限）；false=关闭（停止该队列的扩容信号，已有弹性量与机器由缩容自然回落，计量上报不受影响；待回调状态拒绝）。开关操作必须是纯弹性请求：不得与 QueueType / ResourceUsages / Alias / Description 同传。仅独占型非 default 队列允许携带混合弹性参数</p>
     * @param HybridElasticEnabled <p>混合弹性开关（可选）：true=开通混合弹性（须同时传 MaxElasticCu；身份已存在直接生效，否则首开下单，ON 状态队列幂等更新上限）；false=关闭（停止该队列的扩容信号，已有弹性量与机器由缩容自然回落，计量上报不受影响；待回调状态拒绝）。开关操作必须是纯弹性请求：不得与 QueueType / ResourceUsages / Alias / Description 同传。仅独占型非 default 队列允许携带混合弹性参数</p>
     */
    public void setHybridElasticEnabled(Boolean HybridElasticEnabled) {
        this.HybridElasticEnabled = HybridElasticEnabled;
    }

    public ModifyPartitionQueueRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPartitionQueueRequest(ModifyPartitionQueueRequest source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.PartitionCode != null) {
            this.PartitionCode = new String(source.PartitionCode);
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
        if (source.ResourceUsages != null) {
            this.ResourceUsages = new ResourceUsage[source.ResourceUsages.length];
            for (int i = 0; i < source.ResourceUsages.length; i++) {
                this.ResourceUsages[i] = new ResourceUsage(source.ResourceUsages[i]);
            }
        }
        if (source.QueueType != null) {
            this.QueueType = new Long(source.QueueType);
        }
        if (source.MaxElasticCu != null) {
            this.MaxElasticCu = new Long(source.MaxElasticCu);
        }
        if (source.HybridElasticEnabled != null) {
            this.HybridElasticEnabled = new Boolean(source.HybridElasticEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "PartitionCode", this.PartitionCode);
        this.setParamSimple(map, prefix + "QueueName", this.QueueName);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArrayObj(map, prefix + "ResourceUsages.", this.ResourceUsages);
        this.setParamSimple(map, prefix + "QueueType", this.QueueType);
        this.setParamSimple(map, prefix + "MaxElasticCu", this.MaxElasticCu);
        this.setParamSimple(map, prefix + "HybridElasticEnabled", this.HybridElasticEnabled);

    }
}

