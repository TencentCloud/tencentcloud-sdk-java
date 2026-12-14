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

public class SandboxStat extends AbstractModel {

    /**
    * <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>已开启规则数</p>
    */
    @SerializedName("RuleEnabledCount")
    @Expose
    private Long RuleEnabledCount;

    /**
    * <p>规则总数，即未删除的自定义规则数</p>
    */
    @SerializedName("RuleCount")
    @Expose
    private Long RuleCount;

    /**
    * <p>已生效资产数，即至少被该模块一条已开启的主机规则覆盖的主机数</p>
    */
    @SerializedName("AssetEnabledCount")
    @Expose
    private Long AssetEnabledCount;

    /**
    * <p>资产总数，即 AI Agent 主机数</p>
    */
    @SerializedName("AssetCount")
    @Expose
    private Long AssetCount;

    /**
    * <p>未处理告警数</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

    /**
    * <p>今日新增告警数，按告警首次产生时间统计</p>
    */
    @SerializedName("AlertNewCount")
    @Expose
    private Long AlertNewCount;

    /**
     * Get <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul> 
     * @return Name <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul>
     * @param Name <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>已开启规则数</p> 
     * @return RuleEnabledCount <p>已开启规则数</p>
     */
    public Long getRuleEnabledCount() {
        return this.RuleEnabledCount;
    }

    /**
     * Set <p>已开启规则数</p>
     * @param RuleEnabledCount <p>已开启规则数</p>
     */
    public void setRuleEnabledCount(Long RuleEnabledCount) {
        this.RuleEnabledCount = RuleEnabledCount;
    }

    /**
     * Get <p>规则总数，即未删除的自定义规则数</p> 
     * @return RuleCount <p>规则总数，即未删除的自定义规则数</p>
     */
    public Long getRuleCount() {
        return this.RuleCount;
    }

    /**
     * Set <p>规则总数，即未删除的自定义规则数</p>
     * @param RuleCount <p>规则总数，即未删除的自定义规则数</p>
     */
    public void setRuleCount(Long RuleCount) {
        this.RuleCount = RuleCount;
    }

    /**
     * Get <p>已生效资产数，即至少被该模块一条已开启的主机规则覆盖的主机数</p> 
     * @return AssetEnabledCount <p>已生效资产数，即至少被该模块一条已开启的主机规则覆盖的主机数</p>
     */
    public Long getAssetEnabledCount() {
        return this.AssetEnabledCount;
    }

    /**
     * Set <p>已生效资产数，即至少被该模块一条已开启的主机规则覆盖的主机数</p>
     * @param AssetEnabledCount <p>已生效资产数，即至少被该模块一条已开启的主机规则覆盖的主机数</p>
     */
    public void setAssetEnabledCount(Long AssetEnabledCount) {
        this.AssetEnabledCount = AssetEnabledCount;
    }

    /**
     * Get <p>资产总数，即 AI Agent 主机数</p> 
     * @return AssetCount <p>资产总数，即 AI Agent 主机数</p>
     */
    public Long getAssetCount() {
        return this.AssetCount;
    }

    /**
     * Set <p>资产总数，即 AI Agent 主机数</p>
     * @param AssetCount <p>资产总数，即 AI Agent 主机数</p>
     */
    public void setAssetCount(Long AssetCount) {
        this.AssetCount = AssetCount;
    }

    /**
     * Get <p>未处理告警数</p> 
     * @return AlertCount <p>未处理告警数</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>未处理告警数</p>
     * @param AlertCount <p>未处理告警数</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    /**
     * Get <p>今日新增告警数，按告警首次产生时间统计</p> 
     * @return AlertNewCount <p>今日新增告警数，按告警首次产生时间统计</p>
     */
    public Long getAlertNewCount() {
        return this.AlertNewCount;
    }

    /**
     * Set <p>今日新增告警数，按告警首次产生时间统计</p>
     * @param AlertNewCount <p>今日新增告警数，按告警首次产生时间统计</p>
     */
    public void setAlertNewCount(Long AlertNewCount) {
        this.AlertNewCount = AlertNewCount;
    }

    public SandboxStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SandboxStat(SandboxStat source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.RuleEnabledCount != null) {
            this.RuleEnabledCount = new Long(source.RuleEnabledCount);
        }
        if (source.RuleCount != null) {
            this.RuleCount = new Long(source.RuleCount);
        }
        if (source.AssetEnabledCount != null) {
            this.AssetEnabledCount = new Long(source.AssetEnabledCount);
        }
        if (source.AssetCount != null) {
            this.AssetCount = new Long(source.AssetCount);
        }
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
        if (source.AlertNewCount != null) {
            this.AlertNewCount = new Long(source.AlertNewCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "RuleEnabledCount", this.RuleEnabledCount);
        this.setParamSimple(map, prefix + "RuleCount", this.RuleCount);
        this.setParamSimple(map, prefix + "AssetEnabledCount", this.AssetEnabledCount);
        this.setParamSimple(map, prefix + "AssetCount", this.AssetCount);
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);
        this.setParamSimple(map, prefix + "AlertNewCount", this.AlertNewCount);

    }
}

