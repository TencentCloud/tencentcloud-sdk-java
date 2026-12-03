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

public class ConcurrencyTestConfig extends AbstractModel {

    /**
    * 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量），默认 `BY_DURATION`
    */
    @SerializedName("TestMethod")
    @Expose
    private String TestMethod;

    /**
    * 并发数
    */
    @SerializedName("Concurrency")
    @Expose
    private Long [] Concurrency;

    /**
    * 上下文上限长度
    */
    @SerializedName("ContextLength")
    @Expose
    private Long ContextLength;

    /**
    * 输入长度（Token 数）
    */
    @SerializedName("InputTokenNumber")
    @Expose
    private Long InputTokenNumber;

    /**
    * 输出长度（Token 数）
    */
    @SerializedName("OutputTokenNumber")
    @Expose
    private Long OutputTokenNumber;

    /**
    * 评测持续时间（秒），TestMethod 为 `BY_DURATION` 时生效
    */
    @SerializedName("DurationInSeconds")
    @Expose
    private Long DurationInSeconds;

    /**
    * 请求数（与并发数对应），TestMethod 为 `BY_REQUEST_COUNT` 时生效
    */
    @SerializedName("RequestNumber")
    @Expose
    private Long [] RequestNumber;

    /**
    * 预热配置
    */
    @SerializedName("WarmupConfig")
    @Expose
    private WarmupConfig WarmupConfig;

    /**
    * 终止条件
    */
    @SerializedName("StoppingCondition")
    @Expose
    private EvaluationStoppingCondition StoppingCondition;

    /**
    * 发送策略，`WAITING` 表示等待 worker 收到响应，`CONTINUOUS` 表示不等待持续发送
    */
    @SerializedName("SendingStrategy")
    @Expose
    private String SendingStrategy;

    /**
     * Get 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量），默认 `BY_DURATION` 
     * @return TestMethod 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量），默认 `BY_DURATION`
     */
    public String getTestMethod() {
        return this.TestMethod;
    }

    /**
     * Set 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量），默认 `BY_DURATION`
     * @param TestMethod 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量），默认 `BY_DURATION`
     */
    public void setTestMethod(String TestMethod) {
        this.TestMethod = TestMethod;
    }

    /**
     * Get 并发数 
     * @return Concurrency 并发数
     */
    public Long [] getConcurrency() {
        return this.Concurrency;
    }

    /**
     * Set 并发数
     * @param Concurrency 并发数
     */
    public void setConcurrency(Long [] Concurrency) {
        this.Concurrency = Concurrency;
    }

    /**
     * Get 上下文上限长度 
     * @return ContextLength 上下文上限长度
     */
    public Long getContextLength() {
        return this.ContextLength;
    }

    /**
     * Set 上下文上限长度
     * @param ContextLength 上下文上限长度
     */
    public void setContextLength(Long ContextLength) {
        this.ContextLength = ContextLength;
    }

    /**
     * Get 输入长度（Token 数） 
     * @return InputTokenNumber 输入长度（Token 数）
     */
    public Long getInputTokenNumber() {
        return this.InputTokenNumber;
    }

    /**
     * Set 输入长度（Token 数）
     * @param InputTokenNumber 输入长度（Token 数）
     */
    public void setInputTokenNumber(Long InputTokenNumber) {
        this.InputTokenNumber = InputTokenNumber;
    }

    /**
     * Get 输出长度（Token 数） 
     * @return OutputTokenNumber 输出长度（Token 数）
     */
    public Long getOutputTokenNumber() {
        return this.OutputTokenNumber;
    }

    /**
     * Set 输出长度（Token 数）
     * @param OutputTokenNumber 输出长度（Token 数）
     */
    public void setOutputTokenNumber(Long OutputTokenNumber) {
        this.OutputTokenNumber = OutputTokenNumber;
    }

    /**
     * Get 评测持续时间（秒），TestMethod 为 `BY_DURATION` 时生效 
     * @return DurationInSeconds 评测持续时间（秒），TestMethod 为 `BY_DURATION` 时生效
     */
    public Long getDurationInSeconds() {
        return this.DurationInSeconds;
    }

    /**
     * Set 评测持续时间（秒），TestMethod 为 `BY_DURATION` 时生效
     * @param DurationInSeconds 评测持续时间（秒），TestMethod 为 `BY_DURATION` 时生效
     */
    public void setDurationInSeconds(Long DurationInSeconds) {
        this.DurationInSeconds = DurationInSeconds;
    }

