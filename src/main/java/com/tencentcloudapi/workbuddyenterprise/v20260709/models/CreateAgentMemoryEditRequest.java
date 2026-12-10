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

public class CreateAgentMemoryEditRequest extends AbstractModel {

    /**
    * <p>Agent 业务 ID</p>
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * <p>Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * <p>记忆作用域：AGENT（该版本的共享记忆，仅创建人与管理员）/ USER（调用者本人的个人记忆）</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>自然语言指令。去除首尾空白后不能为空，且不超过 2000 个 Unicode 字符（按码点计）</p>
    */
    @SerializedName("Instruction")
    @Expose
    private String Instruction;

    /**
    * <p>防重复点击令牌，最长 64 个字符。同一 Space 同一令牌只生成一条修改，之后返回首次的结果。可空</p>
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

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
     * Get <p>Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离</p> 
     * @return VersionId <p>Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离</p>
     * @param VersionId <p>Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get <p>记忆作用域：AGENT（该版本的共享记忆，仅创建人与管理员）/ USER（调用者本人的个人记忆）</p> 
     * @return Scope <p>记忆作用域：AGENT（该版本的共享记忆，仅创建人与管理员）/ USER（调用者本人的个人记忆）</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>记忆作用域：AGENT（该版本的共享记忆，仅创建人与管理员）/ USER（调用者本人的个人记忆）</p>
     * @param Scope <p>记忆作用域：AGENT（该版本的共享记忆，仅创建人与管理员）/ USER（调用者本人的个人记忆）</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>自然语言指令。去除首尾空白后不能为空，且不超过 2000 个 Unicode 字符（按码点计）</p> 
     * @return Instruction <p>自然语言指令。去除首尾空白后不能为空，且不超过 2000 个 Unicode 字符（按码点计）</p>
     */
    public String getInstruction() {
        return this.Instruction;
    }

    /**
     * Set <p>自然语言指令。去除首尾空白后不能为空，且不超过 2000 个 Unicode 字符（按码点计）</p>
     * @param Instruction <p>自然语言指令。去除首尾空白后不能为空，且不超过 2000 个 Unicode 字符（按码点计）</p>
     */
    public void setInstruction(String Instruction) {
        this.Instruction = Instruction;
    }

    /**
     * Get <p>防重复点击令牌，最长 64 个字符。同一 Space 同一令牌只生成一条修改，之后返回首次的结果。可空</p> 
     * @return ClientToken <p>防重复点击令牌，最长 64 个字符。同一 Space 同一令牌只生成一条修改，之后返回首次的结果。可空</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>防重复点击令牌，最长 64 个字符。同一 Space 同一令牌只生成一条修改，之后返回首次的结果。可空</p>
     * @param ClientToken <p>防重复点击令牌，最长 64 个字符。同一 Space 同一令牌只生成一条修改，之后返回首次的结果。可空</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    public CreateAgentMemoryEditRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryEditRequest(CreateAgentMemoryEditRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.Instruction != null) {
            this.Instruction = new String(source.Instruction);
        }
        if (source.ClientToken != null) {
            this.ClientToken = new String(source.ClientToken);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "Instruction", this.Instruction);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

