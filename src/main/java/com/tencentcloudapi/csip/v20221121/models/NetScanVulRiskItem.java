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

public class NetScanVulRiskItem extends AbstractModel {

    /**
    * <p>资产类型</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>实例名称</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>首次发现时间</p>
    */
    @SerializedName("FirstFindTime")
    @Expose
    private String FirstFindTime;

    /**
    * <p>最近发现时间</p>
    */
    @SerializedName("LastFindTime")
    @Expose
    private String LastFindTime;

    /**
    * <p>云账号</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>appid</p>
    */
    @SerializedName("Appid")
    @Expose
    private Long Appid;

    /**
    * <p>处理状态</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>漏洞名称</p>
    */
    @SerializedName("VulName")
    @Expose
    private String VulName;

    /**
    * <p>漏洞地址</p>
    */
    @SerializedName("VulUrl")
    @Expose
    private String VulUrl;

    /**
    * <p>AI研判</p>
    */
    @SerializedName("AIJudge")
    @Expose
    private String AIJudge;

    /**
    * <p>漏洞详情</p>
    */
    @SerializedName("VulDetail")
    @Expose
    private String VulDetail;

    /**
    * <p>风险等级</p>
    */
    @SerializedName("RiskLevel")
    @Expose
    private String RiskLevel;

    /**
    * <p>风险ID</p>
    */
    @SerializedName("RiskId")
    @Expose
    private String RiskId;

    /**
    * <p>EM风险ID</p>
    */
    @SerializedName("EmRiskId")
    @Expose
    private Long EmRiskId;

    /**
    * <p>主机信息，IP或域名</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>端口</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>云厂商</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>资产类型图标</p>
    */
    @SerializedName("AssetTypeIconURL")
    @Expose
    private String AssetTypeIconURL;

    /**
     * Get <p>资产类型</p> 
     * @return InstanceType <p>资产类型</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>资产类型</p>
     * @param InstanceType <p>资产类型</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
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
     * Get <p>首次发现时间</p> 
     * @return FirstFindTime <p>首次发现时间</p>
     */
    public String getFirstFindTime() {
        return this.FirstFindTime;
    }

    /**
     * Set <p>首次发现时间</p>
     * @param FirstFindTime <p>首次发现时间</p>
     */
    public void setFirstFindTime(String FirstFindTime) {
        this.FirstFindTime = FirstFindTime;
    }

    /**
     * Get <p>最近发现时间</p> 
     * @return LastFindTime <p>最近发现时间</p>
     */
    public String getLastFindTime() {
        return this.LastFindTime;
    }

    /**
     * Set <p>最近发现时间</p>
     * @param LastFindTime <p>最近发现时间</p>
     */
    public void setLastFindTime(String LastFindTime) {
        this.LastFindTime = LastFindTime;
    }

    /**
     * Get <p>云账号</p> 
     * @return Uin <p>云账号</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>云账号</p>
     * @param Uin <p>云账号</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>appid</p> 
     * @return Appid <p>appid</p>
     */
    public Long getAppid() {
        return this.Appid;
    }

    /**
     * Set <p>appid</p>
     * @param Appid <p>appid</p>
     */
    public void setAppid(Long Appid) {
        this.Appid = Appid;
    }

    /**
     * Get <p>处理状态</p> 
     * @return Status <p>处理状态</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>处理状态</p>
     * @param Status <p>处理状态</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>漏洞名称</p> 
     * @return VulName <p>漏洞名称</p>
     */
    public String getVulName() {
        return this.VulName;
    }

    /**
     * Set <p>漏洞名称</p>
     * @param VulName <p>漏洞名称</p>
     */
    public void setVulName(String VulName) {
        this.VulName = VulName;
    }

    /**
     * Get <p>漏洞地址</p> 
     * @return VulUrl <p>漏洞地址</p>
     */
    public String getVulUrl() {
        return this.VulUrl;
    }

    /**
     * Set <p>漏洞地址</p>
     * @param VulUrl <p>漏洞地址</p>
     */
    public void setVulUrl(String VulUrl) {
        this.VulUrl = VulUrl;
    }

    /**
     * Get <p>AI研判</p> 
     * @return AIJudge <p>AI研判</p>
     */
    public String getAIJudge() {
        return this.AIJudge;
    }

    /**
     * Set <p>AI研判</p>
     * @param AIJudge <p>AI研判</p>
     */
    public void setAIJudge(String AIJudge) {
        this.AIJudge = AIJudge;
    }

