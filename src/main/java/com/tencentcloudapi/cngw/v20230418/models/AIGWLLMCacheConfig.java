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

public class AIGWLLMCacheConfig extends AbstractModel {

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
    * <p>资源名称</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>是否启用</p>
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
    * <p>开启缓存隔离</p>
    */
    @SerializedName("EnableCacheIsolation")
    @Expose
    private Boolean EnableCacheIsolation;

    /**
    * <p>缓存隔离维度</p>
    */
    @SerializedName("CacheIsolationDimension")
    @Expose
    private String CacheIsolationDimension;

    /**
    * <p>仅缓存成功请求</p>
    */
    @SerializedName("CacheOnlySuccess")
    @Expose
    private Boolean CacheOnlySuccess;

    /**
    * <p>缓存header标识</p>
    */
    @SerializedName("CacheHeaderIndicator")
    @Expose
    private Boolean CacheHeaderIndicator;

    /**
    * <p>缓存类型列表</p>
    */
    @SerializedName("CacheTypes")
    @Expose
    private String [] CacheTypes;

    /**
    * <p>创建时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>修改时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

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
     * Get <p>资源名称</p> 
     * @return ResourceName <p>资源名称</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>资源名称</p>
     * @param ResourceName <p>资源名称</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>是否启用</p> 
     * @return Enable <p>是否启用</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>是否启用</p>
     * @param Enable <p>是否启用</p>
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
     * Get <p>开启缓存隔离</p> 
     * @return EnableCacheIsolation <p>开启缓存隔离</p>
     */
    public Boolean getEnableCacheIsolation() {
        return this.EnableCacheIsolation;
    }

    /**
     * Set <p>开启缓存隔离</p>
     * @param EnableCacheIsolation <p>开启缓存隔离</p>
     */
    public void setEnableCacheIsolation(Boolean EnableCacheIsolation) {
        this.EnableCacheIsolation = EnableCacheIsolation;
    }

    /**
     * Get <p>缓存隔离维度</p> 
     * @return CacheIsolationDimension <p>缓存隔离维度</p>
     */
    public String getCacheIsolationDimension() {
        return this.CacheIsolationDimension;
    }

    /**
     * Set <p>缓存隔离维度</p>
     * @param CacheIsolationDimension <p>缓存隔离维度</p>
     */
    public void setCacheIsolationDimension(String CacheIsolationDimension) {
        this.CacheIsolationDimension = CacheIsolationDimension;
    }

    /**
     * Get <p>仅缓存成功请求</p> 
     * @return CacheOnlySuccess <p>仅缓存成功请求</p>
     */
    public Boolean getCacheOnlySuccess() {
        return this.CacheOnlySuccess;
    }

    /**
     * Set <p>仅缓存成功请求</p>
     * @param CacheOnlySuccess <p>仅缓存成功请求</p>
     */
    public void setCacheOnlySuccess(Boolean CacheOnlySuccess) {
        this.CacheOnlySuccess = CacheOnlySuccess;
    }

    /**
     * Get <p>缓存header标识</p> 
     * @return CacheHeaderIndicator <p>缓存header标识</p>
     */
    public Boolean getCacheHeaderIndicator() {
        return this.CacheHeaderIndicator;
    }

    /**
     * Set <p>缓存header标识</p>
     * @param CacheHeaderIndicator <p>缓存header标识</p>
     */
    public void setCacheHeaderIndicator(Boolean CacheHeaderIndicator) {
        this.CacheHeaderIndicator = CacheHeaderIndicator;
    }

    /**
     * Get <p>缓存类型列表</p> 
     * @return CacheTypes <p>缓存类型列表</p>
     */
    public String [] getCacheTypes() {
        return this.CacheTypes;
    }

    /**
     * Set <p>缓存类型列表</p>
     * @param CacheTypes <p>缓存类型列表</p>
     */
    public void setCacheTypes(String [] CacheTypes) {
        this.CacheTypes = CacheTypes;
    }

    /**
     * Get <p>创建时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p> 
     * @return CreateTime <p>创建时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     * @param CreateTime <p>创建时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>修改时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p> 
     * @return ModifyTime <p>修改时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>修改时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     * @param ModifyTime <p>修改时间</p><p>参数格式：yyyy-MM-dd HH-mm-ss</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    public AIGWLLMCacheConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMCacheConfig(AIGWLLMCacheConfig source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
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
        if (source.CacheTypes != null) {
            this.CacheTypes = new String[source.CacheTypes.length];
            for (int i = 0; i < source.CacheTypes.length; i++) {
                this.CacheTypes[i] = new String(source.CacheTypes[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamObj(map, prefix + "ExactCache.", this.ExactCache);
        this.setParamObj(map, prefix + "SemanticCache.", this.SemanticCache);
        this.setParamSimple(map, prefix + "EnableCacheIsolation", this.EnableCacheIsolation);
        this.setParamSimple(map, prefix + "CacheIsolationDimension", this.CacheIsolationDimension);
        this.setParamSimple(map, prefix + "CacheOnlySuccess", this.CacheOnlySuccess);
        this.setParamSimple(map, prefix + "CacheHeaderIndicator", this.CacheHeaderIndicator);
        this.setParamArraySimple(map, prefix + "CacheTypes.", this.CacheTypes);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);

    }
}

