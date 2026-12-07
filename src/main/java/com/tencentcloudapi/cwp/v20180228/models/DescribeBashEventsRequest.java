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

public class DescribeBashEventsRequest extends AbstractModel {

    /**
    * <p>返回数量，默认为10，最大值为100。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>过滤条件。</p><li>HostName - String - 是否必填：否 - 主机名</li><li>Hostip - String - 是否必填：否 - 主机内网IP</li><li>RuleCategory - Int - 是否必填：否 - 策略类型,全部或者单选(0:系统 1:用户)</li><li>RuleName - String - 是否必填：否 - 策略名称</li><li>RuleLevel - Int - 是否必填：否 - 威胁等级,可以多选</li><li>Status - Int - 是否必填：否 - 处理状态,可多选(0:待处理 1:已处理 2:已加白  3:已忽略 4:已删除 5:已拦截)</li><li>DetectBy - Int - 是否必填：否 - 数据来源,可多选(0:bash日志 1:实时监控)</li><li>StartTime - String - 是否必填：否 - 开始时间</li><li>EndTime - String - 是否必填：否 - 结束时间</li>
    */
    @SerializedName("Filters")
    @Expose
    private Filter [] Filters;

    /**
    * <p>偏移量，默认为0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>排序方式：根据请求次数排序：asc-升序/desc-降序</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>排序字段：CreateTime-发生时间。ModifyTime-处理时间</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
     * Get <p>返回数量，默认为10，最大值为100。</p> 
     * @return Limit <p>返回数量，默认为10，最大值为100。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>返回数量，默认为10，最大值为100。</p>
     * @param Limit <p>返回数量，默认为10，最大值为100。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>过滤条件。</p><li>HostName - String - 是否必填：否 - 主机名</li><li>Hostip - String - 是否必填：否 - 主机内网IP</li><li>RuleCategory - Int - 是否必填：否 - 策略类型,全部或者单选(0:系统 1:用户)</li><li>RuleName - String - 是否必填：否 - 策略名称</li><li>RuleLevel - Int - 是否必填：否 - 威胁等级,可以多选</li><li>Status - Int - 是否必填：否 - 处理状态,可多选(0:待处理 1:已处理 2:已加白  3:已忽略 4:已删除 5:已拦截)</li><li>DetectBy - Int - 是否必填：否 - 数据来源,可多选(0:bash日志 1:实时监控)</li><li>StartTime - String - 是否必填：否 - 开始时间</li><li>EndTime - String - 是否必填：否 - 结束时间</li> 
     * @return Filters <p>过滤条件。</p><li>HostName - String - 是否必填：否 - 主机名</li><li>Hostip - String - 是否必填：否 - 主机内网IP</li><li>RuleCategory - Int - 是否必填：否 - 策略类型,全部或者单选(0:系统 1:用户)</li><li>RuleName - String - 是否必填：否 - 策略名称</li><li>RuleLevel - Int - 是否必填：否 - 威胁等级,可以多选</li><li>Status - Int - 是否必填：否 - 处理状态,可多选(0:待处理 1:已处理 2:已加白  3:已忽略 4:已删除 5:已拦截)</li><li>DetectBy - Int - 是否必填：否 - 数据来源,可多选(0:bash日志 1:实时监控)</li><li>StartTime - String - 是否必填：否 - 开始时间</li><li>EndTime - String - 是否必填：否 - 结束时间</li>
     */
    public Filter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件。</p><li>HostName - String - 是否必填：否 - 主机名</li><li>Hostip - String - 是否必填：否 - 主机内网IP</li><li>RuleCategory - Int - 是否必填：否 - 策略类型,全部或者单选(0:系统 1:用户)</li><li>RuleName - String - 是否必填：否 - 策略名称</li><li>RuleLevel - Int - 是否必填：否 - 威胁等级,可以多选</li><li>Status - Int - 是否必填：否 - 处理状态,可多选(0:待处理 1:已处理 2:已加白  3:已忽略 4:已删除 5:已拦截)</li><li>DetectBy - Int - 是否必填：否 - 数据来源,可多选(0:bash日志 1:实时监控)</li><li>StartTime - String - 是否必填：否 - 开始时间</li><li>EndTime - String - 是否必填：否 - 结束时间</li>
     * @param Filters <p>过滤条件。</p><li>HostName - String - 是否必填：否 - 主机名</li><li>Hostip - String - 是否必填：否 - 主机内网IP</li><li>RuleCategory - Int - 是否必填：否 - 策略类型,全部或者单选(0:系统 1:用户)</li><li>RuleName - String - 是否必填：否 - 策略名称</li><li>RuleLevel - Int - 是否必填：否 - 威胁等级,可以多选</li><li>Status - Int - 是否必填：否 - 处理状态,可多选(0:待处理 1:已处理 2:已加白  3:已忽略 4:已删除 5:已拦截)</li><li>DetectBy - Int - 是否必填：否 - 数据来源,可多选(0:bash日志 1:实时监控)</li><li>StartTime - String - 是否必填：否 - 开始时间</li><li>EndTime - String - 是否必填：否 - 结束时间</li>
     */
    public void setFilters(Filter [] Filters) {
        this.Filters = Filters;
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
     * Get <p>排序字段：CreateTime-发生时间。ModifyTime-处理时间</p> 
     * @return By <p>排序字段：CreateTime-发生时间。ModifyTime-处理时间</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>排序字段：CreateTime-发生时间。ModifyTime-处理时间</p>
     * @param By <p>排序字段：CreateTime-发生时间。ModifyTime-处理时间</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    public DescribeBashEventsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeBashEventsRequest(DescribeBashEventsRequest source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Filters != null) {
            this.Filters = new Filter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new Filter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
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
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "By", this.By);

    }
}

