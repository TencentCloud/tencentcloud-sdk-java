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

public class ModifyAgentMemoryEvolutionChangeRequest extends AbstractModel {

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
    * 进化记录 ID（DescribeAgentMemoryEvolutionList / DescribeMemoryEvolutionReviewList 返回）
    */
    @SerializedName("EvolutionId")
    @Expose
    private String EvolutionId;

    /**
    * 变更 ID（DescribeAgentMemoryEvolution 返回的 ChangeSet[].ChangeId）
    */
    @SerializedName("ChangeId")
    @Expose
    private String ChangeId;

    /**
    * 新标题；未传不改；去除首尾空白后不能为空，最长 200 个字符
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * 新正文；未传不改；不能为空，最长 10000 个字符
    */
    @SerializedName("Body")
    @Expose
    private String Body;

    /**
    * true 驳回本条（本轮不发布）；false 取消驳回；未传不改
    */
    @SerializedName("Rejected")
    @Expose
    private Boolean Rejected;

    /**
    * 驳回原因，只在 Rejected=true 时使用，最长 512 个字符（超出截断）
    */
    @SerializedName("RejectReason")
    @Expose
    private String RejectReason;

    /**
    * 给本条变更下的冲突组选边；同一冲突组不能重复
    */
    @SerializedName("ConflictDecisionSet")
    @Expose
    private MemoryConflictDecision [] ConflictDecisionSet;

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
     * Get 进化记录 ID（DescribeAgentMemoryEvolutionList / DescribeMemoryEvolutionReviewList 返回） 
     * @return EvolutionId 进化记录 ID（DescribeAgentMemoryEvolutionList / DescribeMemoryEvolutionReviewList 返回）
     */
    public String getEvolutionId() {
        return this.EvolutionId;
    }

    /**
     * Set 进化记录 ID（DescribeAgentMemoryEvolutionList / DescribeMemoryEvolutionReviewList 返回）
     * @param EvolutionId 进化记录 ID（DescribeAgentMemoryEvolutionList / DescribeMemoryEvolutionReviewList 返回）
     */
    public void setEvolutionId(String EvolutionId) {
        this.EvolutionId = EvolutionId;
    }

    /**
     * Get 变更 ID（DescribeAgentMemoryEvolution 返回的 ChangeSet[].ChangeId） 
     * @return ChangeId 变更 ID（DescribeAgentMemoryEvolution 返回的 ChangeSet[].ChangeId）
     */
    public String getChangeId() {
        return this.ChangeId;
    }

    /**
     * Set 变更 ID（DescribeAgentMemoryEvolution 返回的 ChangeSet[].ChangeId）
     * @param ChangeId 变更 ID（DescribeAgentMemoryEvolution 返回的 ChangeSet[].ChangeId）
     */
    public void setChangeId(String ChangeId) {
        this.ChangeId = ChangeId;
    }

    /**
     * Get 新标题；未传不改；去除首尾空白后不能为空，最长 200 个字符 
     * @return Title 新标题；未传不改；去除首尾空白后不能为空，最长 200 个字符
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set 新标题；未传不改；去除首尾空白后不能为空，最长 200 个字符
     * @param Title 新标题；未传不改；去除首尾空白后不能为空，最长 200 个字符
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get 新正文；未传不改；不能为空，最长 10000 个字符 
     * @return Body 新正文；未传不改；不能为空，最长 10000 个字符
     */
    public String getBody() {
        return this.Body;
    }

    /**
     * Set 新正文；未传不改；不能为空，最长 10000 个字符
     * @param Body 新正文；未传不改；不能为空，最长 10000 个字符
     */
    public void setBody(String Body) {
        this.Body = Body;
    }

    /**
     * Get true 驳回本条（本轮不发布）；false 取消驳回；未传不改 
     * @return Rejected true 驳回本条（本轮不发布）；false 取消驳回；未传不改
     */
    public Boolean getRejected() {
        return this.Rejected;
    }

    /**
     * Set true 驳回本条（本轮不发布）；false 取消驳回；未传不改
     * @param Rejected true 驳回本条（本轮不发布）；false 取消驳回；未传不改
     */
    public void setRejected(Boolean Rejected) {
        this.Rejected = Rejected;
    }

    /**
     * Get 驳回原因，只在 Rejected=true 时使用，最长 512 个字符（超出截断） 
     * @return RejectReason 驳回原因，只在 Rejected=true 时使用，最长 512 个字符（超出截断）
     */
    public String getRejectReason() {
        return this.RejectReason;
    }

    /**
     * Set 驳回原因，只在 Rejected=true 时使用，最长 512 个字符（超出截断）
     * @param RejectReason 驳回原因，只在 Rejected=true 时使用，最长 512 个字符（超出截断）
     */
    public void setRejectReason(String RejectReason) {
        this.RejectReason = RejectReason;
    }

    /**
     * Get 给本条变更下的冲突组选边；同一冲突组不能重复 
     * @return ConflictDecisionSet 给本条变更下的冲突组选边；同一冲突组不能重复
     */
    public MemoryConflictDecision [] getConflictDecisionSet() {
        return this.ConflictDecisionSet;
    }

    /**
     * Set 给本条变更下的冲突组选边；同一冲突组不能重复
     * @param ConflictDecisionSet 给本条变更下的冲突组选边；同一冲突组不能重复
     */
    public void setConflictDecisionSet(MemoryConflictDecision [] ConflictDecisionSet) {
        this.ConflictDecisionSet = ConflictDecisionSet;
    }

    public ModifyAgentMemoryEvolutionChangeRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyAgentMemoryEvolutionChangeRequest(ModifyAgentMemoryEvolutionChangeRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.EvolutionId != null) {
            this.EvolutionId = new String(source.EvolutionId);
        }
        if (source.ChangeId != null) {
            this.ChangeId = new String(source.ChangeId);
        }
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Body != null) {
            this.Body = new String(source.Body);
        }
        if (source.Rejected != null) {
            this.Rejected = new Boolean(source.Rejected);
        }
        if (source.RejectReason != null) {
            this.RejectReason = new String(source.RejectReason);
        }
        if (source.ConflictDecisionSet != null) {
            this.ConflictDecisionSet = new MemoryConflictDecision[source.ConflictDecisionSet.length];
            for (int i = 0; i < source.ConflictDecisionSet.length; i++) {
                this.ConflictDecisionSet[i] = new MemoryConflictDecision(source.ConflictDecisionSet[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AgentId", this.AgentId);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "EvolutionId", this.EvolutionId);
        this.setParamSimple(map, prefix + "ChangeId", this.ChangeId);
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Body", this.Body);
        this.setParamSimple(map, prefix + "Rejected", this.Rejected);
        this.setParamSimple(map, prefix + "RejectReason", this.RejectReason);
        this.setParamArrayObj(map, prefix + "ConflictDecisionSet.", this.ConflictDecisionSet);

    }
}

