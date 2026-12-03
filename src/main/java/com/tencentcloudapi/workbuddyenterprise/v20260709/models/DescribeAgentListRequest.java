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

public class DescribeAgentListRequest extends AbstractModel {

    /**
    * 偏移量，从 0 开始
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 返回数量，缺省为 20，最大 100
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * 过滤条件数组，多个 Filter 之间为 AND 关系，同一 Filter 内多个 Values 为 OR 关系。新增可取的 Name=MemoryEnabled：取值 true / false（不区分大小写，也接受 1 / 0），缺省不过滤；无法识别的值返回 InvalidParameterValue.InvalidMemoryEnabled，不会静默当作不过滤；false 包含功能上线前创建的存量 Agent
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * 排序字段
    */
    @SerializedName("SortBy")
    @Expose
    private String SortBy;

    /**
    * 排序方向：ASC / DESC
    */
    @SerializedName("SortDirection")
    @Expose
    private String SortDirection;

    /**
     * Get 偏移量，从 0 开始 
     * @return Offset 偏移量，从 0 开始
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 偏移量，从 0 开始
     * @param Offset 偏移量，从 0 开始
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 返回数量，缺省为 20，最大 100 
     * @return Limit 返回数量，缺省为 20，最大 100
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 返回数量，缺省为 20，最大 100
     * @param Limit 返回数量，缺省为 20，最大 100
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get 过滤条件数组，多个 Filter 之间为 AND 关系，同一 Filter 内多个 Values 为 OR 关系。新增可取的 Name=MemoryEnabled：取值 true / false（不区分大小写，也接受 1 / 0），缺省不过滤；无法识别的值返回 InvalidParameterValue.InvalidMemoryEnabled，不会静默当作不过滤；false 包含功能上线前创建的存量 Agent 
     * @return Filters 过滤条件数组，多个 Filter 之间为 AND 关系，同一 Filter 内多个 Values 为 OR 关系。新增可取的 Name=MemoryEnabled：取值 true / false（不区分大小写，也接受 1 / 0），缺省不过滤；无法识别的值返回 InvalidParameterValue.InvalidMemoryEnabled，不会静默当作不过滤；false 包含功能上线前创建的存量 Agent
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 过滤条件数组，多个 Filter 之间为 AND 关系，同一 Filter 内多个 Values 为 OR 关系。新增可取的 Name=MemoryEnabled：取值 true / false（不区分大小写，也接受 1 / 0），缺省不过滤；无法识别的值返回 InvalidParameterValue.InvalidMemoryEnabled，不会静默当作不过滤；false 包含功能上线前创建的存量 Agent
     * @param Filters 过滤条件数组，多个 Filter 之间为 AND 关系，同一 Filter 内多个 Values 为 OR 关系。新增可取的 Name=MemoryEnabled：取值 true / false（不区分大小写，也接受 1 / 0），缺省不过滤；无法识别的值返回 InvalidParameterValue.InvalidMemoryEnabled，不会静默当作不过滤；false 包含功能上线前创建的存量 Agent
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 排序字段 
     * @return SortBy 排序字段
     */
    public String getSortBy() {
        return this.SortBy;
    }

    /**
     * Set 排序字段
     * @param SortBy 排序字段
     */
    public void setSortBy(String SortBy) {
        this.SortBy = SortBy;
    }

    /**
     * Get 排序方向：ASC / DESC 
     * @return SortDirection 排序方向：ASC / DESC
     */
    public String getSortDirection() {
        return this.SortDirection;
    }

    /**
     * Set 排序方向：ASC / DESC
     * @param SortDirection 排序方向：ASC / DESC
     */
    public void setSortDirection(String SortDirection) {
        this.SortDirection = SortDirection;
    }

    public DescribeAgentListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentListRequest(DescribeAgentListRequest source) {
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.SortBy != null) {
            this.SortBy = new String(source.SortBy);
        }
        if (source.SortDirection != null) {
            this.SortDirection = new String(source.SortDirection);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "SortBy", this.SortBy);
        this.setParamSimple(map, prefix + "SortDirection", this.SortDirection);

    }
}

