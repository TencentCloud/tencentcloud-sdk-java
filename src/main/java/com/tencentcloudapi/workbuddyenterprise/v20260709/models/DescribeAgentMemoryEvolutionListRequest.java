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

public class DescribeAgentMemoryEvolutionListRequest extends AbstractModel {

    /**
    * Agent 业务 ID
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * 按整体状态过滤：GENERATING / PENDING_REVIEW / SUBMITTING / SUCCEEDED / REJECTED / FAILED / EXPIRED；不传不过滤
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * 偏移量，从 0 开始，缺省 0
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * 返回数量，缺省 20，最大 100
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get Agent 业务 ID 
     * @return AgentId Agent 业务 ID
     */
    public String getAgentId() {
        return this.AgentId;
    }

    /**
     * Set Agent 业务 ID
     * @param AgentId Agent 业务 ID
     */
    public void setAgentId(String AgentId) {
        this.AgentId = AgentId;
    }

    /**
     * Get Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离 
     * @return VersionId Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离
     * @param VersionId Agent 版本 ID（十进制字符串，与 DescribeAgentVersionList 返回的一致）。必须属于该 Agent；记忆按版本隔离
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get 按整体状态过滤：GENERATING / PENDING_REVIEW / SUBMITTING / SUCCEEDED / REJECTED / FAILED / EXPIRED；不传不过滤 
     * @return Status 按整体状态过滤：GENERATING / PENDING_REVIEW / SUBMITTING / SUCCEEDED / REJECTED / FAILED / EXPIRED；不传不过滤
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set 按整体状态过滤：GENERATING / PENDING_REVIEW / SUBMITTING / SUCCEEDED / REJECTED / FAILED / EXPIRED；不传不过滤
     * @param Status 按整体状态过滤：GENERATING / PENDING_REVIEW / SUBMITTING / SUCCEEDED / REJECTED / FAILED / EXPIRED；不传不过滤
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get 偏移量，从 0 开始，缺省 0 
     * @return Offset 偏移量，从 0 开始，缺省 0
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set 偏移量，从 0 开始，缺省 0
     * @param Offset 偏移量，从 0 开始，缺省 0
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get 返回数量，缺省 20，最大 100 
     * @return Limit 返回数量，缺省 20，最大 100
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set 返回数量，缺省 20，最大 100
     * @param Limit 返回数量，缺省 20，最大 100
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeAgentMemoryEvolutionListRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMemoryEvolutionListRequest(DescribeAgentMemoryEvolutionListRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

