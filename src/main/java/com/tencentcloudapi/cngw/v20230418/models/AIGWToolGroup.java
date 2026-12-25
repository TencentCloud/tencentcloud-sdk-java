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

public class AIGWToolGroup extends AbstractModel {

    /**
    * <p>MCP Tool分组的冲突处理策略</p>
    */
    @SerializedName("ConflictStrategy")
    @Expose
    private String ConflictStrategy;

    /**
    * <p>MCP Tool分组的创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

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
    * <p>MCP Tool分组ID</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>MCP Tool的访问端点</p>
    */
    @SerializedName("MCPEndpoint")
    @Expose
    private String MCPEndpoint;

    /**
    * <p>MCP Tool分组名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>MCP Tool分组的状态</p><p>枚举值：</p><ul><li>Online： 在线</li><li>Offline： 下线</li><li>Error： 健康检查失败</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>MCP Tool分组的工具数量上限</p>
    */
    @SerializedName("ToolCountLimit")
    @Expose
    private Long ToolCountLimit;

    /**
    * <p>MCP Tool分组的修改时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>MCP Tool分组的冲突处理策略</p> 
     * @return ConflictStrategy <p>MCP Tool分组的冲突处理策略</p>
     */
    public String getConflictStrategy() {
        return this.ConflictStrategy;
    }

    /**
     * Set <p>MCP Tool分组的冲突处理策略</p>
     * @param ConflictStrategy <p>MCP Tool分组的冲突处理策略</p>
     */
    public void setConflictStrategy(String ConflictStrategy) {
        this.ConflictStrategy = ConflictStrategy;
    }

    /**
     * Get <p>MCP Tool分组的创建时间</p> 
     * @return CreateTime <p>MCP Tool分组的创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>MCP Tool分组的创建时间</p>
     * @param CreateTime <p>MCP Tool分组的创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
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
     * Get <p>MCP Tool的访问端点</p> 
     * @return MCPEndpoint <p>MCP Tool的访问端点</p>
     */
    public String getMCPEndpoint() {
        return this.MCPEndpoint;
    }

    /**
     * Set <p>MCP Tool的访问端点</p>
     * @param MCPEndpoint <p>MCP Tool的访问端点</p>
     */
    public void setMCPEndpoint(String MCPEndpoint) {
        this.MCPEndpoint = MCPEndpoint;
    }

    /**
     * Get <p>MCP Tool分组名称</p> 
     * @return Name <p>MCP Tool分组名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MCP Tool分组名称</p>
     * @param Name <p>MCP Tool分组名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>MCP Tool分组的状态</p><p>枚举值：</p><ul><li>Online： 在线</li><li>Offline： 下线</li><li>Error： 健康检查失败</li></ul> 
     * @return Status <p>MCP Tool分组的状态</p><p>枚举值：</p><ul><li>Online： 在线</li><li>Offline： 下线</li><li>Error： 健康检查失败</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>MCP Tool分组的状态</p><p>枚举值：</p><ul><li>Online： 在线</li><li>Offline： 下线</li><li>Error： 健康检查失败</li></ul>
     * @param Status <p>MCP Tool分组的状态</p><p>枚举值：</p><ul><li>Online： 在线</li><li>Offline： 下线</li><li>Error： 健康检查失败</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>MCP Tool分组的工具数量上限</p> 
     * @return ToolCountLimit <p>MCP Tool分组的工具数量上限</p>
     */
    public Long getToolCountLimit() {
        return this.ToolCountLimit;
    }

    /**
     * Set <p>MCP Tool分组的工具数量上限</p>
     * @param ToolCountLimit <p>MCP Tool分组的工具数量上限</p>
     */
    public void setToolCountLimit(Long ToolCountLimit) {
        this.ToolCountLimit = ToolCountLimit;
    }

    /**
     * Get <p>MCP Tool分组的修改时间</p> 
     * @return UpdateTime <p>MCP Tool分组的修改时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>MCP Tool分组的修改时间</p>
     * @param UpdateTime <p>MCP Tool分组的修改时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public AIGWToolGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWToolGroup(AIGWToolGroup source) {
        if (source.ConflictStrategy != null) {
            this.ConflictStrategy = new String(source.ConflictStrategy);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.MCPEndpoint != null) {
            this.MCPEndpoint = new String(source.MCPEndpoint);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ToolCountLimit != null) {
            this.ToolCountLimit = new Long(source.ToolCountLimit);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConflictStrategy", this.ConflictStrategy);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "MCPEndpoint", this.MCPEndpoint);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ToolCountLimit", this.ToolCountLimit);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

