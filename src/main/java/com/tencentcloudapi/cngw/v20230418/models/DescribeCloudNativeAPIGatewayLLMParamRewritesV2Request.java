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

public class DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request extends AbstractModel {

    /**
    * <p>网关实例 ID。可通过 DescribeCloudNativeAPIGateways 接口获取。</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>资源类型。取值：</p><ul><li>ModelAPI：模型 API</li><li>ModelService：模型服务</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>资源 ID。模型 API 可通过 DescribeCloudNativeAPIGatewayLLMModelAPIs 接口获取，模型服务可通过 DescribeCloudNativeAPIGatewayLLMModelServices 接口获取。</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
     * Get <p>网关实例 ID。可通过 DescribeCloudNativeAPIGateways 接口获取。</p> 
     * @return GatewayId <p>网关实例 ID。可通过 DescribeCloudNativeAPIGateways 接口获取。</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>网关实例 ID。可通过 DescribeCloudNativeAPIGateways 接口获取。</p>
     * @param GatewayId <p>网关实例 ID。可通过 DescribeCloudNativeAPIGateways 接口获取。</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>资源类型。取值：</p><ul><li>ModelAPI：模型 API</li><li>ModelService：模型服务</li></ul> 
     * @return ResourceType <p>资源类型。取值：</p><ul><li>ModelAPI：模型 API</li><li>ModelService：模型服务</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型。取值：</p><ul><li>ModelAPI：模型 API</li><li>ModelService：模型服务</li></ul>
     * @param ResourceType <p>资源类型。取值：</p><ul><li>ModelAPI：模型 API</li><li>ModelService：模型服务</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>资源 ID。模型 API 可通过 DescribeCloudNativeAPIGatewayLLMModelAPIs 接口获取，模型服务可通过 DescribeCloudNativeAPIGatewayLLMModelServices 接口获取。</p> 
     * @return ResourceId <p>资源 ID。模型 API 可通过 DescribeCloudNativeAPIGatewayLLMModelAPIs 接口获取，模型服务可通过 DescribeCloudNativeAPIGatewayLLMModelServices 接口获取。</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源 ID。模型 API 可通过 DescribeCloudNativeAPIGatewayLLMModelAPIs 接口获取，模型服务可通过 DescribeCloudNativeAPIGatewayLLMModelServices 接口获取。</p>
     * @param ResourceId <p>资源 ID。模型 API 可通过 DescribeCloudNativeAPIGatewayLLMModelAPIs 接口获取，模型服务可通过 DescribeCloudNativeAPIGatewayLLMModelServices 接口获取。</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    public DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request(DescribeCloudNativeAPIGatewayLLMParamRewritesV2Request source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);

    }
}

