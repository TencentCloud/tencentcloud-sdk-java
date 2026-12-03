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

public class LogPullConfig extends AbstractModel {

    /**
    * <p>拉取方式</p>
    */
    @SerializedName("PullMode")
    @Expose
    private String PullMode;

    /**
    * <p>跨账号拉取配置 【后端校验】 PullMode == <code>CROSS_ACCOUNT</code> 时必填</p>
    */
    @SerializedName("CrossAccountConfig")
    @Expose
    private CrossAccountConfig CrossAccountConfig;

    /**
    * <p>日志时间范围起始，RFC3339 格式，如 <code>2026-04-01T10:00:00+08:00</code></p>
    */
    @SerializedName("LogStartTime")
    @Expose
    private String LogStartTime;

    /**
    * <p>日志时间范围结束，RFC3339 格式，如 <code>2026-04-01T11:00:00+08:00</code></p>
    */
    @SerializedName("LogEndTime")
    @Expose
    private String LogEndTime;

    /**
    * <p>筛选条件，JSON 格式的字符串，用于过滤需要拉取的日志</p>
    */
    @SerializedName("FilterQuery")
    @Expose
    private String FilterQuery;

    /**
    * <p>日志集 ID（CLS LogSet）</p>
    */
    @SerializedName("LogSetId")
    @Expose
    private String LogSetId;

    /**
    * <p>日志主题 ID（CLS LogTopic）</p>
    */
    @SerializedName("LogTopicId")
    @Expose
    private String LogTopicId;

    /**
    * <p>拉取到的日志总条数</p>
    */
    @SerializedName("LogTotalNumber")
    @Expose
    private String LogTotalNumber;

    /**
    * <p>CLS 日志所在地域（如 &#39;ap-guangzhou&#39; 广州、&#39;ap-shanghai&#39; 上海）</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
     * Get <p>拉取方式</p> 
     * @return PullMode <p>拉取方式</p>
     */
    public String getPullMode() {
        return this.PullMode;
    }

    /**
     * Set <p>拉取方式</p>
     * @param PullMode <p>拉取方式</p>
     */
    public void setPullMode(String PullMode) {
        this.PullMode = PullMode;
    }

    /**
     * Get <p>跨账号拉取配置 【后端校验】 PullMode == <code>CROSS_ACCOUNT</code> 时必填</p> 
     * @return CrossAccountConfig <p>跨账号拉取配置 【后端校验】 PullMode == <code>CROSS_ACCOUNT</code> 时必填</p>
     */
    public CrossAccountConfig getCrossAccountConfig() {
        return this.CrossAccountConfig;
    }

    /**
     * Set <p>跨账号拉取配置 【后端校验】 PullMode == <code>CROSS_ACCOUNT</code> 时必填</p>
     * @param CrossAccountConfig <p>跨账号拉取配置 【后端校验】 PullMode == <code>CROSS_ACCOUNT</code> 时必填</p>
     */
    public void setCrossAccountConfig(CrossAccountConfig CrossAccountConfig) {
        this.CrossAccountConfig = CrossAccountConfig;
    }

    /**
     * Get <p>日志时间范围起始，RFC3339 格式，如 <code>2026-04-01T10:00:00+08:00</code></p> 
     * @return LogStartTime <p>日志时间范围起始，RFC3339 格式，如 <code>2026-04-01T10:00:00+08:00</code></p>
     */
    public String getLogStartTime() {
        return this.LogStartTime;
    }

    /**
     * Set <p>日志时间范围起始，RFC3339 格式，如 <code>2026-04-01T10:00:00+08:00</code></p>
     * @param LogStartTime <p>日志时间范围起始，RFC3339 格式，如 <code>2026-04-01T10:00:00+08:00</code></p>
     */
    public void setLogStartTime(String LogStartTime) {
        this.LogStartTime = LogStartTime;
    }

    /**
     * Get <p>日志时间范围结束，RFC3339 格式，如 <code>2026-04-01T11:00:00+08:00</code></p> 
     * @return LogEndTime <p>日志时间范围结束，RFC3339 格式，如 <code>2026-04-01T11:00:00+08:00</code></p>
     */
    public String getLogEndTime() {
        return this.LogEndTime;
    }

    /**
     * Set <p>日志时间范围结束，RFC3339 格式，如 <code>2026-04-01T11:00:00+08:00</code></p>
     * @param LogEndTime <p>日志时间范围结束，RFC3339 格式，如 <code>2026-04-01T11:00:00+08:00</code></p>
     */
    public void setLogEndTime(String LogEndTime) {
        this.LogEndTime = LogEndTime;
    }

