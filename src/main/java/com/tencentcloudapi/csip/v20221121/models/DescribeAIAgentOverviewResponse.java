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

public class DescribeAIAgentOverviewResponse extends AbstractModel {

    /**
    * <p>AI Agent 资产统计列表（按主机资产 AgentName 分组）</p>
    */
    @SerializedName("AIAgentStat")
    @Expose
    private AIAgentStat [] AIAgentStat;

    /**
    * <p>沙箱模块统计列表（ACL/DLP/LLM_AUDIT），含规则开启数、主机生效覆盖、未处理告警与今日新增告警</p>
    */
    @SerializedName("SandboxStat")
    @Expose
    private SandboxStat [] SandboxStat;

    /**
    * <p>技能扫描统计</p>
    */
    @SerializedName("SkillScanStat")
    @Expose
    private SkillScanStat SkillScanStat;

    /**
    * <p>资产凭据统计（按凭据指纹去重的凭据组数）</p>
    */
    @SerializedName("CredStat")
    @Expose
    private CredStat CredStat;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>AI Agent 资产统计列表（按主机资产 AgentName 分组）</p> 
     * @return AIAgentStat <p>AI Agent 资产统计列表（按主机资产 AgentName 分组）</p>
     */
    public AIAgentStat [] getAIAgentStat() {
        return this.AIAgentStat;
    }

    /**
     * Set <p>AI Agent 资产统计列表（按主机资产 AgentName 分组）</p>
     * @param AIAgentStat <p>AI Agent 资产统计列表（按主机资产 AgentName 分组）</p>
     */
    public void setAIAgentStat(AIAgentStat [] AIAgentStat) {
        this.AIAgentStat = AIAgentStat;
    }

    /**
     * Get <p>沙箱模块统计列表（ACL/DLP/LLM_AUDIT），含规则开启数、主机生效覆盖、未处理告警与今日新增告警</p> 
     * @return SandboxStat <p>沙箱模块统计列表（ACL/DLP/LLM_AUDIT），含规则开启数、主机生效覆盖、未处理告警与今日新增告警</p>
     */
    public SandboxStat [] getSandboxStat() {
        return this.SandboxStat;
    }

    /**
     * Set <p>沙箱模块统计列表（ACL/DLP/LLM_AUDIT），含规则开启数、主机生效覆盖、未处理告警与今日新增告警</p>
     * @param SandboxStat <p>沙箱模块统计列表（ACL/DLP/LLM_AUDIT），含规则开启数、主机生效覆盖、未处理告警与今日新增告警</p>
     */
    public void setSandboxStat(SandboxStat [] SandboxStat) {
        this.SandboxStat = SandboxStat;
    }

    /**
     * Get <p>技能扫描统计</p> 
     * @return SkillScanStat <p>技能扫描统计</p>
     */
    public SkillScanStat getSkillScanStat() {
        return this.SkillScanStat;
    }

    /**
     * Set <p>技能扫描统计</p>
     * @param SkillScanStat <p>技能扫描统计</p>
     */
    public void setSkillScanStat(SkillScanStat SkillScanStat) {
        this.SkillScanStat = SkillScanStat;
    }

    /**
     * Get <p>资产凭据统计（按凭据指纹去重的凭据组数）</p> 
     * @return CredStat <p>资产凭据统计（按凭据指纹去重的凭据组数）</p>
     */
    public CredStat getCredStat() {
        return this.CredStat;
    }

    /**
     * Set <p>资产凭据统计（按凭据指纹去重的凭据组数）</p>
     * @param CredStat <p>资产凭据统计（按凭据指纹去重的凭据组数）</p>
     */
    public void setCredStat(CredStat CredStat) {
        this.CredStat = CredStat;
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

    public DescribeAIAgentOverviewResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAIAgentOverviewResponse(DescribeAIAgentOverviewResponse source) {
        if (source.AIAgentStat != null) {
            this.AIAgentStat = new AIAgentStat[source.AIAgentStat.length];
            for (int i = 0; i < source.AIAgentStat.length; i++) {
                this.AIAgentStat[i] = new AIAgentStat(source.AIAgentStat[i]);
            }
        }
        if (source.SandboxStat != null) {
            this.SandboxStat = new SandboxStat[source.SandboxStat.length];
            for (int i = 0; i < source.SandboxStat.length; i++) {
                this.SandboxStat[i] = new SandboxStat(source.SandboxStat[i]);
            }
        }
        if (source.SkillScanStat != null) {
            this.SkillScanStat = new SkillScanStat(source.SkillScanStat);
        }
        if (source.CredStat != null) {
            this.CredStat = new CredStat(source.CredStat);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "AIAgentStat.", this.AIAgentStat);
        this.setParamArrayObj(map, prefix + "SandboxStat.", this.SandboxStat);
        this.setParamObj(map, prefix + "SkillScanStat.", this.SkillScanStat);
        this.setParamObj(map, prefix + "CredStat.", this.CredStat);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

