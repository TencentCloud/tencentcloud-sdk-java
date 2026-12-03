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

public class DescribeAIGWConsumerGroupAIQuotaListRequest extends AbstractModel {

    /**
    * <p>网关实例Id</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>当前消费者组的组织 UUID，与 ResourceType=ConsumerGroup 配额的 ResourceId 相同。</p>
    */
    @SerializedName("ConsumerGroupId")
    @Expose
    private String ConsumerGroupId;

    /**
    * <p>关系范围。CurrentAndAncestors：当前组及沿全部父边可达的祖先；DescendantsAndDirectConsumers：沿全部子边可达的所有后代组，以及本组存在且未软删除的全部直属消费者，不含后代组成员。自定义和同步组织均不按 IsPrimary 筛选，重复资源按类型和 UUID 去重。</p>
    */
    @SerializedName("RelationType")
    @Expose
    private String RelationType;

    /**
    * <p>每页规则数，必填，范围 1～100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>可选，RequestCount、TotalToken、Cost；省略查询全部类型。</p>
    */
    @SerializedName("QuotaType")
    @Expose
    private String QuotaType;

    /**
    * <p>配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 可选，省略查询全部周期。</p>
    */
    @SerializedName("PeriodUnit")
    @Expose
    private String PeriodUnit;

    /**
    * <p>告警等级过滤，可选 Normal、Warning、NearLimit、Exceeded，最多 4 项。仅过滤列表，不影响全范围 AlarmStatistics。</p>
    */
    @SerializedName("AlarmLevels")
    @Expose
    private String [] AlarmLevels;

    /**
    * <p>分页偏移量，可选，默认 0，不能小于 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>网关实例Id</p> 
     * @return GatewayId <p>网关实例Id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例Id</p>
     * @param GatewayId <p>网关实例Id</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>当前消费者组的组织 UUID，与 ResourceType=ConsumerGroup 配额的 ResourceId 相同。</p> 
     * @return ConsumerGroupId <p>当前消费者组的组织 UUID，与 ResourceType=ConsumerGroup 配额的 ResourceId 相同。</p>
     */
    public String getConsumerGroupId() {
        return this.ConsumerGroupId;
    }

    /**
     * Set <p>当前消费者组的组织 UUID，与 ResourceType=ConsumerGroup 配额的 ResourceId 相同。</p>
     * @param ConsumerGroupId <p>当前消费者组的组织 UUID，与 ResourceType=ConsumerGroup 配额的 ResourceId 相同。</p>
     */
    public void setConsumerGroupId(String ConsumerGroupId) {
        this.ConsumerGroupId = ConsumerGroupId;
    }

    /**
     * Get <p>关系范围。CurrentAndAncestors：当前组及沿全部父边可达的祖先；DescendantsAndDirectConsumers：沿全部子边可达的所有后代组，以及本组存在且未软删除的全部直属消费者，不含后代组成员。自定义和同步组织均不按 IsPrimary 筛选，重复资源按类型和 UUID 去重。</p> 
     * @return RelationType <p>关系范围。CurrentAndAncestors：当前组及沿全部父边可达的祖先；DescendantsAndDirectConsumers：沿全部子边可达的所有后代组，以及本组存在且未软删除的全部直属消费者，不含后代组成员。自定义和同步组织均不按 IsPrimary 筛选，重复资源按类型和 UUID 去重。</p>
     */
    public String getRelationType() {
        return this.RelationType;
    }

    /**
     * Set <p>关系范围。CurrentAndAncestors：当前组及沿全部父边可达的祖先；DescendantsAndDirectConsumers：沿全部子边可达的所有后代组，以及本组存在且未软删除的全部直属消费者，不含后代组成员。自定义和同步组织均不按 IsPrimary 筛选，重复资源按类型和 UUID 去重。</p>
     * @param RelationType <p>关系范围。CurrentAndAncestors：当前组及沿全部父边可达的祖先；DescendantsAndDirectConsumers：沿全部子边可达的所有后代组，以及本组存在且未软删除的全部直属消费者，不含后代组成员。自定义和同步组织均不按 IsPrimary 筛选，重复资源按类型和 UUID 去重。</p>
     */
    public void setRelationType(String RelationType) {
        this.RelationType = RelationType;
    }

