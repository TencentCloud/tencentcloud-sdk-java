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

public class DescribeCrossAccountTopicsRequest extends AbstractModel {

    /**
    * 跨账号 CLS 拉取公共配置
    */
    @SerializedName("Config")
    @Expose
    private UserLogConfig Config;

    /**
    * 过滤条件，支持 topicName/logsetName/topicId/logsetId/tagKey 等
    */
    @SerializedName("Filters")
    @Expose
    private ClsFilter [] Filters;

    /**
    * 分页的偏移量，默认值为 0
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 分页单页限制数目，默认值为 20，最大值 100
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * 控制 Filters 相关字段是否精确匹配
    */
    @SerializedName("PreciseSearch")
    @Expose
    private Long PreciseSearch;

    /**
    * 主题类型，0:日志主题（默认），1:指标主题
    */
    @SerializedName("BizType")
    @Expose
    private Long BizType;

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
     * Get 过滤条件，支持 topicName/logsetName/topicId/logsetId/tagKey 等 
     * @return Filters 过滤条件，支持 topicName/logsetName/topicId/logsetId/tagKey 等
     */
    public ClsFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set 过滤条件，支持 topicName/logsetName/topicId/logsetId/tagKey 等
     * @param Filters 过滤条件，支持 topicName/logsetName/topicId/logsetId/tagKey 等
     */
    public void setFilters(ClsFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get 分页的偏移量，默认值为 0 
     * @return Offset 分页的偏移量，默认值为 0
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 分页的偏移量，默认值为 0
     * @param Offset 分页的偏移量，默认值为 0
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 分页单页限制数目，默认值为 20，最大值 100 
     * @return Limit 分页单页限制数目，默认值为 20，最大值 100
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 分页单页限制数目，默认值为 20，最大值 100
     * @param Limit 分页单页限制数目，默认值为 20，最大值 100
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get 控制 Filters 相关字段是否精确匹配 
     * @return PreciseSearch 控制 Filters 相关字段是否精确匹配
     */
    public Long getPreciseSearch() {
        return this.PreciseSearch;
    }

    /**
     * Set 控制 Filters 相关字段是否精确匹配
     * @param PreciseSearch 控制 Filters 相关字段是否精确匹配
     */
    public void setPreciseSearch(Long PreciseSearch) {
        this.PreciseSearch = PreciseSearch;
    }

    /**
     * Get 主题类型，0:日志主题（默认），1:指标主题 
     * @return BizType 主题类型，0:日志主题（默认），1:指标主题
     */
    public Long getBizType() {
        return this.BizType;
    }

    /**
     * Set 主题类型，0:日志主题（默认），1:指标主题
     * @param BizType 主题类型，0:日志主题（默认），1:指标主题
     */
    public void setBizType(Long BizType) {
        this.BizType = BizType;
    }

    public DescribeCrossAccountTopicsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCrossAccountTopicsRequest(DescribeCrossAccountTopicsRequest source) {
        if (source.Config != null) {
            this.Config = new UserLogConfig(source.Config);
        }
        if (source.Filters != null) {
            this.Filters = new ClsFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new ClsFilter(source.Filters[i]);
            }
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.PreciseSearch != null) {
            this.PreciseSearch = new Long(source.PreciseSearch);
        }
        if (source.BizType != null) {
            this.BizType = new Long(source.BizType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Config.", this.Config);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "PreciseSearch", this.PreciseSearch);
        this.setParamSimple(map, prefix + "BizType", this.BizType);

    }
}

