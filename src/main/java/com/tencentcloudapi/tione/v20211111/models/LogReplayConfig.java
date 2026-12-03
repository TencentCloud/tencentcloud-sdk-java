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

public class LogReplayConfig extends AbstractModel {

    /**
    * 预热比例，范围 [0, 1]，例如 0.1 表示用前 10% 的回放数据进行预热
    */
    @SerializedName("WarmupRatio")
    @Expose
    private Float WarmupRatio;

    /**
    * 回放模式 "BY_TIMESTAMP":  按时间戳回放，按日志原始时间间隔还原真实流量节奏 "BY_CONCURRENCY": 多并发回放，以固定并发回放日志请求 "BY_SESSION_ID": 按 session id 回放，按会话粒度组织并回放请求
    */
    @SerializedName("ReplayMode")
    @Expose
    private String ReplayMode;

    /**
    * 数据集中 session id 对应的字段名
    */
    @SerializedName("SessionIdField")
    @Expose
    private String SessionIdField;

    /**
    * 数据集中时间戳对应的字段名
    */
    @SerializedName("TimestampField")
    @Expose
    private String TimestampField;

    /**
    * 数据集中请求体对应的字段名
    */
    @SerializedName("RequestBodyField")
    @Expose
    private String RequestBodyField;

    /**
    * 并发上限
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
    * 终止条件
    */
    @SerializedName("StoppingCondition")
    @Expose
    private EvaluationStoppingCondition StoppingCondition;

    /**
    * 动态控制并发的配置，JSON 格式的字符串 根据运行时指标动态调整并发，目前仅支持 ttft、tpm 两类指标，填写示例：{"ttft": 2.0, "tpm": 100000}
    */
    @SerializedName("DynamicConcurrencyControl")
    @Expose
    private String DynamicConcurrencyControl;

    /**
     * Get 预热比例，范围 [0, 1]，例如 0.1 表示用前 10% 的回放数据进行预热 
     * @return WarmupRatio 预热比例，范围 [0, 1]，例如 0.1 表示用前 10% 的回放数据进行预热
     */
    public Float getWarmupRatio() {
        return this.WarmupRatio;
    }

    /**
     * Set 预热比例，范围 [0, 1]，例如 0.1 表示用前 10% 的回放数据进行预热
     * @param WarmupRatio 预热比例，范围 [0, 1]，例如 0.1 表示用前 10% 的回放数据进行预热
     */
    public void setWarmupRatio(Float WarmupRatio) {
        this.WarmupRatio = WarmupRatio;
    }

    /**
     * Get 回放模式 "BY_TIMESTAMP":  按时间戳回放，按日志原始时间间隔还原真实流量节奏 "BY_CONCURRENCY": 多并发回放，以固定并发回放日志请求 "BY_SESSION_ID": 按 session id 回放，按会话粒度组织并回放请求 
     * @return ReplayMode 回放模式 "BY_TIMESTAMP":  按时间戳回放，按日志原始时间间隔还原真实流量节奏 "BY_CONCURRENCY": 多并发回放，以固定并发回放日志请求 "BY_SESSION_ID": 按 session id 回放，按会话粒度组织并回放请求
     */
    public String getReplayMode() {
        return this.ReplayMode;
    }

    /**
     * Set 回放模式 "BY_TIMESTAMP":  按时间戳回放，按日志原始时间间隔还原真实流量节奏 "BY_CONCURRENCY": 多并发回放，以固定并发回放日志请求 "BY_SESSION_ID": 按 session id 回放，按会话粒度组织并回放请求
     * @param ReplayMode 回放模式 "BY_TIMESTAMP":  按时间戳回放，按日志原始时间间隔还原真实流量节奏 "BY_CONCURRENCY": 多并发回放，以固定并发回放日志请求 "BY_SESSION_ID": 按 session id 回放，按会话粒度组织并回放请求
     */
    public void setReplayMode(String ReplayMode) {
        this.ReplayMode = ReplayMode;
    }

    /**
     * Get 数据集中 session id 对应的字段名 
     * @return SessionIdField 数据集中 session id 对应的字段名
     */
    public String getSessionIdField() {
        return this.SessionIdField;
    }

    /**
     * Set 数据集中 session id 对应的字段名
     * @param SessionIdField 数据集中 session id 对应的字段名
     */
    public void setSessionIdField(String SessionIdField) {
        this.SessionIdField = SessionIdField;
    }

