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

public class AIAgentHost extends AbstractModel {

    /**
    * <p>主机 UUID</p>
    */
    @SerializedName("UUID")
    @Expose
    private String UUID;

    /**
    * <p>实例 ID</p>
    */
    @SerializedName("InstanceID")
    @Expose
    private String InstanceID;

    /**
    * <p>实例名称</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>该主机上的 AI Agent 列表</p>
    */
    @SerializedName("AgentList")
    @Expose
    private AIAgentAgentInfo [] AgentList;

    /**
    * <p>主机元数据风险列表，主机上任一 Agent 命中即计入</p><p>枚举值：</p><ul><li>AK_TMP：元数据可获取临时密钥</li><li>USER_DATA：元数据可获取用户数据</li></ul>
    */
    @SerializedName("MetadataRiskList")
    @Expose
    private String [] MetadataRiskList;

    /**
    * <p>首次识别时间</p>
    */
    @SerializedName("IdentityTimeFirst")
    @Expose
    private String IdentityTimeFirst;

    /**
    * <p>最近识别时间</p>
    */
    @SerializedName("IdentityTimeLast")
    @Expose
    private String IdentityTimeLast;

    /**
    * <p>资产识别方式</p><p>枚举值：</p><ul><li>ASSET：资产识别</li><li>NETWORK：网络识别</li></ul>
    */
    @SerializedName("IdentityMethod")
    @Expose
    private String IdentityMethod;

    /**
    * <p>该主机的沙箱信息：流量/命令沙箱插件状态与各模块统计</p>
    */
    @SerializedName("SandboxStat")
    @Expose
    private AIAgentHostSandbox SandboxStat;

    /**
    * <p>该主机的技能扫描统计</p>
    */
    @SerializedName("SkillStat")
    @Expose
    private SkillHostStat SkillStat;

    /**
    * <p>主机付费版本</p><p>枚举值：</p><ul><li>空（付费版本不可知：云主机信息缺失）</li><li>BASIC：基础版</li><li>PRO：专业版</li><li>ULTIMATE：旗舰版</li><li>CHEAP_PRO：普惠版</li></ul>
    */
    @SerializedName("PayStatus")
    @Expose
    private String PayStatus;

    /**
    * <p>主机基础信息，包括机器类型、IP、标签、主机唯一标识和地域</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private AIAgentMachineInfo MachineInfo;

    /**
     * Get <p>主机 UUID</p> 
     * @return UUID <p>主机 UUID</p>
     */
    public String getUUID() {
        return this.UUID;
    }

    /**
     * Set <p>主机 UUID</p>
     * @param UUID <p>主机 UUID</p>
     */
    public void setUUID(String UUID) {
        this.UUID = UUID;
    }

    /**
     * Get <p>实例 ID</p> 
     * @return InstanceID <p>实例 ID</p>
     */
    public String getInstanceID() {
        return this.InstanceID;
    }

    /**
     * Set <p>实例 ID</p>
     * @param InstanceID <p>实例 ID</p>
     */
    public void setInstanceID(String InstanceID) {
        this.InstanceID = InstanceID;
    }

    /**
     * Get <p>实例名称</p> 
     * @return InstanceName <p>实例名称</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例名称</p>
     * @param InstanceName <p>实例名称</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>该主机上的 AI Agent 列表</p> 
     * @return AgentList <p>该主机上的 AI Agent 列表</p>
     */
    public AIAgentAgentInfo [] getAgentList() {
        return this.AgentList;
    }

    /**
     * Set <p>该主机上的 AI Agent 列表</p>
     * @param AgentList <p>该主机上的 AI Agent 列表</p>
     */
    public void setAgentList(AIAgentAgentInfo [] AgentList) {
        this.AgentList = AgentList;
    }

    /**
     * Get <p>主机元数据风险列表，主机上任一 Agent 命中即计入</p><p>枚举值：</p><ul><li>AK_TMP：元数据可获取临时密钥</li><li>USER_DATA：元数据可获取用户数据</li></ul> 
     * @return MetadataRiskList <p>主机元数据风险列表，主机上任一 Agent 命中即计入</p><p>枚举值：</p><ul><li>AK_TMP：元数据可获取临时密钥</li><li>USER_DATA：元数据可获取用户数据</li></ul>
     */
    public String [] getMetadataRiskList() {
        return this.MetadataRiskList;
    }

