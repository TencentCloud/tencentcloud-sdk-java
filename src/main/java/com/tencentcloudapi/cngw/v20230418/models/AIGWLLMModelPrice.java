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

public class AIGWLLMModelPrice extends AbstractModel {

    /**
    * <p>模型单价UUID</p>
    */
    @SerializedName("ModelPriceId")
    @Expose
    private String ModelPriceId;

    /**
    * <p>模型供应商名称</p>
    */
    @SerializedName("ProviderName")
    @Expose
    private String ProviderName;

    /**
    * <p>自定义模型供应商名称</p>
    */
    @SerializedName("CustomProviderName")
    @Expose
    private String CustomProviderName;

    /**
    * <p>绑定的自定义供应商 ID。未绑定时不返回。</p>
    */
    @SerializedName("CustomProviderId")
    @Expose
    private String CustomProviderId;

    /**
    * <p>模型名称</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>模型单价货币单位</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul><p>当前仅支持CNY</p>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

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
    * <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价为 Fixed。</p>
    */
    @SerializedName("PriceType")
    @Expose
    private String PriceType;

    /**
    * <p>模型命中缓存输入单价</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>模型单价配置创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>模型单价配置更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>模型阶梯价配置</p>
    */
    @SerializedName("Tiers")
    @Expose
    private AIGWLLMModelPriceTier [] Tiers;

    /**
    * <p>官方当前价格状态</p>
    */
    @SerializedName("OfficialPriceStatus")
    @Expose
    private AIGWOfficialModelPriceItem OfficialPriceStatus;

    /**
    * <p>额外参数</p>
    */
    @SerializedName("ExtParams")
    @Expose
    private KeyValue [] ExtParams;

    /**
    * <p>模型供应商</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>分时段计费单价配置</p>
    */
    @SerializedName("TimePeriods")
    @Expose
    private AIGWModelPriceTimePeriodItem [] TimePeriods;

    /**
    * <p>分时段计价未命中任何时段时使用的默认价格</p>
    */
    @SerializedName("DefaultPrice")
    @Expose
    private AIGWModelPriceDefaultPrice DefaultPrice;

    /**
    * <p>模型计价场景为 Chat、Embedding、Rerank、Video、ASR、TTS 或 Image。</p>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>模型单价绑定的计费目录 ID。</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>模型单价绑定的计费目录版本。</p>
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * <p>已配置的计费项及单价，所有计费项共用 PriceUnit。</p>
    */
    @SerializedName("PriceItems")
    @Expose
    private AIGWLLMModelPriceBillingItem [] PriceItems;

    /**
    * <p>供应商 ID，优先返回绑定的自定义供应商 ID，否则返回目录 ID（查不到时省略）。</p>
    */
    @SerializedName("ProviderId")
    @Expose
    private String ProviderId;

    /**
     * Get <p>模型单价UUID</p> 
     * @return ModelPriceId <p>模型单价UUID</p>
     */
    public String getModelPriceId() {
        return this.ModelPriceId;
    }

    /**
     * Set <p>模型单价UUID</p>
     * @param ModelPriceId <p>模型单价UUID</p>
     */
    public void setModelPriceId(String ModelPriceId) {
        this.ModelPriceId = ModelPriceId;
    }

    /**
     * Get <p>模型供应商名称</p> 
     * @return ProviderName <p>模型供应商名称</p>
     */
    public String getProviderName() {
        return this.ProviderName;
    }

    /**
     * Set <p>模型供应商名称</p>
     * @param ProviderName <p>模型供应商名称</p>
     */
    public void setProviderName(String ProviderName) {
        this.ProviderName = ProviderName;
    }

    /**
     * Get <p>自定义模型供应商名称</p> 
     * @return CustomProviderName <p>自定义模型供应商名称</p>
     */
    public String getCustomProviderName() {
        return this.CustomProviderName;
    }

    /**
     * Set <p>自定义模型供应商名称</p>
     * @param CustomProviderName <p>自定义模型供应商名称</p>
     */
    public void setCustomProviderName(String CustomProviderName) {
        this.CustomProviderName = CustomProviderName;
    }

    /**
     * Get <p>绑定的自定义供应商 ID。未绑定时不返回。</p> 
     * @return CustomProviderId <p>绑定的自定义供应商 ID。未绑定时不返回。</p>
     */
    public String getCustomProviderId() {
        return this.CustomProviderId;
    }

    /**
     * Set <p>绑定的自定义供应商 ID。未绑定时不返回。</p>
     * @param CustomProviderId <p>绑定的自定义供应商 ID。未绑定时不返回。</p>
     */
    public void setCustomProviderId(String CustomProviderId) {
        this.CustomProviderId = CustomProviderId;
    }

    /**
     * Get <p>模型名称</p> 
     * @return ModelName <p>模型名称</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>模型名称</p>
     * @param ModelName <p>模型名称</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>模型单价货币单位</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul><p>当前仅支持CNY</p> 
     * @return Currency <p>模型单价货币单位</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul><p>当前仅支持CNY</p>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>模型单价货币单位</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul><p>当前仅支持CNY</p>
     * @param Currency <p>模型单价货币单位</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul><p>当前仅支持CNY</p>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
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
     * Get <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p> 
     * @return PriceUnit <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p>
     */
    public String getPriceUnit() {
        return this.PriceUnit;
    }

