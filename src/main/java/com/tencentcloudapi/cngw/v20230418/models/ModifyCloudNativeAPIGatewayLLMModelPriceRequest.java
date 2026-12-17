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

public class ModifyCloudNativeAPIGatewayLLMModelPriceRequest extends AbstractModel {

    /**
    * <p>网关实例Id</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>模型单价配置Id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>模型单价配置UUID</p>
    */
    @SerializedName("ModelPriceId")
    @Expose
    private String ModelPriceId;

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
    * <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价仅支持 Fixed。</p>
    */
    @SerializedName("PriceType")
    @Expose
    private String PriceType;

    /**
    * <p>计价单位支持 Per1KTokens、Per1MTokens、PerSecond、PerMinute、Per1KCharacters、Per10KCharacters、PerImage、PerRequest、PerCredit（按积分），新格式的所有计费项共用目录 PriceUnits 中的一个单位。</p>
    */
    @SerializedName("PriceUnit")
    @Expose
    private String PriceUnit;

    /**
    * <p>货币单位，当前只支持CNY</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul>
    */
    @SerializedName("Currency")
    @Expose
    private String Currency;

    /**
    * <p>模型命中缓存输入单价</p>
    */
    @SerializedName("CachedInputPrice")
    @Expose
    private String CachedInputPrice;

    /**
    * <p>模型阶梯价配置</p>
    */
    @SerializedName("Tiers")
    @Expose
    private AIGWLLMModelPriceTier [] Tiers;

    /**
    * <p>模型供应商type</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>模型名称</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>自定义模型供应商名称</p>
    */
    @SerializedName("CustomProviderName")
    @Expose
    private String CustomProviderName;

    /**
    * <p>自定义供应商 ID。只有 provider- 前缀才绑定；不传或空串表示不绑定。其他取值忽略，不落库、不下发。</p>
    */
    @SerializedName("CustomProviderId")
    @Expose
    private String CustomProviderId;

    /**
    * <p>额外信息列表</p>
    */
    @SerializedName("ExtParams")
    @Expose
    private KeyValue [] ExtParams;

    /**
    * <p>分时段计费单价配置</p>
    */
    @SerializedName("TimePeriods")
    @Expose
    private AIGWModelPriceTimePeriodItem [] TimePeriods;

    /**
    * <p>分时段计费为命中任一时段时的默认单价</p>
    */
    @SerializedName("DefaultPrice")
    @Expose
    private AIGWModelPriceDefaultPrice DefaultPrice;

    /**
    * <p>已有多模态单价的模型场景，传入时须与原值一致。</p>
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * <p>已有多模态单价绑定的目录 ID，传入时须与原值一致。</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>已有多模态单价绑定的目录版本，传入时须与原值一致。</p>
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * <p>传入时用 1 至 256 个目录计费项完整替换原列表，序列化后最多 65535 字节。</p>
    */
    @SerializedName("PriceItems")
    @Expose
    private AIGWLLMModelPriceBillingItem [] PriceItems;

    /**
     * Get <p>网关实例Id</p> 
     * @return GatewayId <p>网关实例Id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例Id</p>
     * @param GatewayId <p>网关实例Id</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>模型单价配置Id</p> 
     * @return Id <p>模型单价配置Id</p>
     * @deprecated
     */
    @Deprecated
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>模型单价配置Id</p>
     * @param Id <p>模型单价配置Id</p>
     * @deprecated
     */
    @Deprecated
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>模型单价配置UUID</p> 
     * @return ModelPriceId <p>模型单价配置UUID</p>
     */
    public String getModelPriceId() {
        return this.ModelPriceId;
    }

