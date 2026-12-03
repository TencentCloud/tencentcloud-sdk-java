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

public class AIGWExactCacheConfig extends AbstractModel {

    /**
    * <p>开启精确缓存</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>缓存超时时间</p>
    */
    @SerializedName("TTL")
    @Expose
    private Long TTL;

    /**
    * <p>缓存策略</p>
    */
    @SerializedName("CacheKeyStrategy")
    @Expose
    private String CacheKeyStrategy;

    /**
    * <p>缓存维度</p><p>枚举值：</p><ul><li>OnlyMessage： 仅消息</li><li>MessageWithTool： 消息和工具</li></ul>
    */
    @SerializedName("CacheKeyDimension")
    @Expose
    private String CacheKeyDimension;

    /**
    * <p>最大对话深度</p>
    */
    @SerializedName("MaxChainDepth")
    @Expose
    private Long MaxChainDepth;

    /**
    * <p>redis配置</p>
    */
    @SerializedName("RedisConfig")
    @Expose
    private AIGWRedisConfig RedisConfig;

    /**
     * Get <p>开启精确缓存</p> 
     * @return Enable <p>开启精确缓存</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>开启精确缓存</p>
     * @param Enable <p>开启精确缓存</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>缓存超时时间</p> 
     * @return TTL <p>缓存超时时间</p>
     */
    public Long getTTL() {
        return this.TTL;
    }

    /**
     * Set <p>缓存超时时间</p>
     * @param TTL <p>缓存超时时间</p>
     */
    public void setTTL(Long TTL) {
        this.TTL = TTL;
    }

    /**
     * Get <p>缓存策略</p> 
     * @return CacheKeyStrategy <p>缓存策略</p>
     */
    public String getCacheKeyStrategy() {
        return this.CacheKeyStrategy;
    }

    /**
     * Set <p>缓存策略</p>
     * @param CacheKeyStrategy <p>缓存策略</p>
     */
    public void setCacheKeyStrategy(String CacheKeyStrategy) {
        this.CacheKeyStrategy = CacheKeyStrategy;
    }

    /**
     * Get <p>缓存维度</p><p>枚举值：</p><ul><li>OnlyMessage： 仅消息</li><li>MessageWithTool： 消息和工具</li></ul> 
     * @return CacheKeyDimension <p>缓存维度</p><p>枚举值：</p><ul><li>OnlyMessage： 仅消息</li><li>MessageWithTool： 消息和工具</li></ul>
     */
    public String getCacheKeyDimension() {
        return this.CacheKeyDimension;
    }

    /**
     * Set <p>缓存维度</p><p>枚举值：</p><ul><li>OnlyMessage： 仅消息</li><li>MessageWithTool： 消息和工具</li></ul>
     * @param CacheKeyDimension <p>缓存维度</p><p>枚举值：</p><ul><li>OnlyMessage： 仅消息</li><li>MessageWithTool： 消息和工具</li></ul>
     */
    public void setCacheKeyDimension(String CacheKeyDimension) {
        this.CacheKeyDimension = CacheKeyDimension;
    }

    /**
     * Get <p>最大对话深度</p> 
     * @return MaxChainDepth <p>最大对话深度</p>
     */
    public Long getMaxChainDepth() {
        return this.MaxChainDepth;
    }

    /**
     * Set <p>最大对话深度</p>
     * @param MaxChainDepth <p>最大对话深度</p>
     */
    public void setMaxChainDepth(Long MaxChainDepth) {
        this.MaxChainDepth = MaxChainDepth;
    }

    /**
     * Get <p>redis配置</p> 
     * @return RedisConfig <p>redis配置</p>
     */
    public AIGWRedisConfig getRedisConfig() {
        return this.RedisConfig;
    }

    /**
     * Set <p>redis配置</p>
     * @param RedisConfig <p>redis配置</p>
     */
    public void setRedisConfig(AIGWRedisConfig RedisConfig) {
        this.RedisConfig = RedisConfig;
    }

    public AIGWExactCacheConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWExactCacheConfig(AIGWExactCacheConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.TTL != null) {
            this.TTL = new Long(source.TTL);
        }
        if (source.CacheKeyStrategy != null) {
            this.CacheKeyStrategy = new String(source.CacheKeyStrategy);
        }
        if (source.CacheKeyDimension != null) {
            this.CacheKeyDimension = new String(source.CacheKeyDimension);
        }
        if (source.MaxChainDepth != null) {
            this.MaxChainDepth = new Long(source.MaxChainDepth);
        }
        if (source.RedisConfig != null) {
            this.RedisConfig = new AIGWRedisConfig(source.RedisConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "TTL", this.TTL);
        this.setParamSimple(map, prefix + "CacheKeyStrategy", this.CacheKeyStrategy);
        this.setParamSimple(map, prefix + "CacheKeyDimension", this.CacheKeyDimension);
        this.setParamSimple(map, prefix + "MaxChainDepth", this.MaxChainDepth);
        this.setParamObj(map, prefix + "RedisConfig.", this.RedisConfig);

    }
}

