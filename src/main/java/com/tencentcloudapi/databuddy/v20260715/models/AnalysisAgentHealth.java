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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AnalysisAgentHealth extends AbstractModel {

    /**
    * 健康状态。取值：NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
    */
    @SerializedName("HealthStatus")
    @Expose
    private String HealthStatus;

    /**
    * 检查后智能体配置或绑定资产有变化，结果已过期
    */
    @SerializedName("Stale")
    @Expose
    private Boolean Stale;

    /**
    * BLOCKER 级别结论数
    */
    @SerializedName("BlockerCount")
    @Expose
    private Long BlockerCount;

    /**
    * SUGGESTION 级别结论数
    */
    @SerializedName("SuggestionCount")
    @Expose
    private Long SuggestionCount;

    /**
    * HINT 级别结论数
    */
    @SerializedName("HintCount")
    @Expose
    private Long HintCount;

    /**
    * 最近一次成功检查的完成时间，毫秒时间戳；从未成功检查过为 0
    */
    @SerializedName("LastCheckTime")
    @Expose
    private String LastCheckTime;

    /**
    * 进行中的检查 ID；空串表示没有进行中的检查
    */
    @SerializedName("RunningCheckId")
    @Expose
    private String RunningCheckId;

    /**
     * Get 健康状态。取值：NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED 
     * @return HealthStatus 健康状态。取值：NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     */
    public String getHealthStatus() {
        return this.HealthStatus;
    }

    /**
     * Set 健康状态。取值：NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     * @param HealthStatus 健康状态。取值：NEEDS_ACTION / IMPROVABLE / GOOD / UNCHECKED
     */
    public void setHealthStatus(String HealthStatus) {
        this.HealthStatus = HealthStatus;
    }

    /**
     * Get 检查后智能体配置或绑定资产有变化，结果已过期 
     * @return Stale 检查后智能体配置或绑定资产有变化，结果已过期
     */
    public Boolean getStale() {
        return this.Stale;
    }

    /**
     * Set 检查后智能体配置或绑定资产有变化，结果已过期
     * @param Stale 检查后智能体配置或绑定资产有变化，结果已过期
     */
    public void setStale(Boolean Stale) {
        this.Stale = Stale;
    }

    /**
     * Get BLOCKER 级别结论数 
     * @return BlockerCount BLOCKER 级别结论数
     */
    public Long getBlockerCount() {
        return this.BlockerCount;
    }

    /**
     * Set BLOCKER 级别结论数
     * @param BlockerCount BLOCKER 级别结论数
     */
    public void setBlockerCount(Long BlockerCount) {
        this.BlockerCount = BlockerCount;
    }

    /**
     * Get SUGGESTION 级别结论数 
     * @return SuggestionCount SUGGESTION 级别结论数
     */
    public Long getSuggestionCount() {
        return this.SuggestionCount;
    }

    /**
     * Set SUGGESTION 级别结论数
     * @param SuggestionCount SUGGESTION 级别结论数
     */
    public void setSuggestionCount(Long SuggestionCount) {
        this.SuggestionCount = SuggestionCount;
    }

    /**
     * Get HINT 级别结论数 
     * @return HintCount HINT 级别结论数
     */
    public Long getHintCount() {
        return this.HintCount;
    }

    /**
     * Set HINT 级别结论数
     * @param HintCount HINT 级别结论数
     */
    public void setHintCount(Long HintCount) {
        this.HintCount = HintCount;
    }

    /**
     * Get 最近一次成功检查的完成时间，毫秒时间戳；从未成功检查过为 0 
     * @return LastCheckTime 最近一次成功检查的完成时间，毫秒时间戳；从未成功检查过为 0
     */
    public String getLastCheckTime() {
        return this.LastCheckTime;
    }

    /**
     * Set 最近一次成功检查的完成时间，毫秒时间戳；从未成功检查过为 0
     * @param LastCheckTime 最近一次成功检查的完成时间，毫秒时间戳；从未成功检查过为 0
     */
    public void setLastCheckTime(String LastCheckTime) {
        this.LastCheckTime = LastCheckTime;
    }

    /**
     * Get 进行中的检查 ID；空串表示没有进行中的检查 
     * @return RunningCheckId 进行中的检查 ID；空串表示没有进行中的检查
     */
    public String getRunningCheckId() {
        return this.RunningCheckId;
    }

    /**
     * Set 进行中的检查 ID；空串表示没有进行中的检查
     * @param RunningCheckId 进行中的检查 ID；空串表示没有进行中的检查
     */
    public void setRunningCheckId(String RunningCheckId) {
        this.RunningCheckId = RunningCheckId;
    }

    public AnalysisAgentHealth() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AnalysisAgentHealth(AnalysisAgentHealth source) {
        if (source.HealthStatus != null) {
            this.HealthStatus = new String(source.HealthStatus);
        }
        if (source.Stale != null) {
            this.Stale = new Boolean(source.Stale);
        }
        if (source.BlockerCount != null) {
            this.BlockerCount = new Long(source.BlockerCount);
        }
        if (source.SuggestionCount != null) {
            this.SuggestionCount = new Long(source.SuggestionCount);
        }
        if (source.HintCount != null) {
            this.HintCount = new Long(source.HintCount);
        }
        if (source.LastCheckTime != null) {
            this.LastCheckTime = new String(source.LastCheckTime);
        }
        if (source.RunningCheckId != null) {
            this.RunningCheckId = new String(source.RunningCheckId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "HealthStatus", this.HealthStatus);
        this.setParamSimple(map, prefix + "Stale", this.Stale);
        this.setParamSimple(map, prefix + "BlockerCount", this.BlockerCount);
        this.setParamSimple(map, prefix + "SuggestionCount", this.SuggestionCount);
        this.setParamSimple(map, prefix + "HintCount", this.HintCount);
        this.setParamSimple(map, prefix + "LastCheckTime", this.LastCheckTime);
        this.setParamSimple(map, prefix + "RunningCheckId", this.RunningCheckId);

    }
}

