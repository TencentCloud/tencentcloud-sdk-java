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

public class CreateAgentMemoryImportRequest extends AbstractModel {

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
    * <p>记忆作用域：AGENT / USER</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>纯文本或 Markdown，最多 100000 个 Unicode 字符（按码点计），切分后最多 50 段。文件导入由前端读取 txt / md 内容后放入此字段</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>防重复点击令牌，最长 64 个字符。相同令牌返回首次导入的结果。可空</p>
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
     * Get <p>记忆作用域：AGENT / USER</p> 
     * @return Scope <p>记忆作用域：AGENT / USER</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>记忆作用域：AGENT / USER</p>
     * @param Scope <p>记忆作用域：AGENT / USER</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>纯文本或 Markdown，最多 100000 个 Unicode 字符（按码点计），切分后最多 50 段。文件导入由前端读取 txt / md 内容后放入此字段</p> 
     * @return Content <p>纯文本或 Markdown，最多 100000 个 Unicode 字符（按码点计），切分后最多 50 段。文件导入由前端读取 txt / md 内容后放入此字段</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>纯文本或 Markdown，最多 100000 个 Unicode 字符（按码点计），切分后最多 50 段。文件导入由前端读取 txt / md 内容后放入此字段</p>
     * @param Content <p>纯文本或 Markdown，最多 100000 个 Unicode 字符（按码点计），切分后最多 50 段。文件导入由前端读取 txt / md 内容后放入此字段</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>防重复点击令牌，最长 64 个字符。相同令牌返回首次导入的结果。可空</p> 
     * @return ClientToken <p>防重复点击令牌，最长 64 个字符。相同令牌返回首次导入的结果。可空</p>
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set <p>防重复点击令牌，最长 64 个字符。相同令牌返回首次导入的结果。可空</p>
     * @param ClientToken <p>防重复点击令牌，最长 64 个字符。相同令牌返回首次导入的结果。可空</p>
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    public CreateAgentMemoryImportRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryImportRequest(CreateAgentMemoryImportRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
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
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

