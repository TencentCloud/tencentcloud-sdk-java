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

public class CreateAgentMemoryEvolutionReviewRequest extends AbstractModel {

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
    * 审批决定：APPROVE（发布所有未驳回的变更）/ REJECT（整轮驳回）
    */
    @SerializedName("Decision")
    @Expose
    private String Decision;

    /**
    * 审批理由，最长 512 个字符，可空
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
    * 防重复点击令牌，最长 64 个字符。同一轮同一令牌只产生一次审批，之后返回首次的结果（可能已是终态）。可空
    */
    @SerializedName("ClientToken")
    @Expose
    private String ClientToken;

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
     * Get 审批决定：APPROVE（发布所有未驳回的变更）/ REJECT（整轮驳回） 
     * @return Decision 审批决定：APPROVE（发布所有未驳回的变更）/ REJECT（整轮驳回）
     */
    public String getDecision() {
        return this.Decision;
    }

    /**
     * Set 审批决定：APPROVE（发布所有未驳回的变更）/ REJECT（整轮驳回）
     * @param Decision 审批决定：APPROVE（发布所有未驳回的变更）/ REJECT（整轮驳回）
     */
    public void setDecision(String Decision) {
        this.Decision = Decision;
    }

    /**
     * Get 审批理由，最长 512 个字符，可空 
     * @return Reason 审批理由，最长 512 个字符，可空
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set 审批理由，最长 512 个字符，可空
     * @param Reason 审批理由，最长 512 个字符，可空
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    /**
     * Get 防重复点击令牌，最长 64 个字符。同一轮同一令牌只产生一次审批，之后返回首次的结果（可能已是终态）。可空 
     * @return ClientToken 防重复点击令牌，最长 64 个字符。同一轮同一令牌只产生一次审批，之后返回首次的结果（可能已是终态）。可空
     */
    public String getClientToken() {
        return this.ClientToken;
    }

    /**
     * Set 防重复点击令牌，最长 64 个字符。同一轮同一令牌只产生一次审批，之后返回首次的结果（可能已是终态）。可空
     * @param ClientToken 防重复点击令牌，最长 64 个字符。同一轮同一令牌只产生一次审批，之后返回首次的结果（可能已是终态）。可空
     */
    public void setClientToken(String ClientToken) {
        this.ClientToken = ClientToken;
    }

    public CreateAgentMemoryEvolutionReviewRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryEvolutionReviewRequest(CreateAgentMemoryEvolutionReviewRequest source) {
        if (source.AgentId != null) {
            this.AgentId = new String(source.AgentId);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.EvolutionId != null) {
            this.EvolutionId = new String(source.EvolutionId);
        }
        if (source.Decision != null) {
            this.Decision = new String(source.Decision);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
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
        this.setParamSimple(map, prefix + "EvolutionId", this.EvolutionId);
        this.setParamSimple(map, prefix + "Decision", this.Decision);
        this.setParamSimple(map, prefix + "Reason", this.Reason);
        this.setParamSimple(map, prefix + "ClientToken", this.ClientToken);

    }
}

