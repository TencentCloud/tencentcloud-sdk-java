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

public class VulFixRecommendItem extends AbstractModel {

    /**
    * 漏洞ID
    */
    @SerializedName("VulId")
    @Expose
    private Long VulId;

    /**
    * 漏洞名称
    */
    @SerializedName("VulName")
    @Expose
    private String VulName;

    /**
    * CVE编号
    */
    @SerializedName("CveId")
    @Expose
    private String CveId;

    /**
    * 是否为当前待修复的漏洞。
true 时前端展示「当前漏洞」标签，且该行不可取消勾选
    */
    @SerializedName("IsCurrent")
    @Expose
    private Boolean IsCurrent;

    /**
    * 影响主机数，已与请求参数 InstanceIds 取交集
    */
    @SerializedName("AffectedHostCount")
    @Expose
    private Long AffectedHostCount;

    /**
    * 影响组件数，已限制在当前漏洞的组件范围内
    */
    @SerializedName("AffectedComponentCount")
    @Expose
    private Long AffectedComponentCount;

    /**
    * 影响主机实例ID列表，已与请求参数 InstanceIds 取交集，调用 CreateVulFixTask 时可直接作为该漏洞的修复资产范围
    */
    @SerializedName("InstanceIds")
    @Expose
    private String [] InstanceIds;

    /**
    * 影响组件名称列表，已限制在当前漏洞的组件范围内
    */
    @SerializedName("Components")
    @Expose
    private String [] Components;

    /**
    * 修复后是否需要重启系统
    */
    @SerializedName("NeedReboot")
    @Expose
    private Boolean NeedReboot;

    /**
     * Get 漏洞ID 
     * @return VulId 漏洞ID
     */
    public Long getVulId() {
        return this.VulId;
    }

    /**
     * Set 漏洞ID
     * @param VulId 漏洞ID
     */
    public void setVulId(Long VulId) {
        this.VulId = VulId;
    }

    /**
     * Get 漏洞名称 
     * @return VulName 漏洞名称
     */
    public String getVulName() {
        return this.VulName;
    }

    /**
     * Set 漏洞名称
     * @param VulName 漏洞名称
     */
    public void setVulName(String VulName) {
        this.VulName = VulName;
    }

    /**
     * Get CVE编号 
     * @return CveId CVE编号
     */
    public String getCveId() {
        return this.CveId;
    }

    /**
     * Set CVE编号
     * @param CveId CVE编号
     */
    public void setCveId(String CveId) {
        this.CveId = CveId;
    }

    /**
     * Get 是否为当前待修复的漏洞。
true 时前端展示「当前漏洞」标签，且该行不可取消勾选 
     * @return IsCurrent 是否为当前待修复的漏洞。
true 时前端展示「当前漏洞」标签，且该行不可取消勾选
     */
    public Boolean getIsCurrent() {
        return this.IsCurrent;
    }

    /**
     * Set 是否为当前待修复的漏洞。
true 时前端展示「当前漏洞」标签，且该行不可取消勾选
     * @param IsCurrent 是否为当前待修复的漏洞。
true 时前端展示「当前漏洞」标签，且该行不可取消勾选
     */
    public void setIsCurrent(Boolean IsCurrent) {
        this.IsCurrent = IsCurrent;
    }

    /**
     * Get 影响主机数，已与请求参数 InstanceIds 取交集 
     * @return AffectedHostCount 影响主机数，已与请求参数 InstanceIds 取交集
     */
    public Long getAffectedHostCount() {
        return this.AffectedHostCount;
    }

    /**
     * Set 影响主机数，已与请求参数 InstanceIds 取交集
     * @param AffectedHostCount 影响主机数，已与请求参数 InstanceIds 取交集
     */
    public void setAffectedHostCount(Long AffectedHostCount) {
        this.AffectedHostCount = AffectedHostCount;
    }

    /**
     * Get 影响组件数，已限制在当前漏洞的组件范围内 
     * @return AffectedComponentCount 影响组件数，已限制在当前漏洞的组件范围内
     */
    public Long getAffectedComponentCount() {
        return this.AffectedComponentCount;
    }

