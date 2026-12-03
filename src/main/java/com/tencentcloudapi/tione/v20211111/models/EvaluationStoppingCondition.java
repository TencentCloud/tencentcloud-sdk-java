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

public class EvaluationStoppingCondition extends AbstractModel {

    /**
    * 最大并发数，达到后停止（容量探测模式下生效）
    */
    @SerializedName("MaxConcurrency")
    @Expose
    private Long MaxConcurrency;

    /**
    * 最大运行时长（秒），达到后停止
    */
    @SerializedName("MaxDurationInSeconds")
    @Expose
    private Long MaxDurationInSeconds;

    /**
    * 最大失败率（0~1），达到后停止，例如 0.1 表示 10%
    */
    @SerializedName("MaxFailureRate")
    @Expose
    private Float MaxFailureRate;

    /**
    * token 最低生成速度，单位为 token/s，达到后停止
    */
    @SerializedName("MinOutputThroughput")
    @Expose
    private Float MinOutputThroughput;

    /**
    * 其他终止条件列表，采用 key-value 结构，满足任一条件即触发停止
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Conditions")
    @Expose
    private StoppingConditionItem [] Conditions;

    /**
     * Get 最大并发数，达到后停止（容量探测模式下生效） 
     * @return MaxConcurrency 最大并发数，达到后停止（容量探测模式下生效）
     */
    public Long getMaxConcurrency() {
        return this.MaxConcurrency;
    }

    /**
     * Set 最大并发数，达到后停止（容量探测模式下生效）
     * @param MaxConcurrency 最大并发数，达到后停止（容量探测模式下生效）
     */
    public void setMaxConcurrency(Long MaxConcurrency) {
        this.MaxConcurrency = MaxConcurrency;
    }

    /**
     * Get 最大运行时长（秒），达到后停止 
     * @return MaxDurationInSeconds 最大运行时长（秒），达到后停止
     */
    public Long getMaxDurationInSeconds() {
        return this.MaxDurationInSeconds;
    }

    /**
     * Set 最大运行时长（秒），达到后停止
     * @param MaxDurationInSeconds 最大运行时长（秒），达到后停止
     */
    public void setMaxDurationInSeconds(Long MaxDurationInSeconds) {
        this.MaxDurationInSeconds = MaxDurationInSeconds;
    }

    /**
     * Get 最大失败率（0~1），达到后停止，例如 0.1 表示 10% 
     * @return MaxFailureRate 最大失败率（0~1），达到后停止，例如 0.1 表示 10%
     */
    public Float getMaxFailureRate() {
        return this.MaxFailureRate;
    }

    /**
     * Set 最大失败率（0~1），达到后停止，例如 0.1 表示 10%
     * @param MaxFailureRate 最大失败率（0~1），达到后停止，例如 0.1 表示 10%
     */
    public void setMaxFailureRate(Float MaxFailureRate) {
        this.MaxFailureRate = MaxFailureRate;
    }

    /**
     * Get token 最低生成速度，单位为 token/s，达到后停止 
     * @return MinOutputThroughput token 最低生成速度，单位为 token/s，达到后停止
     */
    public Float getMinOutputThroughput() {
        return this.MinOutputThroughput;
    }

    /**
     * Set token 最低生成速度，单位为 token/s，达到后停止
     * @param MinOutputThroughput token 最低生成速度，单位为 token/s，达到后停止
     */
    public void setMinOutputThroughput(Float MinOutputThroughput) {
        this.MinOutputThroughput = MinOutputThroughput;
    }

    /**
     * Get 其他终止条件列表，采用 key-value 结构，满足任一条件即触发停止
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Conditions 其他终止条件列表，采用 key-value 结构，满足任一条件即触发停止
注意：此字段可能返回 null，表示取不到有效值。
     */
    public StoppingConditionItem [] getConditions() {
        return this.Conditions;
    }

    /**
     * Set 其他终止条件列表，采用 key-value 结构，满足任一条件即触发停止
注意：此字段可能返回 null，表示取不到有效值。
     * @param Conditions 其他终止条件列表，采用 key-value 结构，满足任一条件即触发停止
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConditions(StoppingConditionItem [] Conditions) {
        this.Conditions = Conditions;
    }

    public EvaluationStoppingCondition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationStoppingCondition(EvaluationStoppingCondition source) {
        if (source.MaxConcurrency != null) {
            this.MaxConcurrency = new Long(source.MaxConcurrency);
        }
        if (source.MaxDurationInSeconds != null) {
            this.MaxDurationInSeconds = new Long(source.MaxDurationInSeconds);
        }
        if (source.MaxFailureRate != null) {
            this.MaxFailureRate = new Float(source.MaxFailureRate);
        }
        if (source.MinOutputThroughput != null) {
            this.MinOutputThroughput = new Float(source.MinOutputThroughput);
        }
        if (source.Conditions != null) {
            this.Conditions = new StoppingConditionItem[source.Conditions.length];
            for (int i = 0; i < source.Conditions.length; i++) {
                this.Conditions[i] = new StoppingConditionItem(source.Conditions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MaxConcurrency", this.MaxConcurrency);
        this.setParamSimple(map, prefix + "MaxDurationInSeconds", this.MaxDurationInSeconds);
        this.setParamSimple(map, prefix + "MaxFailureRate", this.MaxFailureRate);
        this.setParamSimple(map, prefix + "MinOutputThroughput", this.MinOutputThroughput);
        this.setParamArrayObj(map, prefix + "Conditions.", this.Conditions);

    }
}

