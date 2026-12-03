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

public class ApplyCloudNativeAPIGatewayLLMCacheRequest extends AbstractModel {

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>资源ID</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>是否开启</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>精确缓存配置</p>
    */
    @SerializedName("ExactCache")
    @Expose
    private AIGWExactCacheConfig ExactCache;

    /**
    * <p>语义缓存配置</p>
    */
    @SerializedName("SemanticCache")
    @Expose
    private AIGWSemanticCacheConfig SemanticCache;

    /**
    * <p>是否开启缓存隔离</p>
    */
    @SerializedName("EnableCacheIsolation")
    @Expose
    private Boolean EnableCacheIsolation;

    /**
    * <p>缓存隔离维度</p><p>枚举值：</p><ul><li>Consumer：按消费者隔离</li><li>ConsumerGroup：按消费者组隔离</li></ul>
    */
    @SerializedName("CacheIsolationDimension")
    @Expose
    private String CacheIsolationDimension;

    /**
    * <p>只缓存成功的请求</p>
    */
    @SerializedName("CacheOnlySuccess")
    @Expose
    private Boolean CacheOnlySuccess;

    /**
    * <p>缓存请求头</p>
    */
    @SerializedName("CacheHeaderIndicator")
    @Expose
    private Boolean CacheHeaderIndicator;

    /**
     * Get <p>网关实例ID</p> 
     * @return GatewayId <p>网关实例ID</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例ID</p>
     * @param GatewayId <p>网关实例ID</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li></ul> 
     * @return ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li></ul>
     * @param ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>资源ID</p> 
     * @return ResourceId <p>资源ID</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源ID</p>
     * @param ResourceId <p>资源ID</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>是否开启</p> 
     * @return Enable <p>是否开启</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否开启</p>
     * @param Enable <p>是否开启</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>精确缓存配置</p> 
     * @return ExactCache <p>精确缓存配置</p>
     */
    public AIGWExactCacheConfig getExactCache() {
        return this.ExactCache;
    }

    /**
     * Set <p>精确缓存配置</p>
     * @param ExactCache <p>精确缓存配置</p>
     */
    public void setExactCache(AIGWExactCacheConfig ExactCache) {
        this.ExactCache = ExactCache;
    }

    /**
     * Get <p>语义缓存配置</p> 
     * @return SemanticCache <p>语义缓存配置</p>
     */
    public AIGWSemanticCacheConfig getSemanticCache() {
        return this.SemanticCache;
    }

    /**
     * Set <p>语义缓存配置</p>
     * @param SemanticCache <p>语义缓存配置</p>
     */
    public void setSemanticCache(AIGWSemanticCacheConfig SemanticCache) {
        this.SemanticCache = SemanticCache;
    }

    /**
     * Get <p>是否开启缓存隔离</p> 
     * @return EnableCacheIsolation <p>是否开启缓存隔离</p>
     */
    public Boolean getEnableCacheIsolation() {
        return this.EnableCacheIsolation;
    }

    /**
     * Set <p>是否开启缓存隔离</p>
     * @param EnableCacheIsolation <p>是否开启缓存隔离</p>
     */
    public void setEnableCacheIsolation(Boolean EnableCacheIsolation) {
        this.EnableCacheIsolation = EnableCacheIsolation;
    }

    /**
     * Get <p>缓存隔离维度</p><p>枚举值：</p><ul><li>Consumer：按消费者隔离</li><li>ConsumerGroup：按消费者组隔离</li></ul> 
     * @return CacheIsolationDimension <p>缓存隔离维度</p><p>枚举值：</p><ul><li>Consumer：按消费者隔离</li><li>ConsumerGroup：按消费者组隔离</li></ul>
     */
    public String getCacheIsolationDimension() {
        return this.CacheIsolationDimension;
    }

    /**
     * Set <p>缓存隔离维度</p><p>枚举值：</p><ul><li>Consumer：按消费者隔离</li><li>ConsumerGroup：按消费者组隔离</li></ul>
     * @param CacheIsolationDimension <p>缓存隔离维度</p><p>枚举值：</p><ul><li>Consumer：按消费者隔离</li><li>ConsumerGroup：按消费者组隔离</li></ul>
     */
    public void setCacheIsolationDimension(String CacheIsolationDimension) {
        this.CacheIsolationDimension = CacheIsolationDimension;
    }

    /**
     * Get <p>只缓存成功的请求</p> 
     * @return CacheOnlySuccess <p>只缓存成功的请求</p>
     */
    public Boolean getCacheOnlySuccess() {
        return this.CacheOnlySuccess;
    }

    /**
     * Set <p>只缓存成功的请求</p>
     * @param CacheOnlySuccess <p>只缓存成功的请求</p>
     */
    public void setCacheOnlySuccess(Boolean CacheOnlySuccess) {
        this.CacheOnlySuccess = CacheOnlySuccess;
    }

    /**
     * Get <p>缓存请求头</p> 
     * @return CacheHeaderIndicator <p>缓存请求头</p>
     */
    public Boolean getCacheHeaderIndicator() {
        return this.CacheHeaderIndicator;
    }

    /**
     * Set <p>缓存请求头</p>
     * @param CacheHeaderIndicator <p>缓存请求头</p>
     */
    public void setCacheHeaderIndicator(Boolean CacheHeaderIndicator) {
        this.CacheHeaderIndicator = CacheHeaderIndicator;
    }

    public ApplyCloudNativeAPIGatewayLLMCacheRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ApplyCloudNativeAPIGatewayLLMCacheRequest(ApplyCloudNativeAPIGatewayLLMCacheRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.ExactCache != null) {
            this.ExactCache = new AIGWExactCacheConfig(source.ExactCache);
        }
        if (source.SemanticCache != null) {
            this.SemanticCache = new AIGWSemanticCacheConfig(source.SemanticCache);
        }
        if (source.EnableCacheIsolation != null) {
            this.EnableCacheIsolation = new Boolean(source.EnableCacheIsolation);
        }
        if (source.CacheIsolationDimension != null) {
            this.CacheIsolationDimension = new String(source.CacheIsolationDimension);
        }
        if (source.CacheOnlySuccess != null) {
            this.CacheOnlySuccess = new Boolean(source.CacheOnlySuccess);
        }
        if (source.CacheHeaderIndicator != null) {
            this.CacheHeaderIndicator = new Boolean(source.CacheHeaderIndicator);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamObj(map, prefix + "ExactCache.", this.ExactCache);
        this.setParamObj(map, prefix + "SemanticCache.", this.SemanticCache);
        this.setParamSimple(map, prefix + "EnableCacheIsolation", this.EnableCacheIsolation);
        this.setParamSimple(map, prefix + "CacheIsolationDimension", this.CacheIsolationDimension);
        this.setParamSimple(map, prefix + "CacheOnlySuccess", this.CacheOnlySuccess);
        this.setParamSimple(map, prefix + "CacheHeaderIndicator", this.CacheHeaderIndicator);

    }
}