    /**
     * Set 影响组件数，已限制在当前漏洞的组件范围内
     * @param AffectedComponentCount 影响组件数，已限制在当前漏洞的组件范围内
     */
    public void setAffectedComponentCount(Long AffectedComponentCount) {
        this.AffectedComponentCount = AffectedComponentCount;
    }

    /**
     * Get 影响主机实例ID列表，已与请求参数 InstanceIds 取交集，调用 CreateVulFixTask 时可直接作为该漏洞的修复资产范围 
     * @return InstanceIds 影响主机实例ID列表，已与请求参数 InstanceIds 取交集，调用 CreateVulFixTask 时可直接作为该漏洞的修复资产范围
     */
    public String [] getInstanceIds() {
        return this.InstanceIds;
    }

    /**
     * Set 影响主机实例ID列表，已与请求参数 InstanceIds 取交集，调用 CreateVulFixTask 时可直接作为该漏洞的修复资产范围
     * @param InstanceIds 影响主机实例ID列表，已与请求参数 InstanceIds 取交集，调用 CreateVulFixTask 时可直接作为该漏洞的修复资产范围
     */
    public void setInstanceIds(String [] InstanceIds) {
        this.InstanceIds = InstanceIds;
    }

    /**
     * Get 影响组件名称列表，已限制在当前漏洞的组件范围内 
     * @return Components 影响组件名称列表，已限制在当前漏洞的组件范围内
     */
    public String [] getComponents() {
        return this.Components;
    }

    /**
     * Set 影响组件名称列表，已限制在当前漏洞的组件范围内
     * @param Components 影响组件名称列表，已限制在当前漏洞的组件范围内
     */
    public void setComponents(String [] Components) {
        this.Components = Components;
    }

    /**
     * Get 修复后是否需要重启系统 
     * @return NeedReboot 修复后是否需要重启系统
     */
    public Boolean getNeedReboot() {
        return this.NeedReboot;
    }

    /**
     * Set 修复后是否需要重启系统
     * @param NeedReboot 修复后是否需要重启系统
     */
    public void setNeedReboot(Boolean NeedReboot) {
        this.NeedReboot = NeedReboot;
    }

    public VulFixRecommendItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VulFixRecommendItem(VulFixRecommendItem source) {
        if (source.VulId != null) {
            this.VulId = new Long(source.VulId);
        }
        if (source.VulName != null) {
            this.VulName = new String(source.VulName);
        }
        if (source.CveId != null) {
            this.CveId = new String(source.CveId);
        }
        if (source.IsCurrent != null) {
            this.IsCurrent = new Boolean(source.IsCurrent);
        }
        if (source.AffectedHostCount != null) {
            this.AffectedHostCount = new Long(source.AffectedHostCount);
        }
        if (source.AffectedComponentCount != null) {
            this.AffectedComponentCount = new Long(source.AffectedComponentCount);
        }
        if (source.InstanceIds != null) {
            this.InstanceIds = new String[source.InstanceIds.length];
            for (int i = 0; i < source.InstanceIds.length; i++) {
                this.InstanceIds[i] = new String(source.InstanceIds[i]);
            }
        }
        if (source.Components != null) {
            this.Components = new String[source.Components.length];
            for (int i = 0; i < source.Components.length; i++) {
                this.Components[i] = new String(source.Components[i]);
            }
        }
        if (source.NeedReboot != null) {
            this.NeedReboot = new Boolean(source.NeedReboot);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "VulId", this.VulId);
        this.setParamSimple(map, prefix + "VulName", this.VulName);
        this.setParamSimple(map, prefix + "CveId", this.CveId);
        this.setParamSimple(map, prefix + "IsCurrent", this.IsCurrent);
        this.setParamSimple(map, prefix + "AffectedHostCount", this.AffectedHostCount);
        this.setParamSimple(map, prefix + "AffectedComponentCount", this.AffectedComponentCount);
        this.setParamArraySimple(map, prefix + "InstanceIds.", this.InstanceIds);
        this.setParamArraySimple(map, prefix + "Components.", this.Components);
        this.setParamSimple(map, prefix + "NeedReboot", this.NeedReboot);

    }
}

