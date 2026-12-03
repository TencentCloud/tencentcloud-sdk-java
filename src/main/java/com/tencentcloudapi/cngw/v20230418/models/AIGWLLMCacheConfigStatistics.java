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

public class AIGWLLMCacheConfigStatistics extends AbstractModel {

    /**
    * <p>启用的总数</p>
    */
    @SerializedName("EnabledCount")
    @Expose
    private Long EnabledCount;

    /**
    * <p>精确缓存数量</p>
    */
    @SerializedName("ExactCacheCount")
    @Expose
    private Long ExactCacheCount;

    /**
    * <p>语义缓存数量</p>
    */
    @SerializedName("SemanticCacheCount")
    @Expose
    private Long SemanticCacheCount;

    /**
    * <p>缓存配置总数</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
     * Get <p>启用的总数</p> 
     * @return EnabledCount <p>启用的总数</p>
     */
    public Long getEnabledCount() {
        return this.EnabledCount;
    }

    /**
     * Set <p>启用的总数</p>
     * @param EnabledCount <p>启用的总数</p>
     */
    public void setEnabledCount(Long EnabledCount) {
        this.EnabledCount = EnabledCount;
    }

    /**
     * Get <p>精确缓存数量</p> 
     * @return ExactCacheCount <p>精确缓存数量</p>
     */
    public Long getExactCacheCount() {
        return this.ExactCacheCount;
    }

    /**
     * Set <p>精确缓存数量</p>
     * @param ExactCacheCount <p>精确缓存数量</p>
     */
    public void setExactCacheCount(Long ExactCacheCount) {
        this.ExactCacheCount = ExactCacheCount;
    }

    /**
     * Get <p>语义缓存数量</p> 
     * @return SemanticCacheCount <p>语义缓存数量</p>
     */
    public Long getSemanticCacheCount() {
        return this.SemanticCacheCount;
    }

    /**
     * Set <p>语义缓存数量</p>
     * @param SemanticCacheCount <p>语义缓存数量</p>
     */
    public void setSemanticCacheCount(Long SemanticCacheCount) {
        this.SemanticCacheCount = SemanticCacheCount;
    }

    /**
     * Get <p>缓存配置总数</p> 
     * @return TotalCount <p>缓存配置总数</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>缓存配置总数</p>
     * @param TotalCount <p>缓存配置总数</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    public AIGWLLMCacheConfigStatistics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMCacheConfigStatistics(AIGWLLMCacheConfigStatistics source) {
        if (source.EnabledCount != null) {
            this.EnabledCount = new Long(source.EnabledCount);
        }
        if (source.ExactCacheCount != null) {
            this.ExactCacheCount = new Long(source.ExactCacheCount);
        }
        if (source.SemanticCacheCount != null) {
            this.SemanticCacheCount = new Long(source.SemanticCacheCount);
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EnabledCount", this.EnabledCount);
        this.setParamSimple(map, prefix + "ExactCacheCount", this.ExactCacheCount);
        this.setParamSimple(map, prefix + "SemanticCacheCount", this.SemanticCacheCount);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);

    }
}

