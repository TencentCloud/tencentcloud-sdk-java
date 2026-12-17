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
package com.tencentcloudapi.iotexplorer.v20190423.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InvokeAISearchServiceRequest extends AbstractModel {

    /**
    * <p>产品ID</p>
    */
    @SerializedName("ProductId")
    @Expose
    private String ProductId;

    /**
    * <p>设备名称</p>
    */
    @SerializedName("DeviceName")
    @Expose
    private String DeviceName;

    /**
    * <p>用户输入的自然语言检索文本</p>
    */
    @SerializedName("Query")
    @Expose
    private String Query;

    /**
    * <p>是否需要返回搜索结果的总结文本</p><p>枚举值：</p><ul><li>true： 返回搜索结果总结（默认）</li><li>false： 不返回搜索结果总结</li></ul><p>默认值：true</p><p>开启该功能会略微增大响应时延</p>
    */
    @SerializedName("EnableSummary")
    @Expose
    private Boolean EnableSummary;

    /**
    * <p>搜索结果总结的语言类型</p><p>枚举值：</p><ul><li>zh-CN： 简体中文</li><li>en-US： 英语</li><li>id-ID： 印度尼西亚语</li><li>th-TH： 泰语</li></ul>
    */
    @SerializedName("SummaryLang")
    @Expose
    private String SummaryLang;

    /**
    * <p>搜索模式</p><p>枚举值：</p><ul><li>1： 高级搜索（默认）</li><li>2： 快速搜索（响应速度更快，但精度低于高级搜索）</li></ul><p>默认值：1</p>
    */
    @SerializedName("SearchMode")
    @Expose
    private Long SearchMode;

    /**
    * <p>时区</p><p>参数格式：填写符合 IANA 标准的时区，例如：Asia/Shanghai、Asia/Bangkok</p><p>默认值：Asia/Shanghai</p>
    */
    @SerializedName("TimeZone")
    @Expose
    private String TimeZone;

    /**
    * <p>搜索范围的开始时间 UNIX 时间戳</p><p>单位：毫秒</p>
    */
    @SerializedName("StartTimeMs")
    @Expose
    private Long StartTimeMs;

    /**
    * <p>搜索范围的结束时间 UNIX 时间戳</p><p>单位：毫秒</p>
    */
    @SerializedName("EndTimeMs")
    @Expose
    private Long EndTimeMs;

    /**
    * <p>搜索结果的排序方式</p><p>枚举值：</p><ul><li>CORRELATION： 按相关性（默认）</li><li>TIME_ASC： 按时间升序</li><li>TIME_DESC： 按时间降序</li></ul><p>默认值：CORRELATION</p>
    */
    @SerializedName("Order")
    @Expose
    private String Order;

    /**
    * <p>最终输出的结果条数</p><p>非语义类型的检索意图（例如仅时间条件的 Query “昨天的视频”），最多返回 1000 条；语义类型的检索意图，最多返回 100 条。设置 Limit 不影响搜索结果总结中体现的实际检索到的结果数。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>是否输出原始任务信息</p>
    */
    @SerializedName("WithTaskInfo")
    @Expose
    private Boolean WithTaskInfo;

    /**
    * <p>通道ID</p>
    */
    @SerializedName("ChannelId")
    @Expose
    private Long ChannelId;

    /**
    * <p>向量搜索的相似度搜索半径</p><p>此参数已废弃</p>
    */
    @SerializedName("VectorSearchRadius")
    @Expose
    private Float VectorSearchRadius;

    /**
    * <p>指定向量搜索最相似的 Top K</p><p>此参数已废弃</p>
    */
    @SerializedName("VectorSearchTopK")
    @Expose
    private Long VectorSearchTopK;

    /**
     * Get <p>产品ID</p> 
     * @return ProductId <p>产品ID</p>
     */
    public String getProductId() {
        return this.ProductId;
    }

    /**
     * Set <p>产品ID</p>
     * @param ProductId <p>产品ID</p>
     */
    public void setProductId(String ProductId) {
        this.ProductId = ProductId;
    }

    /**
     * Get <p>设备名称</p> 
     * @return DeviceName <p>设备名称</p>
     */
    public String getDeviceName() {
        return this.DeviceName;
    }

    /**
     * Set <p>设备名称</p>
     * @param DeviceName <p>设备名称</p>
     */
    public void setDeviceName(String DeviceName) {
        this.DeviceName = DeviceName;
    }

    /**
     * Get <p>用户输入的自然语言检索文本</p> 
     * @return Query <p>用户输入的自然语言检索文本</p>
     */
    public String getQuery() {
        return this.Query;
    }

    /**
     * Set <p>用户输入的自然语言检索文本</p>
     * @param Query <p>用户输入的自然语言检索文本</p>
     */
    public void setQuery(String Query) {
        this.Query = Query;
    }

    /**
     * Get <p>是否需要返回搜索结果的总结文本</p><p>枚举值：</p><ul><li>true： 返回搜索结果总结（默认）</li><li>false： 不返回搜索结果总结</li></ul><p>默认值：true</p><p>开启该功能会略微增大响应时延</p> 
     * @return EnableSummary <p>是否需要返回搜索结果的总结文本</p><p>枚举值：</p><ul><li>true： 返回搜索结果总结（默认）</li><li>false： 不返回搜索结果总结</li></ul><p>默认值：true</p><p>开启该功能会略微增大响应时延</p>
     */
    public Boolean getEnableSummary() {
        return this.EnableSummary;
    }

    /**
     * Set <p>是否需要返回搜索结果的总结文本</p><p>枚举值：</p><ul><li>true： 返回搜索结果总结（默认）</li><li>false： 不返回搜索结果总结</li></ul><p>默认值：true</p><p>开启该功能会略微增大响应时延</p>
     * @param EnableSummary <p>是否需要返回搜索结果的总结文本</p><p>枚举值：</p><ul><li>true： 返回搜索结果总结（默认）</li><li>false： 不返回搜索结果总结</li></ul><p>默认值：true</p><p>开启该功能会略微增大响应时延</p>
     */
    public void setEnableSummary(Boolean EnableSummary) {
        this.EnableSummary = EnableSummary;
    }

    /**
     * Get <p>搜索结果总结的语言类型</p><p>枚举值：</p><ul><li>zh-CN： 简体中文</li><li>en-US： 英语</li><li>id-ID： 印度尼西亚语</li><li>th-TH： 泰语</li></ul> 
     * @return SummaryLang <p>搜索结果总结的语言类型</p><p>枚举值：</p><ul><li>zh-CN： 简体中文</li><li>en-US： 英语</li><li>id-ID： 印度尼西亚语</li><li>th-TH： 泰语</li></ul>
     */
    public String getSummaryLang() {
        return this.SummaryLang;
    }

    /**
     * Set <p>搜索结果总结的语言类型</p><p>枚举值：</p><ul><li>zh-CN： 简体中文</li><li>en-US： 英语</li><li>id-ID： 印度尼西亚语</li><li>th-TH： 泰语</li></ul>
     * @param SummaryLang <p>搜索结果总结的语言类型</p><p>枚举值：</p><ul><li>zh-CN： 简体中文</li><li>en-US： 英语</li><li>id-ID： 印度尼西亚语</li><li>th-TH： 泰语</li></ul>
     */
    public void setSummaryLang(String SummaryLang) {
        this.SummaryLang = SummaryLang;
    }

    /**
     * Get <p>搜索模式</p><p>枚举值：</p><ul><li>1： 高级搜索（默认）</li><li>2： 快速搜索（响应速度更快，但精度低于高级搜索）</li></ul><p>默认值：1</p> 
     * @return SearchMode <p>搜索模式</p><p>枚举值：</p><ul><li>1： 高级搜索（默认）</li><li>2： 快速搜索（响应速度更快，但精度低于高级搜索）</li></ul><p>默认值：1</p>
     */
    public Long getSearchMode() {
        return this.SearchMode;
    }

    /**
     * Set <p>搜索模式</p><p>枚举值：</p><ul><li>1： 高级搜索（默认）</li><li>2： 快速搜索（响应速度更快，但精度低于高级搜索）</li></ul><p>默认值：1</p>
     * @param SearchMode <p>搜索模式</p><p>枚举值：</p><ul><li>1： 高级搜索（默认）</li><li>2： 快速搜索（响应速度更快，但精度低于高级搜索）</li></ul><p>默认值：1</p>
     */
    public void setSearchMode(Long SearchMode) {
        this.SearchMode = SearchMode;
    }

    /**
     * Get <p>时区</p><p>参数格式：填写符合 IANA 标准的时区，例如：Asia/Shanghai、Asia/Bangkok</p><p>默认值：Asia/Shanghai</p> 
     * @return TimeZone <p>时区</p><p>参数格式：填写符合 IANA 标准的时区，例如：Asia/Shanghai、Asia/Bangkok</p><p>默认值：Asia/Shanghai</p>
     */
    public String getTimeZone() {
        return this.TimeZone;
    }

    /**
     * Set <p>时区</p><p>参数格式：填写符合 IANA 标准的时区，例如：Asia/Shanghai、Asia/Bangkok</p><p>默认值：Asia/Shanghai</p>
     * @param TimeZone <p>时区</p><p>参数格式：填写符合 IANA 标准的时区，例如：Asia/Shanghai、Asia/Bangkok</p><p>默认值：Asia/Shanghai</p>
     */
    public void setTimeZone(String TimeZone) {
        this.TimeZone = TimeZone;
    }

    /**
     * Get <p>搜索范围的开始时间 UNIX 时间戳</p><p>单位：毫秒</p> 
     * @return StartTimeMs <p>搜索范围的开始时间 UNIX 时间戳</p><p>单位：毫秒</p>
     */
    public Long getStartTimeMs() {
        return this.StartTimeMs;
    }

    /**
     * Set <p>搜索范围的开始时间 UNIX 时间戳</p><p>单位：毫秒</p>
     * @param StartTimeMs <p>搜索范围的开始时间 UNIX 时间戳</p><p>单位：毫秒</p>
     */
    public void setStartTimeMs(Long StartTimeMs) {
        this.StartTimeMs = StartTimeMs;
    }

    /**
     * Get <p>搜索范围的结束时间 UNIX 时间戳</p><p>单位：毫秒</p> 
     * @return EndTimeMs <p>搜索范围的结束时间 UNIX 时间戳</p><p>单位：毫秒</p>
     */
    public Long getEndTimeMs() {
        return this.EndTimeMs;
    }

    /**
     * Set <p>搜索范围的结束时间 UNIX 时间戳</p><p>单位：毫秒</p>
     * @param EndTimeMs <p>搜索范围的结束时间 UNIX 时间戳</p><p>单位：毫秒</p>
     */
    public void setEndTimeMs(Long EndTimeMs) {
        this.EndTimeMs = EndTimeMs;
    }

    /**
     * Get <p>搜索结果的排序方式</p><p>枚举值：</p><ul><li>CORRELATION： 按相关性（默认）</li><li>TIME_ASC： 按时间升序</li><li>TIME_DESC： 按时间降序</li></ul><p>默认值：CORRELATION</p> 
     * @return Order <p>搜索结果的排序方式</p><p>枚举值：</p><ul><li>CORRELATION： 按相关性（默认）</li><li>TIME_ASC： 按时间升序</li><li>TIME_DESC： 按时间降序</li></ul><p>默认值：CORRELATION</p>
     */
    public String getOrder() {
        return this.Order;
    }

    /**
     * Set <p>搜索结果的排序方式</p><p>枚举值：</p><ul><li>CORRELATION： 按相关性（默认）</li><li>TIME_ASC： 按时间升序</li><li>TIME_DESC： 按时间降序</li></ul><p>默认值：CORRELATION</p>
     * @param Order <p>搜索结果的排序方式</p><p>枚举值：</p><ul><li>CORRELATION： 按相关性（默认）</li><li>TIME_ASC： 按时间升序</li><li>TIME_DESC： 按时间降序</li></ul><p>默认值：CORRELATION</p>
     */
    public void setOrder(String Order) {
        this.Order = Order;
    }

    /**
     * Get <p>最终输出的结果条数</p><p>非语义类型的检索意图（例如仅时间条件的 Query “昨天的视频”），最多返回 1000 条；语义类型的检索意图，最多返回 100 条。设置 Limit 不影响搜索结果总结中体现的实际检索到的结果数。</p> 
     * @return Limit <p>最终输出的结果条数</p><p>非语义类型的检索意图（例如仅时间条件的 Query “昨天的视频”），最多返回 1000 条；语义类型的检索意图，最多返回 100 条。设置 Limit 不影响搜索结果总结中体现的实际检索到的结果数。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>最终输出的结果条数</p><p>非语义类型的检索意图（例如仅时间条件的 Query “昨天的视频”），最多返回 1000 条；语义类型的检索意图，最多返回 100 条。设置 Limit 不影响搜索结果总结中体现的实际检索到的结果数。</p>
     * @param Limit <p>最终输出的结果条数</p><p>非语义类型的检索意图（例如仅时间条件的 Query “昨天的视频”），最多返回 1000 条；语义类型的检索意图，最多返回 100 条。设置 Limit 不影响搜索结果总结中体现的实际检索到的结果数。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>是否输出原始任务信息</p> 
     * @return WithTaskInfo <p>是否输出原始任务信息</p>
     */
    public Boolean getWithTaskInfo() {
        return this.WithTaskInfo;
    }

    /**
     * Set <p>是否输出原始任务信息</p>
     * @param WithTaskInfo <p>是否输出原始任务信息</p>
     */
    public void setWithTaskInfo(Boolean WithTaskInfo) {
        this.WithTaskInfo = WithTaskInfo;
    }

    /**
     * Get <p>通道ID</p> 
     * @return ChannelId <p>通道ID</p>
     */
    public Long getChannelId() {
        return this.ChannelId;
    }

    /**
     * Set <p>通道ID</p>
     * @param ChannelId <p>通道ID</p>
     */
    public void setChannelId(Long ChannelId) {
        this.ChannelId = ChannelId;
    }

    /**
     * Get <p>向量搜索的相似度搜索半径</p><p>此参数已废弃</p> 
     * @return VectorSearchRadius <p>向量搜索的相似度搜索半径</p><p>此参数已废弃</p>
     */
    public Float getVectorSearchRadius() {
        return this.VectorSearchRadius;
    }

    /**
     * Set <p>向量搜索的相似度搜索半径</p><p>此参数已废弃</p>
     * @param VectorSearchRadius <p>向量搜索的相似度搜索半径</p><p>此参数已废弃</p>
     */
    public void setVectorSearchRadius(Float VectorSearchRadius) {
        this.VectorSearchRadius = VectorSearchRadius;
    }

    /**
     * Get <p>指定向量搜索最相似的 Top K</p><p>此参数已废弃</p> 
     * @return VectorSearchTopK <p>指定向量搜索最相似的 Top K</p><p>此参数已废弃</p>
     */
    public Long getVectorSearchTopK() {
        return this.VectorSearchTopK;
    }

    /**
     * Set <p>指定向量搜索最相似的 Top K</p><p>此参数已废弃</p>
     * @param VectorSearchTopK <p>指定向量搜索最相似的 Top K</p><p>此参数已废弃</p>
     */
    public void setVectorSearchTopK(Long VectorSearchTopK) {
        this.VectorSearchTopK = VectorSearchTopK;
    }

    public InvokeAISearchServiceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InvokeAISearchServiceRequest(InvokeAISearchServiceRequest source) {
        if (source.ProductId != null) {
            this.ProductId = new String(source.ProductId);
        }
        if (source.DeviceName != null) {
            this.DeviceName = new String(source.DeviceName);
        }
        if (source.Query != null) {
            this.Query = new String(source.Query);
        }
        if (source.EnableSummary != null) {
            this.EnableSummary = new Boolean(source.EnableSummary);
        }
        if (source.SummaryLang != null) {
            this.SummaryLang = new String(source.SummaryLang);
        }
        if (source.SearchMode != null) {
            this.SearchMode = new Long(source.SearchMode);
        }
        if (source.TimeZone != null) {
            this.TimeZone = new String(source.TimeZone);
        }
        if (source.StartTimeMs != null) {
            this.StartTimeMs = new Long(source.StartTimeMs);
        }
        if (source.EndTimeMs != null) {
            this.EndTimeMs = new Long(source.EndTimeMs);
        }
        if (source.Order != null) {
            this.Order = new String(source.Order);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.WithTaskInfo != null) {
            this.WithTaskInfo = new Boolean(source.WithTaskInfo);
        }
        if (source.ChannelId != null) {
            this.ChannelId = new Long(source.ChannelId);
        }
        if (source.VectorSearchRadius != null) {
            this.VectorSearchRadius = new Float(source.VectorSearchRadius);
        }
        if (source.VectorSearchTopK != null) {
            this.VectorSearchTopK = new Long(source.VectorSearchTopK);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProductId", this.ProductId);
        this.setParamSimple(map, prefix + "DeviceName", this.DeviceName);
        this.setParamSimple(map, prefix + "Query", this.Query);
        this.setParamSimple(map, prefix + "EnableSummary", this.EnableSummary);
        this.setParamSimple(map, prefix + "SummaryLang", this.SummaryLang);
        this.setParamSimple(map, prefix + "SearchMode", this.SearchMode);
        this.setParamSimple(map, prefix + "TimeZone", this.TimeZone);
        this.setParamSimple(map, prefix + "StartTimeMs", this.StartTimeMs);
        this.setParamSimple(map, prefix + "EndTimeMs", this.EndTimeMs);
        this.setParamSimple(map, prefix + "Order", this.Order);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "WithTaskInfo", this.WithTaskInfo);
        this.setParamSimple(map, prefix + "ChannelId", this.ChannelId);
        this.setParamSimple(map, prefix + "VectorSearchRadius", this.VectorSearchRadius);
        this.setParamSimple(map, prefix + "VectorSearchTopK", this.VectorSearchTopK);

    }
}