    /**
     * Set <p>主机元数据风险列表，主机上任一 Agent 命中即计入</p><p>枚举值：</p><ul><li>AK_TMP：元数据可获取临时密钥</li><li>USER_DATA：元数据可获取用户数据</li></ul>
     * @param MetadataRiskList <p>主机元数据风险列表，主机上任一 Agent 命中即计入</p><p>枚举值：</p><ul><li>AK_TMP：元数据可获取临时密钥</li><li>USER_DATA：元数据可获取用户数据</li></ul>
     */
    public void setMetadataRiskList(String [] MetadataRiskList) {
        this.MetadataRiskList = MetadataRiskList;
    }

    /**
     * Get <p>首次识别时间</p> 
     * @return IdentityTimeFirst <p>首次识别时间</p>
     */
    public String getIdentityTimeFirst() {
        return this.IdentityTimeFirst;
    }

    /**
     * Set <p>首次识别时间</p>
     * @param IdentityTimeFirst <p>首次识别时间</p>
     */
    public void setIdentityTimeFirst(String IdentityTimeFirst) {
        this.IdentityTimeFirst = IdentityTimeFirst;
    }

    /**
     * Get <p>最近识别时间</p> 
     * @return IdentityTimeLast <p>最近识别时间</p>
     */
    public String getIdentityTimeLast() {
        return this.IdentityTimeLast;
    }

    /**
     * Set <p>最近识别时间</p>
     * @param IdentityTimeLast <p>最近识别时间</p>
     */
    public void setIdentityTimeLast(String IdentityTimeLast) {
        this.IdentityTimeLast = IdentityTimeLast;
    }

    /**
     * Get <p>资产识别方式</p><p>枚举值：</p><ul><li>ASSET：资产识别</li><li>NETWORK：网络识别</li></ul> 
     * @return IdentityMethod <p>资产识别方式</p><p>枚举值：</p><ul><li>ASSET：资产识别</li><li>NETWORK：网络识别</li></ul>
     */
    public String getIdentityMethod() {
        return this.IdentityMethod;
    }

    /**
     * Set <p>资产识别方式</p><p>枚举值：</p><ul><li>ASSET：资产识别</li><li>NETWORK：网络识别</li></ul>
     * @param IdentityMethod <p>资产识别方式</p><p>枚举值：</p><ul><li>ASSET：资产识别</li><li>NETWORK：网络识别</li></ul>
     */
    public void setIdentityMethod(String IdentityMethod) {
        this.IdentityMethod = IdentityMethod;
    }

    /**
     * Get <p>该主机的沙箱信息：流量/命令沙箱插件状态与各模块统计</p> 
     * @return SandboxStat <p>该主机的沙箱信息：流量/命令沙箱插件状态与各模块统计</p>
     */
    public AIAgentHostSandbox getSandboxStat() {
        return this.SandboxStat;
    }

    /**
     * Set <p>该主机的沙箱信息：流量/命令沙箱插件状态与各模块统计</p>
     * @param SandboxStat <p>该主机的沙箱信息：流量/命令沙箱插件状态与各模块统计</p>
     */
    public void setSandboxStat(AIAgentHostSandbox SandboxStat) {
        this.SandboxStat = SandboxStat;
    }

    /**
     * Get <p>该主机的技能扫描统计</p> 
     * @return SkillStat <p>该主机的技能扫描统计</p>
     */
    public SkillHostStat getSkillStat() {
        return this.SkillStat;
    }

    /**
     * Set <p>该主机的技能扫描统计</p>
     * @param SkillStat <p>该主机的技能扫描统计</p>
     */
    public void setSkillStat(SkillHostStat SkillStat) {
        this.SkillStat = SkillStat;
    }

