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

public class SessionConfigMCP extends AbstractModel {

    /**
    * 连接器 id（简写形态必填，与 mcpJson 互斥）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ConnectorId")
    @Expose
    private String ConnectorId;

    /**
    * 条目名（自定义形态必填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 自定义 MCP 配置原文（对象形态，≤64KB，{"mcpServers":{...}}）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("McpJson")
    @Expose
    private SessionConfigMCPJson McpJson;

    /**
     * Get 连接器 id（简写形态必填，与 mcpJson 互斥）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ConnectorId 连接器 id（简写形态必填，与 mcpJson 互斥）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getConnectorId() {
        return this.ConnectorId;
    }

    /**
     * Set 连接器 id（简写形态必填，与 mcpJson 互斥）
注意：此字段可能返回 null，表示取不到有效值。
     * @param ConnectorId 连接器 id（简写形态必填，与 mcpJson 互斥）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setConnectorId(String ConnectorId) {
        this.ConnectorId = ConnectorId;
    }

    /**
     * Get 条目名（自定义形态必填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 条目名（自定义形态必填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 条目名（自定义形态必填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 条目名（自定义形态必填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 自定义 MCP 配置原文（对象形态，≤64KB，{"mcpServers":{...}}）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return McpJson 自定义 MCP 配置原文（对象形态，≤64KB，{"mcpServers":{...}}）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigMCPJson getMcpJson() {
        return this.McpJson;
    }

    /**
     * Set 自定义 MCP 配置原文（对象形态，≤64KB，{"mcpServers":{...}}）
注意：此字段可能返回 null，表示取不到有效值。
     * @param McpJson 自定义 MCP 配置原文（对象形态，≤64KB，{"mcpServers":{...}}）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMcpJson(SessionConfigMCPJson McpJson) {
        this.McpJson = McpJson;
    }

    public SessionConfigMCP() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfigMCP(SessionConfigMCP source) {
        if (source.ConnectorId != null) {
            this.ConnectorId = new String(source.ConnectorId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.McpJson != null) {
            this.McpJson = new SessionConfigMCPJson(source.McpJson);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConnectorId", this.ConnectorId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "McpJson.", this.McpJson);

    }
}

