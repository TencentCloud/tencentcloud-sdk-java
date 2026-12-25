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

public class CreateCloudNativeAPIGatewayMCPToolGroupRequest extends AbstractModel {

    /**
    * <p>MCP分组的展示名称</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>网关实例ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>MCP 分组名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Tool名称冲突处理策略</p><p>枚举值：</p><ul><li>AutoPrefix： 分组内已有的同名tool时自动增加MCP 名称作为前缀</li><li>Reject： 不允许存在同名的Tool</li></ul>
    */
    @SerializedName("ConflictStrategy")
    @Expose
    private String ConflictStrategy;

    /**
    * <p>MCP分组描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>MCP 分组内的允许的最大工具数量</p><p>取值范围：[1, 100]</p>
    */
    @SerializedName("ToolCountLimit")
    @Expose
    private Long ToolCountLimit;

    /**
     * Get <p>MCP分组的展示名称</p> 
     * @return DisplayName <p>MCP分组的展示名称</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>MCP分组的展示名称</p>
     * @param DisplayName <p>MCP分组的展示名称</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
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
     * Get <p>MCP 分组名称</p> 
     * @return Name <p>MCP 分组名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>MCP 分组名称</p>
     * @param Name <p>MCP 分组名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Tool名称冲突处理策略</p><p>枚举值：</p><ul><li>AutoPrefix： 分组内已有的同名tool时自动增加MCP 名称作为前缀</li><li>Reject： 不允许存在同名的Tool</li></ul> 
     * @return ConflictStrategy <p>Tool名称冲突处理策略</p><p>枚举值：</p><ul><li>AutoPrefix： 分组内已有的同名tool时自动增加MCP 名称作为前缀</li><li>Reject： 不允许存在同名的Tool</li></ul>
     */
    public String getConflictStrategy() {
        return this.ConflictStrategy;
    }

    /**
     * Set <p>Tool名称冲突处理策略</p><p>枚举值：</p><ul><li>AutoPrefix： 分组内已有的同名tool时自动增加MCP 名称作为前缀</li><li>Reject： 不允许存在同名的Tool</li></ul>
     * @param ConflictStrategy <p>Tool名称冲突处理策略</p><p>枚举值：</p><ul><li>AutoPrefix： 分组内已有的同名tool时自动增加MCP 名称作为前缀</li><li>Reject： 不允许存在同名的Tool</li></ul>
     */
    public void setConflictStrategy(String ConflictStrategy) {
        this.ConflictStrategy = ConflictStrategy;
    }

    /**
     * Get <p>MCP分组描述</p> 
     * @return Description <p>MCP分组描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>MCP分组描述</p>
     * @param Description <p>MCP分组描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>MCP 分组内的允许的最大工具数量</p><p>取值范围：[1, 100]</p> 
     * @return ToolCountLimit <p>MCP 分组内的允许的最大工具数量</p><p>取值范围：[1, 100]</p>
     */
    public Long getToolCountLimit() {
        return this.ToolCountLimit;
    }

    /**
     * Set <p>MCP 分组内的允许的最大工具数量</p><p>取值范围：[1, 100]</p>
     * @param ToolCountLimit <p>MCP 分组内的允许的最大工具数量</p><p>取值范围：[1, 100]</p>
     */
    public void setToolCountLimit(Long ToolCountLimit) {
        this.ToolCountLimit = ToolCountLimit;
    }

    public CreateCloudNativeAPIGatewayMCPToolGroupRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayMCPToolGroupRequest(CreateCloudNativeAPIGatewayMCPToolGroupRequest source) {
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ConflictStrategy != null) {
            this.ConflictStrategy = new String(source.ConflictStrategy);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ToolCountLimit != null) {
            this.ToolCountLimit = new Long(source.ToolCountLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ConflictStrategy", this.ConflictStrategy);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ToolCountLimit", this.ToolCountLimit);

    }
}

