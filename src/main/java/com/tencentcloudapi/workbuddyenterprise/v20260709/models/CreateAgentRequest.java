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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAgentRequest extends AbstractModel {

    /**
    * <p>Agent 名称</p>
    */
    @SerializedName("AgentName")
    @Expose
    private String AgentName;

    /**
    * <p>Agent 描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>头像 URL</p>
    */
    @SerializedName("AvatarUrl")
    @Expose
    private String AvatarUrl;

    /**
    * <p>模型标识</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>Manifest v2.0 原文（JSON 字符串），作为 default 版本初始内容。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
    */
    @SerializedName("Manifest")
    @Expose
    private String Manifest;

    /**
    * <p>该 Agent 最终绑定的连接器集合（全量覆盖语义）：缺省 = 不绑定连接器；非空 = 物化为 manifest v2 mcp_servers 网关条目。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
    */
    @SerializedName("ConnectorSet")
    @Expose
    private ConnectorRefInput [] ConnectorSet;

    /**
    * <p>绑定的 OneID 企业账号 ID。非空时必须是当前主账号已在企业授权表（t_managed_agent_enterprise_authorization）中授权的租户，否则返回 UnauthorizedOperation.AccountNotAuthorized。绑定后不可修改。TrimSpace 后长度 1~64 字符</p>
    */
    @SerializedName("AccountId")
    @Expose
    private String AccountId;

    /**
    * <p>记忆开关</p>
    */
    @SerializedName("MemoryEnabled")
    @Expose
    private Boolean MemoryEnabled;

    /**
    * <p>能力介绍（Agent 级属性，不跟版本）。结构为有序块数组 {Blocks:[...]}；缺省 / null / Blocks 为空数组 = 未配置，读侧回退 Description。最多 8 块、图片块 ≤6、视频块 ≤1、序列化后 ≤32 KB；图片/视频地址必须是 DescribeUploadCredential（Kind=PUBLIC）返回的 PublicUrl 前缀下的 http(s) 地址，否则返回 InvalidParameter.CapabilityIntro</p>
    */
    @SerializedName("CapabilityIntro")
    @Expose
    private CapabilityIntro CapabilityIntro;

    /**
     * Get <p>Agent 名称</p> 
     * @return AgentName <p>Agent 名称</p>
     */
    public String getAgentName() {
        return this.AgentName;
    }

    /**
     * Set <p>Agent 名称</p>
     * @param AgentName <p>Agent 名称</p>
     */
    public void setAgentName(String AgentName) {
        this.AgentName = AgentName;
    }

    /**
     * Get <p>Agent 描述</p> 
     * @return Description <p>Agent 描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Agent 描述</p>
     * @param Description <p>Agent 描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>头像 URL</p> 
     * @return AvatarUrl <p>头像 URL</p>
     */
    public String getAvatarUrl() {
        return this.AvatarUrl;
    }

    /**
     * Set <p>头像 URL</p>
     * @param AvatarUrl <p>头像 URL</p>
     */
    public void setAvatarUrl(String AvatarUrl) {
        this.AvatarUrl = AvatarUrl;
    }

    /**
     * Get <p>模型标识</p> 
     * @return Model <p>模型标识</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>模型标识</p>
     * @param Model <p>模型标识</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>Manifest v2.0 原文（JSON 字符串），作为 default 版本初始内容。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p> 
     * @return Manifest <p>Manifest v2.0 原文（JSON 字符串），作为 default 版本初始内容。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     */
    public String getManifest() {
        return this.Manifest;
    }

    /**
     * Set <p>Manifest v2.0 原文（JSON 字符串），作为 default 版本初始内容。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     * @param Manifest <p>Manifest v2.0 原文（JSON 字符串），作为 default 版本初始内容。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     */
    public void setManifest(String Manifest) {
        this.Manifest = Manifest;
    }

    /**
     * Get <p>该 Agent 最终绑定的连接器集合（全量覆盖语义）：缺省 = 不绑定连接器；非空 = 物化为 manifest v2 mcp_servers 网关条目。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p> 
     * @return ConnectorSet <p>该 Agent 最终绑定的连接器集合（全量覆盖语义）：缺省 = 不绑定连接器；非空 = 物化为 manifest v2 mcp_servers 网关条目。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     */
    public ConnectorRefInput [] getConnectorSet() {
        return this.ConnectorSet;
    }

    /**
     * Set <p>该 Agent 最终绑定的连接器集合（全量覆盖语义）：缺省 = 不绑定连接器；非空 = 物化为 manifest v2 mcp_servers 网关条目。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     * @param ConnectorSet <p>该 Agent 最终绑定的连接器集合（全量覆盖语义）：缺省 = 不绑定连接器；非空 = 物化为 manifest v2 mcp_servers 网关条目。ConnectorSet 非空时 Manifest 不可为空，否则返回 InvalidParameter</p>
     */
    public void setConnectorSet(ConnectorRefInput [] ConnectorSet) {
        this.ConnectorSet = ConnectorSet;
    }

    /**
     * Get <p>绑定的 OneID 企业账号 ID。非空时必须是当前主账号已在企业授权表（t_managed_agent_enterprise_authorization）中授权的租户，否则返回 UnauthorizedOperation.AccountNotAuthorized。绑定后不可修改。TrimSpace 后长度 1~64 字符</p> 
     * @return AccountId <p>绑定的 OneID 企业账号 ID。非空时必须是当前主账号已在企业授权表（t_managed_agent_enterprise_authorization）中授权的租户，否则返回 UnauthorizedOperation.AccountNotAuthorized。绑定后不可修改。TrimSpace 后长度 1~64 字符</p>
     */
    public String getAccountId() {
        return this.AccountId;
    }

    /**
     * Set <p>绑定的 OneID 企业账号 ID。非空时必须是当前主账号已在企业授权表（t_managed_agent_enterprise_authorization）中授权的租户，否则返回 UnauthorizedOperation.AccountNotAuthorized。绑定后不可修改。TrimSpace 后长度 1~64 字符</p>
     * @param AccountId <p>绑定的 OneID 企业账号 ID。非空时必须是当前主账号已在企业授权表（t_managed_agent_enterprise_authorization）中授权的租户，否则返回 UnauthorizedOperation.AccountNotAuthorized。绑定后不可修改。TrimSpace 后长度 1~64 字符</p>
     */
    public void setAccountId(String AccountId) {
        this.AccountId = AccountId;
    }

    /**
     * Get <p>记忆开关</p> 
     * @return MemoryEnabled <p>记忆开关</p>
     */
    public Boolean getMemoryEnabled() {
        return this.MemoryEnabled;
    }

    /**
     * Set <p>记忆开关</p>
     * @param MemoryEnabled <p>记忆开关</p>
     */
    public void setMemoryEnabled(Boolean MemoryEnabled) {
        this.MemoryEnabled = MemoryEnabled;
    }

    /**
     * Get <p>能力介绍（Agent 级属性，不跟版本）。结构为有序块数组 {Blocks:[...]}；缺省 / null / Blocks 为空数组 = 未配置，读侧回退 Description。最多 8 块、图片块 ≤6、视频块 ≤1、序列化后 ≤32 KB；图片/视频地址必须是 DescribeUploadCredential（Kind=PUBLIC）返回的 PublicUrl 前缀下的 http(s) 地址，否则返回 InvalidParameter.CapabilityIntro</p> 
     * @return CapabilityIntro <p>能力介绍（Agent 级属性，不跟版本）。结构为有序块数组 {Blocks:[...]}；缺省 / null / Blocks 为空数组 = 未配置，读侧回退 Description。最多 8 块、图片块 ≤6、视频块 ≤1、序列化后 ≤32 KB；图片/视频地址必须是 DescribeUploadCredential（Kind=PUBLIC）返回的 PublicUrl 前缀下的 http(s) 地址，否则返回 InvalidParameter.CapabilityIntro</p>
     */
    public CapabilityIntro getCapabilityIntro() {
        return this.CapabilityIntro;
    }

    /**
     * Set <p>能力介绍（Agent 级属性，不跟版本）。结构为有序块数组 {Blocks:[...]}；缺省 / null / Blocks 为空数组 = 未配置，读侧回退 Description。最多 8 块、图片块 ≤6、视频块 ≤1、序列化后 ≤32 KB；图片/视频地址必须是 DescribeUploadCredential（Kind=PUBLIC）返回的 PublicUrl 前缀下的 http(s) 地址，否则返回 InvalidParameter.CapabilityIntro</p>
     * @param CapabilityIntro <p>能力介绍（Agent 级属性，不跟版本）。结构为有序块数组 {Blocks:[...]}；缺省 / null / Blocks 为空数组 = 未配置，读侧回退 Description。最多 8 块、图片块 ≤6、视频块 ≤1、序列化后 ≤32 KB；图片/视频地址必须是 DescribeUploadCredential（Kind=PUBLIC）返回的 PublicUrl 前缀下的 http(s) 地址，否则返回 InvalidParameter.CapabilityIntro</p>
     */
    public void setCapabilityIntro(CapabilityIntro CapabilityIntro) {
        this.CapabilityIntro = CapabilityIntro;
    }

    public CreateAgentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentRequest(CreateAgentRequest source) {
        if (source.AgentName != null) {
            this.AgentName = new String(source.AgentName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.AvatarUrl != null) {
            this.AvatarUrl = new String(source.AvatarUrl);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Manifest != null) {
            this.Manifest = new String(source.Manifest);
        }
        if (source.ConnectorSet != null) {
            this.ConnectorSet = new ConnectorRefInput[source.ConnectorSet.length];
            for (int i = 0; i < source.ConnectorSet.length; i++) {
                this.ConnectorSet[i] = new ConnectorRefInput(source.ConnectorSet[i]);
            }
        }
        if (source.AccountId != null) {
            this.AccountId = new String(source.AccountId);
        }
        if (source.MemoryEnabled != null) {
            this.MemoryEnabled = new Boolean(source.MemoryEnabled);
        }
        if (source.CapabilityIntro != null) {
            this.CapabilityIntro = new CapabilityIntro(source.CapabilityIntro);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentName", this.AgentName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "AvatarUrl", this.AvatarUrl);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "Manifest", this.Manifest);
        this.setParamArrayObj(map, prefix + "ConnectorSet.", this.ConnectorSet);
        this.setParamSimple(map, prefix + "AccountId", this.AccountId);
        this.setParamSimple(map, prefix + "MemoryEnabled", this.MemoryEnabled);
        this.setParamObj(map, prefix + "CapabilityIntro.", this.CapabilityIntro);

    }
}

