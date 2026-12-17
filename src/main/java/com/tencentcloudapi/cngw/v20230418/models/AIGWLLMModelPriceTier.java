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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWLLMModelPriceTier extends AbstractModel {

    /**
    * <p>阶梯价阶梯索引</p><p>取值范围：[1, 5]</p>
    */
    @SerializedName("TierIndex")
    @Expose
    private Long TierIndex;

    /**
    * <p>最小输入Token数</p>
    */
    @SerializedName("MinPromptTokens")
    @Expose
    private Long MinPromptTokens;

    /**
    * <p>模型输入单价</p>
    */
    @SerializedName("InputPrice")
    @Expose
    private String InputPrice;

    /**
    * <p>模型输出单价</p>
    */
    @SerializedName("OutputPrice")
    @Expose
    private String OutputPrice;

    /**
    * <p>最大输入Token数</p>
    */
    @SerializedName("MaxPromptTokens")
    @Expose
    private Long MaxPromptTokens;

    /**
    * <p>缓存命中模型输入单价</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
     * Get <p>阶梯价阶梯索引</p><p>取值范围：[1, 5]</p> 
     * @return TierIndex <p>阶梯价阶梯索引</p><p>取值范围：[1, 5]</p>
     */
    public Long getTierIndex() {
        return this.TierIndex;
    }

    /**
     * Set <p>阶梯价阶梯索引</p><p>取值范围：[1, 5]</p>
     * @param TierIndex <p>阶梯价阶梯索引</p><p>取值范围：[1, 5]</p>
     */
    public void setTierIndex(Long TierIndex) {
        this.TierIndex = TierIndex;
    }

    /**
     * Get <p>最小输入Token数</p> 
     * @return MinPromptTokens <p>最小输入Token数</p>
     */
    public Long getMinPromptTokens() {
        return this.MinPromptTokens;
    }

    /**
     * Set <p>最小输入Token数</p>
     * @param MinPromptTokens <p>最小输入Token数</p>
     */
    public void setMinPromptTokens(Long MinPromptTokens) {
        this.MinPromptTokens = MinPromptTokens;
    }

    /**
     * Get <p>模型输入单价</p> 
     * @return InputPrice <p>模型输入单价</p>
     */
    public String getInputPrice() {
        return this.InputPrice;
    }

    /**
     * Set <p>模型输入单价</p>
     * @param InputPrice <p>模型输入单价</p>
     */
    public void setInputPrice(String InputPrice) {
        this.InputPrice = InputPrice;
    }

    /**
     * Get <p>模型输出单价</p> 
     * @return OutputPrice <p>模型输出单价</p>
     */
    public String getOutputPrice() {
        return this.OutputPrice;
    }

    /**
     * Set <p>模型输出单价</p>
     * @param OutputPrice <p>模型输出单价</p>
     */
    public void setOutputPrice(String OutputPrice) {
        this.OutputPrice = OutputPrice;
    }

    /**
     * Get <p>最大输入Token数</p> 
     * @return MaxPromptTokens <p>最大输入Token数</p>
     */
    public Long getMaxPromptTokens() {
        return this.MaxPromptTokens;
    }

    /**
     * Set <p>最大输入Token数</p>
     * @param MaxPromptTokens <p>最大输入Token数</p>
     */
    public void setMaxPromptTokens(Long MaxPromptTokens) {
        this.MaxPromptTokens = MaxPromptTokens;
    }

    /**
     * Get <p>缓存命中模型输入单价</p> 
     * @return CachedInputPrice <p>缓存命中模型输入单价</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>缓存命中模型输入单价</p>
     * @param CachedInputPrice <p>缓存命中模型输入单价</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    public AIGWLLMModelPriceTier() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceTier(AIGWLLMModelPriceTier source) {
        if (source.TierIndex != null) {
            this.TierIndex = new Long(source.TierIndex);
        }
        if (source.MinPromptTokens != null) {
            this.MinPromptTokens = new Long(source.MinPromptTokens);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.MaxPromptTokens != null) {
            this.MaxPromptTokens = new Long(source.MaxPromptTokens);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TierIndex", this.TierIndex);
        this.setParamSimple(map, prefix + "MinPromptTokens", this.MinPromptTokens);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "MaxPromptTokens", this.MaxPromptTokens);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);

    }
}