    /**
     * Set <p>模型单价配置UUID</p>
     * @param ModelPriceId <p>模型单价配置UUID</p>
     */
    public void setModelPriceId(String ModelPriceId) {
        this.ModelPriceId = ModelPriceId;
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
     * Get <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价仅支持 Fixed。</p> 
     * @return PriceType <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价仅支持 Fixed。</p>
     */
    public String getPriceType() {
        return this.PriceType;
    }

    /**
     * Set <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价仅支持 Fixed。</p>
     * @param PriceType <p>单价类型支持 Fixed、Tiered、TimeBased，多模态计价仅支持 Fixed。</p>
     */
    public void setPriceType(String PriceType) {
        this.PriceType = PriceType;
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
     * Get <p>货币单位，当前只支持CNY</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul> 
     * @return Currency <p>货币单位，当前只支持CNY</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul>
     */
    public String getCurrency() {
        return this.Currency;
    }

    /**
     * Set <p>货币单位，当前只支持CNY</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul>
     * @param Currency <p>货币单位，当前只支持CNY</p><p>枚举值：</p><ul><li>CNY： 人民币</li></ul>
     */
    public void setCurrency(String Currency) {
        this.Currency = Currency;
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
     * Get <p>模型供应商type</p> 
     * @return Provider <p>模型供应商type</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>模型供应商type</p>
     * @param Provider <p>模型供应商type</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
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
     * Get <p>自定义供应商 ID。只有 provider- 前缀才绑定；不传或空串表示不绑定。其他取值忽略，不落库、不下发。</p> 
     * @return CustomProviderId <p>自定义供应商 ID。只有 provider- 前缀才绑定；不传或空串表示不绑定。其他取值忽略，不落库、不下发。</p>
     */
    public String getCustomProviderId() {
        return this.CustomProviderId;
    }

    /**
     * Set <p>自定义供应商 ID。只有 provider- 前缀才绑定；不传或空串表示不绑定。其他取值忽略，不落库、不下发。</p>
     * @param CustomProviderId <p>自定义供应商 ID。只有 provider- 前缀才绑定；不传或空串表示不绑定。其他取值忽略，不落库、不下发。</p>
     */
    public void setCustomProviderId(String CustomProviderId) {
        this.CustomProviderId = CustomProviderId;
    }

    /**
     * Get <p>额外信息列表</p> 
     * @return ExtParams <p>额外信息列表</p>
     */
    public KeyValue [] getExtParams() {
        return this.ExtParams;
    }

    /**
     * Set <p>额外信息列表</p>
     * @param ExtParams <p>额外信息列表</p>
     */
    public void setExtParams(KeyValue [] ExtParams) {
        this.ExtParams = ExtParams;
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
     * Get <p>分时段计费为命中任一时段时的默认单价</p> 
     * @return DefaultPrice <p>分时段计费为命中任一时段时的默认单价</p>
     */
    public AIGWModelPriceDefaultPrice getDefaultPrice() {
        return this.DefaultPrice;
    }

    /**
     * Set <p>分时段计费为命中任一时段时的默认单价</p>
     * @param DefaultPrice <p>分时段计费为命中任一时段时的默认单价</p>
     */
    public void setDefaultPrice(AIGWModelPriceDefaultPrice DefaultPrice) {
        this.DefaultPrice = DefaultPrice;
    }

    /**
     * Get <p>已有多模态单价的模型场景，传入时须与原值一致。</p> 
     * @return SceneType <p>已有多模态单价的模型场景，传入时须与原值一致。</p>
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set <p>已有多模态单价的模型场景，传入时须与原值一致。</p>
     * @param SceneType <p>已有多模态单价的模型场景，传入时须与原值一致。</p>
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get <p>已有多模态单价绑定的目录 ID，传入时须与原值一致。</p> 
     * @return CatalogId <p>已有多模态单价绑定的目录 ID，传入时须与原值一致。</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>已有多模态单价绑定的目录 ID，传入时须与原值一致。</p>
     * @param CatalogId <p>已有多模态单价绑定的目录 ID，传入时须与原值一致。</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>已有多模态单价绑定的目录版本，传入时须与原值一致。</p> 
     * @return CatalogVersion <p>已有多模态单价绑定的目录版本，传入时须与原值一致。</p>
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set <p>已有多模态单价绑定的目录版本，传入时须与原值一致。</p>
     * @param CatalogVersion <p>已有多模态单价绑定的目录版本，传入时须与原值一致。</p>
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get <p>传入时用 1 至 256 个目录计费项完整替换原列表，序列化后最多 65535 字节。</p> 
     * @return PriceItems <p>传入时用 1 至 256 个目录计费项完整替换原列表，序列化后最多 65535 字节。</p>
     */
    public AIGWLLMModelPriceBillingItem [] getPriceItems() {
        return this.PriceItems;
    }

    /**
     * Set <p>传入时用 1 至 256 个目录计费项完整替换原列表，序列化后最多 65535 字节。</p>
     * @param PriceItems <p>传入时用 1 至 256 个目录计费项完整替换原列表，序列化后最多 65535 字节。</p>
     */
    public void setPriceItems(AIGWLLMModelPriceBillingItem [] PriceItems) {
        this.PriceItems = PriceItems;
    }

    public ModifyCloudNativeAPIGatewayLLMModelPriceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayLLMModelPriceRequest(ModifyCloudNativeAPIGatewayLLMModelPriceRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.ModelPriceId != null) {
            this.ModelPriceId = new String(source.ModelPriceId);
        }
        if (source.InputPrice != null) {
            this.InputPrice = new String(source.InputPrice);
        }
        if (source.OutputPrice != null) {
            this.OutputPrice = new String(source.OutputPrice);
        }
        if (source.PriceType != null) {
            this.PriceType = new String(source.PriceType);
        }
        if (source.PriceUnit != null) {
            this.PriceUnit = new String(source.PriceUnit);
        }
        if (source.Currency != null) {
            this.Currency = new String(source.Currency);
        }
        if (source.CachedInputPrice != null) {
            this.CachedInputPrice = new String(source.CachedInputPrice);
        }
        if (source.Tiers != null) {
            this.Tiers = new AIGWLLMModelPriceTier[source.Tiers.length];
            for (int i = 0; i < source.Tiers.length; i++) {
                this.Tiers[i] = new AIGWLLMModelPriceTier(source.Tiers[i]);
            }
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.CustomProviderName != null) {
            this.CustomProviderName = new String(source.CustomProviderName);
        }
        if (source.CustomProviderId != null) {
            this.CustomProviderId = new String(source.CustomProviderId);
        }
        if (source.ExtParams != null) {
            this.ExtParams = new KeyValue[source.ExtParams.length];
            for (int i = 0; i < source.ExtParams.length; i++) {
                this.ExtParams[i] = new KeyValue(source.ExtParams[i]);
            }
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "ModelPriceId", this.ModelPriceId);
        this.setParamSimple(map, prefix + "InputPrice", this.InputPrice);
        this.setParamSimple(map, prefix + "OutputPrice", this.OutputPrice);
        this.setParamSimple(map, prefix + "PriceType", this.PriceType);
        this.setParamSimple(map, prefix + "PriceUnit", this.PriceUnit);
        this.setParamSimple(map, prefix + "Currency", this.Currency);
        this.setParamSimple(map, prefix + "CachedInputPrice", this.CachedInputPrice);
        this.setParamArrayObj(map, prefix + "Tiers.", this.Tiers);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "CustomProviderName", this.CustomProviderName);
        this.setParamSimple(map, prefix + "CustomProviderId", this.CustomProviderId);
        this.setParamArrayObj(map, prefix + "ExtParams.", this.ExtParams);
        this.setParamArrayObj(map, prefix + "TimePeriods.", this.TimePeriods);
        this.setParamObj(map, prefix + "DefaultPrice.", this.DefaultPrice);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamArrayObj(map, prefix + "PriceItems.", this.PriceItems);

    }
}

