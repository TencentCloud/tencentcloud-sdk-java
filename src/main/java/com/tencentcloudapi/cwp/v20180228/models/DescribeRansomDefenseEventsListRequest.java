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
package com.tencentcloudapi.cwp.v20180228.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeRansomDefenseEventsListRequest extends AbstractModel {

    /**
    * <p>分页参数 最大100条</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页参数</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>过滤条件。</p><li>HostName- string- 主机名称</li><li>Status - Uint64 - 0待处理，1已处理，2已信任</li><li>HostIp- String - 主机ip</li>
    */
    @SerializedName("Filters")
    @Expose
    private Filters [] Filters;

    /**
    * <p>排序方法 ASC DESC</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>排序字段支持CreateTime</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
    * <p>事件创建起始时间</p>
    */
    @SerializedName("CreateBeginTime")
    @Expose
    private String CreateBeginTime;

    /**
    * <p>事件创建结束时间</p>
    */
    @SerializedName("CreateEndTime")
    @Expose
    private String CreateEndTime;

    /**
     * Get <p>分页参数 最大100条</p> 
     * @return Limit <p>分页参数 最大100条</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页参数 最大100条</p>
     * @param Limit <p>分页参数 最大100条</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页参数</p> 
     * @return Offset <p>分页参数</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页参数</p>
     * @param Offset <p>分页参数</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>过滤条件。</p><li>HostName- string- 主机名称</li><li>Status - Uint64 - 0待处理，1已处理，2已信任</li><li>HostIp- String - 主机ip</li> 
     * @return Filters <p>过滤条件。</p><li>HostName- string- 主机名称</li><li>Status - Uint64 - 0待处理，1已处理，2已信任</li><li>HostIp- String - 主机ip</li>
     */
    public Filters [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件。</p><li>HostName- string- 主机名称</li><li>Status - Uint64 - 0待处理，1已处理，2已信任</li><li>HostIp- String - 主机ip</li>
     * @param Filters <p>过滤条件。</p><li>HostName- string- 主机名称</li><li>Status - Uint64 - 0待处理，1已处理，2已信任</li><li>HostIp- String - 主机ip</li>
     */
    public void setFilters(Filters [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>排序方法 ASC DESC</p> 
     * @return Order <p>排序方法 ASC DESC</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>排序方法 ASC DESC</p>
     * @param Order <p>排序方法 ASC DESC</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>排序字段支持CreateTime</p> 
     * @return By <p>排序字段支持CreateTime</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>排序字段支持CreateTime</p>
     * @param By <p>排序字段支持CreateTime</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    /**
     * Get <p>事件创建起始时间</p> 
     * @return CreateBeginTime <p>事件创建起始时间</p>
     */
    public String getCreateBeginTime() {
        return this.CreateBeginTime;
    }

    /**
     * Set <p>事件创建起始时间</p>
     * @param CreateBeginTime <p>事件创建起始时间</p>
     */
    public void setCreateBeginTime(String CreateBeginTime) {
        this.CreateBeginTime = CreateBeginTime;
    }

    /**
     * Get <p>事件创建结束时间</p> 
     * @return CreateEndTime <p>事件创建结束时间</p>
     */
    public String getCreateEndTime() {
        return this.CreateEndTime;
    }

    /**
     * Set <p>事件创建结束时间</p>
     * @param CreateEndTime <p>事件创建结束时间</p>
     */
    public void setCreateEndTime(String CreateEndTime) {
        this.CreateEndTime = CreateEndTime;
    }

    public DescribeRansomDefenseEventsListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeRansomDefenseEventsListRequest(DescribeRansomDefenseEventsListRequest source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new Filters[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filters(source.Filters[i]);
            }
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.By != null) {
            this.By = new String(source.By);
        }
        if (source.CreateBeginTime != null) {
            this.CreateBeginTime = new String(source.CreateBeginTime);
        }
        if (source.CreateEndTime != null) {
            this.CreateEndTime = new String(source.CreateEndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "By", this.By);
        this.setParamSimple(map, prefix + "CreateBeginTime", this.CreateBeginTime);
        this.setParamSimple(map, prefix + "CreateEndTime", this.CreateEndTime);

    }
}

