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

public class CloudNativeAPIGatewayLLMModelServiceRoute extends AbstractModel {

    /**
    * <p>生效的路由策略，数组中必须恰好填写一项。顶层支持 Weighted（权重）、ModelName（模型名称）、IntentRoute（意图识别）、LatencyPriority（延迟优先）、TokenLengthRoute（Token 长度）、CacheAwareRoute（缓存感知）和 Auto（智能路由）。TokenLengthRoute 的二级目标支持 ModelService（固定模型服务）、Weighted 和 LatencyPriority。选择 Auto 时须填写 AutoRouteConfig，网关版本须为 3.9.9 或更高并支持智能路由。开启 AUTO 智能压缩时，场景须为文本生成（Chat）。</p>
    */
    @SerializedName("SelectedTypes")
    @Expose
    private String [] SelectedTypes;

    /**
    * <p>权重路由配置，最多10个</p>
    */
    @SerializedName("WeightedConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig;

    /**
    * <p>模型名称路由配置，最多10个</p>
    */
    @SerializedName("ModelNameConfig")
    @Expose
    private CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig;

    /**
    * <p>意图识别</p>
    */
    @SerializedName("IntentRouteConfig")
    @Expose
    private AIGWIntentRoute IntentRouteConfig;

    /**
    * <p>延迟路由</p>
    */
    @SerializedName("LatencyPriorityConfig")
    @Expose
    private AIGWLatencyPriorityConfig LatencyPriorityConfig;

    /**
    * <p>前缀缓存感知路由</p>
    */
    @SerializedName("CacheAwareRouteConfig")
    @Expose
    private AIGWCacheAwareRouteConfig CacheAwareRouteConfig;

    /**
    * <p>token 长度路</p>
    */
    @SerializedName("TokenLengthRouteConfig")
    @Expose
    private AIGWTokenLengthRoute TokenLengthRouteConfig;

    /**
    * <p>路由会话亲和配置</p>
    */
    @SerializedName("RouteSessionAffinityConfig")
    @Expose
    private AIGWRouteSessionAffinityConfig RouteSessionAffinityConfig;

    /**
    * <p>AUTO 智能路由配置。SelectedTypes 为 Auto 时必填。</p>
    */
    @SerializedName("AutoRouteConfig")
    @Expose
    private AIGWAutoRouteConfig AutoRouteConfig;

    /**
    * <p>模型名称匹配是否忽略大小写。开启后按 ModelName 路由时，请求模型名与 MatchModelName 规则比较不区分大小写。仅网关版本 &gt;= 3.9.9 支持，低版本返回该字段为 null。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CaseInsensitive")
    @Expose
    private Boolean CaseInsensitive;

    /**
     * Get <p>生效的路由策略，数组中必须恰好填写一项。顶层支持 Weighted（权重）、ModelName（模型名称）、IntentRoute（意图识别）、LatencyPriority（延迟优先）、TokenLengthRoute（Token 长度）、CacheAwareRoute（缓存感知）和 Auto（智能路由）。TokenLengthRoute 的二级目标支持 ModelService（固定模型服务）、Weighted 和 LatencyPriority。选择 Auto 时须填写 AutoRouteConfig，网关版本须为 3.9.9 或更高并支持智能路由。开启 AUTO 智能压缩时，场景须为文本生成（Chat）。</p> 
     * @return SelectedTypes <p>生效的路由策略，数组中必须恰好填写一项。顶层支持 Weighted（权重）、ModelName（模型名称）、IntentRoute（意图识别）、LatencyPriority（延迟优先）、TokenLengthRoute（Token 长度）、CacheAwareRoute（缓存感知）和 Auto（智能路由）。TokenLengthRoute 的二级目标支持 ModelService（固定模型服务）、Weighted 和 LatencyPriority。选择 Auto 时须填写 AutoRouteConfig，网关版本须为 3.9.9 或更高并支持智能路由。开启 AUTO 智能压缩时，场景须为文本生成（Chat）。</p>
     */
    public String [] getSelectedTypes() {
        return this.SelectedTypes;
    }

    /**
     * Set <p>生效的路由策略，数组中必须恰好填写一项。顶层支持 Weighted（权重）、ModelName（模型名称）、IntentRoute（意图识别）、LatencyPriority（延迟优先）、TokenLengthRoute（Token 长度）、CacheAwareRoute（缓存感知）和 Auto（智能路由）。TokenLengthRoute 的二级目标支持 ModelService（固定模型服务）、Weighted 和 LatencyPriority。选择 Auto 时须填写 AutoRouteConfig，网关版本须为 3.9.9 或更高并支持智能路由。开启 AUTO 智能压缩时，场景须为文本生成（Chat）。</p>
     * @param SelectedTypes <p>生效的路由策略，数组中必须恰好填写一项。顶层支持 Weighted（权重）、ModelName（模型名称）、IntentRoute（意图识别）、LatencyPriority（延迟优先）、TokenLengthRoute（Token 长度）、CacheAwareRoute（缓存感知）和 Auto（智能路由）。TokenLengthRoute 的二级目标支持 ModelService（固定模型服务）、Weighted 和 LatencyPriority。选择 Auto 时须填写 AutoRouteConfig，网关版本须为 3.9.9 或更高并支持智能路由。开启 AUTO 智能压缩时，场景须为文本生成（Chat）。</p>
     */
    public void setSelectedTypes(String [] SelectedTypes) {
        this.SelectedTypes = SelectedTypes;
    }

    /**
     * Get <p>权重路由配置，最多10个</p> 
     * @return WeightedConfig <p>权重路由配置，最多10个</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] getWeightedConfig() {
        return this.WeightedConfig;
    }

    /**
     * Set <p>权重路由配置，最多10个</p>
     * @param WeightedConfig <p>权重路由配置，最多10个</p>
     */
    public void setWeightedConfig(CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy [] WeightedConfig) {
        this.WeightedConfig = WeightedConfig;
    }

    /**
     * Get <p>模型名称路由配置，最多10个</p> 
     * @return ModelNameConfig <p>模型名称路由配置，最多10个</p>
     */
    public CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] getModelNameConfig() {
        return this.ModelNameConfig;
    }

