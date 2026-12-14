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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIAgentAgentInfo extends AbstractModel {

    /**
    * <p>AI Agent 名称，如 OpenClaw、ClaudeCode、Hermes</p>
    */
    @SerializedName("AgentName")
    @Expose
    private String AgentName;

    /**
    * <p>AI Agent 使用的模型列表</p>
    */
    @SerializedName("AgentModel")
    @Expose
    private String [] AgentModel;

    /**
    * <p>该 Agent 的发现时间（首次识别时间）</p>
    */
    @SerializedName("IdentityTimeFirst")
    @Expose
    private String IdentityTimeFirst;

    /**
     * Get <p>AI Agent 名称，如 OpenClaw、ClaudeCode、Hermes</p> 
     * @return AgentName <p>AI Agent 名称，如 OpenClaw、ClaudeCode、Hermes</p>
     */
    public String getAgentName() {
        return this.AgentName;
    }

    /**
     * Set <p>AI Agent 名称，如 OpenClaw、ClaudeCode、Hermes</p>
     * @param AgentName <p>AI Agent 名称，如 OpenClaw、ClaudeCode、Hermes</p>
     */
    public void setAgentName(String AgentName) {
        this.AgentName = AgentName;
    }

    /**
     * Get <p>AI Agent 使用的模型列表</p> 
     * @return AgentModel <p>AI Agent 使用的模型列表</p>
     */
    public String [] getAgentModel() {
        return this.AgentModel;
    }

    /**
     * Set <p>AI Agent 使用的模型列表</p>
     * @param AgentModel <p>AI Agent 使用的模型列表</p>
     */
    public void setAgentModel(String [] AgentModel) {
        this.AgentModel = AgentModel;
    }

    /**
     * Get <p>该 Agent 的发现时间（首次识别时间）</p> 
     * @return IdentityTimeFirst <p>该 Agent 的发现时间（首次识别时间）</p>
     */
    public String getIdentityTimeFirst() {
        return this.IdentityTimeFirst;
    }

    /**
     * Set <p>该 Agent 的发现时间（首次识别时间）</p>
     * @param IdentityTimeFirst <p>该 Agent 的发现时间（首次识别时间）</p>
     */
    public void setIdentityTimeFirst(String IdentityTimeFirst) {
        this.IdentityTimeFirst = IdentityTimeFirst;
    }

    public AIAgentAgentInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentAgentInfo(AIAgentAgentInfo source) {
        if (source.AgentName != null) {
            this.AgentName = new String(source.AgentName);
        }
        if (source.AgentModel != null) {
            this.AgentModel = new String[source.AgentModel.length];
            for (int i = 0; i < source.AgentModel.length; i++) {
                this.AgentModel[i] = new String(source.AgentModel[i]);
            }
        }
        if (source.IdentityTimeFirst != null) {
            this.IdentityTimeFirst = new String(source.IdentityTimeFirst);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentName", this.AgentName);
        this.setParamArraySimple(map, prefix + "AgentModel.", this.AgentModel);
        this.setParamSimple(map, prefix + "IdentityTimeFirst", this.IdentityTimeFirst);

    }
}

