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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCrossAccountLogsRequest extends AbstractModel {

    /**
    * 跨账号 CLS 拉取公共配置
    */
    @SerializedName("Config")
    @Expose
    private UserLogConfig Config;

    /**
    * 要检索分析的日志的起始时间，Unix 时间戳（毫秒）
    */
    @SerializedName("From")
    @Expose
    private Long From;

    /**
    * 要检索分析的日志的结束时间，Unix 时间戳（毫秒）
    */
    @SerializedName("To")
    @Expose
    private Long To;

    /**
    * 检索分析语句，最大长度 12KB
    */
    @SerializedName("QueryString")
    @Expose
    private String QueryString;

    /**
    * 检索语法规则，0:Lucene，1:CQL（默认 1）
    */
    @SerializedName("QuerySyntax")
    @Expose
    private Long QuerySyntax;

    /**
    * 单个日志主题 ID（与 Topics 二选一）
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * 多日志主题列表（与 TopicId 二选一），最大 50 个
    */
    @SerializedName("Topics")
    @Expose
    private ClsMultiTopicSearchInformation [] Topics;

    /**
    * 原始日志按时间排序返回，asc/desc，默认 desc
    */
    @SerializedName("Sort")
    @Expose
    private String Sort;

    /**
    * 单次查询返回的原始日志条数，默认 100，最大 1000
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * 查询原始日志的偏移量，默认 0
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 透传上次接口返回的 Context 值
    */
    @SerializedName("Context")
    @Expose
    private String Context;

    /**
    * 统计分析采样率，默认 1（不采样）
    */
    @SerializedName("SamplingRate")
    @Expose
    private Float SamplingRate;

    /**
    * true 使用新的检索结果返回方式（AnalysisRecords/Columns）
    */
    @SerializedName("UseNewAnalysis")
    @Expose
    private Boolean UseNewAnalysis;

    /**
    * 是否高亮符合检索条件的关键词
    */
    @SerializedName("HighLight")
    @Expose
    private Boolean HighLight;

    /**
     * Get 跨账号 CLS 拉取公共配置 
     * @return Config 跨账号 CLS 拉取公共配置
     */
    public UserLogConfig getConfig() {
        return this.Config;
    }

    /**
     * Set 跨账号 CLS 拉取公共配置
     * @param Config 跨账号 CLS 拉取公共配置
     */
    public void setConfig(UserLogConfig Config) {
        this.Config = Config;
    }

    /**
     * Get 要检索分析的日志的起始时间，Unix 时间戳（毫秒） 
     * @return From 要检索分析的日志的起始时间，Unix 时间戳（毫秒）
     */
    public Long getFrom() {
        return this.From;
    }

    /**
     * Set 要检索分析的日志的起始时间，Unix 时间戳（毫秒）
     * @param From 要检索分析的日志的起始时间，Unix 时间戳（毫秒）
     */
    public void setFrom(Long From) {
        this.From = From;
    }

    /**
     * Get 要检索分析的日志的结束时间，Unix 时间戳（毫秒） 
     * @return To 要检索分析的日志的结束时间，Unix 时间戳（毫秒）
     */
    public Long getTo() {
        return this.To;
    }

    /**
     * Set 要检索分析的日志的结束时间，Unix 时间戳（毫秒）
     * @param To 要检索分析的日志的结束时间，Unix 时间戳（毫秒）
     */
    public void setTo(Long To) {
        this.To = To;
    }

    /**
     * Get 检索分析语句，最大长度 12KB 
     * @return QueryString 检索分析语句，最大长度 12KB
     */
    public String getQueryString() {
        return this.QueryString;
    }

    /**
     * Set 检索分析语句，最大长度 12KB
     * @param QueryString 检索分析语句，最大长度 12KB
     */
    public void setQueryString(String QueryString) {
        this.QueryString = QueryString;
    }

    /**
     * Get 检索语法规则，0:Lucene，1:CQL（默认 1） 
     * @return QuerySyntax 检索语法规则，0:Lucene，1:CQL（默认 1）
     */
    public Long getQuerySyntax() {
        return this.QuerySyntax;
    }

    /**
     * Set 检索语法规则，0:Lucene，1:CQL（默认 1）
     * @param QuerySyntax 检索语法规则，0:Lucene，1:CQL（默认 1）
     */
    public void setQuerySyntax(Long QuerySyntax) {
        this.QuerySyntax = QuerySyntax;
    }

    /**
     * Get 单个日志主题 ID（与 Topics 二选一） 
     * @return TopicId 单个日志主题 ID（与 Topics 二选一）
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set 单个日志主题 ID（与 Topics 二选一）
     * @param TopicId 单个日志主题 ID（与 Topics 二选一）
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get 多日志主题列表（与 TopicId 二选一），最大 50 个 
     * @return Topics 多日志主题列表（与 TopicId 二选一），最大 50 个
     */
    public ClsMultiTopicSearchInformation [] getTopics() {
        return this.Topics;
    }

    /**
     * Set 多日志主题列表（与 TopicId 二选一），最大 50 个
     * @param Topics 多日志主题列表（与 TopicId 二选一），最大 50 个
     */
    public void setTopics(ClsMultiTopicSearchInformation [] Topics) {
        this.Topics = Topics;
    }

    /**
     * Get 原始日志按时间排序返回，asc/desc，默认 desc 
     * @return Sort 原始日志按时间排序返回，asc/desc，默认 desc
     */
    public String getSort() {
        return this.Sort;
    }

    /**
     * Set 原始日志按时间排序返回，asc/desc，默认 desc
     * @param Sort 原始日志按时间排序返回，asc/desc，默认 desc
     */
    public void setSort(String Sort) {
        this.Sort = Sort;
    }

    /**
     * Get 单次查询返回的原始日志条数，默认 100，最大 1000 
     * @return Limit 单次查询返回的原始日志条数，默认 100，最大 1000
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 单次查询返回的原始日志条数，默认 100，最大 1000
     * @param Limit 单次查询返回的原始日志条数，默认 100，最大 1000
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get 查询原始日志的偏移量，默认 0 
     * @return Offset 查询原始日志的偏移量，默认 0
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 查询原始日志的偏移量，默认 0
     * @param Offset 查询原始日志的偏移量，默认 0
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 透传上次接口返回的 Context 值 
     * @return Context 透传上次接口返回的 Context 值
     */
    public String getContext() {
        return this.Context;
    }

    /**
     * Set 透传上次接口返回的 Context 值
     * @param Context 透传上次接口返回的 Context 值
     */
    public void setContext(String Context) {
        this.Context = Context;
    }

    /**
     * Get 统计分析采样率，默认 1（不采样） 
     * @return SamplingRate 统计分析采样率，默认 1（不采样）
     */
    public Float getSamplingRate() {
        return this.SamplingRate;
    }

    /**
     * Set 统计分析采样率，默认 1（不采样）
     * @param SamplingRate 统计分析采样率，默认 1（不采样）
     */
    public void setSamplingRate(Float SamplingRate) {
        this.SamplingRate = SamplingRate;
    }

    /**
     * Get true 使用新的检索结果返回方式（AnalysisRecords/Columns） 
     * @return UseNewAnalysis true 使用新的检索结果返回方式（AnalysisRecords/Columns）
     */
    public Boolean getUseNewAnalysis() {
        return this.UseNewAnalysis;
    }

    /**
     * Set true 使用新的检索结果返回方式（AnalysisRecords/Columns）
     * @param UseNewAnalysis true 使用新的检索结果返回方式（AnalysisRecords/Columns）
     */
    public void setUseNewAnalysis(Boolean UseNewAnalysis) {
        this.UseNewAnalysis = UseNewAnalysis;
    }

    /**
     * Get 是否高亮符合检索条件的关键词 
     * @return HighLight 是否高亮符合检索条件的关键词
     */
    public Boolean getHighLight() {
        return this.HighLight;
    }

    /**
     * Set 是否高亮符合检索条件的关键词
     * @param HighLight 是否高亮符合检索条件的关键词
     */
    public void setHighLight(Boolean HighLight) {
        this.HighLight = HighLight;
    }

    public DescribeCrossAccountLogsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCrossAccountLogsRequest(DescribeCrossAccountLogsRequest source) {
        if (source.Config != null) {
            this.Config = new UserLogConfig(source.Config);
        }
        if (source.From != null) {
            this.From = new Long(source.From);
        }
        if (source.To != null) {
            this.To = new Long(source.To);
        }
        if (source.QueryString != null) {
            this.QueryString = new String(source.QueryString);
        }
        if (source.QuerySyntax != null) {
            this.QuerySyntax = new Long(source.QuerySyntax);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.Topics != null) {
            this.Topics = new ClsMultiTopicSearchInformation[source.Topics.length];
            for (int i = 0; i < source.Topics.length; i++) {
                this.Topics[i] = new ClsMultiTopicSearchInformation(source.Topics[i]);
            }
        }
        if (source.Sort != null) {
            this.Sort = new String(source.Sort);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Context != null) {
            this.Context = new String(source.Context);
        }
        if (source.SamplingRate != null) {
            this.SamplingRate = new Float(source.SamplingRate);
        }
        if (source.UseNewAnalysis != null) {
            this.UseNewAnalysis = new Boolean(source.UseNewAnalysis);
        }
        if (source.HighLight != null) {
            this.HighLight = new Boolean(source.HighLight);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Config.", this.Config);
        this.setParamSimple(map, prefix + "From", this.From);
        this.setParamSimple(map, prefix + "To", this.To);
        this.setParamSimple(map, prefix + "QueryString", this.QueryString);
        this.setParamSimple(map, prefix + "QuerySyntax", this.QuerySyntax);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamArrayObj(map, prefix + "Topics.", this.Topics);
        this.setParamSimple(map, prefix + "Sort", this.Sort);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Context", this.Context);
        this.setParamSimple(map, prefix + "SamplingRate", this.SamplingRate);
        this.setParamSimple(map, prefix + "UseNewAnalysis", this.UseNewAnalysis);
        this.setParamSimple(map, prefix + "HighLight", this.HighLight);

    }
}

