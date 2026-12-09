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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AgentOverviewItem extends AbstractModel {

    /**
    * <p>指标标识，如 agent_call、model_call、model_error_rate、model_avg_latency、token_total、avg_token_per_model</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>指标展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>指标数值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Value")
    @Expose
    private Float Value;

    /**
    * <p>单位，如 %、s</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>环比/同比变化百分比</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Yoy")
    @Expose
    private Float Yoy;

    /**
    * <p>变化语义：higherIsBetter 或 lowerIsBetter</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DeltaSemantic")
    @Expose
    private String DeltaSemantic;

    /**
     * Get <p>指标标识，如 agent_call、model_call、model_error_rate、model_avg_latency、token_total、avg_token_per_model</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Key <p>指标标识，如 agent_call、model_call、model_error_rate、model_avg_latency、token_total、avg_token_per_model</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>指标标识，如 agent_call、model_call、model_error_rate、model_avg_latency、token_total、avg_token_per_model</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Key <p>指标标识，如 agent_call、model_call、model_error_rate、model_avg_latency、token_total、avg_token_per_model</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>指标展示名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Label <p>指标展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>指标展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Label <p>指标展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>指标数值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Value <p>指标数值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getValue() {
        return this.Value;
    }

    /**
     * Set <p>指标数值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Value <p>指标数值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setValue(Float Value) {
        this.Value = Value;
    }

    /**
     * Get <p>单位，如 %、s</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Unit <p>单位，如 %、s</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>单位，如 %、s</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Unit <p>单位，如 %、s</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>环比/同比变化百分比</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Yoy <p>环比/同比变化百分比</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getYoy() {
        return this.Yoy;
    }

    /**
     * Set <p>环比/同比变化百分比</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Yoy <p>环比/同比变化百分比</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setYoy(Float Yoy) {
        this.Yoy = Yoy;
    }

    /**
     * Get <p>变化语义：higherIsBetter 或 lowerIsBetter</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DeltaSemantic <p>变化语义：higherIsBetter 或 lowerIsBetter</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDeltaSemantic() {
        return this.DeltaSemantic;
    }

    /**
     * Set <p>变化语义：higherIsBetter 或 lowerIsBetter</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DeltaSemantic <p>变化语义：higherIsBetter 或 lowerIsBetter</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDeltaSemantic(String DeltaSemantic) {
        this.DeltaSemantic = DeltaSemantic;
    }

    public AgentOverviewItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AgentOverviewItem(AgentOverviewItem source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Value != null) {
            this.Value = new Float(source.Value);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.Yoy != null) {
            this.Yoy = new Float(source.Yoy);
        }
        if (source.DeltaSemantic != null) {
            this.DeltaSemantic = new String(source.DeltaSemantic);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "Yoy", this.Yoy);
        this.setParamSimple(map, prefix + "DeltaSemantic", this.DeltaSemantic);

    }
}

