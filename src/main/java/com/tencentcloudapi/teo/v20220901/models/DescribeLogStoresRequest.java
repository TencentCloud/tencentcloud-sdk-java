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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeLogStoresRequest extends AbstractModel {

    /**
    * <p>站点 ID 集合。最多传入 100 个站点 ID，若需查询腾讯云主账号下所有站点数据，请用 <code>["*"]</code> 代替，查询账号级别数据需具备本接口全部站点资源权限。</p>
    */
    @SerializedName("ZoneIds")
    @Expose
    private String [] ZoneIds;

    /**
    * <p>过滤条件，Filters.Values 的上限为 20。详细的过滤条件如下：</p><ul><li>log-store-id：按日志库 ID 过滤；</li><li>area：按数据区域过滤，取值有： <ol>mainland：中国大陆;</ol><ol>overseas：全球（不含中国大陆）；</ol></li><li>log-type：按日志类型过滤，取值有： <ol>l7-access-logs：七层访问日志；</ol><ol>web-attack：托管规则日志。</ol></li></ul><p></p>
    */
    @SerializedName("Filters")
    @Expose
    private AdvancedFilter [] Filters;

    /**
    * <p>分页查询限制数目，默认值：20，最大值 100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页查询偏移量，默认为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>站点 ID 集合。最多传入 100 个站点 ID，若需查询腾讯云主账号下所有站点数据，请用 <code>["*"]</code> 代替，查询账号级别数据需具备本接口全部站点资源权限。</p> 
     * @return ZoneIds <p>站点 ID 集合。最多传入 100 个站点 ID，若需查询腾讯云主账号下所有站点数据，请用 <code>["*"]</code> 代替，查询账号级别数据需具备本接口全部站点资源权限。</p>
     */
    public String [] getZoneIds() {
        return this.ZoneIds;
    }

    /**
     * Set <p>站点 ID 集合。最多传入 100 个站点 ID，若需查询腾讯云主账号下所有站点数据，请用 <code>["*"]</code> 代替，查询账号级别数据需具备本接口全部站点资源权限。</p>
     * @param ZoneIds <p>站点 ID 集合。最多传入 100 个站点 ID，若需查询腾讯云主账号下所有站点数据，请用 <code>["*"]</code> 代替，查询账号级别数据需具备本接口全部站点资源权限。</p>
     */
    public void setZoneIds(String [] ZoneIds) {
        this.ZoneIds = ZoneIds;
    }

    /**
     * Get <p>过滤条件，Filters.Values 的上限为 20。详细的过滤条件如下：</p><ul><li>log-store-id：按日志库 ID 过滤；</li><li>area：按数据区域过滤，取值有： <ol>mainland：中国大陆;</ol><ol>overseas：全球（不含中国大陆）；</ol></li><li>log-type：按日志类型过滤，取值有： <ol>l7-access-logs：七层访问日志；</ol><ol>web-attack：托管规则日志。</ol></li></ul><p></p> 
     * @return Filters <p>过滤条件，Filters.Values 的上限为 20。详细的过滤条件如下：</p><ul><li>log-store-id：按日志库 ID 过滤；</li><li>area：按数据区域过滤，取值有： <ol>mainland：中国大陆;</ol><ol>overseas：全球（不含中国大陆）；</ol></li><li>log-type：按日志类型过滤，取值有： <ol>l7-access-logs：七层访问日志；</ol><ol>web-attack：托管规则日志。</ol></li></ul><p></p>
     */
    public AdvancedFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件，Filters.Values 的上限为 20。详细的过滤条件如下：</p><ul><li>log-store-id：按日志库 ID 过滤；</li><li>area：按数据区域过滤，取值有： <ol>mainland：中国大陆;</ol><ol>overseas：全球（不含中国大陆）；</ol></li><li>log-type：按日志类型过滤，取值有： <ol>l7-access-logs：七层访问日志；</ol><ol>web-attack：托管规则日志。</ol></li></ul><p></p>
     * @param Filters <p>过滤条件，Filters.Values 的上限为 20。详细的过滤条件如下：</p><ul><li>log-store-id：按日志库 ID 过滤；</li><li>area：按数据区域过滤，取值有： <ol>mainland：中国大陆;</ol><ol>overseas：全球（不含中国大陆）；</ol></li><li>log-type：按日志类型过滤，取值有： <ol>l7-access-logs：七层访问日志；</ol><ol>web-attack：托管规则日志。</ol></li></ul><p></p>
     */
    public void setFilters(AdvancedFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>分页查询限制数目，默认值：20，最大值 100。</p> 
     * @return Limit <p>分页查询限制数目，默认值：20，最大值 100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页查询限制数目，默认值：20，最大值 100。</p>
     * @param Limit <p>分页查询限制数目，默认值：20，最大值 100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页查询偏移量，默认为 0。</p> 
     * @return Offset <p>分页查询偏移量，默认为 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页查询偏移量，默认为 0。</p>
     * @param Offset <p>分页查询偏移量，默认为 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeLogStoresRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeLogStoresRequest(DescribeLogStoresRequest source) {
        if (source.ZoneIds != null) {
            this.ZoneIds = new String[source.ZoneIds.length];
            for (int i = 0; i < source.ZoneIds.length; i++) {
                this.ZoneIds[i] = new String(source.ZoneIds[i]);
            }
        }
        if (source.Filters != null) {
            this.Filters = new AdvancedFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new AdvancedFilter(source.Filters[i]);
            }
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "ZoneIds.", this.ZoneIds);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

