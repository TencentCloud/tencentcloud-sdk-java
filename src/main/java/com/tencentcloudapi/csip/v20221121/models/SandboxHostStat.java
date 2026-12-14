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

public class SandboxHostStat extends AbstractModel {

    /**
    * <p>沙箱模块名</p><p>枚举值：</p><ul><li>ACL：访问控制</li><li>DLP：数据防泄漏</li><li>LLM_AUDIT：LLM 审计</li></ul>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>该模块规则在本主机的生效状态</p><p>枚举值：</p><ul><li>ON：有已开启规则覆盖该主机</li><li>OFF：无已开启规则覆盖该主机</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>覆盖该主机的主机规则数（未删除，含已关闭）</p>
    */
    @SerializedName("RuleCount")
    @Expose
    private Long RuleCount;

    /**
    * <p>该主机的未处理告警数</p>
    */
    @SerializedName("AlertCount")
    @Expose
    private Long AlertCount;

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
     * Get <p>该模块规则在本主机的生效状态</p><p>枚举值：</p><ul><li>ON：有已开启规则覆盖该主机</li><li>OFF：无已开启规则覆盖该主机</li></ul> 
     * @return Status <p>该模块规则在本主机的生效状态</p><p>枚举值：</p><ul><li>ON：有已开启规则覆盖该主机</li><li>OFF：无已开启规则覆盖该主机</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>该模块规则在本主机的生效状态</p><p>枚举值：</p><ul><li>ON：有已开启规则覆盖该主机</li><li>OFF：无已开启规则覆盖该主机</li></ul>
     * @param Status <p>该模块规则在本主机的生效状态</p><p>枚举值：</p><ul><li>ON：有已开启规则覆盖该主机</li><li>OFF：无已开启规则覆盖该主机</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>覆盖该主机的主机规则数（未删除，含已关闭）</p> 
     * @return RuleCount <p>覆盖该主机的主机规则数（未删除，含已关闭）</p>
     */
    public Long getRuleCount() {
        return this.RuleCount;
    }

    /**
     * Set <p>覆盖该主机的主机规则数（未删除，含已关闭）</p>
     * @param RuleCount <p>覆盖该主机的主机规则数（未删除，含已关闭）</p>
     */
    public void setRuleCount(Long RuleCount) {
        this.RuleCount = RuleCount;
    }

    /**
     * Get <p>该主机的未处理告警数</p> 
     * @return AlertCount <p>该主机的未处理告警数</p>
     */
    public Long getAlertCount() {
        return this.AlertCount;
    }

    /**
     * Set <p>该主机的未处理告警数</p>
     * @param AlertCount <p>该主机的未处理告警数</p>
     */
    public void setAlertCount(Long AlertCount) {
        this.AlertCount = AlertCount;
    }

    public SandboxHostStat() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SandboxHostStat(SandboxHostStat source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.RuleCount != null) {
            this.RuleCount = new Long(source.RuleCount);
        }
        if (source.AlertCount != null) {
            this.AlertCount = new Long(source.AlertCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RuleCount", this.RuleCount);
        this.setParamSimple(map, prefix + "AlertCount", this.AlertCount);

    }
}

