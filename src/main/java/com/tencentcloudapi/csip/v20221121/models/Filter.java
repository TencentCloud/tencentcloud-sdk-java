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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Filter extends AbstractModel {

    /**
    * <p>查询数量限制</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>查询偏移位置</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>排序采用升序还是降序 升:asc 降 desc</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>需排序的字段</p>
    */
    @SerializedName("By")
    @Expose
    private String By;

    /**
    * <p>过滤的列及内容</p>
    */
    @SerializedName("Filters")
    @Expose
    private WhereFilter [] Filters;

    /**
    * <p>可填无， 日志使用查询时间</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>可填无， 日志使用查询时间</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
     * Get <p>查询数量限制</p> 
     * @return Limit <p>查询数量限制</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>查询数量限制</p>
     * @param Limit <p>查询数量限制</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>查询偏移位置</p> 
     * @return Offset <p>查询偏移位置</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>查询偏移位置</p>
     * @param Offset <p>查询偏移位置</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>排序采用升序还是降序 升:asc 降 desc</p> 
     * @return Order <p>排序采用升序还是降序 升:asc 降 desc</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>排序采用升序还是降序 升:asc 降 desc</p>
     * @param Order <p>排序采用升序还是降序 升:asc 降 desc</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>需排序的字段</p> 
     * @return By <p>需排序的字段</p>
     */
    public String getBy() {
        return this.By;
    }

    /**
     * Set <p>需排序的字段</p>
     * @param By <p>需排序的字段</p>
     */
    public void setBy(String By) {
        this.By = By;
    }

    /**
     * Get <p>过滤的列及内容</p> 
     * @return Filters <p>过滤的列及内容</p>
     */
    public WhereFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤的列及内容</p>
     * @param Filters <p>过滤的列及内容</p>
     */
    public void setFilters(WhereFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>可填无， 日志使用查询时间</p> 
     * @return StartTime <p>可填无， 日志使用查询时间</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>可填无， 日志使用查询时间</p>
     * @param StartTime <p>可填无， 日志使用查询时间</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>可填无， 日志使用查询时间</p> 
     * @return EndTime <p>可填无， 日志使用查询时间</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>可填无， 日志使用查询时间</p>
     * @param EndTime <p>可填无， 日志使用查询时间</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    public Filter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Filter(Filter source) {
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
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
        if (source.Filters != null) {
            this.Filters = new WhereFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new WhereFilter(source.Filters[i]);
            }
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "By", this.By);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

