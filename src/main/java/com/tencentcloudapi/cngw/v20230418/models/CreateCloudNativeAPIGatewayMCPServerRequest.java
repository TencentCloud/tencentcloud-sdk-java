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

public class CreateCloudNativeAPIGatewayMCPServerRequest extends AbstractModel {

    /**
    * <p>实例 ID</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>名字</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>展示名字</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>MCP服务类型</p><p>枚举值：</p><ul><li>MCP： MCP</li><li>Rest2MCP： Rest2MCP</li><li>Database： Database</li></ul>
    */
    @SerializedName("ServerType")
    @Expose
    private String ServerType;

    /**
    * <p>传输协议：StreamableHttp或SSE</p><p>枚举值：</p><ul><li>StreamableHttp： Streamable HTTP</li><li>SSE： Server-Sent Events</li></ul>
    */
    @SerializedName("Transport")
    @Expose
    private String Transport;

    /**
    * <p>后端类型</p><p>枚举值：</p><ul><li>MCPRegistry： mcp 注册中心</li><li>Registry： 普通注册中心</li><li>HostIP： 域名或ip</li><li>VirtualMCPServer： 虚拟MCPServer</li><li>DNS： 私有域名</li><li>Kubernetes： Kubernetes服务</li><li>Database： 数据库</li></ul>
    */
    @SerializedName("UpstreamType")
    @Expose
    private String UpstreamType;

    /**
    * <p>注册中心来源信息</p>
    */
    @SerializedName("UpstreamInfo")
    @Expose
    private AIGWMCPUpstreamInfo UpstreamInfo;

    /**
    * <p>会话配置</p>
    */
    @SerializedName("SessionConfig")
    @Expose
    private AIGWMCPSessionConfig SessionConfig;

    /**
    * <p>超时时间，单位ms，最大60000</p>
    */
    @SerializedName("Timeout")
    @Expose
    private Long Timeout;

    /**
    * <p>重试次数，最大3次</p>
    */
    @SerializedName("RetryCount")
    @Expose
    private Long RetryCount;

    /**
    * <p>描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>是否启用健康检查</p>
    */
    @SerializedName("EnableHealthCheck")
    @Expose
    private Boolean EnableHealthCheck;

    /**
    * <p>健康检查配置</p>
    */
    @SerializedName("HealthCheck")
    @Expose
    private AIGWHealthCheckSetting HealthCheck;

    /**
    * <p>是否开启保留原Host功能</p>
    */
    @SerializedName("PreserveHost")
    @Expose
    private Boolean PreserveHost;

    /**
    * <p>日志采集配置</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private AIGWLogConfig LogConfig;

    /**
    * <p>服务级参数改写规则</p>
    */
    @SerializedName("ParamRewriteConfig")
    @Expose
    private AIGWMCPServerParamRewriteConfig ParamRewriteConfig;

    /**
    * <p>Rest2MCP类型服务的响应格式</p><p>枚举值：</p><ul><li>text/event-stream： 流式传输</li><li>application/json： json格式</li></ul>
    */
    @SerializedName("ResponseContentType")
    @Expose
    private String ResponseContentType;

    /**
    * <p>数据库映射配置</p>
    */
    @SerializedName("MappingConfig")
    @Expose
    private AIGWDBMappingConfig MappingConfig;

    /**
     * Get <p>实例 ID</p> 
     * @return GatewayId <p>实例 ID</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>实例 ID</p>
     * @param GatewayId <p>实例 ID</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>名字</p> 
     * @return Name <p>名字</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名字</p>
     * @param Name <p>名字</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>展示名字</p> 
     * @return DisplayName <p>展示名字</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>展示名字</p>
     * @param DisplayName <p>展示名字</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>MCP服务类型</p><p>枚举值：</p><ul><li>MCP： MCP</li><li>Rest2MCP： Rest2MCP</li><li>Database： Database</li></ul> 
     * @return ServerType <p>MCP服务类型</p><p>枚举值：</p><ul><li>MCP： MCP</li><li>Rest2MCP： Rest2MCP</li><li>Database： Database</li></ul>
     */
    public String getServerType() {
        return this.ServerType;
    }

