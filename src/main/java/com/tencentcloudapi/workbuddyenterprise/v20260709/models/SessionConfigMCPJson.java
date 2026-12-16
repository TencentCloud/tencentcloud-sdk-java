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

public class SessionConfigMCPJson extends AbstractModel {

    /**
    * mcpServers 映射（JSON Map：key 为 server 名，value 为 {type,url,headers} 对象）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("McpServers")
    @Expose
    private String McpServers;

    /**
     * Get mcpServers 映射（JSON Map：key 为 server 名，value 为 {type,url,headers} 对象）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return McpServers mcpServers 映射（JSON Map：key 为 server 名，value 为 {type,url,headers} 对象）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMcpServers() {
        return this.McpServers;
    }

    /**
     * Set mcpServers 映射（JSON Map：key 为 server 名，value 为 {type,url,headers} 对象）
注意：此字段可能返回 null，表示取不到有效值。
     * @param McpServers mcpServers 映射（JSON Map：key 为 server 名，value 为 {type,url,headers} 对象）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMcpServers(String McpServers) {
        this.McpServers = McpServers;
    }

    public SessionConfigMCPJson() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfigMCPJson(SessionConfigMCPJson source) {
        if (source.McpServers != null) {
            this.McpServers = new String(source.McpServers);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "McpServers", this.McpServers);

    }
}

