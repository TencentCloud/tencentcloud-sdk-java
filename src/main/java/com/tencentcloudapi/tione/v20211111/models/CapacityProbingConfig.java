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

public class CapacityProbingConfig extends AbstractModel {

    /**
    * 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量）
    */
    @SerializedName("TestMethod")
    @Expose
    private String TestMethod;

    /**
    * 起始并发数
    */
    @SerializedName("StartConcurrency")
    @Expose
    private Long StartConcurrency;

    /**
    * 递增步长
    */
    @SerializedName("ConcurrencyIncrement")
    @Expose
    private Long ConcurrencyIncrement;

    /**
    * 梯度时长（秒），每个梯度持续的时间
    */
    @SerializedName("StepDurationInSeconds")
    @Expose
    private Long StepDurationInSeconds;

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
    * 目标 TPM，单位为万 TPM，例如 20 表示 200000 TPM
    */
    @SerializedName("TargetTPM")
    @Expose
    private Float TargetTPM;

    /**
    * TPM 探测比例，例如 [0.5, 0.75, 1, 1.2] 表示探测达到 50%、75%、100%、120% 目标 TPM 时的性能表现
    */
    @SerializedName("TPMProbeRatios")
    @Expose
    private Float [] TPMProbeRatios;

    /**
    * 达到目标 TPM 后的持续压测时长（秒）
    */
    @SerializedName("TargetTPMInSeconds")
    @Expose
    private Long TargetTPMInSeconds;

    /**
     * Get 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量） 
     * @return TestMethod 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量）
     */
    public String getTestMethod() {
        return this.TestMethod;
    }

    /**
     * Set 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量）
     * @param TestMethod 测试方式，取值为 `BY_DURATION`（按时间）或 `BY_REQUEST_COUNT`（按请求数量）
     */
    public void setTestMethod(String TestMethod) {
        this.TestMethod = TestMethod;
    }

    /**
     * Get 起始并发数 
     * @return StartConcurrency 起始并发数
     */
    public Long getStartConcurrency() {
        return this.StartConcurrency;
    }

    /**
     * Set 起始并发数
     * @param StartConcurrency 起始并发数
     */
    public void setStartConcurrency(Long StartConcurrency) {
        this.StartConcurrency = StartConcurrency;
    }

    /**
     * Get 递增步长 
     * @return ConcurrencyIncrement 递增步长
     */
    public Long getConcurrencyIncrement() {
        return this.ConcurrencyIncrement;
    }

    /**
     * Set 递增步长
     * @param ConcurrencyIncrement 递增步长
     */
    public void setConcurrencyIncrement(Long ConcurrencyIncrement) {
        this.ConcurrencyIncrement = ConcurrencyIncrement;
    }

    /**
     * Get 梯度时长（秒），每个梯度持续的时间 
     * @return StepDurationInSeconds 梯度时长（秒），每个梯度持续的时间
     */
    public Long getStepDurationInSeconds() {
        return this.StepDurationInSeconds;
    }

