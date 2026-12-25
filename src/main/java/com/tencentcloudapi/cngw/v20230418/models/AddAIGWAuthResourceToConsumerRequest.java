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

public class AddAIGWAuthResourceToConsumerRequest extends AbstractModel {

    /**
    * <p>消费者ID</p>
    */
    @SerializedName("ConsumerId")
    @Expose
    private String ConsumerId;

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>资源ID列表</p>
    */
    @SerializedName("ResourceIds")
    @Expose
    private String [] ResourceIds;

    /**
    * <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPSever： MCP服务</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>模型可用范围，与 ResourceIds 一一对应，长度必须一致</p>
    */
    @SerializedName("ModelScopes")
    @Expose
    private AIGWModelScope [] ModelScopes;

    /**
     * Get <p>消费者ID</p> 
     * @return ConsumerId <p>消费者ID</p>
     */
    public String getConsumerId() {
        return this.ConsumerId;
    }

    /**
     * Set <p>消费者ID</p>
     * @param ConsumerId <p>消费者ID</p>
     */
    public void setConsumerId(String ConsumerId) {
        this.ConsumerId = ConsumerId;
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
     * Get <p>资源ID列表</p> 
     * @return ResourceIds <p>资源ID列表</p>
     */
    public String [] getResourceIds() {
        return this.ResourceIds;
    }

    /**
     * Set <p>资源ID列表</p>
     * @param ResourceIds <p>资源ID列表</p>
     */
    public void setResourceIds(String [] ResourceIds) {
        this.ResourceIds = ResourceIds;
    }

    /**
     * Get <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPSever： MCP服务</li></ul> 
     * @return ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPSever： MCP服务</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPSever： MCP服务</li></ul>
     * @param ResourceType <p>资源类型</p><p>枚举值：</p><ul><li>ModelAPI： 模型API</li><li>MCPSever： MCP服务</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>模型可用范围，与 ResourceIds 一一对应，长度必须一致</p> 
     * @return ModelScopes <p>模型可用范围，与 ResourceIds 一一对应，长度必须一致</p>
     */
    public AIGWModelScope [] getModelScopes() {
        return this.ModelScopes;
    }

    /**
     * Set <p>模型可用范围，与 ResourceIds 一一对应，长度必须一致</p>
     * @param ModelScopes <p>模型可用范围，与 ResourceIds 一一对应，长度必须一致</p>
     */
    public void setModelScopes(AIGWModelScope [] ModelScopes) {
        this.ModelScopes = ModelScopes;
    }

    public AddAIGWAuthResourceToConsumerRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddAIGWAuthResourceToConsumerRequest(AddAIGWAuthResourceToConsumerRequest source) {
        if (source.ConsumerId != null) {
            this.ConsumerId = new String(source.ConsumerId);
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceIds != null) {
            this.ResourceIds = new String[source.ResourceIds.length];
            for (int i = 0; i < source.ResourceIds.length; i++) {
                this.ResourceIds[i] = new String(source.ResourceIds[i]);
            }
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
        this.setParamSimple(map, prefix + "ConsumerId", this.ConsumerId);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamArraySimple(map, prefix + "ResourceIds.", this.ResourceIds);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamArrayObj(map, prefix + "ModelScopes.", this.ModelScopes);

    }
}

