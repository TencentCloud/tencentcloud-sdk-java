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

public class AddAIGWConsumerAuthToResourceRequest extends AbstractModel {

    /**
    * <p>消费者ID列表</p>
    */
    @SerializedName("ConsumerIds")
    @Expose
    private String [] ConsumerIds;

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>资源ID</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPServer： MCP服务</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>AI网关模型可用范围</p>
    */
    @SerializedName("ModelScopes")
    @Expose
    private AIGWModelScope [] ModelScopes;

    /**
     * Get <p>消费者ID列表</p> 
     * @return ConsumerIds <p>消费者ID列表</p>
     */
    public String [] getConsumerIds() {
        return this.ConsumerIds;
    }

    /**
     * Set <p>消费者ID列表</p>
     * @param ConsumerIds <p>消费者ID列表</p>
     */
    public void setConsumerIds(String [] ConsumerIds) {
        this.ConsumerIds = ConsumerIds;
    }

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
     * Get <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPServer： MCP服务</li></ul> 
     * @return ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPServer： MCP服务</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPServer： MCP服务</li></ul>
     * @param ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPServer： MCP服务</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>AI网关模型可用范围</p> 
     * @return ModelScopes <p>AI网关模型可用范围</p>
     */
    public AIGWModelScope [] getModelScopes() {
        return this.ModelScopes;
    }

    /**
     * Set <p>AI网关模型可用范围</p>
     * @param ModelScopes <p>AI网关模型可用范围</p>
     */
    public void setModelScopes(AIGWModelScope [] ModelScopes) {
        this.ModelScopes = ModelScopes;
    }

    public AddAIGWConsumerAuthToResourceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddAIGWConsumerAuthToResourceRequest(AddAIGWConsumerAuthToResourceRequest source) {
        if (source.ConsumerIds != null) {
            this.ConsumerIds = new String[source.ConsumerIds.length];
            for (int i = 0; i < source.ConsumerIds.length; i++) {
                this.ConsumerIds[i] = new String(source.ConsumerIds[i]);
            }
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ModelScopes != null) {
            this.ModelScopes = new AIGWModelScope[source.ModelScopes.length];
            for (int i = 0; i < source.ModelScopes.length; i++) {
                this.ModelScopes[i] = new AIGWModelScope(source.ModelScopes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "ConsumerIds.", this.ConsumerIds);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamArrayObj(map, prefix + "ModelScopes.", this.ModelScopes);

    }
}