    /**
     * Set <p>模型名称路由配置，最多10个</p>
     * @param ModelNameConfig <p>模型名称路由配置，最多10个</p>
     */
    public void setModelNameConfig(CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy [] ModelNameConfig) {
        this.ModelNameConfig = ModelNameConfig;
    }

    /**
     * Get <p>意图识别</p> 
     * @return IntentRouteConfig <p>意图识别</p>
     */
    public AIGWIntentRoute getIntentRouteConfig() {
        return this.IntentRouteConfig;
    }

    /**
     * Set <p>意图识别</p>
     * @param IntentRouteConfig <p>意图识别</p>
     */
    public void setIntentRouteConfig(AIGWIntentRoute IntentRouteConfig) {
        this.IntentRouteConfig = IntentRouteConfig;
    }

    /**
     * Get <p>延迟路由</p> 
     * @return LatencyPriorityConfig <p>延迟路由</p>
     */
    public AIGWLatencyPriorityConfig getLatencyPriorityConfig() {
        return this.LatencyPriorityConfig;
    }

    /**
     * Set <p>延迟路由</p>
     * @param LatencyPriorityConfig <p>延迟路由</p>
     */
    public void setLatencyPriorityConfig(AIGWLatencyPriorityConfig LatencyPriorityConfig) {
        this.LatencyPriorityConfig = LatencyPriorityConfig;
    }

    /**
     * Get <p>前缀缓存感知路由</p> 
     * @return CacheAwareRouteConfig <p>前缀缓存感知路由</p>
     */
    public AIGWCacheAwareRouteConfig getCacheAwareRouteConfig() {
        return this.CacheAwareRouteConfig;
    }

    /**
     * Set <p>前缀缓存感知路由</p>
     * @param CacheAwareRouteConfig <p>前缀缓存感知路由</p>
     */
    public void setCacheAwareRouteConfig(AIGWCacheAwareRouteConfig CacheAwareRouteConfig) {
        this.CacheAwareRouteConfig = CacheAwareRouteConfig;
    }

    /**
     * Get <p>token 长度路</p> 
     * @return TokenLengthRouteConfig <p>token 长度路</p>
     */
    public AIGWTokenLengthRoute getTokenLengthRouteConfig() {
        return this.TokenLengthRouteConfig;
    }

    /**
     * Set <p>token 长度路</p>
     * @param TokenLengthRouteConfig <p>token 长度路</p>
     */
    public void setTokenLengthRouteConfig(AIGWTokenLengthRoute TokenLengthRouteConfig) {
        this.TokenLengthRouteConfig = TokenLengthRouteConfig;
    }

    /**
     * Get <p>路由会话亲和配置</p> 
     * @return RouteSessionAffinityConfig <p>路由会话亲和配置</p>
     */
    public AIGWRouteSessionAffinityConfig getRouteSessionAffinityConfig() {
        return this.RouteSessionAffinityConfig;
    }

    /**
     * Set <p>路由会话亲和配置</p>
     * @param RouteSessionAffinityConfig <p>路由会话亲和配置</p>
     */
    public void setRouteSessionAffinityConfig(AIGWRouteSessionAffinityConfig RouteSessionAffinityConfig) {
        this.RouteSessionAffinityConfig = RouteSessionAffinityConfig;
    }

    /**
     * Get <p>AUTO 智能路由配置。SelectedTypes 为 Auto 时必填。</p> 
     * @return AutoRouteConfig <p>AUTO 智能路由配置。SelectedTypes 为 Auto 时必填。</p>
     */
    public AIGWAutoRouteConfig getAutoRouteConfig() {
        return this.AutoRouteConfig;
    }

