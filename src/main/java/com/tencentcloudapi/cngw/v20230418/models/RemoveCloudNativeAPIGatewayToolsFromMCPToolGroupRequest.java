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

public class RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest extends AbstractModel {

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MCP Tool分组的ID</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>待移除的Tools的ID</p>
    */
    @SerializedName("ToolIdList")
    @Expose
    private String [] ToolIdList;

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
     * Get <p>MCP Tool分组的ID</p> 
     * @return GroupId <p>MCP Tool分组的ID</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>MCP Tool分组的ID</p>
     * @param GroupId <p>MCP Tool分组的ID</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>待移除的Tools的ID</p> 
     * @return ToolIdList <p>待移除的Tools的ID</p>
     */
    public String [] getToolIdList() {
        return this.ToolIdList;
    }

    /**
     * Set <p>待移除的Tools的ID</p>
     * @param ToolIdList <p>待移除的Tools的ID</p>
     */
    public void setToolIdList(String [] ToolIdList) {
        this.ToolIdList = ToolIdList;
    }

    public RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest(RemoveCloudNativeAPIGatewayToolsFromMCPToolGroupRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.ToolIdList != null) {
            this.ToolIdList = new String[source.ToolIdList.length];
            for (int i = 0; i < source.ToolIdList.length; i++) {
                this.ToolIdList[i] = new String(source.ToolIdList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamArraySimple(map, prefix + "ToolIdList.", this.ToolIdList);

    }
}

