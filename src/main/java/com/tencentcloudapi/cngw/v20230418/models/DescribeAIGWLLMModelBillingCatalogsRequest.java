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

public class DescribeAIGWLLMModelBillingCatalogsRequest extends AbstractModel {

    /**
    * <p>网关实例ID。</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>供应商type，最多64字符。</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>最多6项：Embedding / Rerank / Video / ASR / TTS / Image。</p>
    */
    @SerializedName("SceneTypes")
    @Expose
    private String [] SceneTypes;

    /**
    * <p>按目录ID精确筛选，上限64字符，新ID为32位无连字符UUID。</p>
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * <p>匹配模型ID及目录模型展示名，最多128字符。</p>
    */
    @SerializedName("Keyword")
    @Expose
    private String Keyword;

    /**
    * <p>每页条数，默认20，最大200。</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页偏移量，默认0。</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
     * Get <p>网关实例ID。</p> 
     * @return GatewayId <p>网关实例ID。</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例ID。</p>
     * @param GatewayId <p>网关实例ID。</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>供应商type，最多64字符。</p> 
     * @return Provider <p>供应商type，最多64字符。</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>供应商type，最多64字符。</p>
     * @param Provider <p>供应商type，最多64字符。</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>最多6项：Embedding / Rerank / Video / ASR / TTS / Image。</p> 
     * @return SceneTypes <p>最多6项：Embedding / Rerank / Video / ASR / TTS / Image。</p>
     */
    public String [] getSceneTypes() {
        return this.SceneTypes;
    }

    /**
     * Set <p>最多6项：Embedding / Rerank / Video / ASR / TTS / Image。</p>
     * @param SceneTypes <p>最多6项：Embedding / Rerank / Video / ASR / TTS / Image。</p>
     */
    public void setSceneTypes(String [] SceneTypes) {
        this.SceneTypes = SceneTypes;
    }

    /**
     * Get <p>按目录ID精确筛选，上限64字符，新ID为32位无连字符UUID。</p> 
     * @return CatalogId <p>按目录ID精确筛选，上限64字符，新ID为32位无连字符UUID。</p>
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set <p>按目录ID精确筛选，上限64字符，新ID为32位无连字符UUID。</p>
     * @param CatalogId <p>按目录ID精确筛选，上限64字符，新ID为32位无连字符UUID。</p>
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get <p>匹配模型ID及目录模型展示名，最多128字符。</p> 
     * @return Keyword <p>匹配模型ID及目录模型展示名，最多128字符。</p>
     */
    public String getKeyword() {
        return this.Keyword;
    }

    /**
     * Set <p>匹配模型ID及目录模型展示名，最多128字符。</p>
     * @param Keyword <p>匹配模型ID及目录模型展示名，最多128字符。</p>
     */
    public void setKeyword(String Keyword) {
        this.Keyword = Keyword;
    }

    /**
     * Get <p>每页条数，默认20，最大200。</p> 
     * @return Limit <p>每页条数，默认20，最大200。</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页条数，默认20，最大200。</p>
     * @param Limit <p>每页条数，默认20，最大200。</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页偏移量，默认0。</p> 
     * @return Offset <p>分页偏移量，默认0。</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页偏移量，默认0。</p>
     * @param Offset <p>分页偏移量，默认0。</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    public DescribeAIGWLLMModelBillingCatalogsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIGWLLMModelBillingCatalogsRequest(DescribeAIGWLLMModelBillingCatalogsRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.SceneTypes != null) {
            this.SceneTypes = new String[source.SceneTypes.length];
            for (int i = 0; i < source.SceneTypes.length; i++) {
                this.SceneTypes[i] = new String(source.SceneTypes[i]);
            }
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.Keyword != null) {
            this.Keyword = new String(source.Keyword);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamArraySimple(map, prefix + "SceneTypes.", this.SceneTypes);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "Keyword", this.Keyword);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);

    }
}

