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

public class DescribeAccessHistogramRequest extends AbstractModel {

    /**
    * <p>老版本查询的日志主题ID，新版本传空字符串即可</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * <p>要查询的日志的起始时间，Unix时间戳，单位ms</p>
    */
    @SerializedName("From")
    @Expose
    private Long From;

    /**
    * <p>要查询的日志的结束时间，Unix时间戳，单位ms</p>
    */
    @SerializedName("To")
    @Expose
    private Long To;

    /**
    * <p>查询语句，语句长度最大为4096</p>
    */
    @SerializedName("Query")
    @Expose
    private String Query;

    /**
    * <p>柱状图间隔时间差，单位ms</p>
    */
    @SerializedName("Interval")
    @Expose
    private Long Interval;

    /**
     * Get <p>老版本查询的日志主题ID，新版本传空字符串即可</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p> 
     * @return TopicId <p>老版本查询的日志主题ID，新版本传空字符串即可</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>老版本查询的日志主题ID，新版本传空字符串即可</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
     * @param TopicId <p>老版本查询的日志主题ID，新版本传空字符串即可</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get <p>要查询的日志的起始时间，Unix时间戳，单位ms</p> 
     * @return From <p>要查询的日志的起始时间，Unix时间戳，单位ms</p>
     */
    public Long getFrom() {
        return this.From;
    }

    /**
     * Set <p>要查询的日志的起始时间，Unix时间戳，单位ms</p>
     * @param From <p>要查询的日志的起始时间，Unix时间戳，单位ms</p>
     */
    public void setFrom(Long From) {
        this.From = From;
    }

    /**
     * Get <p>要查询的日志的结束时间，Unix时间戳，单位ms</p> 
     * @return To <p>要查询的日志的结束时间，Unix时间戳，单位ms</p>
     */
    public Long getTo() {
        return this.To;
    }

    /**
     * Set <p>要查询的日志的结束时间，Unix时间戳，单位ms</p>
     * @param To <p>要查询的日志的结束时间，Unix时间戳，单位ms</p>
     */
    public void setTo(Long To) {
        this.To = To;
    }

    /**
     * Get <p>查询语句，语句长度最大为4096</p> 
     * @return Query <p>查询语句，语句长度最大为4096</p>
     */
    public String getQuery() {
        return this.Query;
    }

    /**
     * Set <p>查询语句，语句长度最大为4096</p>
     * @param Query <p>查询语句，语句长度最大为4096</p>
     */
    public void setQuery(String Query) {
        this.Query = Query;
    }

    /**
     * Get <p>柱状图间隔时间差，单位ms</p> 
     * @return Interval <p>柱状图间隔时间差，单位ms</p>
     */
    public Long getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>柱状图间隔时间差，单位ms</p>
     * @param Interval <p>柱状图间隔时间差，单位ms</p>
     */
    public void setInterval(Long Interval) {
        this.Interval = Interval;
    }

    public DescribeAccessHistogramRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAccessHistogramRequest(DescribeAccessHistogramRequest source) {
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.From != null) {
            this.From = new Long(source.From);
        }
        if (source.To != null) {
            this.To = new Long(source.To);
        }
        if (source.Query != null) {
            this.Query = new String(source.Query);
        }
        if (source.Interval != null) {
            this.Interval = new Long(source.Interval);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "From", this.From);
        this.setParamSimple(map, prefix + "To", this.To);
        this.setParamSimple(map, prefix + "Query", this.Query);
        this.setParamSimple(map, prefix + "Interval", this.Interval);

    }
}

