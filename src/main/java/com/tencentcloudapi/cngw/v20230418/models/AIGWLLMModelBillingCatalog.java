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

public class AIGWLLMModelBillingCatalog extends AbstractModel {

    /**
    * 目录稳定ID，新ID为32位无连字符UUID，客户端使用返回值。
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * 目录版本，保存单价时原样提交。
    */
    @SerializedName("CatalogVersion")
    @Expose
    private Long CatalogVersion;

    /**
    * 供应商type标识。
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * 模型ID。
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 目录模型展示名。
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * 非Chat场景：Embedding / Rerank / Video / ASR / TTS / Image。
    */
    @SerializedName("SceneType")
    @Expose
    private String SceneType;

    /**
    * 可选计价单位数组，非空且不重复，仅包含同量纲已适配单位；创建单价选择一个PriceUnit提交。
    */
    @SerializedName("PriceUnits")
    @Expose
    private String [] PriceUnits;

    /**
    * 操作展示信息，不参与计费选择。
    */
    @SerializedName("SupportedOperations")
    @Expose
    private String [] SupportedOperations;

    /**
    * 固定计费项定义，不返回Unit、Metric或Conditions。
    */
    @SerializedName("PriceItemDefinitions")
    @Expose
    private AIGWLLMModelBillingItemDefinition [] PriceItemDefinitions;

    /**
    * 最低网关版本，本期多模态计价至少为3.9.9。
    */
    @SerializedName("MinGatewayVersion")
    @Expose
    private String MinGatewayVersion;

    /**
    * 目录是否可用，当前只返回可用项。
    */
    @SerializedName("Available")
    @Expose
    private Boolean Available;

    /**
    * 不可用原因；当前会过滤不可用目录，此字段通常省略。
    */
    @SerializedName("UnavailableReason")
    @Expose
    private String UnavailableReason;

    /**
     * Get 目录稳定ID，新ID为32位无连字符UUID，客户端使用返回值。 
     * @return CatalogId 目录稳定ID，新ID为32位无连字符UUID，客户端使用返回值。
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set 目录稳定ID，新ID为32位无连字符UUID，客户端使用返回值。
     * @param CatalogId 目录稳定ID，新ID为32位无连字符UUID，客户端使用返回值。
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get 目录版本，保存单价时原样提交。 
     * @return CatalogVersion 目录版本，保存单价时原样提交。
     */
    public Long getCatalogVersion() {
        return this.CatalogVersion;
    }

    /**
     * Set 目录版本，保存单价时原样提交。
     * @param CatalogVersion 目录版本，保存单价时原样提交。
     */
    public void setCatalogVersion(Long CatalogVersion) {
        this.CatalogVersion = CatalogVersion;
    }

    /**
     * Get 供应商type标识。 
     * @return Provider 供应商type标识。
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set 供应商type标识。
     * @param Provider 供应商type标识。
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get 模型ID。 
     * @return ModelName 模型ID。
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型ID。
     * @param ModelName 模型ID。
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 目录模型展示名。 
     * @return DisplayName 目录模型展示名。
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set 目录模型展示名。
     * @param DisplayName 目录模型展示名。
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get 非Chat场景：Embedding / Rerank / Video / ASR / TTS / Image。 
     * @return SceneType 非Chat场景：Embedding / Rerank / Video / ASR / TTS / Image。
     */
    public String getSceneType() {
        return this.SceneType;
    }

    /**
     * Set 非Chat场景：Embedding / Rerank / Video / ASR / TTS / Image。
     * @param SceneType 非Chat场景：Embedding / Rerank / Video / ASR / TTS / Image。
     */
    public void setSceneType(String SceneType) {
        this.SceneType = SceneType;
    }

    /**
     * Get 可选计价单位数组，非空且不重复，仅包含同量纲已适配单位；创建单价选择一个PriceUnit提交。 
     * @return PriceUnits 可选计价单位数组，非空且不重复，仅包含同量纲已适配单位；创建单价选择一个PriceUnit提交。
     */
    public String [] getPriceUnits() {
        return this.PriceUnits;
    }

    /**
     * Set 可选计价单位数组，非空且不重复，仅包含同量纲已适配单位；创建单价选择一个PriceUnit提交。
     * @param PriceUnits 可选计价单位数组，非空且不重复，仅包含同量纲已适配单位；创建单价选择一个PriceUnit提交。
     */
    public void setPriceUnits(String [] PriceUnits) {
        this.PriceUnits = PriceUnits;
    }

    /**
     * Get 操作展示信息，不参与计费选择。 
     * @return SupportedOperations 操作展示信息，不参与计费选择。
     */
    public String [] getSupportedOperations() {
        return this.SupportedOperations;
    }

