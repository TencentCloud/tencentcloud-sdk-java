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

public class DescribeVpnGatewaySslServerLogsRequest extends AbstractModel {

    /**
    * <p>SSL-VPN-SERVER实例ID。形如：vpns-f49l6u0z。</p>
    */
    @SerializedName("SslVpnServerId")
    @Expose
    private String SslVpnServerId;

    /**
    * <p>查询SSL-VPN-SERVER日志的开始时间；查询的起始时间，Unix 时间戳，单位：毫秒（ms）。</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>查询SSL-VPN-SERVER日志的结束时间；Unix 时间戳，单位：毫秒（ms）u200b，需晚于 StartTime。</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>偏移量</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>请求对象个数</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>时区信息，IANA 时区格式</p><p>默认值：Asia/Shanghai</p>
    */
    @SerializedName("Timezone")
    @Expose
    private String Timezone;

    /**
     * Get <p>SSL-VPN-SERVER实例ID。形如：vpns-f49l6u0z。</p> 
     * @return SslVpnServerId <p>SSL-VPN-SERVER实例ID。形如：vpns-f49l6u0z。</p>
     */
    public String getSslVpnServerId() {
        return this.SslVpnServerId;
    }

    /**
     * Set <p>SSL-VPN-SERVER实例ID。形如：vpns-f49l6u0z。</p>
     * @param SslVpnServerId <p>SSL-VPN-SERVER实例ID。形如：vpns-f49l6u0z。</p>
     */
    public void setSslVpnServerId(String SslVpnServerId) {
        this.SslVpnServerId = SslVpnServerId;
    }

    /**
     * Get <p>查询SSL-VPN-SERVER日志的开始时间；查询的起始时间，Unix 时间戳，单位：毫秒（ms）。</p> 
     * @return StartTime <p>查询SSL-VPN-SERVER日志的开始时间；查询的起始时间，Unix 时间戳，单位：毫秒（ms）。</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>查询SSL-VPN-SERVER日志的开始时间；查询的起始时间，Unix 时间戳，单位：毫秒（ms）。</p>
     * @param StartTime <p>查询SSL-VPN-SERVER日志的开始时间；查询的起始时间，Unix 时间戳，单位：毫秒（ms）。</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>查询SSL-VPN-SERVER日志的结束时间；Unix 时间戳，单位：毫秒（ms）u200b，需晚于 StartTime。</p> 
     * @return EndTime <p>查询SSL-VPN-SERVER日志的结束时间；Unix 时间戳，单位：毫秒（ms）u200b，需晚于 StartTime。</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>查询SSL-VPN-SERVER日志的结束时间；Unix 时间戳，单位：毫秒（ms）u200b，需晚于 StartTime。</p>
     * @param EndTime <p>查询SSL-VPN-SERVER日志的结束时间；Unix 时间戳，单位：毫秒（ms）u200b，需晚于 StartTime。</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>偏移量</p> 
     * @return Offset <p>偏移量</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>偏移量</p>
     * @param Offset <p>偏移量</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>请求对象个数</p> 
     * @return Limit <p>请求对象个数</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>请求对象个数</p>
     * @param Limit <p>请求对象个数</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>时区信息，IANA 时区格式</p><p>默认值：Asia/Shanghai</p> 
     * @return Timezone <p>时区信息，IANA 时区格式</p><p>默认值：Asia/Shanghai</p>
     */
    public String getTimezone() {
        return this.Timezone;
    }

    /**
     * Set <p>时区信息，IANA 时区格式</p><p>默认值：Asia/Shanghai</p>
     * @param Timezone <p>时区信息，IANA 时区格式</p><p>默认值：Asia/Shanghai</p>
     */
    public void setTimezone(String Timezone) {
        this.Timezone = Timezone;
    }

    public DescribeVpnGatewaySslServerLogsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeVpnGatewaySslServerLogsRequest(DescribeVpnGatewaySslServerLogsRequest source) {
        if (source.SslVpnServerId != null) {
            this.SslVpnServerId = new String(source.SslVpnServerId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Timezone != null) {
            this.Timezone = new String(source.Timezone);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SslVpnServerId", this.SslVpnServerId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Timezone", this.Timezone);

    }
}

