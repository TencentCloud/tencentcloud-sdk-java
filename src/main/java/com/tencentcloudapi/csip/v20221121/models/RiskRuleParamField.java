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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RiskRuleParamField extends AbstractModel {

    /**
    * <p>参数名</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>值类型</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>控件类型</p>
    */
    @SerializedName("InputType")
    @Expose
    private String InputType;

    /**
    * <p>阈值名称</p>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * <p>阈值说明</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>默认值</p>
    */
    @SerializedName("DefaultValue")
    @Expose
    private String DefaultValue;

    /**
    * <p>可选项</p>
    */
    @SerializedName("SelectOption")
    @Expose
    private RiskRuleParamOption [] SelectOption;

    /**
    * <p>格式校验器名</p>
    */
    @SerializedName("Rule")
    @Expose
    private String Rule;

    /**
    * <p>最小值</p>
    */
    @SerializedName("Min")
    @Expose
    private Long Min;

    /**
    * <p>最大值</p>
    */
    @SerializedName("Max")
    @Expose
    private Long Max;

    /**
    * <p>最少元素数</p>
    */
    @SerializedName("MinItems")
    @Expose
    private Long MinItems;

    /**
    * <p>最多元素数</p>
    */
    @SerializedName("MaxItems")
    @Expose
    private Long MaxItems;

    /**
     * Get <p>参数名</p> 
     * @return Key <p>参数名</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>参数名</p>
     * @param Key <p>参数名</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>值类型</p> 
     * @return Type <p>值类型</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>值类型</p>
     * @param Type <p>值类型</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>控件类型</p> 
     * @return InputType <p>控件类型</p>
     */
    public String getInputType() {
        return this.InputType;
    }

    /**
     * Set <p>控件类型</p>
     * @param InputType <p>控件类型</p>
     */
    public void setInputType(String InputType) {
        this.InputType = InputType;
    }

    /**
     * Get <p>阈值名称</p> 
     * @return Label <p>阈值名称</p>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set <p>阈值名称</p>
     * @param Label <p>阈值名称</p>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get <p>阈值说明</p> 
     * @return Description <p>阈值说明</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>阈值说明</p>
     * @param Description <p>阈值说明</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>默认值</p> 
     * @return DefaultValue <p>默认值</p>
     */
    public String getDefaultValue() {
        return this.DefaultValue;
    }

    /**
     * Set <p>默认值</p>
     * @param DefaultValue <p>默认值</p>
     */
    public void setDefaultValue(String DefaultValue) {
        this.DefaultValue = DefaultValue;
    }

    /**
     * Get <p>可选项</p> 
     * @return SelectOption <p>可选项</p>
     */
    public RiskRuleParamOption [] getSelectOption() {
        return this.SelectOption;
    }

    /**
     * Set <p>可选项</p>
     * @param SelectOption <p>可选项</p>
     */
    public void setSelectOption(RiskRuleParamOption [] SelectOption) {
        this.SelectOption = SelectOption;
    }

    /**
     * Get <p>格式校验器名</p> 
     * @return Rule <p>格式校验器名</p>
     */
    public String getRule() {
        return this.Rule;
    }

    /**
     * Set <p>格式校验器名</p>
     * @param Rule <p>格式校验器名</p>
     */
    public void setRule(String Rule) {
        this.Rule = Rule;
    }

    /**
     * Get <p>最小值</p> 
     * @return Min <p>最小值</p>
     */
    public Long getMin() {
        return this.Min;
    }

    /**
     * Set <p>最小值</p>
     * @param Min <p>最小值</p>
     */
    public void setMin(Long Min) {
        this.Min = Min;
    }

    /**
     * Get <p>最大值</p> 
     * @return Max <p>最大值</p>
     */
    public Long getMax() {
        return this.Max;
    }

    /**
     * Set <p>最大值</p>
     * @param Max <p>最大值</p>
     */
    public void setMax(Long Max) {
        this.Max = Max;
    }

    /**
     * Get <p>最少元素数</p> 
     * @return MinItems <p>最少元素数</p>
     */
    public Long getMinItems() {
        return this.MinItems;
    }

    /**
     * Set <p>最少元素数</p>
     * @param MinItems <p>最少元素数</p>
     */
    public void setMinItems(Long MinItems) {
        this.MinItems = MinItems;
    }

    /**
     * Get <p>最多元素数</p> 
     * @return MaxItems <p>最多元素数</p>
     */
    public Long getMaxItems() {
        return this.MaxItems;
    }

    /**
     * Set <p>最多元素数</p>
     * @param MaxItems <p>最多元素数</p>
     */
    public void setMaxItems(Long MaxItems) {
        this.MaxItems = MaxItems;
    }

    public RiskRuleParamField() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleParamField(RiskRuleParamField source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.InputType != null) {
            this.InputType = new String(source.InputType);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.DefaultValue != null) {
            this.DefaultValue = new String(source.DefaultValue);
        }
        if (source.SelectOption != null) {
            this.SelectOption = new RiskRuleParamOption[source.SelectOption.length];
            for (int i = 0; i < source.SelectOption.length; i++) {
                this.SelectOption[i] = new RiskRuleParamOption(source.SelectOption[i]);
            }
        }
        if (source.Rule != null) {
            this.Rule = new String(source.Rule);
        }
        if (source.Min != null) {
            this.Min = new Long(source.Min);
        }
        if (source.Max != null) {
            this.Max = new Long(source.Max);
        }
        if (source.MinItems != null) {
            this.MinItems = new Long(source.MinItems);
        }
        if (source.MaxItems != null) {
            this.MaxItems = new Long(source.MaxItems);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "InputType", this.InputType);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "DefaultValue", this.DefaultValue);
        this.setParamArrayObj(map, prefix + "SelectOption.", this.SelectOption);
        this.setParamSimple(map, prefix + "Rule", this.Rule);
        this.setParamSimple(map, prefix + "Min", this.Min);
        this.setParamSimple(map, prefix + "Max", this.Max);
        this.setParamSimple(map, prefix + "MinItems", this.MinItems);
        this.setParamSimple(map, prefix + "MaxItems", this.MaxItems);

    }
}