    /**
     * Set <p>AUTO 智能路由配置。SelectedTypes 为 Auto 时必填。</p>
     * @param AutoRouteConfig <p>AUTO 智能路由配置。SelectedTypes 为 Auto 时必填。</p>
     */
    public void setAutoRouteConfig(AIGWAutoRouteConfig AutoRouteConfig) {
        this.AutoRouteConfig = AutoRouteConfig;
    }

    /**
     * Get <p>模型名称匹配是否忽略大小写。开启后按 ModelName 路由时，请求模型名与 MatchModelName 规则比较不区分大小写。仅网关版本 &gt;= 3.9.9 支持，低版本返回该字段为 null。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CaseInsensitive <p>模型名称匹配是否忽略大小写。开启后按 ModelName 路由时，请求模型名与 MatchModelName 规则比较不区分大小写。仅网关版本 &gt;= 3.9.9 支持，低版本返回该字段为 null。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getCaseInsensitive() {
        return this.CaseInsensitive;
    }

    /**
     * Set <p>模型名称匹配是否忽略大小写。开启后按 ModelName 路由时，请求模型名与 MatchModelName 规则比较不区分大小写。仅网关版本 &gt;= 3.9.9 支持，低版本返回该字段为 null。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CaseInsensitive <p>模型名称匹配是否忽略大小写。开启后按 ModelName 路由时，请求模型名与 MatchModelName 规则比较不区分大小写。仅网关版本 &gt;= 3.9.9 支持，低版本返回该字段为 null。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCaseInsensitive(Boolean CaseInsensitive) {
        this.CaseInsensitive = CaseInsensitive;
    }

    public CloudNativeAPIGatewayLLMModelServiceRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudNativeAPIGatewayLLMModelServiceRoute(CloudNativeAPIGatewayLLMModelServiceRoute source) {
        if (source.SelectedTypes != null) {
            this.SelectedTypes = new String[source.SelectedTypes.length];
            for (int i = 0; i < source.SelectedTypes.length; i++) {
                this.SelectedTypes[i] = new String(source.SelectedTypes[i]);
            }
        }
        if (source.WeightedConfig != null) {
            this.WeightedConfig = new CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy[source.WeightedConfig.length];
            for (int i = 0; i < source.WeightedConfig.length; i++) {
                this.WeightedConfig[i] = new CloudNativeAPIGatewayLLMModelServiceRouteWeightedStrategy(source.WeightedConfig[i]);
            }
        }
        if (source.ModelNameConfig != null) {
            this.ModelNameConfig = new CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy[source.ModelNameConfig.length];
            for (int i = 0; i < source.ModelNameConfig.length; i++) {
                this.ModelNameConfig[i] = new CloudNativeAPIGatewayLLMModelServiceRouteModelNameStrategy(source.ModelNameConfig[i]);
            }
        }
        if (source.IntentRouteConfig != null) {
            this.IntentRouteConfig = new AIGWIntentRoute(source.IntentRouteConfig);
        }
        if (source.LatencyPriorityConfig != null) {
            this.LatencyPriorityConfig = new AIGWLatencyPriorityConfig(source.LatencyPriorityConfig);
        }
        if (source.CacheAwareRouteConfig != null) {
            this.CacheAwareRouteConfig = new AIGWCacheAwareRouteConfig(source.CacheAwareRouteConfig);
        }
        if (source.TokenLengthRouteConfig != null) {
            this.TokenLengthRouteConfig = new AIGWTokenLengthRoute(source.TokenLengthRouteConfig);
        }
        if (source.RouteSessionAffinityConfig != null) {
            this.RouteSessionAffinityConfig = new AIGWRouteSessionAffinityConfig(source.RouteSessionAffinityConfig);
        }
        if (source.AutoRouteConfig != null) {
            this.AutoRouteConfig = new AIGWAutoRouteConfig(source.AutoRouteConfig);
        }
        if (source.CaseInsensitive != null) {
            this.CaseInsensitive = new Boolean(source.CaseInsensitive);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "SelectedTypes.", this.SelectedTypes);
        this.setParamArrayObj(map, prefix + "WeightedConfig.", this.WeightedConfig);
        this.setParamArrayObj(map, prefix + "ModelNameConfig.", this.ModelNameConfig);
        this.setParamObj(map, prefix + "IntentRouteConfig.", this.IntentRouteConfig);
        this.setParamObj(map, prefix + "LatencyPriorityConfig.", this.LatencyPriorityConfig);
        this.setParamObj(map, prefix + "CacheAwareRouteConfig.", this.CacheAwareRouteConfig);
        this.setParamObj(map, prefix + "TokenLengthRouteConfig.", this.TokenLengthRouteConfig);
        this.setParamObj(map, prefix + "RouteSessionAffinityConfig.", this.RouteSessionAffinityConfig);
        this.setParamObj(map, prefix + "AutoRouteConfig.", this.AutoRouteConfig);
        this.setParamSimple(map, prefix + "CaseInsensitive", this.CaseInsensitive);

    }
}

