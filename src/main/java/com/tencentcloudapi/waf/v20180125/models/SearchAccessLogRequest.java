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

public class SearchAccessLogRequest extends AbstractModel {

    /**
    * <p>客户要查询的日志主题ID，每个客户都有对应的一个主题，新版本此字段填空字符串</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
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
    * <p>单次查询返回的日志条数，最大值为100</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>新版本此字段失效，填空字符串，翻页使用Page</p>
    */
    @SerializedName("Context")
    @Expose
    private String Context;

    /**
    * <p>日志接口是否按时间排序返回；可选值：asc(升序)、desc(降序)，默认为 desc</p>
    */
    @SerializedName("Sort")
    @Expose
    private String Sort;

    /**
    * <p>第几页，从0开始。新版本接口字段</p>
    */
    @SerializedName("Page")
    @Expose
    private Long Page;

    /**
     * Get <p>客户要查询的日志主题ID，每个客户都有对应的一个主题，新版本此字段填空字符串</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p> 
     * @return TopicId <p>客户要查询的日志主题ID，每个客户都有对应的一个主题，新版本此字段填空字符串</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set <p>客户要查询的日志主题ID，每个客户都有对应的一个主题，新版本此字段填空字符串</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
     * @param TopicId <p>客户要查询的日志主题ID，每个客户都有对应的一个主题，新版本此字段填空字符串</p><p>可通过查询日志主题列表接口 DescribeTopics 获取或在控制台查看</p>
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
     * Get <p>单次查询返回的日志条数，最大值为100</p> 
     * @return Limit <p>单次查询返回的日志条数，最大值为100</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>单次查询返回的日志条数，最大值为100</p>
     * @param Limit <p>单次查询返回的日志条数，最大值为100</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>新版本此字段失效，填空字符串，翻页使用Page</p> 
     * @return Context <p>新版本此字段失效，填空字符串，翻页使用Page</p>
     */
    public String getContext() {
        return this.Context;
    }

    /**
     * Set <p>新版本此字段失效，填空字符串，翻页使用Page</p>
     * @param Context <p>新版本此字段失效，填空字符串，翻页使用Page</p>
     */
    public void setContext(String Context) {
        this.Context = Context;
    }

    /**
     * Get <p>日志接口是否按时间排序返回；可选值：asc(升序)、desc(降序)，默认为 desc</p> 
     * @return Sort <p>日志接口是否按时间排序返回；可选值：asc(升序)、desc(降序)，默认为 desc</p>
     */
    public String getSort() {
        return this.Sort;
    }

    /**
     * Set <p>日志接口是否按时间排序返回；可选值：asc(升序)、desc(降序)，默认为 desc</p>
     * @param Sort <p>日志接口是否按时间排序返回；可选值：asc(升序)、desc(降序)，默认为 desc</p>
     */
    public void setSort(String Sort) {
        this.Sort = Sort;
    }

    /**
     * Get <p>第几页，从0开始。新版本接口字段</p> 
     * @return Page <p>第几页，从0开始。新版本接口字段</p>
     */
    public Long getPage() {
        return this.Page;
    }

    /**
     * Set <p>第几页，从0开始。新版本接口字段</p>
     * @param Page <p>第几页，从0开始。新版本接口字段</p>
     */
    public void setPage(Long Page) {
        this.Page = Page;
    }

    public SearchAccessLogRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchAccessLogRequest(SearchAccessLogRequest source) {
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
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Context != null) {
            this.Context = new String(source.Context);
        }
        if (source.Sort != null) {
            this.Sort = new String(source.Sort);
        }
        if (source.Page != null) {
            this.Page = new Long(source.Page);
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
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Context", this.Context);
        this.setParamSimple(map, prefix + "Sort", this.Sort);
        this.setParamSimple(map, prefix + "Page", this.Page);

    }
}