    /**
     * Get <p>每页规则数，必填，范围 1～100。</p> 
     * @return Limit <p>每页规则数，必填，范围 1～100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页规则数，必填，范围 1～100。</p>
     * @param Limit <p>每页规则数，必填，范围 1～100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>可选，RequestCount、TotalToken、Cost；省略查询全部类型。</p> 
     * @return QuotaType <p>可选，RequestCount、TotalToken、Cost；省略查询全部类型。</p>
     */
    public String getQuotaType() {
        return this.QuotaType;
    }

    /**
     * Set <p>可选，RequestCount、TotalToken、Cost；省略查询全部类型。</p>
     * @param QuotaType <p>可选，RequestCount、TotalToken、Cost；省略查询全部类型。</p>
     */
    public void setQuotaType(String QuotaType) {
        this.QuotaType = QuotaType;
    }

    /**
     * Get <p>配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 可选，省略查询全部周期。</p> 
     * @return PeriodUnit <p>配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 可选，省略查询全部周期。</p>
     */
    public String getPeriodUnit() {
        return this.PeriodUnit;
    }

    /**
     * Set <p>配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 可选，省略查询全部周期。</p>
     * @param PeriodUnit <p>配额周期：Day（日）、Week（周）、Month（月）、Year（年）、Unlimit（不按周期重置，不表示额度无限）。 可选，省略查询全部周期。</p>
     */
    public void setPeriodUnit(String PeriodUnit) {
        this.PeriodUnit = PeriodUnit;
    }

    /**
     * Get <p>告警等级过滤，可选 Normal、Warning、NearLimit、Exceeded，最多 4 项。仅过滤列表，不影响全范围 AlarmStatistics。</p> 
     * @return AlarmLevels <p>告警等级过滤，可选 Normal、Warning、NearLimit、Exceeded，最多 4 项。仅过滤列表，不影响全范围 AlarmStatistics。</p>
     */
    public String [] getAlarmLevels() {
        return this.AlarmLevels;
    }

    /**
     * Set <p>告警等级过滤，可选 Normal、Warning、NearLimit、Exceeded，最多 4 项。仅过滤列表，不影响全范围 AlarmStatistics。</p>
     * @param AlarmLevels <p>告警等级过滤，可选 Normal、Warning、NearLimit、Exceeded，最多 4 项。仅过滤列表，不影响全范围 AlarmStatistics。</p>
     */
    public void setAlarmLevels(String [] AlarmLevels) {
        this.AlarmLevels = AlarmLevels;
    }

    /**
     * Get <p>分页偏移量，可选，默认 0，不能小于 0。</p> 
     * @return Offset <p>分页偏移量，可选，默认 0，不能小于 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，可选，默认 0，不能小于 0。</p>
     * @param Offset <p>分页偏移量，可选，默认 0，不能小于 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeAIGWConsumerGroupAIQuotaListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWConsumerGroupAIQuotaListRequest(DescribeAIGWConsumerGroupAIQuotaListRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.RelationType != null) {
            this.RelationType = new String(source.RelationType);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.QuotaType != null) {
            this.QuotaType = new String(source.QuotaType);
        }
        if (source.PeriodUnit != null) {
            this.PeriodUnit = new String(source.PeriodUnit);
        }
        if (source.AlarmLevels != null) {
            this.AlarmLevels = new String[source.AlarmLevels.length];
            for (int i = 0; i < source.AlarmLevels.length; i++) {
                this.AlarmLevels[i] = new String(source.AlarmLevels[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "RelationType", this.RelationType);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "QuotaType", this.QuotaType);
        this.setParamSimple(map, prefix + "PeriodUnit", this.PeriodUnit);
        this.setParamArraySimple(map, prefix + "AlarmLevels.", this.AlarmLevels);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

