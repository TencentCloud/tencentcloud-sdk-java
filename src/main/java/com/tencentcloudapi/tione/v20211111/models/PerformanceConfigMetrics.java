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

public class PerformanceConfigMetrics extends AbstractModel {

    /**
    * <p>压测配置名称</p>
    */
    @SerializedName("ConfigName")
    @Expose
    private String ConfigName;

    /**
    * <p>该配置下的评测状态</p><p>枚举值：</p><ul><li>COMPLETED： 配置任务完成</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>失败时的错误码</p>
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>失败后的详细错误信息</p>
    */
    @SerializedName("FailureReason")
    @Expose
    private String FailureReason;

    /**
    * <p>该配置的评测模式</p><p>枚举值：</p><ul><li>CONCURRENCY_TEST： 多并发压测</li></ul>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>各阶段（并发数/梯度）的指标结果</p>
    */
    @SerializedName("StageMetrics")
    @Expose
    private PerformanceStageMetrics [] StageMetrics;

    /**
    * <p>配置压测执行时长</p>
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * 仅 LOG_REPLAY 模式有值：本次回放结果与 CLS 原始日志记录值的聚合对比
    */
    @SerializedName("ReplayComparison")
    @Expose
    private ReplayComparison ReplayComparison;

    /**
     * Get <p>压测配置名称</p> 
     * @return ConfigName <p>压测配置名称</p>
     */
    public String getConfigName() {
        return this.ConfigName;
    }

    /**
     * Set <p>压测配置名称</p>
     * @param ConfigName <p>压测配置名称</p>
     */
    public void setConfigName(String ConfigName) {
        this.ConfigName = ConfigName;
    }

    /**
     * Get <p>该配置下的评测状态</p><p>枚举值：</p><ul><li>COMPLETED： 配置任务完成</li></ul> 
     * @return Status <p>该配置下的评测状态</p><p>枚举值：</p><ul><li>COMPLETED： 配置任务完成</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>该配置下的评测状态</p><p>枚举值：</p><ul><li>COMPLETED： 配置任务完成</li></ul>
     * @param Status <p>该配置下的评测状态</p><p>枚举值：</p><ul><li>COMPLETED： 配置任务完成</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>失败时的错误码</p> 
     * @return FailureCode <p>失败时的错误码</p>
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>失败时的错误码</p>
     * @param FailureCode <p>失败时的错误码</p>
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>失败后的详细错误信息</p> 
     * @return FailureReason <p>失败后的详细错误信息</p>
     */
    public String getFailureReason() {
        return this.FailureReason;
    }

    /**
     * Set <p>失败后的详细错误信息</p>
     * @param FailureReason <p>失败后的详细错误信息</p>
     */
    public void setFailureReason(String FailureReason) {
        this.FailureReason = FailureReason;
    }

    /**
     * Get <p>该配置的评测模式</p><p>枚举值：</p><ul><li>CONCURRENCY_TEST： 多并发压测</li></ul> 
     * @return Mode <p>该配置的评测模式</p><p>枚举值：</p><ul><li>CONCURRENCY_TEST： 多并发压测</li></ul>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>该配置的评测模式</p><p>枚举值：</p><ul><li>CONCURRENCY_TEST： 多并发压测</li></ul>
     * @param Mode <p>该配置的评测模式</p><p>枚举值：</p><ul><li>CONCURRENCY_TEST： 多并发压测</li></ul>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>各阶段（并发数/梯度）的指标结果</p> 
     * @return StageMetrics <p>各阶段（并发数/梯度）的指标结果</p>
     */
    public PerformanceStageMetrics [] getStageMetrics() {
        return this.StageMetrics;
    }

    /**
     * Set <p>各阶段（并发数/梯度）的指标结果</p>
     * @param StageMetrics <p>各阶段（并发数/梯度）的指标结果</p>
     */
    public void setStageMetrics(PerformanceStageMetrics [] StageMetrics) {
        this.StageMetrics = StageMetrics;
    }

    /**
     * Get <p>配置压测执行时长</p> 
     * @return DurationInSeconds <p>配置压测执行时长</p>
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set <p>配置压测执行时长</p>
     * @param DurationInSeconds <p>配置压测执行时长</p>
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get 仅 LOG_REPLAY 模式有值：本次回放结果与 CLS 原始日志记录值的聚合对比 
     * @return ReplayComparison 仅 LOG_REPLAY 模式有值：本次回放结果与 CLS 原始日志记录值的聚合对比
     */
    public ReplayComparison getReplayComparison() {
        return this.ReplayComparison;
    }

    /**
     * Set 仅 LOG_REPLAY 模式有值：本次回放结果与 CLS 原始日志记录值的聚合对比
     * @param ReplayComparison 仅 LOG_REPLAY 模式有值：本次回放结果与 CLS 原始日志记录值的聚合对比
     */
    public void setReplayComparison(ReplayComparison ReplayComparison) {
        this.ReplayComparison = ReplayComparison;
    }

    public PerformanceConfigMetrics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PerformanceConfigMetrics(PerformanceConfigMetrics source) {
        if (source.ConfigName != null) {
            this.ConfigName = new String(source.ConfigName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.FailureReason != null) {
            this.FailureReason = new String(source.FailureReason);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.StageMetrics != null) {
            this.StageMetrics = new PerformanceStageMetrics[source.StageMetrics.length];
            for (int i = 0; i < source.StageMetrics.length; i++) {
                this.StageMetrics[i] = new PerformanceStageMetrics(source.StageMetrics[i]);
            }
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.ReplayComparison != null) {
            this.ReplayComparison = new ReplayComparison(source.ReplayComparison);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConfigName", this.ConfigName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "FailureReason", this.FailureReason);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamArrayObj(map, prefix + "StageMetrics.", this.StageMetrics);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamObj(map, prefix + "ReplayComparison.", this.ReplayComparison);

    }
}

