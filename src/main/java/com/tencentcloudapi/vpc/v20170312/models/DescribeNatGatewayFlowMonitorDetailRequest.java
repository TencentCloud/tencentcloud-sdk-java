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
package com.tencentcloudapi.vpc.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeNatGatewayFlowMonitorDetailRequest extends AbstractModel {

    /**
    * <p>时间点。表示要查询的时刻。聚合粒度为60、300时，会查询最近一个整分钟开始的聚合周期；聚合粒度为3600时，会查询最近一个整点开始的聚合周期；聚合粒度为86400时，会查询最近一个整天开始的聚合周期。形如：<code>2019-03-24T10:51:23+08:00</code>。</p>
    */
    @SerializedName("TimePoint")
    @Expose
    private String TimePoint;

    /**
    * <p>NAT网关的ID，形如：<code>nat-ig8xpno8</code>。</p>
    */
    @SerializedName("NatGatewayId")
    @Expose
    private String NatGatewayId;

    /**
    * <p>展示排序靠前的数据。默认值：10，表示默认展示排序前 10 的数据。最大值：100。</p>
    */
    @SerializedName("TopN")
    @Expose
    private Long TopN;

    /**
    * <p>VPC内部IPv4地址，精确匹配</p>
    */
    @SerializedName("PrivateIpAddress")
    @Expose
    private String PrivateIpAddress;

    /**
    * <p>排序字段。支持：入包量<code>InPkg</code>、出包量<code>OutPkg</code>、入流量<code>InTraffic</code>、出流量<code>OutTraffic</code>，标准型nat额外支持 并发连接数<code>ConcurrentConnectionCount</code> 、新建连接速率<code>NewConnectionRate</code>。默认值<code>OutTraffic</code>。</p>
    */
    @SerializedName("OrderField")
    @Expose
    private String OrderField;

    /**
    * <p>聚合时间粒度。支持：60、300、3600、86400，即按照1分钟、5分钟、1小时、1天进行聚合查询。</p>
    */
    @SerializedName("AggregationTimeRange")
    @Expose
    private Long AggregationTimeRange;

    /**
    * <p>是否查询全部指标。默认值：True，表示查询全部指标。</p>
    */
    @SerializedName("AllMetricMode")
    @Expose
    private Boolean AllMetricMode;

    /**
     * Get <p>时间点。表示要查询的时刻。聚合粒度为60、300时，会查询最近一个整分钟开始的聚合周期；聚合粒度为3600时，会查询最近一个整点开始的聚合周期；聚合粒度为86400时，会查询最近一个整天开始的聚合周期。形如：<code>2019-03-24T10:51:23+08:00</code>。</p> 
     * @return TimePoint <p>时间点。表示要查询的时刻。聚合粒度为60、300时，会查询最近一个整分钟开始的聚合周期；聚合粒度为3600时，会查询最近一个整点开始的聚合周期；聚合粒度为86400时，会查询最近一个整天开始的聚合周期。形如：<code>2019-03-24T10:51:23+08:00</code>。</p>
     */
    public String getTimePoint() {
        return this.TimePoint;
    }

    /**
     * Set <p>时间点。表示要查询的时刻。聚合粒度为60、300时，会查询最近一个整分钟开始的聚合周期；聚合粒度为3600时，会查询最近一个整点开始的聚合周期；聚合粒度为86400时，会查询最近一个整天开始的聚合周期。形如：<code>2019-03-24T10:51:23+08:00</code>。</p>
     * @param TimePoint <p>时间点。表示要查询的时刻。聚合粒度为60、300时，会查询最近一个整分钟开始的聚合周期；聚合粒度为3600时，会查询最近一个整点开始的聚合周期；聚合粒度为86400时，会查询最近一个整天开始的聚合周期。形如：<code>2019-03-24T10:51:23+08:00</code>。</p>
     */
    public void setTimePoint(String TimePoint) {
        this.TimePoint = TimePoint;
    }

    /**
     * Get <p>NAT网关的ID，形如：<code>nat-ig8xpno8</code>。</p> 
     * @return NatGatewayId <p>NAT网关的ID，形如：<code>nat-ig8xpno8</code>。</p>
     */
    public String getNatGatewayId() {
        return this.NatGatewayId;
    }

    /**
     * Set <p>NAT网关的ID，形如：<code>nat-ig8xpno8</code>。</p>
     * @param NatGatewayId <p>NAT网关的ID，形如：<code>nat-ig8xpno8</code>。</p>
     */
    public void setNatGatewayId(String NatGatewayId) {
        this.NatGatewayId = NatGatewayId;
    }

    /**
     * Get <p>展示排序靠前的数据。默认值：10，表示默认展示排序前 10 的数据。最大值：100。</p> 
     * @return TopN <p>展示排序靠前的数据。默认值：10，表示默认展示排序前 10 的数据。最大值：100。</p>
     */
    public Long getTopN() {
        return this.TopN;
    }

    /**
     * Set <p>展示排序靠前的数据。默认值：10，表示默认展示排序前 10 的数据。最大值：100。</p>
     * @param TopN <p>展示排序靠前的数据。默认值：10，表示默认展示排序前 10 的数据。最大值：100。</p>
     */
    public void setTopN(Long TopN) {
        this.TopN = TopN;
    }

    /**
     * Get <p>VPC内部IPv4地址，精确匹配</p> 
     * @return PrivateIpAddress <p>VPC内部IPv4地址，精确匹配</p>
     */
    public String getPrivateIpAddress() {
        return this.PrivateIpAddress;
    }

    /**
     * Set <p>VPC内部IPv4地址，精确匹配</p>
     * @param PrivateIpAddress <p>VPC内部IPv4地址，精确匹配</p>
     */
    public void setPrivateIpAddress(String PrivateIpAddress) {
        this.PrivateIpAddress = PrivateIpAddress;
    }

    /**
     * Get <p>排序字段。支持：入包量<code>InPkg</code>、出包量<code>OutPkg</code>、入流量<code>InTraffic</code>、出流量<code>OutTraffic</code>，标准型nat额外支持 并发连接数<code>ConcurrentConnectionCount</code> 、新建连接速率<code>NewConnectionRate</code>。默认值<code>OutTraffic</code>。</p> 
     * @return OrderField <p>排序字段。支持：入包量<code>InPkg</code>、出包量<code>OutPkg</code>、入流量<code>InTraffic</code>、出流量<code>OutTraffic</code>，标准型nat额外支持 并发连接数<code>ConcurrentConnectionCount</code> 、新建连接速率<code>NewConnectionRate</code>。默认值<code>OutTraffic</code>。</p>
     */
    public String getOrderField() {
        return this.OrderField;
    }

    /**
     * Set <p>排序字段。支持：入包量<code>InPkg</code>、出包量<code>OutPkg</code>、入流量<code>InTraffic</code>、出流量<code>OutTraffic</code>，标准型nat额外支持 并发连接数<code>ConcurrentConnectionCount</code> 、新建连接速率<code>NewConnectionRate</code>。默认值<code>OutTraffic</code>。</p>
     * @param OrderField <p>排序字段。支持：入包量<code>InPkg</code>、出包量<code>OutPkg</code>、入流量<code>InTraffic</code>、出流量<code>OutTraffic</code>，标准型nat额外支持 并发连接数<code>ConcurrentConnectionCount</code> 、新建连接速率<code>NewConnectionRate</code>。默认值<code>OutTraffic</code>。</p>
     */
    public void setOrderField(String OrderField) {
        this.OrderField = OrderField;
    }

    /**
     * Get <p>聚合时间粒度。支持：60、300、3600、86400，即按照1分钟、5分钟、1小时、1天进行聚合查询。</p> 
     * @return AggregationTimeRange <p>聚合时间粒度。支持：60、300、3600、86400，即按照1分钟、5分钟、1小时、1天进行聚合查询。</p>
     */
    public Long getAggregationTimeRange() {
        return this.AggregationTimeRange;
    }

    /**
     * Set <p>聚合时间粒度。支持：60、300、3600、86400，即按照1分钟、5分钟、1小时、1天进行聚合查询。</p>
     * @param AggregationTimeRange <p>聚合时间粒度。支持：60、300、3600、86400，即按照1分钟、5分钟、1小时、1天进行聚合查询。</p>
     */
    public void setAggregationTimeRange(Long AggregationTimeRange) {
        this.AggregationTimeRange = AggregationTimeRange;
    }

    /**
     * Get <p>是否查询全部指标。默认值：True，表示查询全部指标。</p> 
     * @return AllMetricMode <p>是否查询全部指标。默认值：True，表示查询全部指标。</p>
     */
    public Boolean getAllMetricMode() {
        return this.AllMetricMode;
    }

    /**
     * Set <p>是否查询全部指标。默认值：True，表示查询全部指标。</p>
     * @param AllMetricMode <p>是否查询全部指标。默认值：True，表示查询全部指标。</p>
     */
    public void setAllMetricMode(Boolean AllMetricMode) {
        this.AllMetricMode = AllMetricMode;
    }

    public DescribeNatGatewayFlowMonitorDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeNatGatewayFlowMonitorDetailRequest(DescribeNatGatewayFlowMonitorDetailRequest source) {
        if (source.TimePoint != null) {
            this.TimePoint = new String(source.TimePoint);
        }
        if (source.NatGatewayId != null) {
            this.NatGatewayId = new String(source.NatGatewayId);
        }
        if (source.TopN != null) {
            this.TopN = new Long(source.TopN);
        }
        if (source.PrivateIpAddress != null) {
            this.PrivateIpAddress = new String(source.PrivateIpAddress);
        }
        if (source.OrderField != null) {
            this.OrderField = new String(source.OrderField);
        }
        if (source.AggregationTimeRange != null) {
            this.AggregationTimeRange = new Long(source.AggregationTimeRange);
        }
        if (source.AllMetricMode != null) {
            this.AllMetricMode = new Boolean(source.AllMetricMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TimePoint", this.TimePoint);
        this.setParamSimple(map, prefix + "NatGatewayId", this.NatGatewayId);
        this.setParamSimple(map, prefix + "TopN", this.TopN);
        this.setParamSimple(map, prefix + "PrivateIpAddress", this.PrivateIpAddress);
        this.setParamSimple(map, prefix + "OrderField", this.OrderField);
        this.setParamSimple(map, prefix + "AggregationTimeRange", this.AggregationTimeRange);
        this.setParamSimple(map, prefix + "AllMetricMode", this.AllMetricMode);

    }
}

