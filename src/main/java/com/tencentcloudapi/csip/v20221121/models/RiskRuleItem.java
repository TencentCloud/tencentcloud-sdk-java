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

public class RiskRuleItem extends AbstractModel {

    /**
    * <p>风险检查项ID</p>
    */
    @SerializedName("ItemId")
    @Expose
    private String ItemId;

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
    * <p>实例类型名称</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>风险名称</p>
    */
    @SerializedName("RiskTitle")
    @Expose
    private String RiskTitle;

    /**
    * <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 鉴权管控</li></ul>
    */
    @SerializedName("CheckType")
    @Expose
    private String CheckType;

    /**
    * <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
    */
    @SerializedName("Severity")
    @Expose
    private String Severity;

    /**
    * <p>风险危害</p>
    */
    @SerializedName("RiskInfluence")
    @Expose
    private String RiskInfluence;

    /**
     * Get <p>风险检查项ID</p> 
     * @return ItemId <p>风险检查项ID</p>
     */
    public String getItemId() {
        return this.ItemId;
    }

    /**
     * Set <p>风险检查项ID</p>
     * @param ItemId <p>风险检查项ID</p>
     */
    public void setItemId(String ItemId) {
        this.ItemId = ItemId;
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
     * Get <p>实例类型名称</p> 
     * @return InstanceName <p>实例类型名称</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例类型名称</p>
     * @param InstanceName <p>实例类型名称</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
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
     * Get <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 鉴权管控</li></ul> 
     * @return CheckType <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 鉴权管控</li></ul>
     */
    public String getCheckType() {
        return this.CheckType;
    }

    /**
     * Set <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 鉴权管控</li></ul>
     * @param CheckType <p>检查类型</p><p>枚举值：</p><ul><li>network_security： 网络安全</li><li>data_security： 数据安全</li><li>account_security： 账号安全</li><li>basic_security： 基础安全</li><li>security_audit： 安全审计</li><li>config_security： 配置安全</li><li>auth_control： 鉴权管控</li><li>permission_control： 鉴权管控</li></ul>
     */
    public void setCheckType(String CheckType) {
        this.CheckType = CheckType;
    }

    /**
     * Get <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul> 
     * @return Severity <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public String getSeverity() {
        return this.Severity;
    }

    /**
     * Set <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     * @param Severity <p>风险等级</p><p>枚举值：</p><ul><li>critical： 严重</li><li>high： 高</li><li>medium： 中</li><li>low： 低</li></ul>
     */
    public void setSeverity(String Severity) {
        this.Severity = Severity;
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

    public RiskRuleItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RiskRuleItem(RiskRuleItem source) {
        if (source.ItemId != null) {
            this.ItemId = new String(source.ItemId);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.RiskTitle != null) {
            this.RiskTitle = new String(source.RiskTitle);
        }
        if (source.CheckType != null) {
            this.CheckType = new String(source.CheckType);
        }
        if (source.Severity != null) {
            this.Severity = new String(source.Severity);
        }
        if (source.RiskInfluence != null) {
            this.RiskInfluence = new String(source.RiskInfluence);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ItemId", this.ItemId);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "RiskTitle", this.RiskTitle);
        this.setParamSimple(map, prefix + "CheckType", this.CheckType);
        this.setParamSimple(map, prefix + "Severity", this.Severity);
        this.setParamSimple(map, prefix + "RiskInfluence", this.RiskInfluence);

    }
}

