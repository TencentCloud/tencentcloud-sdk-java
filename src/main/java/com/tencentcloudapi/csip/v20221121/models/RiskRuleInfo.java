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

public class RiskRuleInfo extends AbstractModel {

    /**
    * <p>风险检查项ID</p>
    */
    @SerializedName("RuleID")
    @Expose
    private String RuleID;

    /**
    * <p>云厂商名称</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>实例类型</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>风险名称</p>
    */
    @SerializedName("RiskTitle")
    @Expose
    private String RiskTitle;

    /**
    * <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 权限管控</li></ul>
    */
    @SerializedName("CheckType")
    @Expose
    private String CheckType;

    /**
    * <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
    */
    @SerializedName("RiskLevel")
    @Expose
    private String RiskLevel;

    /**
    * <p>风险危害</p>
    */
    @SerializedName("RiskInfluence")
    @Expose
    private String RiskInfluence;

    /**
    * <p>风险修复指引报告链接</p>
    */
    @SerializedName("RiskFixAdvance")
    @Expose
    private String RiskFixAdvance;

    /**
    * <p>边界管控</p><p>枚举值：</p><ul><li>emergency： 紧急风险治理</li><li>expose： 边界管控</li><li>asset_weakness： 云资产加固</li><li>safety_protection： 安全防护提升</li><li>optimize： 深度优化</li></ul>
    */
    @SerializedName("DispositionType")
    @Expose
    private String DispositionType;

    /**
     * Get <p>风险检查项ID</p> 
     * @return RuleID <p>风险检查项ID</p>
     */
    public String getRuleID() {
        return this.RuleID;
    }

    /**
     * Set <p>风险检查项ID</p>
     * @param RuleID <p>风险检查项ID</p>
     */
    public void setRuleID(String RuleID) {
        this.RuleID = RuleID;
    }

    /**
     * Get <p>云厂商名称</p> 
     * @return Provider <p>云厂商名称</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>云厂商名称</p>
     * @param Provider <p>云厂商名称</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>实例类型</p> 
     * @return InstanceType <p>实例类型</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>实例类型</p>
     * @param InstanceType <p>实例类型</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>风险名称</p> 
     * @return RiskTitle <p>风险名称</p>
     */
    public String getRiskTitle() {
        return this.RiskTitle;
    }

    /**
     * Set <p>风险名称</p>
     * @param RiskTitle <p>风险名称</p>
     */
    public void setRiskTitle(String RiskTitle) {
        this.RiskTitle = RiskTitle;
    }

    /**
     * Get <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 权限管控</li></ul> 
     * @return CheckType <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 权限管控</li></ul>
     */
    public String getCheckType() {
        return this.CheckType;
    }

    /**
     * Set <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 权限管控</li></ul>
     * @param CheckType <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 权限管控</li></ul>
     */
    public void setCheckType(String CheckType) {
        this.CheckType = CheckType;
    }

    /**
     * Get <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul> 
     * @return RiskLevel <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public String getRiskLevel() {
        return this.RiskLevel;
    }

    /**
     * Set <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     * @param RiskLevel <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public void setRiskLevel(String RiskLevel) {
        this.RiskLevel = RiskLevel;
    }

    /**
     * Get <p>风险危害</p> 
     * @return RiskInfluence <p>风险危害</p>
     */
    public String getRiskInfluence() {
        return this.RiskInfluence;
    }

    /**
     * Set <p>风险危害</p>
     * @param RiskInfluence <p>风险危害</p>
     */
    public void setRiskInfluence(String RiskInfluence) {
        this.RiskInfluence = RiskInfluence;
    }

    /**
     * Get <p>风险修复指引报告链接</p> 
     * @return RiskFixAdvance <p>风险修复指引报告链接</p>
     */
    public String getRiskFixAdvance() {
        return this.RiskFixAdvance;
    }

    /**
     * Set <p>风险修复指引报告链接</p>
     * @param RiskFixAdvance <p>风险修复指引报告链接</p>
     */
    public void setRiskFixAdvance(String RiskFixAdvance) {
        this.RiskFixAdvance = RiskFixAdvance;
    }

    /**
     * Get <p>边界管控</p><p>枚举值：</p><ul><li>emergency： 紧急风险治理</li><li>expose： 边界管控</li><li>asset_weakness： 云资产加固</li><li>safety_protection： 安全防护提升</li><li>optimize： 深度优化</li></ul> 
     * @return DispositionType <p>边界管控</p><p>枚举值：</p><ul><li>emergency： 紧急风险治理</li><li>expose： 边界管控</li><li>asset_weakness： 云资产加固</li><li>safety_protection： 安全防护提升</li><li>optimize： 深度优化</li></ul>
     */
    public String getDispositionType() {
        return this.DispositionType;
    }

    /**
     * Set <p>边界管控</p><p>枚举值：</p><ul><li>emergency： 紧急风险治理</li><li>expose： 边界管控</li><li>asset_weakness： 云资产加固</li><li>safety_protection： 安全防护提升</li><li>optimize： 深度优化</li></ul>
     * @param DispositionType <p>边界管控</p><p>枚举值：</p><ul><li>emergency： 紧急风险治理</li><li>expose： 边界管控</li><li>asset_weakness： 云资产加固</li><li>safety_protection： 安全防护提升</li><li>optimize： 深度优化</li></ul>
     */
    public void setDispositionType(String DispositionType) {
        this.DispositionType = DispositionType;
    }

    public RiskRuleInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleInfo(RiskRuleInfo source) {
        if (source.RuleID != null) {
            this.RuleID = new String(source.RuleID);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.RiskTitle != null) {
            this.RiskTitle = new String(source.RiskTitle);
        }
        if (source.CheckType != null) {
            this.CheckType = new String(source.CheckType);
        }
        if (source.RiskLevel != null) {
            this.RiskLevel = new String(source.RiskLevel);
        }
        if (source.RiskInfluence != null) {
            this.RiskInfluence = new String(source.RiskInfluence);
        }
        if (source.RiskFixAdvance != null) {
            this.RiskFixAdvance = new String(source.RiskFixAdvance);
        }
        if (source.DispositionType != null) {
            this.DispositionType = new String(source.DispositionType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleID", this.RuleID);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "RiskTitle", this.RiskTitle);
        this.setParamSimple(map, prefix + "CheckType", this.CheckType);
        this.setParamSimple(map, prefix + "RiskLevel", this.RiskLevel);
        this.setParamSimple(map, prefix + "RiskInfluence", this.RiskInfluence);
        this.setParamSimple(map, prefix + "RiskFixAdvance", this.RiskFixAdvance);
        this.setParamSimple(map, prefix + "DispositionType", this.DispositionType);

    }
}

