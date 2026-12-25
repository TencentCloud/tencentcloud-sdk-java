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

public class AIGWGroupToolItem extends AbstractModel {

    /**
    * <p>MCP Tool所属的MCP Server的ID</p>
    */
    @SerializedName("ServerId")
    @Expose
    private String ServerId;

    /**
    * <p>MCP Tool的ID</p>
    */
    @SerializedName("ToolId")
    @Expose
    private String ToolId;

    /**
    * <p>MCP Tool在分组内的名称</p>
    */
    @SerializedName("AliasName")
    @Expose
    private String AliasName;

    /**
    * <p>MCP Tool在分组里的添加时间</p><p>参数格式：YYYY-MM-DD HH:mm:ss</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>MCP Tool的描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>MCP Tool所属的MCP Server的名称</p>
    */
    @SerializedName("ServerName")
    @Expose
    private String ServerName;

    /**
    * <p>MCP Tool的状态</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>MCP Tool的名称</p>
    */
    @SerializedName("ToolName")
    @Expose
    private String ToolName;

    /**
     * Get <p>MCP Tool所属的MCP Server的ID</p> 
     * @return ServerId <p>MCP Tool所属的MCP Server的ID</p>
     */
    public String getServerId() {
        return this.ServerId;
    }

    /**
     * Set <p>MCP Tool所属的MCP Server的ID</p>
     * @param ServerId <p>MCP Tool所属的MCP Server的ID</p>
     */
    public void setServerId(String ServerId) {
        this.ServerId = ServerId;
    }

    /**
     * Get <p>MCP Tool的ID</p> 
     * @return ToolId <p>MCP Tool的ID</p>
     */
    public String getToolId() {
        return this.ToolId;
    }

    /**
     * Set <p>MCP Tool的ID</p>
     * @param ToolId <p>MCP Tool的ID</p>
     */
    public void setToolId(String ToolId) {
        this.ToolId = ToolId;
    }

    /**
     * Get <p>MCP Tool在分组内的名称</p> 
     * @return AliasName <p>MCP Tool在分组内的名称</p>
     */
    public String getAliasName() {
        return this.AliasName;
    }

    /**
     * Set <p>MCP Tool在分组内的名称</p>
     * @param AliasName <p>MCP Tool在分组内的名称</p>
     */
    public void setAliasName(String AliasName) {
        this.AliasName = AliasName;
    }

    /**
     * Get <p>MCP Tool在分组里的添加时间</p><p>参数格式：YYYY-MM-DD HH:mm:ss</p> 
     * @return CreateTime <p>MCP Tool在分组里的添加时间</p><p>参数格式：YYYY-MM-DD HH:mm:ss</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>MCP Tool在分组里的添加时间</p><p>参数格式：YYYY-MM-DD HH:mm:ss</p>
     * @param CreateTime <p>MCP Tool在分组里的添加时间</p><p>参数格式：YYYY-MM-DD HH:mm:ss</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>MCP Tool的描述</p> 
     * @return Description <p>MCP Tool的描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>MCP Tool的描述</p>
     * @param Description <p>MCP Tool的描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>MCP Tool所属的MCP Server的名称</p> 
     * @return ServerName <p>MCP Tool所属的MCP Server的名称</p>
     */
    public String getServerName() {
        return this.ServerName;
    }

    /**
     * Set <p>MCP Tool所属的MCP Server的名称</p>
     * @param ServerName <p>MCP Tool所属的MCP Server的名称</p>
     */
    public void setServerName(String ServerName) {
        this.ServerName = ServerName;
    }

    /**
     * Get <p>MCP Tool的状态</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul> 
     * @return Status <p>MCP Tool的状态</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>MCP Tool的状态</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     * @param Status <p>MCP Tool的状态</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>MCP Tool的名称</p> 
     * @return ToolName <p>MCP Tool的名称</p>
     */
    public String getToolName() {
        return this.ToolName;
    }

    /**
     * Set <p>MCP Tool的名称</p>
     * @param ToolName <p>MCP Tool的名称</p>
     */
    public void setToolName(String ToolName) {
        this.ToolName = ToolName;
    }

    public AIGWGroupToolItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWGroupToolItem(AIGWGroupToolItem source) {
        if (source.ServerId != null) {
            this.ServerId = new String(source.ServerId);
        }
        if (source.ToolId != null) {
            this.ToolId = new String(source.ToolId);
        }
        if (source.AliasName != null) {
            this.AliasName = new String(source.AliasName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ServerName != null) {
            this.ServerName = new String(source.ServerName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ToolName != null) {
            this.ToolName = new String(source.ToolName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServerId", this.ServerId);
        this.setParamSimple(map, prefix + "ToolId", this.ToolId);
        this.setParamSimple(map, prefix + "AliasName", this.AliasName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ServerName", this.ServerName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ToolName", this.ToolName);

    }
}

