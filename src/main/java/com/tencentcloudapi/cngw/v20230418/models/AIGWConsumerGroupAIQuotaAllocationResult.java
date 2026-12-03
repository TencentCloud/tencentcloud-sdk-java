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

public class AIGWConsumerGroupAIQuotaAllocationResult extends AbstractModel {

    /**
    * <p>下级分支有效组织配额及本组全部直属成员的已启用配额配置合计。自定义和同步组织均不按 IsPrimary 筛选；按各分支第一层有效预算边界累计，中间节点无有效配额时继续向下展开，同一资源规则只计一次。不包含本组自身规则，不是实际用量。</p>
    */
    @SerializedName("AllocatedQuota")
    @Expose
    private Long AllocatedQuota;

    /**
    * <p>建议可配置总限额。自定义和同步组织均按全部父路径寻找同类型、同周期的最近有效配额祖先，扣除各祖先其他分支和直属成员的有效分配后，取各路径建议值的最小值。排除当前子树原占用，仍能从其他分支到达的共享资源继续计入并去重。所有父路径均无有效祖先配额时省略，表示无上级限额约束；0 表示建议空间耗尽。不是可追加量，不作为保存校验。</p>
    */
    @SerializedName("SuggestedQuotaLimit")
    @Expose
    private Long SuggestedQuotaLimit;

    /**
     * Get <p>下级分支有效组织配额及本组全部直属成员的已启用配额配置合计。自定义和同步组织均不按 IsPrimary 筛选；按各分支第一层有效预算边界累计，中间节点无有效配额时继续向下展开，同一资源规则只计一次。不包含本组自身规则，不是实际用量。</p> 
     * @return AllocatedQuota <p>下级分支有效组织配额及本组全部直属成员的已启用配额配置合计。自定义和同步组织均不按 IsPrimary 筛选；按各分支第一层有效预算边界累计，中间节点无有效配额时继续向下展开，同一资源规则只计一次。不包含本组自身规则，不是实际用量。</p>
     */
    public Long getAllocatedQuota() {
        return this.AllocatedQuota;
    }

    /**
     * Set <p>下级分支有效组织配额及本组全部直属成员的已启用配额配置合计。自定义和同步组织均不按 IsPrimary 筛选；按各分支第一层有效预算边界累计，中间节点无有效配额时继续向下展开，同一资源规则只计一次。不包含本组自身规则，不是实际用量。</p>
     * @param AllocatedQuota <p>下级分支有效组织配额及本组全部直属成员的已启用配额配置合计。自定义和同步组织均不按 IsPrimary 筛选；按各分支第一层有效预算边界累计，中间节点无有效配额时继续向下展开，同一资源规则只计一次。不包含本组自身规则，不是实际用量。</p>
     */
    public void setAllocatedQuota(Long AllocatedQuota) {
        this.AllocatedQuota = AllocatedQuota;
    }

    /**
     * Get <p>建议可配置总限额。自定义和同步组织均按全部父路径寻找同类型、同周期的最近有效配额祖先，扣除各祖先其他分支和直属成员的有效分配后，取各路径建议值的最小值。排除当前子树原占用，仍能从其他分支到达的共享资源继续计入并去重。所有父路径均无有效祖先配额时省略，表示无上级限额约束；0 表示建议空间耗尽。不是可追加量，不作为保存校验。</p> 
     * @return SuggestedQuotaLimit <p>建议可配置总限额。自定义和同步组织均按全部父路径寻找同类型、同周期的最近有效配额祖先，扣除各祖先其他分支和直属成员的有效分配后，取各路径建议值的最小值。排除当前子树原占用，仍能从其他分支到达的共享资源继续计入并去重。所有父路径均无有效祖先配额时省略，表示无上级限额约束；0 表示建议空间耗尽。不是可追加量，不作为保存校验。</p>
     */
    public Long getSuggestedQuotaLimit() {
        return this.SuggestedQuotaLimit;
    }

    /**
     * Set <p>建议可配置总限额。自定义和同步组织均按全部父路径寻找同类型、同周期的最近有效配额祖先，扣除各祖先其他分支和直属成员的有效分配后，取各路径建议值的最小值。排除当前子树原占用，仍能从其他分支到达的共享资源继续计入并去重。所有父路径均无有效祖先配额时省略，表示无上级限额约束；0 表示建议空间耗尽。不是可追加量，不作为保存校验。</p>
     * @param SuggestedQuotaLimit <p>建议可配置总限额。自定义和同步组织均按全部父路径寻找同类型、同周期的最近有效配额祖先，扣除各祖先其他分支和直属成员的有效分配后，取各路径建议值的最小值。排除当前子树原占用，仍能从其他分支到达的共享资源继续计入并去重。所有父路径均无有效祖先配额时省略，表示无上级限额约束；0 表示建议空间耗尽。不是可追加量，不作为保存校验。</p>
     */
    public void setSuggestedQuotaLimit(Long SuggestedQuotaLimit) {
        this.SuggestedQuotaLimit = SuggestedQuotaLimit;
    }

    public AIGWConsumerGroupAIQuotaAllocationResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerGroupAIQuotaAllocationResult(AIGWConsumerGroupAIQuotaAllocationResult source) {
        if (source.AllocatedQuota != null) {
            this.AllocatedQuota = new Long(source.AllocatedQuota);
        }
        if (source.SuggestedQuotaLimit != null) {
            this.SuggestedQuotaLimit = new Long(source.SuggestedQuotaLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AllocatedQuota", this.AllocatedQuota);
        this.setParamSimple(map, prefix + "SuggestedQuotaLimit", this.SuggestedQuotaLimit);

    }
}