    /**
     * Set <p>MCP服务类型</p><p>枚举值：</p><ul><li>MCP： MCP</li><li>Rest2MCP： Rest2MCP</li><li>Database： Database</li></ul>
     * @param ServerType <p>MCP服务类型</p><p>枚举值：</p><ul><li>MCP： MCP</li><li>Rest2MCP： Rest2MCP</li><li>Database： Database</li></ul>
     */
    public void setServerType(String ServerType) {
        this.ServerType = ServerType;
    }

    /**
     * Get <p>传输协议：StreamableHttp或SSE</p><p>枚举值：</p><ul><li>StreamableHttp： Streamable HTTP</li><li>SSE： Server-Sent Events</li></ul> 
     * @return Transport <p>传输协议：StreamableHttp或SSE</p><p>枚举值：</p><ul><li>StreamableHttp： Streamable HTTP</li><li>SSE： Server-Sent Events</li></ul>
     */
    public String getTransport() {
        return this.Transport;
    }

    /**
     * Set <p>传输协议：StreamableHttp或SSE</p><p>枚举值：</p><ul><li>StreamableHttp： Streamable HTTP</li><li>SSE： Server-Sent Events</li></ul>
     * @param Transport <p>传输协议：StreamableHttp或SSE</p><p>枚举值：</p><ul><li>StreamableHttp： Streamable HTTP</li><li>SSE： Server-Sent Events</li></ul>
     */
    public void setTransport(String Transport) {
        this.Transport = Transport;
    }

    /**
     * Get <p>后端类型</p><p>枚举值：</p><ul><li>MCPRegistry： mcp 注册中心</li><li>Registry： 普通注册中心</li><li>HostIP： 域名或ip</li><li>VirtualMCPServer： 虚拟MCPServer</li><li>DNS： 私有域名</li><li>Kubernetes： Kubernetes服务</li><li>Database： 数据库</li></ul> 
     * @return UpstreamType <p>后端类型</p><p>枚举值：</p><ul><li>MCPRegistry： mcp 注册中心</li><li>Registry： 普通注册中心</li><li>HostIP： 域名或ip</li><li>VirtualMCPServer： 虚拟MCPServer</li><li>DNS： 私有域名</li><li>Kubernetes： Kubernetes服务</li><li>Database： 数据库</li></ul>
     */
    public String getUpstreamType() {
        return this.UpstreamType;
    }

    /**
     * Set <p>后端类型</p><p>枚举值：</p><ul><li>MCPRegistry： mcp 注册中心</li><li>Registry： 普通注册中心</li><li>HostIP： 域名或ip</li><li>VirtualMCPServer： 虚拟MCPServer</li><li>DNS： 私有域名</li><li>Kubernetes： Kubernetes服务</li><li>Database： 数据库</li></ul>
     * @param UpstreamType <p>后端类型</p><p>枚举值：</p><ul><li>MCPRegistry： mcp 注册中心</li><li>Registry： 普通注册中心</li><li>HostIP： 域名或ip</li><li>VirtualMCPServer： 虚拟MCPServer</li><li>DNS： 私有域名</li><li>Kubernetes： Kubernetes服务</li><li>Database： 数据库</li></ul>
     */
    public void setUpstreamType(String UpstreamType) {
        this.UpstreamType = UpstreamType;
    }

    /**
     * Get <p>注册中心来源信息</p> 
     * @return UpstreamInfo <p>注册中心来源信息</p>
     */
    public AIGWMCPUpstreamInfo getUpstreamInfo() {
        return this.UpstreamInfo;
    }

    /**
     * Set <p>注册中心来源信息</p>
     * @param UpstreamInfo <p>注册中心来源信息</p>
     */
    public void setUpstreamInfo(AIGWMCPUpstreamInfo UpstreamInfo) {
        this.UpstreamInfo = UpstreamInfo;
    }

