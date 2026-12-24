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

public class ModifyOrganizationAutoShareConfigRequest extends AbstractModel {

    /**
    * <p>自动共享开关。true 表示开启或修改自动共享配置，false 表示关闭自动共享。<br>补充说明：关闭时仅可传入 Enabled=false，传入其他字段返回参数错误；关闭仅停止后续自动共享，不撤销已产生的共享。</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>作为共享来源的订单账号 AppID。<br>补充说明：Enabled 为 true 时必填，且需为当前集团的管理员或委派管理员账号、可管理全部集团成员（仅管理部分成员的委派管理员不可选），可通过 DescribeOrganizationAutoShareConfig 接口获取。</p>
    */
    @SerializedName("OwnerAppID")
    @Expose
    private Long OwnerAppID;

    /**
    * <p>自动共享的账号范围。取值：<br>ALL：全部集团账号<br>ADMIN：管理员和委派管理员<br>补充说明：Enabled 为 true 时必填。</p>
    */
    @SerializedName("AccountScope")
    @Expose
    private String AccountScope;

    /**
    * <p>开启自动共享的计费模块列表<br>枚举值：<br>AKSK：云API异常监测<br>DNS：DNS威胁监测<br>SDL：日志分析<br>DSPM：数据安全态势管理<br>CSPM：云安全态势管理<br>CWP：主机安全<br>IMAGE_SCAN：容器镜像扫描<br>CONTAINER：容器安全<br>NET_SCAN：网络漏洞扫描<br>RASP: 应用防护<br>补充说明：Enabled 为 true 时必填，至少传入一项，最多 9 项，不支持重复；同一订单表的模块不可同时传入。COS 审计不支持集团自动共享，请通过 ModifyCosAuditMonitorAccount 接口维护共享。</p>
    */
    @SerializedName("ModuleList")
    @Expose
    private String [] ModuleList;

    /**
     * Get <p>自动共享开关。true 表示开启或修改自动共享配置，false 表示关闭自动共享。<br>补充说明：关闭时仅可传入 Enabled=false，传入其他字段返回参数错误；关闭仅停止后续自动共享，不撤销已产生的共享。</p> 
     * @return Enabled <p>自动共享开关。true 表示开启或修改自动共享配置，false 表示关闭自动共享。<br>补充说明：关闭时仅可传入 Enabled=false，传入其他字段返回参数错误；关闭仅停止后续自动共享，不撤销已产生的共享。</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>自动共享开关。true 表示开启或修改自动共享配置，false 表示关闭自动共享。<br>补充说明：关闭时仅可传入 Enabled=false，传入其他字段返回参数错误；关闭仅停止后续自动共享，不撤销已产生的共享。</p>
     * @param Enabled <p>自动共享开关。true 表示开启或修改自动共享配置，false 表示关闭自动共享。<br>补充说明：关闭时仅可传入 Enabled=false，传入其他字段返回参数错误；关闭仅停止后续自动共享，不撤销已产生的共享。</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>作为共享来源的订单账号 AppID。<br>补充说明：Enabled 为 true 时必填，且需为当前集团的管理员或委派管理员账号、可管理全部集团成员（仅管理部分成员的委派管理员不可选），可通过 DescribeOrganizationAutoShareConfig 接口获取。</p> 
     * @return OwnerAppID <p>作为共享来源的订单账号 AppID。<br>补充说明：Enabled 为 true 时必填，且需为当前集团的管理员或委派管理员账号、可管理全部集团成员（仅管理部分成员的委派管理员不可选），可通过 DescribeOrganizationAutoShareConfig 接口获取。</p>
     */
    public Long getOwnerAppID() {
        return this.OwnerAppID;
    }

    /**
     * Set <p>作为共享来源的订单账号 AppID。<br>补充说明：Enabled 为 true 时必填，且需为当前集团的管理员或委派管理员账号、可管理全部集团成员（仅管理部分成员的委派管理员不可选），可通过 DescribeOrganizationAutoShareConfig 接口获取。</p>
     * @param OwnerAppID <p>作为共享来源的订单账号 AppID。<br>补充说明：Enabled 为 true 时必填，且需为当前集团的管理员或委派管理员账号、可管理全部集团成员（仅管理部分成员的委派管理员不可选），可通过 DescribeOrganizationAutoShareConfig 接口获取。</p>
     */
    public void setOwnerAppID(Long OwnerAppID) {
        this.OwnerAppID = OwnerAppID;
    }

