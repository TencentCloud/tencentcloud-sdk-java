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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeMemoryEvolutionReviewListRequest extends AbstractModel {

    /**
    * 过滤条件数组，多个 Filter 之间为 AND，同一 Filter 内多个 Values 为 OR。支持的 Name：Status（可多值，取值同整体状态，不传返回所有状态）、AgentId、EvolutionId
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * 偏移量，从 0 开始，缺省 0
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 返回数量，缺省 20，最大 100
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get 过滤条件数组，多个 Filter 之间为 AND，同一 Filter 内多个 Values 为 OR。支持的 Name：Status（可多值，取值同整体状态，不传返回所有状态）、AgentId、EvolutionId 
     * @return Filters 过滤条件数组，多个 Filter 之间为 AND，同一 Filter 内多个 Values 为 OR。支持的 Name：Status（可多值，取值同整体状态，不传返回所有状态）、AgentId、EvolutionId
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 过滤条件数组，多个 Filter 之间为 AND，同一 Filter 内多个 Values 为 OR。支持的 Name：Status（可多值，取值同整体状态，不传返回所有状态）、AgentId、EvolutionId
     * @param Filters 过滤条件数组，多个 Filter 之间为 AND，同一 Filter 内多个 Values 为 OR。支持的 Name：Status（可多值，取值同整体状态，不传返回所有状态）、AgentId、EvolutionId
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 偏移量，从 0 开始，缺省 0 
     * @return Offset 偏移量，从 0 开始，缺省 0
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 偏移量，从 0 开始，缺省 0
     * @param Offset 偏移量，从 0 开始，缺省 0
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 返回数量，缺省 20，最大 100 
     * @return Limit 返回数量，缺省 20，最大 100
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 返回数量，缺省 20，最大 100
     * @param Limit 返回数量，缺省 20，最大 100
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeMemoryEvolutionReviewListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeMemoryEvolutionReviewListRequest(DescribeMemoryEvolutionReviewListRequest source) {
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