    /**
     * Get <p>会话配置</p> 
     * @return SessionConfig <p>会话配置</p>
     */
    public AIGWMCPSessionConfig getSessionConfig() {
        return this.SessionConfig;
    }

    /**
     * Set <p>会话配置</p>
     * @param SessionConfig <p>会话配置</p>
     */
    public void setSessionConfig(AIGWMCPSessionConfig SessionConfig) {
        this.SessionConfig = SessionConfig;
    }

    /**
     * Get <p>超时时间，单位ms，最大60000</p> 
     * @return Timeout <p>超时时间，单位ms，最大60000</p>
     */
    public Long getTimeout() {
        return this.Timeout;
    }

    /**
     * Set <p>超时时间，单位ms，最大60000</p>
     * @param Timeout <p>超时时间，单位ms，最大60000</p>
     */
    public void setTimeout(Long Timeout) {
        this.Timeout = Timeout;
    }

    /**
     * Get <p>重试次数，最大3次</p> 
     * @return RetryCount <p>重试次数，最大3次</p>
     */
    public Long getRetryCount() {
        return this.RetryCount;
    }

    /**
     * Set <p>重试次数，最大3次</p>
     * @param RetryCount <p>重试次数，最大3次</p>
     */
    public void setRetryCount(Long RetryCount) {
        this.RetryCount = RetryCount;
    }

    /**
     * Get <p>描述</p> 
     * @return Description <p>描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述</p>
     * @param Description <p>描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>是否启用健康检查</p> 
     * @return EnableHealthCheck <p>是否启用健康检查</p>
     */
    public Boolean getEnableHealthCheck() {
        return this.EnableHealthCheck;
    }

    /**
     * Set <p>是否启用健康检查</p>
     * @param EnableHealthCheck <p>是否启用健康检查</p>
     */
    public void setEnableHealthCheck(Boolean EnableHealthCheck) {
        this.EnableHealthCheck = EnableHealthCheck;
    }

    /**
     * Get <p>健康检查配置</p> 
     * @return HealthCheck <p>健康检查配置</p>
     */
    public AIGWHealthCheckSetting getHealthCheck() {
        return this.HealthCheck;
    }

    /**
     * Set <p>健康检查配置</p>
     * @param HealthCheck <p>健康检查配置</p>
     */
    public void setHealthCheck(AIGWHealthCheckSetting HealthCheck) {
        this.HealthCheck = HealthCheck;
    }

    /**
     * Get <p>是否开启保留原Host功能</p> 
     * @return PreserveHost <p>是否开启保留原Host功能</p>
     */
    public Boolean getPreserveHost() {
        return this.PreserveHost;
    }

    /**
     * Set <p>是否开启保留原Host功能</p>
     * @param PreserveHost <p>是否开启保留原Host功能</p>
     */
    public void setPreserveHost(Boolean PreserveHost) {
        this.PreserveHost = PreserveHost;
    }

