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

public class SessionConfig extends AbstractModel {

    /**
    * 会话级 Skill 声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Skills")
    @Expose
    private SessionConfigSkillSet Skills;

    /**
    * 会话级专家声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Experts")
    @Expose
    private SessionConfigExpertSet Experts;

    /**
    * 会话级 MCP 声明集合（connectorId 简写或自定义 mcpJson）；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Mcp")
    @Expose
    private SessionConfigMCPSet Mcp;

    /**
    * 会话级系统提示词调整；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SystemPrompt")
    @Expose
    private SessionConfigSystemPrompt SystemPrompt;

    /**
    * 会话级临时模型覆盖（单值，只有覆盖语义）；空串=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * 会话级环境变量集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Envs")
    @Expose
    private SessionConfigEnvSet Envs;

    /**
     * Get 会话级 Skill 声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Skills 会话级 Skill 声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigSkillSet getSkills() {
        return this.Skills;
    }

    /**
     * Set 会话级 Skill 声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param Skills 会话级 Skill 声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSkills(SessionConfigSkillSet Skills) {
        this.Skills = Skills;
    }

    /**
     * Get 会话级专家声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Experts 会话级专家声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigExpertSet getExperts() {
        return this.Experts;
    }

    /**
     * Set 会话级专家声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param Experts 会话级专家声明集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExperts(SessionConfigExpertSet Experts) {
        this.Experts = Experts;
    }

    /**
     * Get 会话级 MCP 声明集合（connectorId 简写或自定义 mcpJson）；不传=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Mcp 会话级 MCP 声明集合（connectorId 简写或自定义 mcpJson）；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigMCPSet getMcp() {
        return this.Mcp;
    }

    /**
     * Set 会话级 MCP 声明集合（connectorId 简写或自定义 mcpJson）；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param Mcp 会话级 MCP 声明集合（connectorId 简写或自定义 mcpJson）；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMcp(SessionConfigMCPSet Mcp) {
        this.Mcp = Mcp;
    }

    /**
     * Get 会话级系统提示词调整；不传=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SystemPrompt 会话级系统提示词调整；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigSystemPrompt getSystemPrompt() {
        return this.SystemPrompt;
    }

    /**
     * Set 会话级系统提示词调整；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param SystemPrompt 会话级系统提示词调整；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSystemPrompt(SessionConfigSystemPrompt SystemPrompt) {
        this.SystemPrompt = SystemPrompt;
    }

    /**
     * Get 会话级临时模型覆盖（单值，只有覆盖语义）；空串=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Model 会话级临时模型覆盖（单值，只有覆盖语义）；空串=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set 会话级临时模型覆盖（单值，只有覆盖语义）；空串=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param Model 会话级临时模型覆盖（单值，只有覆盖语义）；空串=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get 会话级环境变量集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Envs 会话级环境变量集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SessionConfigEnvSet getEnvs() {
        return this.Envs;
    }

    /**
     * Set 会话级环境变量集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     * @param Envs 会话级环境变量集合；不传=不动
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnvs(SessionConfigEnvSet Envs) {
        this.Envs = Envs;
    }

    public SessionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfig(SessionConfig source) {
        if (source.Skills != null) {
            this.Skills = new SessionConfigSkillSet(source.Skills);
        }
        if (source.Experts != null) {
            this.Experts = new SessionConfigExpertSet(source.Experts);
        }
        if (source.Mcp != null) {
            this.Mcp = new SessionConfigMCPSet(source.Mcp);
        }
        if (source.SystemPrompt != null) {
            this.SystemPrompt = new SessionConfigSystemPrompt(source.SystemPrompt);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.Envs != null) {
            this.Envs = new SessionConfigEnvSet(source.Envs);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Skills.", this.Skills);
        this.setParamObj(map, prefix + "Experts.", this.Experts);
        this.setParamObj(map, prefix + "Mcp.", this.Mcp);
        this.setParamObj(map, prefix + "SystemPrompt.", this.SystemPrompt);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamObj(map, prefix + "Envs.", this.Envs);

    }
}

