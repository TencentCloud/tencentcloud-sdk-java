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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CheckCloudNativeAPIGatewayAIQuotaConflictRequest extends AbstractModel {

    /**
    * <p>实例id</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>资源类型</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ConsumerGroup： 消费者组 / 组织节点</li><li>ModelService： 模型服务</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>配额类型</p><p>枚举值：</p><ul><li>RequestCount： 请求数</li><li>TotalToken： 总token</li><li>Cost： 成本</li></ul>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * 配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>资源 ID。Consumer 传消费者 ID；ResourceType=ConsumerGroup 时填写组织节点 UUID。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get <p>实例id</p> 
     * @return GatewayId <p>实例id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>实例id</p>
     * @param GatewayId <p>实例id</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>资源类型</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ConsumerGroup： 消费者组 / 组织节点</li><li>ModelService： 模型服务</li></ul> 
     * @return ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ConsumerGroup： 消费者组 / 组织节点</li><li>ModelService： 模型服务</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ConsumerGroup： 消费者组 / 组织节点</li><li>ModelService： 模型服务</li></ul>
     * @param ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ConsumerGroup： 消费者组 / 组织节点</li><li>ModelService： 模型服务</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>配额类型</p><p>枚举值：</p><ul><li>RequestCount： 请求数</li><li>TotalToken： 总token</li><li>Cost： 成本</li></ul> 
     * @return QuotaType <p>配额类型</p><p>枚举值：</p><ul><li>RequestCount： 请求数</li><li>TotalToken： 总token</li><li>Cost： 成本</li></ul>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>配额类型</p><p>枚举值：</p><ul><li>RequestCount： 请求数</li><li>TotalToken： 总token</li><li>Cost： 成本</li></ul>
     * @param QuotaType <p>配额类型</p><p>枚举值：</p><ul><li>RequestCount： 请求数</li><li>TotalToken： 总token</li><li>Cost： 成本</li></ul>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get 配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 
     * @return PeriodUnit 配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set 配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。
     * @param PeriodUnit 配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>资源 ID。Consumer 传消费者 ID；ResourceType=ConsumerGroup 时填写组织节点 UUID。</p> 
     * @return ResourceId <p>资源 ID。Consumer 传消费者 ID；ResourceType=ConsumerGroup 时填写组织节点 UUID。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源 ID。Consumer 传消费者 ID；ResourceType=ConsumerGroup 时填写组织节点 UUID。</p>
     * @param ResourceId <p>资源 ID。Consumer 传消费者 ID；ResourceType=ConsumerGroup 时填写组织节点 UUID。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public CheckCloudNativeAPIGatewayAIQuotaConflictRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CheckCloudNativeAPIGatewayAIQuotaConflictRequest(CheckCloudNativeAPIGatewayAIQuotaConflictRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

