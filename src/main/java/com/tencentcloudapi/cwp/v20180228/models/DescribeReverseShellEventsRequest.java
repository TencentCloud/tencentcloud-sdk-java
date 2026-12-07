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

public class DescribeReverseShellEventsRequest extends AbstractModel {

    /**
    * <p>返回数量，最大值为100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>偏移量，默认为0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>过滤条件。</p><li>ProcName - String - 是否必填：否 - 进程名(模糊匹配进程名或父进程名)</li><li>MachineName - String - 是否必填：否 - 主机名称(模糊匹配)</li><li>InstanceID - String - 是否必填：否 - 实例ID(模糊匹配)</li><li>IP - String - 是否必填：否 - 主机IP(内网IP或公网IP,模糊匹配)</li><li>Quuid - String - 是否必填：否 - 主机QUUID(支持多个)</li><li>Uuid - String - 是否必填：否 - 主机UUID</li><li>Status - String - 是否必填：否 - 处理状态(0:待处理 2:已加入白名单 3:已处理 4:已忽略)</li><li>DetectBy - String - 是否必填：否 - 检测方式(0:行为分析 1:命令特征检测)</li><li>ID - String - 是否必填：否 - 事件ID(支持多个)</li><li>CreateBeginTime - String - 是否必填：否 - 发生开始时间</li><li>CreateEndTime - String - 是否必填：否 - 发生结束时间</li>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>排序字段：CreateTime-发生时间</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
     * Get <p>返回数量，最大值为100。</p> 
     * @return Limit <p>返回数量，最大值为100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数量，最大值为100。</p>
     * @param Limit <p>返回数量，最大值为100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>偏移量，默认为0。</p> 
     * @return Offset <p>偏移量，默认为0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>偏移量，默认为0。</p>
     * @param Offset <p>偏移量，默认为0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>过滤条件。</p><li>ProcName - String - 是否必填：否 - 进程名(模糊匹配进程名或父进程名)</li><li>MachineName - String - 是否必填：否 - 主机名称(模糊匹配)</li><li>InstanceID - String - 是否必填：否 - 实例ID(模糊匹配)</li><li>IP - String - 是否必填：否 - 主机IP(内网IP或公网IP,模糊匹配)</li><li>Quuid - String - 是否必填：否 - 主机QUUID(支持多个)</li><li>Uuid - String - 是否必填：否 - 主机UUID</li><li>Status - String - 是否必填：否 - 处理状态(0:待处理 2:已加入白名单 3:已处理 4:已忽略)</li><li>DetectBy - String - 是否必填：否 - 检测方式(0:行为分析 1:命令特征检测)</li><li>ID - String - 是否必填：否 - 事件ID(支持多个)</li><li>CreateBeginTime - String - 是否必填：否 - 发生开始时间</li><li>CreateEndTime - String - 是否必填：否 - 发生结束时间</li> 
     * @return Filters <p>过滤条件。</p><li>ProcName - String - 是否必填：否 - 进程名(模糊匹配进程名或父进程名)</li><li>MachineName - String - 是否必填：否 - 主机名称(模糊匹配)</li><li>InstanceID - String - 是否必填：否 - 实例ID(模糊匹配)</li><li>IP - String - 是否必填：否 - 主机IP(内网IP或公网IP,模糊匹配)</li><li>Quuid - String - 是否必填：否 - 主机QUUID(支持多个)</li><li>Uuid - String - 是否必填：否 - 主机UUID</li><li>Status - String - 是否必填：否 - 处理状态(0:待处理 2:已加入白名单 3:已处理 4:已忽略)</li><li>DetectBy - String - 是否必填：否 - 检测方式(0:行为分析 1:命令特征检测)</li><li>ID - String - 是否必填：否 - 事件ID(支持多个)</li><li>CreateBeginTime - String - 是否必填：否 - 发生开始时间</li><li>CreateEndTime - String - 是否必填：否 - 发生结束时间</li>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件。</p><li>ProcName - String - 是否必填：否 - 进程名(模糊匹配进程名或父进程名)</li><li>MachineName - String - 是否必填：否 - 主机名称(模糊匹配)</li><li>InstanceID - String - 是否必填：否 - 实例ID(模糊匹配)</li><li>IP - String - 是否必填：否 - 主机IP(内网IP或公网IP,模糊匹配)</li><li>Quuid - String - 是否必填：否 - 主机QUUID(支持多个)</li><li>Uuid - String - 是否必填：否 - 主机UUID</li><li>Status - String - 是否必填：否 - 处理状态(0:待处理 2:已加入白名单 3:已处理 4:已忽略)</li><li>DetectBy - String - 是否必填：否 - 检测方式(0:行为分析 1:命令特征检测)</li><li>ID - String - 是否必填：否 - 事件ID(支持多个)</li><li>CreateBeginTime - String - 是否必填：否 - 发生开始时间</li><li>CreateEndTime - String - 是否必填：否 - 发生结束时间</li>
     * @param Filters <p>过滤条件。</p><li>ProcName - String - 是否必填：否 - 进程名(模糊匹配进程名或父进程名)</li><li>MachineName - String - 是否必填：否 - 主机名称(模糊匹配)</li><li>InstanceID - String - 是否必填：否 - 实例ID(模糊匹配)</li><li>IP - String - 是否必填：否 - 主机IP(内网IP或公网IP,模糊匹配)</li><li>Quuid - String - 是否必填：否 - 主机QUUID(支持多个)</li><li>Uuid - String - 是否必填：否 - 主机UUID</li><li>Status - String - 是否必填：否 - 处理状态(0:待处理 2:已加入白名单 3:已处理 4:已忽略)</li><li>DetectBy - String - 是否必填：否 - 检测方式(0:行为分析 1:命令特征检测)</li><li>ID - String - 是否必填：否 - 事件ID(支持多个)</li><li>CreateBeginTime - String - 是否必填：否 - 发生开始时间</li><li>CreateEndTime - String - 是否必填：否 - 发生结束时间</li>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p> 
     * @return Order <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p>
     * @param Order <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>排序字段：CreateTime-发生时间</p> 
     * @return By <p>排序字段：CreateTime-发生时间</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>排序字段：CreateTime-发生时间</p>
     * @param By <p>排序字段：CreateTime-发生时间</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    public DescribeReverseShellEventsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeReverseShellEventsRequest(DescribeReverseShellEventsRequest source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.By != null) {
            this.By = new String(source.By);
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

    }
}

