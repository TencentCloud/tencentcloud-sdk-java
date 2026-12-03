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

public class PerformanceEvaluationConfig extends AbstractModel {

    /**
    * <p>性能评测配置名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>性能评测模式</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>多并发模式配置</p>
    */
    @SerializedName("ConcurrencyTestConfig")
    @Expose
    private ConcurrencyTestConfig ConcurrencyTestConfig;

    /**
    * <p>容量探测配置</p>
    */
    @SerializedName("CapacityProbeConfig")
    @Expose
    private CapacityProbingConfig CapacityProbeConfig;

    /**
    * <p>指标名列表</p>
    */
    @SerializedName("ObservedMetrics")
    @Expose
    private String [] ObservedMetrics;

    /**
    * <p>评测集</p>
    */
    @SerializedName("EvaluationSet")
    @Expose
    private EvaluationSet EvaluationSet;

    /**
    * <p>评测集来源</p>
    */
    @SerializedName("DatasetSource")
    @Expose
    private String DatasetSource;

    /**
    * <p>Tokenizer路径</p>
    */
    @SerializedName("TokenizerPath")
    @Expose
    private String TokenizerPath;

    /**
    * <p>推理超参</p>
    */
    @SerializedName("InferenceParams")
    @Expose
    private String InferenceParams;

    /**
    * CLS 日志数据回放模式配置 【后端校验】Mode = LOG_REPLAY 时必填
    */
    @SerializedName("LogReplayConfig")
    @Expose
    private LogReplayConfig LogReplayConfig;

    /**
     * Get <p>性能评测配置名称</p> 
     * @return Name <p>性能评测配置名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>性能评测配置名称</p>
     * @param Name <p>性能评测配置名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>性能评测模式</p> 
     * @return Mode <p>性能评测模式</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>性能评测模式</p>
     * @param Mode <p>性能评测模式</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>多并发模式配置</p> 
     * @return ConcurrencyTestConfig <p>多并发模式配置</p>
     */
    public ConcurrencyTestConfig getConcurrencyTestConfig() {
        return this.ConcurrencyTestConfig;
    }

    /**
     * Set <p>多并发模式配置</p>
     * @param ConcurrencyTestConfig <p>多并发模式配置</p>
     */
    public void setConcurrencyTestConfig(ConcurrencyTestConfig ConcurrencyTestConfig) {
        this.ConcurrencyTestConfig = ConcurrencyTestConfig;
    }

    /**
     * Get <p>容量探测配置</p> 
     * @return CapacityProbeConfig <p>容量探测配置</p>
     */
    public CapacityProbingConfig getCapacityProbeConfig() {
        return this.CapacityProbeConfig;
    }

    /**
     * Set <p>容量探测配置</p>
     * @param CapacityProbeConfig <p>容量探测配置</p>
     */
    public void setCapacityProbeConfig(CapacityProbingConfig CapacityProbeConfig) {
        this.CapacityProbeConfig = CapacityProbeConfig;
    }

    /**
     * Get <p>指标名列表</p> 
     * @return ObservedMetrics <p>指标名列表</p>
     */
    public String [] getObservedMetrics() {
        return this.ObservedMetrics;
    }

    /**
     * Set <p>指标名列表</p>
     * @param ObservedMetrics <p>指标名列表</p>
     */
    public void setObservedMetrics(String [] ObservedMetrics) {
        this.ObservedMetrics = ObservedMetrics;
    }

    /**
     * Get <p>评测集</p> 
     * @return EvaluationSet <p>评测集</p>
     */
    public EvaluationSet getEvaluationSet() {
        return this.EvaluationSet;
    }

    /**
     * Set <p>评测集</p>
     * @param EvaluationSet <p>评测集</p>
     */
    public void setEvaluationSet(EvaluationSet EvaluationSet) {
        this.EvaluationSet = EvaluationSet;
    }

    /**
     * Get <p>评测集来源</p> 
     * @return DatasetSource <p>评测集来源</p>
     */
    public String getDatasetSource() {
        return this.DatasetSource;
    }

