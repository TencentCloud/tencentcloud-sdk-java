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
package com.tencentcloudapi.waf.v20180125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeHistogramRequest extends AbstractModel {

    /**
    * <p>起始时间</p>
    */
    @SerializedName("FromTime")
    @Expose
    private String FromTime;

    /**
    * <p>结束时间</p>
    */
    @SerializedName("ToTime")
    @Expose
    private String ToTime;

    /**
    * <p>聚类字段，ip为ip聚合，art为响应耗时聚合，url为url聚合，local为ip转化的城市聚合,qps为每秒请求数峰值的聚合，up为上行带宽峰值聚合，down为下行带峰值聚合</p>
    */
    @SerializedName("QueryField")
    @Expose
    private String QueryField;

    /**
    * <p>条件，access为访问日志，attack为攻击日志</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>兼容Host，逐步淘汰Host字段</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>只有两个值有效，sparta-waf，clb-waf，不传则不过滤</p>
    */
    @SerializedName("Edition")
    @Expose
    private String Edition;

    /**
    * <p>WAF实例ID，不传则不过滤</p>
    */
    @SerializedName("InstanceID")
    @Expose
    private String InstanceID;

    /**
    * <p>域名过滤，不传则不过滤，用于替代Host字段，逐步淘汰Host</p>
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
     * Get <p>起始时间</p> 
     * @return FromTime <p>起始时间</p>
     */
    public String getFromTime() {
        return this.FromTime;
    }

    /**
     * Set <p>起始时间</p>
     * @param FromTime <p>起始时间</p>
     */
    public void setFromTime(String FromTime) {
        this.FromTime = FromTime;
    }

    /**
     * Get <p>结束时间</p> 
     * @return ToTime <p>结束时间</p>
     */
    public String getToTime() {
        return this.ToTime;
    }

    /**
     * Set <p>结束时间</p>
     * @param ToTime <p>结束时间</p>
     */
    public void setToTime(String ToTime) {
        this.ToTime = ToTime;
    }

    /**
     * Get <p>聚类字段，ip为ip聚合，art为响应耗时聚合，url为url聚合，local为ip转化的城市聚合,qps为每秒请求数峰值的聚合，up为上行带宽峰值聚合，down为下行带峰值聚合</p> 
     * @return QueryField <p>聚类字段，ip为ip聚合，art为响应耗时聚合，url为url聚合，local为ip转化的城市聚合,qps为每秒请求数峰值的聚合，up为上行带宽峰值聚合，down为下行带峰值聚合</p>
     */
    public String getQueryField() {
        return this.QueryField;
    }

    /**
     * Set <p>聚类字段，ip为ip聚合，art为响应耗时聚合，url为url聚合，local为ip转化的城市聚合,qps为每秒请求数峰值的聚合，up为上行带宽峰值聚合，down为下行带峰值聚合</p>
     * @param QueryField <p>聚类字段，ip为ip聚合，art为响应耗时聚合，url为url聚合，local为ip转化的城市聚合,qps为每秒请求数峰值的聚合，up为上行带宽峰值聚合，down为下行带峰值聚合</p>
     */
    public void setQueryField(String QueryField) {
        this.QueryField = QueryField;
    }

    /**
     * Get <p>条件，access为访问日志，attack为攻击日志</p> 
     * @return Source <p>条件，access为访问日志，attack为攻击日志</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>条件，access为访问日志，attack为攻击日志</p>
     * @param Source <p>条件，access为访问日志，attack为攻击日志</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>兼容Host，逐步淘汰Host字段</p> 
     * @return Host <p>兼容Host，逐步淘汰Host字段</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>兼容Host，逐步淘汰Host字段</p>
     * @param Host <p>兼容Host，逐步淘汰Host字段</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>只有两个值有效，sparta-waf，clb-waf，不传则不过滤</p> 
     * @return Edition <p>只有两个值有效，sparta-waf，clb-waf，不传则不过滤</p>
     */
    public String getEdition() {
        return this.Edition;
    }

    /**
     * Set <p>只有两个值有效，sparta-waf，clb-waf，不传则不过滤</p>
     * @param Edition <p>只有两个值有效，sparta-waf，clb-waf，不传则不过滤</p>
     */
    public void setEdition(String Edition) {
        this.Edition = Edition;
    }

    /**
     * Get <p>WAF实例ID，不传则不过滤</p> 
     * @return InstanceID <p>WAF实例ID，不传则不过滤</p>
     */
    public String getInstanceID() {
        return this.InstanceID;
    }

    /**
     * Set <p>WAF实例ID，不传则不过滤</p>
     * @param InstanceID <p>WAF实例ID，不传则不过滤</p>
     */
    public void setInstanceID(String InstanceID) {
        this.InstanceID = InstanceID;
    }

    /**
     * Get <p>域名过滤，不传则不过滤，用于替代Host字段，逐步淘汰Host</p> 
     * @return Domain <p>域名过滤，不传则不过滤，用于替代Host字段，逐步淘汰Host</p>
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>域名过滤，不传则不过滤，用于替代Host字段，逐步淘汰Host</p>
     * @param Domain <p>域名过滤，不传则不过滤，用于替代Host字段，逐步淘汰Host</p>
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    public DescribeHistogramRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeHistogramRequest(DescribeHistogramRequest source) {
        if (source.FromTime != null) {
            this.FromTime = new String(source.FromTime);
        }
        if (source.ToTime != null) {
            this.ToTime = new String(source.ToTime);
        }
        if (source.QueryField != null) {
            this.QueryField = new String(source.QueryField);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Edition != null) {
            this.Edition = new String(source.Edition);
        }
        if (source.InstanceID != null) {
            this.InstanceID = new String(source.InstanceID);
        }
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FromTime", this.FromTime);
        this.setParamSimple(map, prefix + "ToTime", this.ToTime);
        this.setParamSimple(map, prefix + "QueryField", this.QueryField);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Edition", this.Edition);
        this.setParamSimple(map, prefix + "InstanceID", this.InstanceID);
        this.setParamSimple(map, prefix + "Domain", this.Domain);

    }
}

