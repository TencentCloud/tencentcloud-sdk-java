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

public class ModifyAgentRequest extends AbstractModel {

    /**
    * <p>Agent 业务 ID</p>
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * <p>Agent 名称（可选，仅传递需要更新的字段）</p>
    */
    @SerializedName("AgentName")
    @Expose
    private String AgentName;

    /**
    * <p>Agent 描述（可选）</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>头像 URL（可选）</p>
    */
    @SerializedName("AvatarUrl")
    @Expose
    private String AvatarUrl;

    /**
    * <p>agent记忆功能开关</p>
    */
    @SerializedName("MemoryEnabled")
    @Expose
    private Boolean MemoryEnabled;

    /**
    * <p>agent记忆进化开关</p>
    */
    @SerializedName("MemoryEvolutionEnabled")
    @Expose
    private Boolean MemoryEvolutionEnabled;

    /**
     * Get <p>Agent 业务 ID</p> 
     * @return AgentId <p>Agent 业务 ID</p>
     */
    public String getAgentId() {
        return this.AgentId;
    }

    /**
     * Set <p>Agent 业务 ID</p>
     * @param AgentId <p>Agent 业务 ID</p>
     */
    public void setAgentId(String AgentId) {
        this.AgentId = AgentId;
    }

    /**
     * Get <p>Agent 名称（可选，仅传递需要更新的字段）</p> 
     * @return AgentName <p>Agent 名称（可选，仅传递需要更新的字段）</p>
     */
    public String getAgentName() {
        return this.AgentName;
    }

    /**
     * Set <p>Agent 名称（可选，仅传递需要更新的字段）</p>
     * @param AgentName <p>Agent 名称（可选，仅传递需要更新的字段）</p>
     */
    public void setAgentName(String AgentName) {
        this.AgentName = AgentName;
    }

    /**
     * Get <p>Agent 描述（可选）</p> 
     * @return Description <p>Agent 描述（可选）</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Agent 描述（可选）</p>
     * @param Description <p>Agent 描述（可选）</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>头像 URL（可选）</p> 
     * @return AvatarUrl <p>头像 URL（可选）</p>
     */
    public String getAvatarUrl() {
        return this.AvatarUrl;
    }

    /**
     * Set <p>头像 URL（可选）</p>
     * @param AvatarUrl <p>头像 URL（可选）</p>
     */
    public void setAvatarUrl(String AvatarUrl) {
        this.AvatarUrl = AvatarUrl;
    }

    /**
     * Get <p>agent记忆功能开关</p> 
     * @return MemoryEnabled <p>agent记忆功能开关</p>
     */
    public Boolean getMemoryEnabled() {
        return this.MemoryEnabled;
    }

    /**
     * Set <p>agent记忆功能开关</p>
     * @param MemoryEnabled <p>agent记忆功能开关</p>
     */
    public void setMemoryEnabled(Boolean MemoryEnabled) {
        this.MemoryEnabled = MemoryEnabled;
    }

    /**
     * Get <p>agent记忆进化开关</p> 
     * @return MemoryEvolutionEnabled <p>agent记忆进化开关</p>
     */
    public Boolean getMemoryEvolutionEnabled() {
        return this.MemoryEvolutionEnabled;
    }

    /**
     * Set <p>agent记忆进化开关</p>
     * @param MemoryEvolutionEnabled <p>agent记忆进化开关</p>
     */
    public void setMemoryEvolutionEnabled(Boolean MemoryEvolutionEnabled) {
        this.MemoryEvolutionEnabled = MemoryEvolutionEnabled;
    }

    public ModifyAgentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentRequest(ModifyAgentRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.AgentName != null) {
            this.AgentName = new String(source.AgentName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.AvatarUrl != null) {
            this.AvatarUrl = new String(source.AvatarUrl);
        }
        if (source.MemoryEnabled != null) {
            this.MemoryEnabled = new Boolean(source.MemoryEnabled);
        }
        if (source.MemoryEvolutionEnabled != null) {
            this.MemoryEvolutionEnabled = new Boolean(source.MemoryEvolutionEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "AgentName", this.AgentName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "AvatarUrl", this.AvatarUrl);
        this.setParamSimple(map, prefix + "MemoryEnabled", this.MemoryEnabled);
        this.setParamSimple(map, prefix + "MemoryEvolutionEnabled", this.MemoryEvolutionEnabled);

    }
}

