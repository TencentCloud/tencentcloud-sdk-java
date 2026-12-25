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

public class ModifyCloudNativeAPIGatewayMCPToolGroupRequest extends AbstractModel {

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MCP Tool分组ID</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>MCP Tool分组的命名冲突处理策略</p>
    */
    @SerializedName("ConflictStrategy")
    @Expose
    private String ConflictStrategy;

    /**
    * <p>MCP Tool分组的描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>MCP Tool分组的展示名称</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>MCP Tool分组内的工具数量上限</p>
    */
    @SerializedName("ToolCountLimit")
    @Expose
    private Long ToolCountLimit;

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
     * Get <p>MCP Tool分组ID</p> 
     * @return GroupId <p>MCP Tool分组ID</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>MCP Tool分组ID</p>
     * @param GroupId <p>MCP Tool分组ID</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>MCP Tool分组的命名冲突处理策略</p> 
     * @return ConflictStrategy <p>MCP Tool分组的命名冲突处理策略</p>
     */
    public String getConflictStrategy() {
        return this.ConflictStrategy;
    }

    /**
     * Set <p>MCP Tool分组的命名冲突处理策略</p>
     * @param ConflictStrategy <p>MCP Tool分组的命名冲突处理策略</p>
     */
    public void setConflictStrategy(String ConflictStrategy) {
        this.ConflictStrategy = ConflictStrategy;
    }

    /**
     * Get <p>MCP Tool分组的描述</p> 
     * @return Description <p>MCP Tool分组的描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>MCP Tool分组的描述</p>
     * @param Description <p>MCP Tool分组的描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>MCP Tool分组的展示名称</p> 
     * @return DisplayName <p>MCP Tool分组的展示名称</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>MCP Tool分组的展示名称</p>
     * @param DisplayName <p>MCP Tool分组的展示名称</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>MCP Tool分组内的工具数量上限</p> 
     * @return ToolCountLimit <p>MCP Tool分组内的工具数量上限</p>
     */
    public Long getToolCountLimit() {
        return this.ToolCountLimit;
    }

    /**
     * Set <p>MCP Tool分组内的工具数量上限</p>
     * @param ToolCountLimit <p>MCP Tool分组内的工具数量上限</p>
     */
    public void setToolCountLimit(Long ToolCountLimit) {
        this.ToolCountLimit = ToolCountLimit;
    }

    public ModifyCloudNativeAPIGatewayMCPToolGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewayMCPToolGroupRequest(ModifyCloudNativeAPIGatewayMCPToolGroupRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.ConflictStrategy != null) {
            this.ConflictStrategy = new String(source.ConflictStrategy);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.ToolCountLimit != null) {
            this.ToolCountLimit = new Long(source.ToolCountLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "ConflictStrategy", this.ConflictStrategy);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "ToolCountLimit", this.ToolCountLimit);

    }
}