    /**
     * Get <p>日志采集配置</p> 
     * @return LogConfig <p>日志采集配置</p>
     */
    public AIGWLogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>日志采集配置</p>
     * @param LogConfig <p>日志采集配置</p>
     */
    public void setLogConfig(AIGWLogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>服务级参数改写规则</p> 
     * @return ParamRewriteConfig <p>服务级参数改写规则</p>
     */
    public AIGWMCPServerParamRewriteConfig getParamRewriteConfig() {
        return this.ParamRewriteConfig;
    }

    /**
     * Set <p>服务级参数改写规则</p>
     * @param ParamRewriteConfig <p>服务级参数改写规则</p>
     */
    public void setParamRewriteConfig(AIGWMCPServerParamRewriteConfig ParamRewriteConfig) {
        this.ParamRewriteConfig = ParamRewriteConfig;
    }

    /**
     * Get <p>Rest2MCP类型服务的响应格式</p><p>枚举值：</p><ul><li>text/event-stream： 流式传输</li><li>application/json： json格式</li></ul> 
     * @return ResponseContentType <p>Rest2MCP类型服务的响应格式</p><p>枚举值：</p><ul><li>text/event-stream： 流式传输</li><li>application/json： json格式</li></ul>
     */
    public String getResponseContentType() {
        return this.ResponseContentType;
    }

    /**
     * Set <p>Rest2MCP类型服务的响应格式</p><p>枚举值：</p><ul><li>text/event-stream： 流式传输</li><li>application/json： json格式</li></ul>
     * @param ResponseContentType <p>Rest2MCP类型服务的响应格式</p><p>枚举值：</p><ul><li>text/event-stream： 流式传输</li><li>application/json： json格式</li></ul>
     */
    public void setResponseContentType(String ResponseContentType) {
        this.ResponseContentType = ResponseContentType;
    }

    /**
     * Get <p>数据库映射配置</p> 
     * @return MappingConfig <p>数据库映射配置</p>
     */
    public AIGWDBMappingConfig getMappingConfig() {
        return this.MappingConfig;
    }

    /**
     * Set <p>数据库映射配置</p>
     * @param MappingConfig <p>数据库映射配置</p>
     */
    public void setMappingConfig(AIGWDBMappingConfig MappingConfig) {
        this.MappingConfig = MappingConfig;
    }

    public CreateCloudNativeAPIGatewayMCPServerRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCloudNativeAPIGatewayMCPServerRequest(CreateCloudNativeAPIGatewayMCPServerRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.ServerType != null) {
            this.ServerType = new String(source.ServerType);
        }
        if (source.Transport != null) {
            this.Transport = new String(source.Transport);
        }
        if (source.UpstreamType != null) {
            this.UpstreamType = new String(source.UpstreamType);
        }
        if (source.UpstreamInfo != null) {
            this.UpstreamInfo = new AIGWMCPUpstreamInfo(source.UpstreamInfo);
        }
        if (source.SessionConfig != null) {
            this.SessionConfig = new AIGWMCPSessionConfig(source.SessionConfig);
        }
        if (source.Timeout != null) {
            this.Timeout = new Long(source.Timeout);
        }
        if (source.RetryCount != null) {
            this.RetryCount = new Long(source.RetryCount);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.EnableHealthCheck != null) {
            this.EnableHealthCheck = new Boolean(source.EnableHealthCheck);
        }
        if (source.HealthCheck != null) {
            this.HealthCheck = new AIGWHealthCheckSetting(source.HealthCheck);
        }
        if (source.PreserveHost != null) {
            this.PreserveHost = new Boolean(source.PreserveHost);
        }
        if (source.LogConfig != null) {
            this.LogConfig = new AIGWLogConfig(source.LogConfig);
        }
        if (source.ParamRewriteConfig != null) {
            this.ParamRewriteConfig = new AIGWMCPServerParamRewriteConfig(source.ParamRewriteConfig);
        }
        if (source.ResponseContentType != null) {
            this.ResponseContentType = new String(source.ResponseContentType);
        }
        if (source.MappingConfig != null) {
            this.MappingConfig = new AIGWDBMappingConfig(source.MappingConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "ServerType", this.ServerType);
        this.setParamSimple(map, prefix + "Transport", this.Transport);
        this.setParamSimple(map, prefix + "UpstreamType", this.UpstreamType);
        this.setParamObj(map, prefix + "UpstreamInfo.", this.UpstreamInfo);
        this.setParamObj(map, prefix + "SessionConfig.", this.SessionConfig);
        this.setParamSimple(map, prefix + "Timeout", this.Timeout);
        this.setParamSimple(map, prefix + "RetryCount", this.RetryCount);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "EnableHealthCheck", this.EnableHealthCheck);
        this.setParamObj(map, prefix + "HealthCheck.", this.HealthCheck);
        this.setParamSimple(map, prefix + "PreserveHost", this.PreserveHost);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamObj(map, prefix + "ParamRewriteConfig.", this.ParamRewriteConfig);
        this.setParamSimple(map, prefix + "ResponseContentType", this.ResponseContentType);
        this.setParamObj(map, prefix + "MappingConfig.", this.MappingConfig);

    }
}

