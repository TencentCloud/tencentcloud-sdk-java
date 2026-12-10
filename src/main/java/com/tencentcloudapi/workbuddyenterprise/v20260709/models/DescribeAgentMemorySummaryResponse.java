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

public class DescribeAgentMemorySummaryResponse extends AbstractModel {

    /**
    * 回显
    */
    @SerializedName("AgentId")
    @Expose
    private String AgentId;

    /**
    * 回显
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * Agent 当前的记忆开关。关闭时已有概览照常返回
    */
    @SerializedName("MemoryEnabled")
    @Expose
    private Boolean MemoryEnabled;

    /**
    * 该版本的共享记忆（Agent 级）。仅创建人与管理员可见
    */
    @SerializedName("AgentMemory")
    @Expose
    private MemoryScopeSummary AgentMemory;

    /**
    * 调用者本人的个人记忆，Visible 恒为 true
    */
    @SerializedName("UserMemory")
    @Expose
    private MemoryScopeSummary UserMemory;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 回显 
     * @return AgentId 回显
     */
    public String getAgentId() {
        return this.AgentId;
    }

    /**
     * Set 回显
     * @param AgentId 回显
     */
    public void setAgentId(String AgentId) {
        this.AgentId = AgentId;
    }

    /**
     * Get 回显 
     * @return VersionId 回显
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set 回显
     * @param VersionId 回显
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get Agent 当前的记忆开关。关闭时已有概览照常返回 
     * @return MemoryEnabled Agent 当前的记忆开关。关闭时已有概览照常返回
     */
    public Boolean getMemoryEnabled() {
        return this.MemoryEnabled;
    }

    /**
     * Set Agent 当前的记忆开关。关闭时已有概览照常返回
     * @param MemoryEnabled Agent 当前的记忆开关。关闭时已有概览照常返回
     */
    public void setMemoryEnabled(Boolean MemoryEnabled) {
        this.MemoryEnabled = MemoryEnabled;
    }

    /**
     * Get 该版本的共享记忆（Agent 级）。仅创建人与管理员可见 
     * @return AgentMemory 该版本的共享记忆（Agent 级）。仅创建人与管理员可见
     */
    public MemoryScopeSummary getAgentMemory() {
        return this.AgentMemory;
    }

    /**
     * Set 该版本的共享记忆（Agent 级）。仅创建人与管理员可见
     * @param AgentMemory 该版本的共享记忆（Agent 级）。仅创建人与管理员可见
     */
    public void setAgentMemory(MemoryScopeSummary AgentMemory) {
        this.AgentMemory = AgentMemory;
    }

    /**
     * Get 调用者本人的个人记忆，Visible 恒为 true 
     * @return UserMemory 调用者本人的个人记忆，Visible 恒为 true
     */
    public MemoryScopeSummary getUserMemory() {
        return this.UserMemory;
    }

    /**
     * Set 调用者本人的个人记忆，Visible 恒为 true
     * @param UserMemory 调用者本人的个人记忆，Visible 恒为 true
     */
    public void setUserMemory(MemoryScopeSummary UserMemory) {
        this.UserMemory = UserMemory;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeAgentMemorySummaryResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMemorySummaryResponse(DescribeAgentMemorySummaryResponse source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.MemoryEnabled != null) {
            this.MemoryEnabled = new Boolean(source.MemoryEnabled);
        }
        if (source.AgentMemory != null) {
            this.AgentMemory = new MemoryScopeSummary(source.AgentMemory);
        }
        if (source.UserMemory != null) {
            this.UserMemory = new MemoryScopeSummary(source.UserMemory);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "MemoryEnabled", this.MemoryEnabled);
        this.setParamObj(map, prefix + "AgentMemory.", this.AgentMemory);
        this.setParamObj(map, prefix + "UserMemory.", this.UserMemory);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