    /**
     * Get <p>筛选条件，JSON 格式的字符串，用于过滤需要拉取的日志</p> 
     * @return FilterQuery <p>筛选条件，JSON 格式的字符串，用于过滤需要拉取的日志</p>
     */
    public String getFilterQuery() {
        return this.FilterQuery;
    }

    /**
     * Set <p>筛选条件，JSON 格式的字符串，用于过滤需要拉取的日志</p>
     * @param FilterQuery <p>筛选条件，JSON 格式的字符串，用于过滤需要拉取的日志</p>
     */
    public void setFilterQuery(String FilterQuery) {
        this.FilterQuery = FilterQuery;
    }

    /**
     * Get <p>日志集 ID（CLS LogSet）</p> 
     * @return LogSetId <p>日志集 ID（CLS LogSet）</p>
     */
    public String getLogSetId() {
        return this.LogSetId;
    }

    /**
     * Set <p>日志集 ID（CLS LogSet）</p>
     * @param LogSetId <p>日志集 ID（CLS LogSet）</p>
     */
    public void setLogSetId(String LogSetId) {
        this.LogSetId = LogSetId;
    }

    /**
     * Get <p>日志主题 ID（CLS LogTopic）</p> 
     * @return LogTopicId <p>日志主题 ID（CLS LogTopic）</p>
     */
    public String getLogTopicId() {
        return this.LogTopicId;
    }

    /**
     * Set <p>日志主题 ID（CLS LogTopic）</p>
     * @param LogTopicId <p>日志主题 ID（CLS LogTopic）</p>
     */
    public void setLogTopicId(String LogTopicId) {
        this.LogTopicId = LogTopicId;
    }

    /**
     * Get <p>拉取到的日志总条数</p> 
     * @return LogTotalNumber <p>拉取到的日志总条数</p>
     */
    public String getLogTotalNumber() {
        return this.LogTotalNumber;
    }

    /**
     * Set <p>拉取到的日志总条数</p>
     * @param LogTotalNumber <p>拉取到的日志总条数</p>
     */
    public void setLogTotalNumber(String LogTotalNumber) {
        this.LogTotalNumber = LogTotalNumber;
    }

    /**
     * Get <p>CLS 日志所在地域（如 &#39;ap-guangzhou&#39; 广州、&#39;ap-shanghai&#39; 上海）</p> 
     * @return Region <p>CLS 日志所在地域（如 &#39;ap-guangzhou&#39; 广州、&#39;ap-shanghai&#39; 上海）</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>CLS 日志所在地域（如 &#39;ap-guangzhou&#39; 广州、&#39;ap-shanghai&#39; 上海）</p>
     * @param Region <p>CLS 日志所在地域（如 &#39;ap-guangzhou&#39; 广州、&#39;ap-shanghai&#39; 上海）</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    public LogPullConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogPullConfig(LogPullConfig source) {
        if (source.PullMode != null) {
            this.PullMode = new String(source.PullMode);
        }
        if (source.CrossAccountConfig != null) {
            this.CrossAccountConfig = new CrossAccountConfig(source.CrossAccountConfig);
        }
        if (source.LogStartTime != null) {
            this.LogStartTime = new String(source.LogStartTime);
        }
        if (source.LogEndTime != null) {
            this.LogEndTime = new String(source.LogEndTime);
        }
        if (source.FilterQuery != null) {
            this.FilterQuery = new String(source.FilterQuery);
        }
        if (source.LogSetId != null) {
            this.LogSetId = new String(source.LogSetId);
        }
        if (source.LogTopicId != null) {
            this.LogTopicId = new String(source.LogTopicId);
        }
        if (source.LogTotalNumber != null) {
            this.LogTotalNumber = new String(source.LogTotalNumber);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PullMode", this.PullMode);
        this.setParamObj(map, prefix + "CrossAccountConfig.", this.CrossAccountConfig);
        this.setParamSimple(map, prefix + "LogStartTime", this.LogStartTime);
        this.setParamSimple(map, prefix + "LogEndTime", this.LogEndTime);
        this.setParamSimple(map, prefix + "FilterQuery", this.FilterQuery);
        this.setParamSimple(map, prefix + "LogSetId", this.LogSetId);
        this.setParamSimple(map, prefix + "LogTopicId", this.LogTopicId);
        this.setParamSimple(map, prefix + "LogTotalNumber", this.LogTotalNumber);
        this.setParamSimple(map, prefix + "Region", this.Region);

    }
}