    /**
     * Get <p>自动共享的账号范围。取值：<br>ALL：全部集团账号<br>ADMIN：管理员和委派管理员<br>补充说明：Enabled 为 true 时必填。</p> 
     * @return AccountScope <p>自动共享的账号范围。取值：<br>ALL：全部集团账号<br>ADMIN：管理员和委派管理员<br>补充说明：Enabled 为 true 时必填。</p>
     */
    public String getAccountScope() {
        return this.AccountScope;
    }

    /**
     * Set <p>自动共享的账号范围。取值：<br>ALL：全部集团账号<br>ADMIN：管理员和委派管理员<br>补充说明：Enabled 为 true 时必填。</p>
     * @param AccountScope <p>自动共享的账号范围。取值：<br>ALL：全部集团账号<br>ADMIN：管理员和委派管理员<br>补充说明：Enabled 为 true 时必填。</p>
     */
    public void setAccountScope(String AccountScope) {
        this.AccountScope = AccountScope;
    }

    /**
     * Get <p>开启自动共享的计费模块列表<br>枚举值：<br>AKSK：云API异常监测<br>DNS：DNS威胁监测<br>SDL：日志分析<br>DSPM：数据安全态势管理<br>CSPM：云安全态势管理<br>CWP：主机安全<br>IMAGE_SCAN：容器镜像扫描<br>CONTAINER：容器安全<br>NET_SCAN：网络漏洞扫描<br>RASP: 应用防护<br>补充说明：Enabled 为 true 时必填，至少传入一项，最多 9 项，不支持重复；同一订单表的模块不可同时传入。COS 审计不支持集团自动共享，请通过 ModifyCosAuditMonitorAccount 接口维护共享。</p> 
     * @return ModuleList <p>开启自动共享的计费模块列表<br>枚举值：<br>AKSK：云API异常监测<br>DNS：DNS威胁监测<br>SDL：日志分析<br>DSPM：数据安全态势管理<br>CSPM：云安全态势管理<br>CWP：主机安全<br>IMAGE_SCAN：容器镜像扫描<br>CONTAINER：容器安全<br>NET_SCAN：网络漏洞扫描<br>RASP: 应用防护<br>补充说明：Enabled 为 true 时必填，至少传入一项，最多 9 项，不支持重复；同一订单表的模块不可同时传入。COS 审计不支持集团自动共享，请通过 ModifyCosAuditMonitorAccount 接口维护共享。</p>
     */
    public String [] getModuleList() {
        return this.ModuleList;
    }

    /**
     * Set <p>开启自动共享的计费模块列表<br>枚举值：<br>AKSK：云API异常监测<br>DNS：DNS威胁监测<br>SDL：日志分析<br>DSPM：数据安全态势管理<br>CSPM：云安全态势管理<br>CWP：主机安全<br>IMAGE_SCAN：容器镜像扫描<br>CONTAINER：容器安全<br>NET_SCAN：网络漏洞扫描<br>RASP: 应用防护<br>补充说明：Enabled 为 true 时必填，至少传入一项，最多 9 项，不支持重复；同一订单表的模块不可同时传入。COS 审计不支持集团自动共享，请通过 ModifyCosAuditMonitorAccount 接口维护共享。</p>
     * @param ModuleList <p>开启自动共享的计费模块列表<br>枚举值：<br>AKSK：云API异常监测<br>DNS：DNS威胁监测<br>SDL：日志分析<br>DSPM：数据安全态势管理<br>CSPM：云安全态势管理<br>CWP：主机安全<br>IMAGE_SCAN：容器镜像扫描<br>CONTAINER：容器安全<br>NET_SCAN：网络漏洞扫描<br>RASP: 应用防护<br>补充说明：Enabled 为 true 时必填，至少传入一项，最多 9 项，不支持重复；同一订单表的模块不可同时传入。COS 审计不支持集团自动共享，请通过 ModifyCosAuditMonitorAccount 接口维护共享。</p>
     */
    public void setModuleList(String [] ModuleList) {
        this.ModuleList = ModuleList;
    }

    public ModifyOrganizationAutoShareConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyOrganizationAutoShareConfigRequest(ModifyOrganizationAutoShareConfigRequest source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.OwnerAppID != null) {
            this.OwnerAppID = new Long(source.OwnerAppID);
        }
        if (source.AccountScope != null) {
            this.AccountScope = new String(source.AccountScope);
        }
        if (source.ModuleList != null) {
            this.ModuleList = new String[source.ModuleList.length];
            for (int i = 0; i < source.ModuleList.length; i++) {
                this.ModuleList[i] = new String(source.ModuleList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "OwnerAppID", this.OwnerAppID);
        this.setParamSimple(map, prefix + "AccountScope", this.AccountScope);
        this.setParamArraySimple(map, prefix + "ModuleList.", this.ModuleList);

    }
}