    /**
     * Get <p>主机付费版本</p><p>枚举值：</p><ul><li>空（付费版本不可知：云主机信息缺失）</li><li>BASIC：基础版</li><li>PRO：专业版</li><li>ULTIMATE：旗舰版</li><li>CHEAP_PRO：普惠版</li></ul> 
     * @return PayStatus <p>主机付费版本</p><p>枚举值：</p><ul><li>空（付费版本不可知：云主机信息缺失）</li><li>BASIC：基础版</li><li>PRO：专业版</li><li>ULTIMATE：旗舰版</li><li>CHEAP_PRO：普惠版</li></ul>
     */
    public String getPayStatus() {
        return this.PayStatus;
    }

    /**
     * Set <p>主机付费版本</p><p>枚举值：</p><ul><li>空（付费版本不可知：云主机信息缺失）</li><li>BASIC：基础版</li><li>PRO：专业版</li><li>ULTIMATE：旗舰版</li><li>CHEAP_PRO：普惠版</li></ul>
     * @param PayStatus <p>主机付费版本</p><p>枚举值：</p><ul><li>空（付费版本不可知：云主机信息缺失）</li><li>BASIC：基础版</li><li>PRO：专业版</li><li>ULTIMATE：旗舰版</li><li>CHEAP_PRO：普惠版</li></ul>
     */
    public void setPayStatus(String PayStatus) {
        this.PayStatus = PayStatus;
    }

    /**
     * Get <p>主机基础信息，包括机器类型、IP、标签、主机唯一标识和地域</p> 
     * @return MachineInfo <p>主机基础信息，包括机器类型、IP、标签、主机唯一标识和地域</p>
     */
    public AIAgentMachineInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>主机基础信息，包括机器类型、IP、标签、主机唯一标识和地域</p>
     * @param MachineInfo <p>主机基础信息，包括机器类型、IP、标签、主机唯一标识和地域</p>
     */
    public void setMachineInfo(AIAgentMachineInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    public AIAgentHost() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIAgentHost(AIAgentHost source) {
        if (source.UUID != null) {
            this.UUID = new String(source.UUID);
        }
        if (source.InstanceID != null) {
            this.InstanceID = new String(source.InstanceID);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.AgentList != null) {
            this.AgentList = new AIAgentAgentInfo[source.AgentList.length];
            for (int i = 0; i < source.AgentList.length; i++) {
                this.AgentList[i] = new AIAgentAgentInfo(source.AgentList[i]);
            }
        }
        if (source.MetadataRiskList != null) {
            this.MetadataRiskList = new String[source.MetadataRiskList.length];
            for (int i = 0; i < source.MetadataRiskList.length; i++) {
                this.MetadataRiskList[i] = new String(source.MetadataRiskList[i]);
            }
        }
        if (source.IdentityTimeFirst != null) {
            this.IdentityTimeFirst = new String(source.IdentityTimeFirst);
        }
        if (source.IdentityTimeLast != null) {
            this.IdentityTimeLast = new String(source.IdentityTimeLast);
        }
        if (source.IdentityMethod != null) {
            this.IdentityMethod = new String(source.IdentityMethod);
        }
        if (source.SandboxStat != null) {
            this.SandboxStat = new AIAgentHostSandbox(source.SandboxStat);
        }
        if (source.SkillStat != null) {
            this.SkillStat = new SkillHostStat(source.SkillStat);
        }
        if (source.PayStatus != null) {
            this.PayStatus = new String(source.PayStatus);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new AIAgentMachineInfo(source.MachineInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UUID", this.UUID);
        this.setParamSimple(map, prefix + "InstanceID", this.InstanceID);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamArrayObj(map, prefix + "AgentList.", this.AgentList);
        this.setParamArraySimple(map, prefix + "MetadataRiskList.", this.MetadataRiskList);
        this.setParamSimple(map, prefix + "IdentityTimeFirst", this.IdentityTimeFirst);
        this.setParamSimple(map, prefix + "IdentityTimeLast", this.IdentityTimeLast);
        this.setParamSimple(map, prefix + "IdentityMethod", this.IdentityMethod);
        this.setParamObj(map, prefix + "SandboxStat.", this.SandboxStat);
        this.setParamObj(map, prefix + "SkillStat.", this.SkillStat);
        this.setParamSimple(map, prefix + "PayStatus", this.PayStatus);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);

    }
}