    /**
     * Set <p>评测集来源</p>
     * @param DatasetSource <p>评测集来源</p>
     */
    public void setDatasetSource(String DatasetSource) {
        this.DatasetSource = DatasetSource;
    }

    /**
     * Get <p>Tokenizer路径</p> 
     * @return TokenizerPath <p>Tokenizer路径</p>
     */
    public String getTokenizerPath() {
        return this.TokenizerPath;
    }

    /**
     * Set <p>Tokenizer路径</p>
     * @param TokenizerPath <p>Tokenizer路径</p>
     */
    public void setTokenizerPath(String TokenizerPath) {
        this.TokenizerPath = TokenizerPath;
    }

    /**
     * Get <p>推理超参</p> 
     * @return InferenceParams <p>推理超参</p>
     */
    public String getInferenceParams() {
        return this.InferenceParams;
    }

    /**
     * Set <p>推理超参</p>
     * @param InferenceParams <p>推理超参</p>
     */
    public void setInferenceParams(String InferenceParams) {
        this.InferenceParams = InferenceParams;
    }

    /**
     * Get CLS 日志数据回放模式配置 【后端校验】Mode = LOG_REPLAY 时必填 
     * @return LogReplayConfig CLS 日志数据回放模式配置 【后端校验】Mode = LOG_REPLAY 时必填
     */
    public LogReplayConfig getLogReplayConfig() {
        return this.LogReplayConfig;
    }

    /**
     * Set CLS 日志数据回放模式配置 【后端校验】Mode = LOG_REPLAY 时必填
     * @param LogReplayConfig CLS 日志数据回放模式配置 【后端校验】Mode = LOG_REPLAY 时必填
     */
    public void setLogReplayConfig(LogReplayConfig LogReplayConfig) {
        this.LogReplayConfig = LogReplayConfig;
    }

    public PerformanceEvaluationConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceEvaluationConfig(PerformanceEvaluationConfig source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.ConcurrencyTestConfig != null) {
            this.ConcurrencyTestConfig = new ConcurrencyTestConfig(source.ConcurrencyTestConfig);
        }
        if (source.CapacityProbeConfig != null) {
            this.CapacityProbeConfig = new CapacityProbingConfig(source.CapacityProbeConfig);
        }
        if (source.ObservedMetrics != null) {
            this.ObservedMetrics = new String[source.ObservedMetrics.length];
            for (int i = 0; i < source.ObservedMetrics.length; i++) {
                this.ObservedMetrics[i] = new String(source.ObservedMetrics[i]);
            }
        }
        if (source.EvaluationSet != null) {
            this.EvaluationSet = new EvaluationSet(source.EvaluationSet);
        }
        if (source.DatasetSource != null) {
            this.DatasetSource = new String(source.DatasetSource);
        }
        if (source.TokenizerPath != null) {
            this.TokenizerPath = new String(source.TokenizerPath);
        }
        if (source.InferenceParams != null) {
            this.InferenceParams = new String(source.InferenceParams);
        }
        if (source.LogReplayConfig != null) {
            this.LogReplayConfig = new LogReplayConfig(source.LogReplayConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamObj(map, prefix + "ConcurrencyTestConfig.", this.ConcurrencyTestConfig);
        this.setParamObj(map, prefix + "CapacityProbeConfig.", this.CapacityProbeConfig);
        this.setParamArraySimple(map, prefix + "ObservedMetrics.", this.ObservedMetrics);
        this.setParamObj(map, prefix + "EvaluationSet.", this.EvaluationSet);
        this.setParamSimple(map, prefix + "DatasetSource", this.DatasetSource);
        this.setParamSimple(map, prefix + "TokenizerPath", this.TokenizerPath);
        this.setParamSimple(map, prefix + "InferenceParams", this.InferenceParams);
        this.setParamObj(map, prefix + "LogReplayConfig.", this.LogReplayConfig);

    }
}