    /**
     * Get 数据集中时间戳对应的字段名 
     * @return TimestampField 数据集中时间戳对应的字段名
     */
    public String getTimestampField() {
        return this.TimestampField;
    }

    /**
     * Set 数据集中时间戳对应的字段名
     * @param TimestampField 数据集中时间戳对应的字段名
     */
    public void setTimestampField(String TimestampField) {
        this.TimestampField = TimestampField;
    }

    /**
     * Get 数据集中请求体对应的字段名 
     * @return RequestBodyField 数据集中请求体对应的字段名
     */
    public String getRequestBodyField() {
        return this.RequestBodyField;
    }

    /**
     * Set 数据集中请求体对应的字段名
     * @param RequestBodyField 数据集中请求体对应的字段名
     */
    public void setRequestBodyField(String RequestBodyField) {
        this.RequestBodyField = RequestBodyField;
    }

    /**
     * Get 并发上限 
     * @return MaxConcurrency 并发上限
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set 并发上限
     * @param MaxConcurrency 并发上限
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    /**
     * Get 终止条件 
     * @return StoppingCondition 终止条件
     */
    public EvaluationStoppingCondition getStoppingCondition() {
        return this.StoppingCondition;
    }

    /**
     * Set 终止条件
     * @param StoppingCondition 终止条件
     */
    public void setStoppingCondition(EvaluationStoppingCondition StoppingCondition) {
        this.StoppingCondition = StoppingCondition;
    }

    /**
     * Get 动态控制并发的配置，JSON 格式的字符串 根据运行时指标动态调整并发，目前仅支持 ttft、tpm 两类指标，填写示例：{"ttft": 2.0, "tpm": 100000} 
     * @return DynamicConcurrencyControl 动态控制并发的配置，JSON 格式的字符串 根据运行时指标动态调整并发，目前仅支持 ttft、tpm 两类指标，填写示例：{"ttft": 2.0, "tpm": 100000}
     */
    public String getDynamicConcurrencyControl() {
        return this.DynamicConcurrencyControl;
    }

    /**
     * Set 动态控制并发的配置，JSON 格式的字符串 根据运行时指标动态调整并发，目前仅支持 ttft、tpm 两类指标，填写示例：{"ttft": 2.0, "tpm": 100000}
     * @param DynamicConcurrencyControl 动态控制并发的配置，JSON 格式的字符串 根据运行时指标动态调整并发，目前仅支持 ttft、tpm 两类指标，填写示例：{"ttft": 2.0, "tpm": 100000}
     */
    public void setDynamicConcurrencyControl(String DynamicConcurrencyControl) {
        this.DynamicConcurrencyControl = DynamicConcurrencyControl;
    }

    public LogReplayConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogReplayConfig(LogReplayConfig source) {
        if (source.WarmupRatio != null) {
            this.WarmupRatio = new Float(source.WarmupRatio);
        }
        if (source.ReplayMode != null) {
            this.ReplayMode = new String(source.ReplayMode);
        }
        if (source.SessionIdField != null) {
            this.SessionIdField = new String(source.SessionIdField);
        }
        if (source.TimestampField != null) {
            this.TimestampField = new String(source.TimestampField);
        }
        if (source.RequestBodyField != null) {
            this.RequestBodyField = new String(source.RequestBodyField);
        }
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
        if (source.StoppingCondition != null) {
            this.StoppingCondition = new EvaluationStoppingCondition(source.StoppingCondition);
        }
        if (source.DynamicConcurrencyControl != null) {
            this.DynamicConcurrencyControl = new String(source.DynamicConcurrencyControl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "WarmupRatio", this.WarmupRatio);
        this.setParamSimple(map, prefix + "ReplayMode", this.ReplayMode);
        this.setParamSimple(map, prefix + "SessionIdField", this.SessionIdField);
        this.setParamSimple(map, prefix + "TimestampField", this.TimestampField);
        this.setParamSimple(map, prefix + "RequestBodyField", this.RequestBodyField);
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);
        this.setParamObj(map, prefix + "StoppingCondition.", this.StoppingCondition);
        this.setParamSimple(map, prefix + "DynamicConcurrencyControl", this.DynamicConcurrencyControl);

    }
}

