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
package com.tencentcloudapi.scf.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ListCustomDomainsRequest extends AbstractModel {

    /**
    * <p>数据偏移量，取值为非负整数，默认值为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，Total 仍返回符合查询条件的总数。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>取值范围：AddTime，ModTime， 默认AddTime</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
    * <p>取值范围：DESC, ASC 默认DESC</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>过滤条件</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
     * Get <p>数据偏移量，取值为非负整数，默认值为 0。</p> 
     * @return Offset <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     * @param Offset <p>数据偏移量，取值为非负整数，默认值为 0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，Total 仍返回符合查询条件的总数。</p> 
     * @return Limit <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，Total 仍返回符合查询条件的总数。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，Total 仍返回符合查询条件的总数。</p>
     * @param Limit <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，Total 仍返回符合查询条件的总数。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>取值范围：AddTime，ModTime， 默认AddTime</p> 
     * @return OrderBy <p>取值范围：AddTime，ModTime， 默认AddTime</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>取值范围：AddTime，ModTime， 默认AddTime</p>
     * @param OrderBy <p>取值范围：AddTime，ModTime， 默认AddTime</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>取值范围：DESC, ASC 默认DESC</p> 
     * @return Order <p>取值范围：DESC, ASC 默认DESC</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>取值范围：DESC, ASC 默认DESC</p>
     * @param Order <p>取值范围：DESC, ASC 默认DESC</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>过滤条件</p> 
     * @return Filters <p>过滤条件</p>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件</p>
     * @param Filters <p>过滤条件</p>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    public ListCustomDomainsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListCustomDomainsRequest(ListCustomDomainsRequest source) {
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.OrderBy != null) {
            this.OrderBy = new String(source.OrderBy);
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

