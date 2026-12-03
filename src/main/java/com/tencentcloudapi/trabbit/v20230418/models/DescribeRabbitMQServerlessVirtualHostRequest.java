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
package com.tencentcloudapi.trabbit.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRabbitMQServerlessVirtualHostRequest extends AbstractModel {

    /**
    * <p>集群实例Id</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>vhost名,不传则查询全部</p>
    */
    @SerializedName("VirtualHost")
    @Expose
    private String VirtualHost;

    /**
    * <p>分页Offset</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>分页Limit</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>search-virtual-host：vhost名称模糊查询，之前前缀和后缀匹配</p>
    */
    @SerializedName("Filters")
    @Expose
    private Filter Filters;

    /**
    * <p>排序依据的字段：<br>MessageHeapCount - 消息堆积数；<br>MessageRateInOut - 生产消费速率之和；<br>MessageRateIn - 生产速率；<br>MessageRateOut - 消费速率；</p>
    */
    @SerializedName("SortElement")
    @Expose
    private String SortElement;

    /**
    * <p>排序顺序，asc或 desc</p>
    */
    @SerializedName("SortOrder")
    @Expose
    private String SortOrder;

    /**
     * Get <p>集群实例Id</p> 
     * @return InstanceId <p>集群实例Id</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>集群实例Id</p>
     * @param InstanceId <p>集群实例Id</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>vhost名,不传则查询全部</p> 
     * @return VirtualHost <p>vhost名,不传则查询全部</p>
     */
    public String getVirtualHost() {
        return this.VirtualHost;
    }

    /**
     * Set <p>vhost名,不传则查询全部</p>
     * @param VirtualHost <p>vhost名,不传则查询全部</p>
     */
    public void setVirtualHost(String VirtualHost) {
        this.VirtualHost = VirtualHost;
    }

    /**
     * Get <p>分页Offset</p> 
     * @return Offset <p>分页Offset</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页Offset</p>
     * @param Offset <p>分页Offset</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>分页Limit</p> 
     * @return Limit <p>分页Limit</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页Limit</p>
     * @param Limit <p>分页Limit</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>search-virtual-host：vhost名称模糊查询，之前前缀和后缀匹配</p> 
     * @return Filters <p>search-virtual-host：vhost名称模糊查询，之前前缀和后缀匹配</p>
     */
    public Filter getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>search-virtual-host：vhost名称模糊查询，之前前缀和后缀匹配</p>
     * @param Filters <p>search-virtual-host：vhost名称模糊查询，之前前缀和后缀匹配</p>
     */
    public void setFilters(Filter Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>排序依据的字段：<br>MessageHeapCount - 消息堆积数；<br>MessageRateInOut - 生产消费速率之和；<br>MessageRateIn - 生产速率；<br>MessageRateOut - 消费速率；</p> 
     * @return SortElement <p>排序依据的字段：<br>MessageHeapCount - 消息堆积数；<br>MessageRateInOut - 生产消费速率之和；<br>MessageRateIn - 生产速率；<br>MessageRateOut - 消费速率；</p>
     */
    public String getSortElement() {
        return this.SortElement;
    }

    /**
     * Set <p>排序依据的字段：<br>MessageHeapCount - 消息堆积数；<br>MessageRateInOut - 生产消费速率之和；<br>MessageRateIn - 生产速率；<br>MessageRateOut - 消费速率；</p>
     * @param SortElement <p>排序依据的字段：<br>MessageHeapCount - 消息堆积数；<br>MessageRateInOut - 生产消费速率之和；<br>MessageRateIn - 生产速率；<br>MessageRateOut - 消费速率；</p>
     */
    public void setSortElement(String SortElement) {
        this.SortElement = SortElement;
    }

    /**
     * Get <p>排序顺序，asc或 desc</p> 
     * @return SortOrder <p>排序顺序，asc或 desc</p>
     */
    public String getSortOrder() {
        return this.SortOrder;
    }

    /**
     * Set <p>排序顺序，asc或 desc</p>
     * @param SortOrder <p>排序顺序，asc或 desc</p>
     */
    public void setSortOrder(String SortOrder) {
        this.SortOrder = SortOrder;
    }

    public DescribeRabbitMQServerlessVirtualHostRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRabbitMQServerlessVirtualHostRequest(DescribeRabbitMQServerlessVirtualHostRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.VirtualHost != null) {
            this.VirtualHost = new String(source.VirtualHost);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new Filter(source.Filters);
        }
        if (source.SortElement != null) {
            this.SortElement = new String(source.SortElement);
        }
        if (source.SortOrder != null) {
            this.SortOrder = new String(source.SortOrder);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "VirtualHost", this.VirtualHost);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "SortElement", this.SortElement);
        this.setParamSimple(map, prefix + "SortOrder", this.SortOrder);

    }
}

