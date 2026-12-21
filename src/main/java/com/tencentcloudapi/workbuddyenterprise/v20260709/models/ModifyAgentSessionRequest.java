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

public class ModifyAgentSessionRequest extends AbstractModel {

    /**
    * 会话 ID（必填）
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * Agent 业务 ID（必填），用于归属校验，必须与会话原绑定的 Agent 一致
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * 新的会话名称（可选）。去除首尾空白后需同时满足不超过 60 个字符且不超过 128 字节（约 42 个汉字），不允许纯空白；只在 SessionConfig 不传时必填
    */
    @SerializedName("SessionName")
    @Expose
    private String SessionName;

    /**
    * 会话级临时配置（可选），六类：Skills / Experts / Mcp / SystemPrompt / Model / Envs。
    */
    @SerializedName("SessionConfig")
    @Expose
    private SessionConfig SessionConfig;

    /**
     * Get 会话 ID（必填） 
     * @return SessionId 会话 ID（必填）
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set 会话 ID（必填）
     * @param SessionId 会话 ID（必填）
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get Agent 业务 ID（必填），用于归属校验，必须与会话原绑定的 Agent 一致 
     * @return AgentId Agent 业务 ID（必填），用于归属校验，必须与会话原绑定的 Agent 一致
     */
    public String getAgentId() {
        return this.AgentId;
    }

    /**
     * Set Agent 业务 ID（必填），用于归属校验，必须与会话原绑定的 Agent 一致
     * @param AgentId Agent 业务 ID（必填），用于归属校验，必须与会话原绑定的 Agent 一致
     */
    public void setAgentId(String AgentId) {
        this.AgentId = AgentId;
    }

    /**
     * Get 新的会话名称（可选）。去除首尾空白后需同时满足不超过 60 个字符且不超过 128 字节（约 42 个汉字），不允许纯空白；只在 SessionConfig 不传时必填 
     * @return SessionName 新的会话名称（可选）。去除首尾空白后需同时满足不超过 60 个字符且不超过 128 字节（约 42 个汉字），不允许纯空白；只在 SessionConfig 不传时必填
     */
    public String getSessionName() {
        return this.SessionName;
    }

    /**
     * Set 新的会话名称（可选）。去除首尾空白后需同时满足不超过 60 个字符且不超过 128 字节（约 42 个汉字），不允许纯空白；只在 SessionConfig 不传时必填
     * @param SessionName 新的会话名称（可选）。去除首尾空白后需同时满足不超过 60 个字符且不超过 128 字节（约 42 个汉字），不允许纯空白；只在 SessionConfig 不传时必填
     */
    public void setSessionName(String SessionName) {
        this.SessionName = SessionName;
    }

    /**
     * Get 会话级临时配置（可选），六类：Skills / Experts / Mcp / SystemPrompt / Model / Envs。 
     * @return SessionConfig 会话级临时配置（可选），六类：Skills / Experts / Mcp / SystemPrompt / Model / Envs。
     */
    public SessionConfig getSessionConfig() {
        return this.SessionConfig;
    }

    /**
     * Set 会话级临时配置（可选），六类：Skills / Experts / Mcp / SystemPrompt / Model / Envs。
     * @param SessionConfig 会话级临时配置（可选），六类：Skills / Experts / Mcp / SystemPrompt / Model / Envs。
     */
    public void setSessionConfig(SessionConfig SessionConfig) {
        this.SessionConfig = SessionConfig;
    }

    public ModifyAgentSessionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentSessionRequest(ModifyAgentSessionRequest source) {
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.SessionName != null) {
            this.SessionName = new String(source.SessionName);
        }
        if (source.SessionConfig != null) {
            this.SessionConfig = new SessionConfig(source.SessionConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "SessionName", this.SessionName);
        this.setParamObj(map, prefix + "SessionConfig.", this.SessionConfig);

    }
}