    /**
     * Get <p>漏洞详情</p> 
     * @return VulDetail <p>漏洞详情</p>
     */
    public String getVulDetail() {
        return this.VulDetail;
    }

    /**
     * Set <p>漏洞详情</p>
     * @param VulDetail <p>漏洞详情</p>
     */
    public void setVulDetail(String VulDetail) {
        this.VulDetail = VulDetail;
    }

    /**
     * Get <p>风险等级</p> 
     * @return RiskLevel <p>风险等级</p>
     */
    public String getRiskLevel() {
        return this.RiskLevel;
    }

    /**
     * Set <p>风险等级</p>
     * @param RiskLevel <p>风险等级</p>
     */
    public void setRiskLevel(String RiskLevel) {
        this.RiskLevel = RiskLevel;
    }

    /**
     * Get <p>风险ID</p> 
     * @return RiskId <p>风险ID</p>
     */
    public String getRiskId() {
        return this.RiskId;
    }

    /**
     * Set <p>风险ID</p>
     * @param RiskId <p>风险ID</p>
     */
    public void setRiskId(String RiskId) {
        this.RiskId = RiskId;
    }

    /**
     * Get <p>EM风险ID</p> 
     * @return EmRiskId <p>EM风险ID</p>
     */
    public Long getEmRiskId() {
        return this.EmRiskId;
    }

    /**
     * Set <p>EM风险ID</p>
     * @param EmRiskId <p>EM风险ID</p>
     */
    public void setEmRiskId(Long EmRiskId) {
        this.EmRiskId = EmRiskId;
    }

    /**
     * Get <p>主机信息，IP或域名</p> 
     * @return Host <p>主机信息，IP或域名</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>主机信息，IP或域名</p>
     * @param Host <p>主机信息，IP或域名</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>端口</p> 
     * @return Port <p>端口</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>端口</p>
     * @param Port <p>端口</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>云厂商</p> 
     * @return Provider <p>云厂商</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>云厂商</p>
     * @param Provider <p>云厂商</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>资产类型图标</p> 
     * @return AssetTypeIconURL <p>资产类型图标</p>
     */
    public String getAssetTypeIconURL() {
        return this.AssetTypeIconURL;
    }

    /**
     * Set <p>资产类型图标</p>
     * @param AssetTypeIconURL <p>资产类型图标</p>
     */
    public void setAssetTypeIconURL(String AssetTypeIconURL) {
        this.AssetTypeIconURL = AssetTypeIconURL;
    }

    public NetScanVulRiskItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NetScanVulRiskItem(NetScanVulRiskItem source) {
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.FirstFindTime != null) {
            this.FirstFindTime = new String(source.FirstFindTime);
        }
        if (source.LastFindTime != null) {
            this.LastFindTime = new String(source.LastFindTime);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.Appid != null) {
            this.Appid = new Long(source.Appid);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.VulName != null) {
            this.VulName = new String(source.VulName);
        }
        if (source.VulUrl != null) {
            this.VulUrl = new String(source.VulUrl);
        }
        if (source.AIJudge != null) {
            this.AIJudge = new String(source.AIJudge);
        }
        if (source.VulDetail != null) {
            this.VulDetail = new String(source.VulDetail);
        }
        if (source.RiskLevel != null) {
            this.RiskLevel = new String(source.RiskLevel);
        }
        if (source.RiskId != null) {
            this.RiskId = new String(source.RiskId);
        }
        if (source.EmRiskId != null) {
            this.EmRiskId = new Long(source.EmRiskId);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.AssetTypeIconURL != null) {
            this.AssetTypeIconURL = new String(source.AssetTypeIconURL);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "FirstFindTime", this.FirstFindTime);
        this.setParamSimple(map, prefix + "LastFindTime", this.LastFindTime);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "Appid", this.Appid);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "VulName", this.VulName);
        this.setParamSimple(map, prefix + "VulUrl", this.VulUrl);
        this.setParamSimple(map, prefix + "AIJudge", this.AIJudge);
        this.setParamSimple(map, prefix + "VulDetail", this.VulDetail);
        this.setParamSimple(map, prefix + "RiskLevel", this.RiskLevel);
        this.setParamSimple(map, prefix + "RiskId", this.RiskId);
        this.setParamSimple(map, prefix + "EmRiskId", this.EmRiskId);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "AssetTypeIconURL", this.AssetTypeIconURL);

    }
}