    /**
     * Set <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p>
     * @param PriceUnit <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p>
     */
    public void setPriceUnit(String PriceUnit) {
        this.PriceUnit = PriceUnit;
    }

    /**
     * Get <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价为 Fixed。</p> 
     * @return PriceType <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价为 Fixed。</p>
     */
    public String getPriceType() {
        return this.PriceType;
    }

    /**
     * Set <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价为 Fixed。</p>
     * @param PriceType <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价为 Fixed。</p>
     */
    public void setPriceType(String PriceType) {
        this.PriceType = PriceType;
    }

    /**
     * Get <p>模型命中缓存输入单价</p> 
     * @return CachedInputPrice <p>模型命中缓存输入单价</p>
     */
    public String getCachedInputPrice() {
        return this.CachedInputPrice;
    }

    /**
     * Set <p>模型命中缓存输入单价</p>
     * @param CachedInputPrice <p>模型命中缓存输入单价</p>
     */
    public void setCachedInputPrice(String CachedInputPrice) {
        this.CachedInputPrice = CachedInputPrice;
    }

    /**
     * Get <p>模型单价配置创建时间</p> 
     * @return CreateTime <p>模型单价配置创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>模型单价配置创建时间</p>
     * @param CreateTime <p>模型单价配置创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>模型单价配置更新时间</p> 
     * @return UpdateTime <p>模型单价配置更新时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>模型单价配置更新时间</p>
     * @param UpdateTime <p>模型单价配置更新时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>模型阶梯价配置</p> 
     * @return Tiers <p>模型阶梯价配置</p>
     */
    public AIGWLLMModelPriceTier [] getTiers() {
        return this.Tiers;
    }

    /**
     * Set <p>模型阶梯价配置</p>
     * @param Tiers <p>模型阶梯价配置</p>
     */
    public void setTiers(AIGWLLMModelPriceTier [] Tiers) {
        this.Tiers = Tiers;
    }

    /**
     * Get <p>官方当前价格状态</p> 
     * @return OfficialPriceStatus <p>官方当前价格状态</p>
     */
    public AIGWOfficialModelPriceItem getOfficialPriceStatus() {
        return this.OfficialPriceStatus;
    }

    /**
     * Set <p>官方当前价格状态</p>
     * @param OfficialPriceStatus <p>官方当前价格状态</p>
     */
    public void setOfficialPriceStatus(AIGWOfficialModelPriceItem OfficialPriceStatus) {
        this.OfficialPriceStatus = OfficialPriceStatus;
    }

    /**
     * Get <p>额外参数</p> 
     * @return ExtParams <p>额外参数</p>
     */
    public KeyValue [] getExtParams() {
        return this.ExtParams;
    }

    /**
     * Set <p>额外参数</p>
     * @param ExtParams <p>额外参数</p>
     */
    public void setExtParams(KeyValue [] ExtParams) {
        this.ExtParams = ExtParams;
    }

    /**
     * Get <p>模型供应商</p> 
     * @return Provider <p>模型供应商</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>模型供应商</p>
     * @param Provider <p>模型供应商</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>分时段计费单价配置</p> 
     * @return TimePeriods <p>分时段计费单价配置</p>
     */
    public AIGWModelPriceTimePeriodItem [] getTimePeriods() {
        return this.TimePeriods;
    }

    /**
     * Set <p>分时段计费单价配置</p>
     * @param TimePeriods <p>分时段计费单价配置</p>
     */
    public void setTimePeriods(AIGWModelPriceTimePeriodItem [] TimePeriods) {
        this.TimePeriods = TimePeriods;
    }

    /**
     * Get <p>分时段计价未命中任何时段时使用的默认价格</p> 
     * @return DefaultPrice <p>分时段计价未命中任何时段时使用的默认价格</p>
     */
    public AIGWModelPriceDefaultPrice getDefaultPrice() {
        return this.DefaultPrice;
    }

    /**
     * Set <p>分时段计价未命中任何时段时使用的默认价格</p>
     * @param DefaultPrice <p>分时段计价未命中任何时段时使用的默认价格</p>
     */
    public void setDefaultPrice(AIGWModelPriceDefaultPrice DefaultPrice) {
        this.DefaultPrice = DefaultPrice;
    }

