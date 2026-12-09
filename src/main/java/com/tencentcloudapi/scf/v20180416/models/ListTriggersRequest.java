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

public class ListTriggersRequest extends AbstractModel {

    /**
    * <p>函数名称</p>
    */
    @SerializedName("FunctionName")
    @Expose
    private String FunctionName;

    /**
    * <p>命名空间，默认是default</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>数据偏移量，取值为非负整数，默认值为 0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，TotalCount 仍返回符合查询条件的总数。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>根据哪个字段进行返回结果排序,支持以下字段：add_time，mod_time，默认mod_time</p>
    */
    @SerializedName("OrderBy")
    @Expose
    private String OrderBy;

    /**
    * <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC，默认DESC</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <ul><li>Qualifier: 函数版本，别名</li><li>TriggerName: 函数触发器名称</li><li>Description: 函数触发器描述</li></ul>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
     * Get <p>函数名称</p> 
     * @return FunctionName <p>函数名称</p>
     */
    public String getFunctionName() {
        return this.FunctionName;
    }

    /**
     * Set <p>函数名称</p>
     * @param FunctionName <p>函数名称</p>
     */
    public void setFunctionName(String FunctionName) {
        this.FunctionName = FunctionName;
    }

    /**
     * Get <p>命名空间，默认是default</p> 
     * @return Namespace <p>命名空间，默认是default</p>
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>命名空间，默认是default</p>
     * @param Namespace <p>命名空间，默认是default</p>
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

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
     * Get <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，TotalCount 仍返回符合查询条件的总数。</p> 
     * @return Limit <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，TotalCount 仍返回符合查询条件的总数。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，TotalCount 仍返回符合查询条件的总数。</p>
     * @param Limit <p>返回数据长度，取值为非负整数，默认值为 20。传入 0 时返回空列表，TotalCount 仍返回符合查询条件的总数。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>根据哪个字段进行返回结果排序,支持以下字段：add_time，mod_time，默认mod_time</p> 
     * @return OrderBy <p>根据哪个字段进行返回结果排序,支持以下字段：add_time，mod_time，默认mod_time</p>
     */
    public String getOrderBy() {
        return this.OrderBy;
    }

    /**
     * Set <p>根据哪个字段进行返回结果排序,支持以下字段：add_time，mod_time，默认mod_time</p>
     * @param OrderBy <p>根据哪个字段进行返回结果排序,支持以下字段：add_time，mod_time，默认mod_time</p>
     */
    public void setOrderBy(String OrderBy) {
        this.OrderBy = OrderBy;
    }

    /**
     * Get <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC，默认DESC</p> 
     * @return Order <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC，默认DESC</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC，默认DESC</p>
     * @param Order <p>以升序还是降序的方式返回结果，可选值 ASC 和 DESC，默认DESC</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <ul><li>Qualifier: 函数版本，别名</li><li>TriggerName: 函数触发器名称</li><li>Description: 函数触发器描述</li></ul> 
     * @return Filters <ul><li>Qualifier: 函数版本，别名</li><li>TriggerName: 函数触发器名称</li><li>Description: 函数触发器描述</li></ul>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <ul><li>Qualifier: 函数版本，别名</li><li>TriggerName: 函数触发器名称</li><li>Description: 函数触发器描述</li></ul>
     * @param Filters <ul><li>Qualifier: 函数版本，别名</li><li>TriggerName: 函数触发器名称</li><li>Description: 函数触发器描述</li></ul>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    public ListTriggersRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListTriggersRequest(ListTriggersRequest source) {
        if (source.FunctionName != null) {
            this.FunctionName = new String(source.FunctionName);
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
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
        this.setParamSimple(map, prefix + "FunctionName", this.FunctionName);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "OrderBy", this.OrderBy);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);

    }
}

