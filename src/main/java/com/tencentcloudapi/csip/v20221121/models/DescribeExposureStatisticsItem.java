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

public class DescribeExposureStatisticsItem extends AbstractModel {

    /**
    * <p>风险标题</p>
    */
    @SerializedName("Title")
    @Expose
    private String Title;

    /**
    * <p>风险等级</p><p>枚举值：</p><ul><li>emergency： 紧急</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
    */
    @SerializedName("Severity")
    @Expose
    private String Severity;

    /**
    * <p>风险类型</p><p>枚举值：</p><ul><li>backendhost_high_baseline_risk： 边界后端主机存在弱口令或未授权访问</li><li>all_port_open： 全端口对公网开放</li><li>use_high_risk_port： 使用了高危的端口号</li><li>port_range_open： 按端口范围对公网开放</li><li>waf_access_no_acl： 已接入Waf,未配置回源ACL</li><li>use_unstandard_port： 使用了非标的端口号</li><li>unknown_asset： 发现影子资产</li><li>unaccess_asset： 资产当前无法访问</li></ul>
    */
    @SerializedName("RuleType")
    @Expose
    private String RuleType;

    /**
    * <p>关联风险数量</p>
    */
    @SerializedName("RiskCount")
    @Expose
    private Long RiskCount;

    /**
     * Get <p>风险标题</p> 
     * @return Title <p>风险标题</p>
     */
    public String getTitle() {
        return this.Title;
    }

    /**
     * Set <p>风险标题</p>
     * @param Title <p>风险标题</p>
     */
    public void setTitle(String Title) {
        this.Title = Title;
    }

    /**
     * Get <p>风险等级</p><p>枚举值：</p><ul><li>emergency： 紧急</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul> 
     * @return Severity <p>风险等级</p><p>枚举值：</p><ul><li>emergency： 紧急</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public String getSeverity() {
        return this.Severity;
    }

    /**
     * Set <p>风险等级</p><p>枚举值：</p><ul><li>emergency： 紧急</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     * @param Severity <p>风险等级</p><p>枚举值：</p><ul><li>emergency： 紧急</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public void setSeverity(String Severity) {
        this.Severity = Severity;
    }

    /**
     * Get <p>风险类型</p><p>枚举值：</p><ul><li>backendhost_high_baseline_risk： 边界后端主机存在弱口令或未授权访问</li><li>all_port_open： 全端口对公网开放</li><li>use_high_risk_port： 使用了高危的端口号</li><li>port_range_open： 按端口范围对公网开放</li><li>waf_access_no_acl： 已接入Waf,未配置回源ACL</li><li>use_unstandard_port： 使用了非标的端口号</li><li>unknown_asset： 发现影子资产</li><li>unaccess_asset： 资产当前无法访问</li></ul> 
     * @return RuleType <p>风险类型</p><p>枚举值：</p><ul><li>backendhost_high_baseline_risk： 边界后端主机存在弱口令或未授权访问</li><li>all_port_open： 全端口对公网开放</li><li>use_high_risk_port： 使用了高危的端口号</li><li>port_range_open： 按端口范围对公网开放</li><li>waf_access_no_acl： 已接入Waf,未配置回源ACL</li><li>use_unstandard_port： 使用了非标的端口号</li><li>unknown_asset： 发现影子资产</li><li>unaccess_asset： 资产当前无法访问</li></ul>
     */
    public String getRuleType() {
        return this.RuleType;
    }

    /**
     * Set <p>风险类型</p><p>枚举值：</p><ul><li>backendhost_high_baseline_risk： 边界后端主机存在弱口令或未授权访问</li><li>all_port_open： 全端口对公网开放</li><li>use_high_risk_port： 使用了高危的端口号</li><li>port_range_open： 按端口范围对公网开放</li><li>waf_access_no_acl： 已接入Waf,未配置回源ACL</li><li>use_unstandard_port： 使用了非标的端口号</li><li>unknown_asset： 发现影子资产</li><li>unaccess_asset： 资产当前无法访问</li></ul>
     * @param RuleType <p>风险类型</p><p>枚举值：</p><ul><li>backendhost_high_baseline_risk： 边界后端主机存在弱口令或未授权访问</li><li>all_port_open： 全端口对公网开放</li><li>use_high_risk_port： 使用了高危的端口号</li><li>port_range_open： 按端口范围对公网开放</li><li>waf_access_no_acl： 已接入Waf,未配置回源ACL</li><li>use_unstandard_port： 使用了非标的端口号</li><li>unknown_asset： 发现影子资产</li><li>unaccess_asset： 资产当前无法访问</li></ul>
     */
    public void setRuleType(String RuleType) {
        this.RuleType = RuleType;
    }

    /**
     * Get <p>关联风险数量</p> 
     * @return RiskCount <p>关联风险数量</p>
     */
    public Long getRiskCount() {
        return this.RiskCount;
    }

    /**
     * Set <p>关联风险数量</p>
     * @param RiskCount <p>关联风险数量</p>
     */
    public void setRiskCount(Long RiskCount) {
        this.RiskCount = RiskCount;
    }

    public DescribeExposureStatisticsItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeExposureStatisticsItem(DescribeExposureStatisticsItem source) {
        if (source.Title != null) {
            this.Title = new String(source.Title);
        }
        if (source.Severity != null) {
            this.Severity = new String(source.Severity);
        }
        if (source.RuleType != null) {
            this.RuleType = new String(source.RuleType);
        }
        if (source.RiskCount != null) {
            this.RiskCount = new Long(source.RiskCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Title", this.Title);
        this.setParamSimple(map, prefix + "Severity", this.Severity);
        this.setParamSimple(map, prefix + "RuleType", this.RuleType);
        this.setParamSimple(map, prefix + "RiskCount", this.RiskCount);

    }
}