    /**
     * Set 操作展示信息，不参与计费选择。
     * @param SupportedOperations 操作展示信息，不参与计费选择。
     */
    public void setSupportedOperations(String [] SupportedOperations) {
        this.SupportedOperations = SupportedOperations;
    }

    /**
     * Get 固定计费项定义，不返回Unit、Metric或Conditions。 
     * @return PriceItemDefinitions 固定计费项定义，不返回Unit、Metric或Conditions。
     */
    public AIGWLLMModelBillingItemDefinition [] getPriceItemDefinitions() {
        return this.PriceItemDefinitions;
    }

    /**
     * Set 固定计费项定义，不返回Unit、Metric或Conditions。
     * @param PriceItemDefinitions 固定计费项定义，不返回Unit、Metric或Conditions。
     */
    public void setPriceItemDefinitions(AIGWLLMModelBillingItemDefinition [] PriceItemDefinitions) {
        this.PriceItemDefinitions = PriceItemDefinitions;
    }

    /**
     * Get 最低网关版本，本期多模态计价至少为3.9.9。 
     * @return MinGatewayVersion 最低网关版本，本期多模态计价至少为3.9.9。
     */
    public String getMinGatewayVersion() {
        return this.MinGatewayVersion;
    }

    /**
     * Set 最低网关版本，本期多模态计价至少为3.9.9。
     * @param MinGatewayVersion 最低网关版本，本期多模态计价至少为3.9.9。
     */
    public void setMinGatewayVersion(String MinGatewayVersion) {
        this.MinGatewayVersion = MinGatewayVersion;
    }

    /**
     * Get 目录是否可用，当前只返回可用项。 
     * @return Available 目录是否可用，当前只返回可用项。
     */
    public Boolean getAvailable() {
        return this.Available;
    }

    /**
     * Set 目录是否可用，当前只返回可用项。
     * @param Available 目录是否可用，当前只返回可用项。
     */
    public void setAvailable(Boolean Available) {
        this.Available = Available;
    }

    /**
     * Get 不可用原因；当前会过滤不可用目录，此字段通常省略。 
     * @return UnavailableReason 不可用原因；当前会过滤不可用目录，此字段通常省略。
     */
    public String getUnavailableReason() {
        return this.UnavailableReason;
    }

    /**
     * Set 不可用原因；当前会过滤不可用目录，此字段通常省略。
     * @param UnavailableReason 不可用原因；当前会过滤不可用目录，此字段通常省略。
     */
    public void setUnavailableReason(String UnavailableReason) {
        this.UnavailableReason = UnavailableReason;
    }

    public AIGWLLMModelBillingCatalog() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelBillingCatalog(AIGWLLMModelBillingCatalog source) {
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogVersion != null) {
            this.CatalogVersion = new Long(source.CatalogVersion);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.SceneType != null) {
            this.SceneType = new String(source.SceneType);
        }
        if (source.PriceUnits != null) {
            this.PriceUnits = new String[source.PriceUnits.length];
            for (int i = 0; i < source.PriceUnits.length; i++) {
                this.PriceUnits[i] = new String(source.PriceUnits[i]);
            }
        }
        if (source.SupportedOperations != null) {
            this.SupportedOperations = new String[source.SupportedOperations.length];
            for (int i = 0; i < source.SupportedOperations.length; i++) {
                this.SupportedOperations[i] = new String(source.SupportedOperations[i]);
            }
        }
        if (source.PriceItemDefinitions != null) {
            this.PriceItemDefinitions = new AIGWLLMModelBillingItemDefinition[source.PriceItemDefinitions.length];
            for (int i = 0; i < source.PriceItemDefinitions.length; i++) {
                this.PriceItemDefinitions[i] = new AIGWLLMModelBillingItemDefinition(source.PriceItemDefinitions[i]);
            }
        }
        if (source.MinGatewayVersion != null) {
            this.MinGatewayVersion = new String(source.MinGatewayVersion);
        }
        if (source.Available != null) {
            this.Available = new Boolean(source.Available);
        }
        if (source.UnavailableReason != null) {
            this.UnavailableReason = new String(source.UnavailableReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogVersion", this.CatalogVersion);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "SceneType", this.SceneType);
        this.setParamArraySimple(map, prefix + "PriceUnits.", this.PriceUnits);
        this.setParamArraySimple(map, prefix + "SupportedOperations.", this.SupportedOperations);
        this.setParamArrayObj(map, prefix + "PriceItemDefinitions.", this.PriceItemDefinitions);
        this.setParamSimple(map, prefix + "MinGatewayVersion", this.MinGatewayVersion);
        this.setParamSimple(map, prefix + "Available", this.Available);
        this.setParamSimple(map, prefix + "UnavailableReason", this.UnavailableReason);

    }
}

