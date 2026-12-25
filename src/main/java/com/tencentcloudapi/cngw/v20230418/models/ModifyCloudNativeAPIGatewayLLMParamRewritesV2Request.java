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

public class ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request extends AbstractModel {

    /**
    * <p>网关Id</p>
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
    * <p>资源Id</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>参数改写配置</p>
    */
    @SerializedName("Config")
    @Expose
    private AIGWLLMParamRewriteConfigV2 Config;

    /**
     * Get <p>网关Id</p> 
     * @return GatewayId <p>网关Id</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关Id</p>
     * @param GatewayId <p>网关Id</p>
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
     * Get <p>资源Id</p> 
     * @return ResourceId <p>资源Id</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源Id</p>
     * @param ResourceId <p>资源Id</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>参数改写配置</p> 
     * @return Config <p>参数改写配置</p>
     */
    public AIGWLLMParamRewriteConfigV2 getConfig() {
        return this.Config;
    }

    /**
     * Set <p>参数改写配置</p>
     * @param Config <p>参数改写配置</p>
     */
    public void setConfig(AIGWLLMParamRewriteConfigV2 Config) {
        this.Config = Config;
    }

    public ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request(ModifyCloudNativeAPIGatewayLLMParamRewritesV2Request source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.Config != null) {
            this.Config = new AIGWLLMParamRewriteConfigV2(source.Config);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamObj(map, prefix + "Config.", this.Config);

    }
}