    /**
     * Get <p>模型计价场景为 Chat、Embedding、Rerank、Video、ASR、TTS 或 Image。</p> 
     * @return SceneType <p>模型计价场景为 Chat、Embedding、Rerank、Video、ASR、TTS 或 Image。</p>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>模型计价场景为 Chat、Embedding、Rerank、Video、ASR、TTS 或 Image。</p>
     * @param SceneType <p>模型计价场景为 Chat、Embedding、Rerank、Video、ASR、TTS 或 Image。</p>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>模型单价绑定的计费目录 ID。</p> 
     * @return CatalogId <p>模型单价绑定的计费目录 ID。</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>模型单价绑定的计费目录 ID。</p>
     * @param CatalogId <p>模型单价绑定的计费目录 ID。</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>模型单价绑定的计费目录版本。</p> 
     * @return CatalogVersion <p>模型单价绑定的计费目录版本。</p>
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set <p>模型单价绑定的计费目录版本。</p>
     * @param CatalogVersion <p>模型单价绑定的计费目录版本。</p>
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get <p>已配置的计费项及单价，所有计费项共用 PriceUnit。</p> 
     * @return PriceItems <p>已配置的计费项及单价，所有计费项共用 PriceUnit。</p>
     */
    public AIGWLLMModelPriceBillingItem [] getPriceItems() {
        return this.PriceItems;
    }

    /**
     * Set <p>已配置的计费项及单价，所有计费项共用 PriceUnit。</p>
     * @param PriceItems <p>已配置的计费项及单价，所有计费项共用 PriceUnit。</p>
     */
    public void setPriceItems(AIGWLLMModelPriceBillingItem [] PriceItems) {
        this.PriceItems = PriceItems;
    }

    /**
     * Get <p>供应商 ID，优先返回绑定的自定义供应商 ID，否则返回目录 ID（查不到时省略）。</p> 
     * @return ProviderId <p>供应商 ID，优先返回绑定的自定义供应商 ID，否则返回目录 ID（查不到时省略）。</p>
     */
    public String getProviderId() {
        return this.ProviderId;
    }

    /**
     * Set <p>供应商 ID，优先返回绑定的自定义供应商 ID，否则返回目录 ID（查不到时省略）。</p>
     * @param ProviderId <p>供应商 ID，优先返回绑定的自定义供应商 ID，否则返回目录 ID（查不到时省略）。</p>
     */
    public void setProviderId(String ProviderId) {
        this.ProviderId = ProviderId;
    }

    public AIGWLLMModelPrice() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPrice(AIGWLLMModelPrice source) {
        if (source.ModelPriceId != null) {
            this.ModelPriceId = new String(source.ModelPriceId);
        }
        if (source.ProviderName != null) {
            this.ProviderName = new String(source.ProviderName);
        }
        if (source.CustomProviderName != null) {
            this.CustomProviderName = new String(source.CustomProviderName);
        }
        if (source.CustomProviderId != null) {
            this.CustomProviderId = new String(source.CustomProviderId);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.PriceType != null) {
            this.PriceType = new String(source.PriceType);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Tiers != null) {
            this.Tiers = new AIGWLLMModelPriceTier[source.Tiers.length];
            for (int i = 0; i < source.Tiers.length; i++) {
                this.Tiers[i] = new AIGWLLMModelPriceTier(source.Tiers[i]);
            }
        }
        if (source.OfficialPriceStatus != null) {
            this.OfficialPriceStatus = new AIGWOfficialModelPriceItem(source.OfficialPriceStatus);
        }
        if (source.ExtParams != null) {
            this.ExtParams = new KeyValue[source.ExtParams.length];
            for (int i = 0; i < source.ExtParams.length; i++) {
                this.ExtParams[i] = new KeyValue(source.ExtParams[i]);
            }
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.TimePeriods != null) {
            this.TimePeriods = new AIGWModelPriceTimePeriodItem[source.TimePeriods.length];
            for (int i = 0; i < source.TimePeriods.length; i++) {
                this.TimePeriods[i] = new AIGWModelPriceTimePeriodItem(source.TimePeriods[i]);
            }
        }
        if (source.DefaultPrice != null) {
            this.DefaultPrice = new AIGWModelPriceDefaultPrice(source.DefaultPrice);
        }
        if (source.SceneType != null) {
            this.SceneType = new String(source.SceneType);
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogVersion != null) {
            this.CatalogVersion = new Long(source.CatalogVersion);
        }
        if (source.PriceItems != null) {
            this.PriceItems = new AIGWLLMModelPriceBillingItem[source.PriceItems.length];
            for (int i = 0; i < source.PriceItems.length; i++) {
                this.PriceItems[i] = new AIGWLLMModelPriceBillingItem(source.PriceItems[i]);
            }
        }
        if (source.ProviderId != null) {
            this.ProviderId = new String(source.ProviderId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelPriceId", this.ModelPriceId);
        this.setParamSimple(map, prefix + "ProviderName", this.ProviderName);
        this.setParamSimple(map, prefix + "CustomProviderName", this.CustomProviderName);
        this.setParamSimple(map, prefix + "CustomProviderId", this.CustomProviderId);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "PriceType", this.PriceType);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArrayObj(map, prefix + "Tiers.", this.Tiers);
        this.setParamObj(map, prefix + "OfficialPriceStatus.", this.OfficialPriceStatus);
        this.setParamArrayObj(map, prefix + "ExtParams.", this.ExtParams);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamArrayObj(map, prefix + "TimePeriods.", this.TimePeriods);
        this.setParamObj(map, prefix + "DefaultPrice.", this.DefaultPrice);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamArrayObj(map, prefix + "PriceItems.", this.PriceItems);
        this.setParamSimple(map, prefix + "ProviderId", this.ProviderId);

    }
}