    /**
     * Get 请求数（与并发数对应），TestMethod 为 `BY_REQUEST_COUNT` 时生效 
     * @return RequestNumber 请求数（与并发数对应），TestMethod 为 `BY_REQUEST_COUNT` 时生效
     */
    public Long [] getRequestNumber() {
        return this.RequestNumber;
    }

    /**
     * Set 请求数（与并发数对应），TestMethod 为 `BY_REQUEST_COUNT` 时生效
     * @param RequestNumber 请求数（与并发数对应），TestMethod 为 `BY_REQUEST_COUNT` 时生效
     */
    public void setRequestNumber(Long [] RequestNumber) {
        this.RequestNumber = RequestNumber;
    }

    /**
     * Get 预热配置 
     * @return WarmupConfig 预热配置
     */
    public WarmupConfig getWarmupConfig() {
        return this.WarmupConfig;
    }

    /**
     * Set 预热配置
     * @param WarmupConfig 预热配置
     */
    public void setWarmupConfig(WarmupConfig WarmupConfig) {
        this.WarmupConfig = WarmupConfig;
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
     * Get 发送策略，`WAITING` 表示等待 worker 收到响应，`CONTINUOUS` 表示不等待持续发送 
     * @return SendingStrategy 发送策略，`WAITING` 表示等待 worker 收到响应，`CONTINUOUS` 表示不等待持续发送
     */
    public String getSendingStrategy() {
        return this.SendingStrategy;
    }

    /**
     * Set 发送策略，`WAITING` 表示等待 worker 收到响应，`CONTINUOUS` 表示不等待持续发送
     * @param SendingStrategy 发送策略，`WAITING` 表示等待 worker 收到响应，`CONTINUOUS` 表示不等待持续发送
     */
    public void setSendingStrategy(String SendingStrategy) {
        this.SendingStrategy = SendingStrategy;
    }

    public ConcurrencyTestConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ConcurrencyTestConfig(ConcurrencyTestConfig source) {
        if (source.TestMethod != null) {
            this.TestMethod = new String(source.TestMethod);
        }
        if (source.Concurrency != null) {
            this.Concurrency = new Long[source.Concurrency.length];
            for (int i = 0; i < source.Concurrency.length; i++) {
                this.Concurrency[i] = new Long(source.Concurrency[i]);
            }
        }
        if (source.ContextLength != null) {
            this.ContextLength = new Long(source.ContextLength);
        }
        if (source.InputTokenNumber != null) {
            this.InputTokenNumber = new Long(source.InputTokenNumber);
        }
        if (source.OutputTokenNumber != null) {
            this.OutputTokenNumber = new Long(source.OutputTokenNumber);
        }
        if (source.DurationInSeconds != null) {
            this.DurationInSeconds = new Long(source.DurationInSeconds);
        }
        if (source.RequestNumber != null) {
            this.RequestNumber = new Long[source.RequestNumber.length];
            for (int i = 0; i < source.RequestNumber.length; i++) {
                this.RequestNumber[i] = new Long(source.RequestNumber[i]);
            }
        }
        if (source.WarmupConfig != null) {
            this.WarmupConfig = new WarmupConfig(source.WarmupConfig);
        }
        if (source.StoppingCondition != null) {
            this.StoppingCondition = new EvaluationStoppingCondition(source.StoppingCondition);
        }
        if (source.SendingStrategy != null) {
            this.SendingStrategy = new String(source.SendingStrategy);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TestMethod", this.TestMethod);
        this.setParamArraySimple(map, prefix + "Concurrency.", this.Concurrency);
        this.setParamSimple(map, prefix + "ContextLength", this.ContextLength);
        this.setParamSimple(map, prefix + "InputTokenNumber", this.InputTokenNumber);
        this.setParamSimple(map, prefix + "OutputTokenNumber", this.OutputTokenNumber);
        this.setParamSimple(map, prefix + "DurationInSeconds", this.DurationInSeconds);
        this.setParamArraySimple(map, prefix + "RequestNumber.", this.RequestNumber);
        this.setParamObj(map, prefix + "WarmupConfig.", this.WarmupConfig);
        this.setParamObj(map, prefix + "StoppingCondition.", this.StoppingCondition);
        this.setParamSimple(map, prefix + "SendingStrategy", this.SendingStrategy);

    }
}

