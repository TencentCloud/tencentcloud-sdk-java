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

public class EvaluationEventAttachment extends AbstractModel {

    /**
    * 附属信息类别
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * 客观评测指标
    */
    @SerializedName("ObjectiveMetrics")
    @Expose
    private ObjectiveMetric [] ObjectiveMetrics;

    /**
    * 如果 Type == `JudgedMetrics`，则返回自动评测指标数组
    */
    @SerializedName("JudgedMetrics")
    @Expose
    private JudgedMetric [] JudgedMetrics;

    /**
     * Get 附属信息类别 
     * @return Type 附属信息类别
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set 附属信息类别
     * @param Type 附属信息类别
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get 客观评测指标 
     * @return ObjectiveMetrics 客观评测指标
     */
    public ObjectiveMetric [] getObjectiveMetrics() {
        return this.ObjectiveMetrics;
    }

    /**
     * Set 客观评测指标
     * @param ObjectiveMetrics 客观评测指标
     */
    public void setObjectiveMetrics(ObjectiveMetric [] ObjectiveMetrics) {
        this.ObjectiveMetrics = ObjectiveMetrics;
    }

    /**
     * Get 如果 Type == `JudgedMetrics`，则返回自动评测指标数组 
     * @return JudgedMetrics 如果 Type == `JudgedMetrics`，则返回自动评测指标数组
     */
    public JudgedMetric [] getJudgedMetrics() {
        return this.JudgedMetrics;
    }

    /**
     * Set 如果 Type == `JudgedMetrics`，则返回自动评测指标数组
     * @param JudgedMetrics 如果 Type == `JudgedMetrics`，则返回自动评测指标数组
     */
    public void setJudgedMetrics(JudgedMetric [] JudgedMetrics) {
        this.JudgedMetrics = JudgedMetrics;
    }

    public EvaluationEventAttachment() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationEventAttachment(EvaluationEventAttachment source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.ObjectiveMetrics != null) {
            this.ObjectiveMetrics = new ObjectiveMetric[source.ObjectiveMetrics.length];
            for (int i = 0; i < source.ObjectiveMetrics.length; i++) {
                this.ObjectiveMetrics[i] = new ObjectiveMetric(source.ObjectiveMetrics[i]);
            }
        }
        if (source.JudgedMetrics != null) {
            this.JudgedMetrics = new JudgedMetric[source.JudgedMetrics.length];
            for (int i = 0; i < source.JudgedMetrics.length; i++) {
                this.JudgedMetrics[i] = new JudgedMetric(source.JudgedMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamArrayObj(map, prefix + "ObjectiveMetrics.", this.ObjectiveMetrics);
        this.setParamArrayObj(map, prefix + "JudgedMetrics.", this.JudgedMetrics);

    }
}