    /**
     * Set 梯度时长（秒），每个梯度持续的时间
     * @param StepDurationInSeconds 梯度时长（秒），每个梯度持续的时间
     */
    public void setStepDurationInSeconds(Long StepDurationInSeconds) {
        this.StepDurationInSeconds = StepDurationInSeconds;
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

    /**
     * Get 目标 TPM，单位为万 TPM，例如 20 表示 200000 TPM 
     * @return TargetTPM 目标 TPM，单位为万 TPM，例如 20 表示 200000 TPM
     */
    public Float getTargetTPM() {
        return this.TargetTPM;
    }

    /**
     * Set 目标 TPM，单位为万 TPM，例如 20 表示 200000 TPM
     * @param TargetTPM 目标 TPM，单位为万 TPM，例如 20 表示 200000 TPM
     */
    public void setTargetTPM(Float TargetTPM) {
        this.TargetTPM = TargetTPM;
    }

    /**
     * Get TPM 探测比例，例如 [0.5, 0.75, 1, 1.2] 表示探测达到 50%、75%、100%、120% 目标 TPM 时的性能表现 
     * @return TPMProbeRatios TPM 探测比例，例如 [0.5, 0.75, 1, 1.2] 表示探测达到 50%、75%、100%、120% 目标 TPM 时的性能表现
     */
    public Float [] getTPMProbeRatios() {
        return this.TPMProbeRatios;
    }

    /**
     * Set TPM 探测比例，例如 [0.5, 0.75, 1, 1.2] 表示探测达到 50%、75%、100%、120% 目标 TPM 时的性能表现
     * @param TPMProbeRatios TPM 探测比例，例如 [0.5, 0.75, 1, 1.2] 表示探测达到 50%、75%、100%、120% 目标 TPM 时的性能表现
     */
    public void setTPMProbeRatios(Float [] TPMProbeRatios) {
        this.TPMProbeRatios = TPMProbeRatios;
    }

    /**
     * Get 达到目标 TPM 后的持续压测时长（秒） 
     * @return TargetTPMInSeconds 达到目标 TPM 后的持续压测时长（秒）
     */
    public Long getTargetTPMInSeconds() {
        return this.TargetTPMInSeconds;
    }

    /**
     * Set 达到目标 TPM 后的持续压测时长（秒）
     * @param TargetTPMInSeconds 达到目标 TPM 后的持续压测时长（秒）
     */
    public void setTargetTPMInSeconds(Long TargetTPMInSeconds) {
        this.TargetTPMInSeconds = TargetTPMInSeconds;
    }

    public CapacityProbingConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CapacityProbingConfig(CapacityProbingConfig source) {
        if (source.TestMethod != null) {
            this.TestMethod = new String(source.TestMethod);
        }
        if (source.StartConcurrency != null) {
            this.StartConcurrency = new Long(source.StartConcurrency);
        }
        if (source.ConcurrencyIncrement != null) {
            this.ConcurrencyIncrement = new Long(source.ConcurrencyIncrement);
        }
        if (source.StepDurationInSeconds != null) {
            this.StepDurationInSeconds = new Long(source.StepDurationInSeconds);
        }
        if (source.InputTokenNumber != null) {
            this.InputTokenNumber = new Long(source.InputTokenNumber);
        }
        if (source.OutputTokenNumber != null) {
            this.OutputTokenNumber = new Long(source.OutputTokenNumber);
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
        if (source.TargetTPM != null) {
            this.TargetTPM = new Float(source.TargetTPM);
        }
        if (source.TPMProbeRatios != null) {
            this.TPMProbeRatios = new Float[source.TPMProbeRatios.length];
            for (int i = 0; i < source.TPMProbeRatios.length; i++) {
                this.TPMProbeRatios[i] = new Float(source.TPMProbeRatios[i]);
            }
        }
        if (source.TargetTPMInSeconds != null) {
            this.TargetTPMInSeconds = new Long(source.TargetTPMInSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TestMethod", this.TestMethod);
        this.setParamSimple(map, prefix + "StartConcurrency", this.StartConcurrency);
        this.setParamSimple(map, prefix + "ConcurrencyIncrement", this.ConcurrencyIncrement);
        this.setParamSimple(map, prefix + "StepDurationInSeconds", this.StepDurationInSeconds);
        this.setParamSimple(map, prefix + "InputTokenNumber", this.InputTokenNumber);
        this.setParamSimple(map, prefix + "OutputTokenNumber", this.OutputTokenNumber);
        this.setParamObj(map, prefix + "WarmupConfig.", this.WarmupConfig);
        this.setParamObj(map, prefix + "StoppingCondition.", this.StoppingCondition);
        this.setParamSimple(map, prefix + "SendingStrategy", this.SendingStrategy);
        this.setParamSimple(map, prefix + "TargetTPM", this.TargetTPM);
        this.setParamArraySimple(map, prefix + "TPMProbeRatios.", this.TPMProbeRatios);
        this.setParamSimple(map, prefix + "TargetTPMInSeconds", this.TargetTPMInSeconds);

    }
}

