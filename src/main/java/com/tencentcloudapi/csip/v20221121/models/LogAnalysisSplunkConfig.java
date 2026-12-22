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

public class LogAnalysisSplunkConfig extends AbstractModel {

    /**
    * <p>网络类型：1内网，2公网</p>
    */
    @SerializedName("NetworkType")
    @Expose
    private Long NetworkType;

    /**
    * <p>服务类型：1clb，2cvm，3云联网，4专线网关</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private Long ServiceType;

    /**
    * <p>目的账号侧HEC的clbVip或外网HEC IP</p>
    */
    @SerializedName("HECIp")
    @Expose
    private String HECIp;

    /**
    * <p>目的账号侧HEC端口</p>
    */
    @SerializedName("HECPort")
    @Expose
    private Long HECPort;

    /**
    * <p>HEC Token</p>
    */
    @SerializedName("HECToken")
    @Expose
    private String HECToken;

    /**
    * <p>自定义 URI</p>
    */
    @SerializedName("CustomUri")
    @Expose
    private String CustomUri;

    /**
    * <p>来源类型</p>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>索引名称</p>
    */
    @SerializedName("IndexName")
    @Expose
    private String IndexName;

    /**
    * <p>目的账号 UIN</p>
    */
    @SerializedName("SPLUNKUin")
    @Expose
    private String SPLUNKUin;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>地域</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>可用区</p>
    */
    @SerializedName("Az")
    @Expose
    private String Az;

    /**
    * <p>所属网络</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>投递状态，1：健康，2：告警，3：异常</p>
    */
    @SerializedName("InstanceStatus")
    @Expose
    private Long InstanceStatus;

    /**
    * <p>认证方式：0空，1ssl</p>
    */
    @SerializedName("AuthType")
    @Expose
    private Long AuthType;

    /**
    * <p>是否启用索引器：0/1</p>
    */
    @SerializedName("EnableIndexer")
    @Expose
    private Long EnableIndexer;

    /**
    * <p>数据来源</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
     * Get <p>网络类型：1内网，2公网</p> 
     * @return NetworkType <p>网络类型：1内网，2公网</p>
     */
    public Long getNetworkType() {
        return this.NetworkType;
    }

    /**
     * Set <p>网络类型：1内网，2公网</p>
     * @param NetworkType <p>网络类型：1内网，2公网</p>
     */
    public void setNetworkType(Long NetworkType) {
        this.NetworkType = NetworkType;
    }

    /**
     * Get <p>服务类型：1clb，2cvm，3云联网，4专线网关</p> 
     * @return ServiceType <p>服务类型：1clb，2cvm，3云联网，4专线网关</p>
     */
    public Long getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>服务类型：1clb，2cvm，3云联网，4专线网关</p>
     * @param ServiceType <p>服务类型：1clb，2cvm，3云联网，4专线网关</p>
     */
    public void setServiceType(Long ServiceType) {
        this.ServiceType = ServiceType;
    }

    /**
     * Get <p>目的账号侧HEC的clbVip或外网HEC IP</p> 
     * @return HECIp <p>目的账号侧HEC的clbVip或外网HEC IP</p>
     */
    public String getHECIp() {
        return this.HECIp;
    }

    /**
     * Set <p>目的账号侧HEC的clbVip或外网HEC IP</p>
     * @param HECIp <p>目的账号侧HEC的clbVip或外网HEC IP</p>
     */
    public void setHECIp(String HECIp) {
        this.HECIp = HECIp;
    }

    /**
     * Get <p>目的账号侧HEC端口</p> 
     * @return HECPort <p>目的账号侧HEC端口</p>
     */
    public Long getHECPort() {
        return this.HECPort;
    }

    /**
     * Set <p>目的账号侧HEC端口</p>
     * @param HECPort <p>目的账号侧HEC端口</p>
     */
    public void setHECPort(Long HECPort) {
        this.HECPort = HECPort;
    }

    /**
     * Get <p>HEC Token</p> 
     * @return HECToken <p>HEC Token</p>
     */
    public String getHECToken() {
        return this.HECToken;
    }

    /**
     * Set <p>HEC Token</p>
     * @param HECToken <p>HEC Token</p>
     */
    public void setHECToken(String HECToken) {
        this.HECToken = HECToken;
    }

    /**
     * Get <p>自定义 URI</p> 
     * @return CustomUri <p>自定义 URI</p>
     */
    public String getCustomUri() {
        return this.CustomUri;
    }

    /**
     * Set <p>自定义 URI</p>
     * @param CustomUri <p>自定义 URI</p>
     */
    public void setCustomUri(String CustomUri) {
        this.CustomUri = CustomUri;
    }

    /**
     * Get <p>来源类型</p> 
     * @return SourceType <p>来源类型</p>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>来源类型</p>
     * @param SourceType <p>来源类型</p>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>索引名称</p> 
     * @return IndexName <p>索引名称</p>
     */
    public String getIndexName() {
        return this.IndexName;
    }

    /**
     * Set <p>索引名称</p>
     * @param IndexName <p>索引名称</p>
     */
    public void setIndexName(String IndexName) {
        this.IndexName = IndexName;
    }

    /**
     * Get <p>目的账号 UIN</p> 
     * @return SPLUNKUin <p>目的账号 UIN</p>
     */
    public String getSPLUNKUin() {
        return this.SPLUNKUin;
    }

    /**
     * Set <p>目的账号 UIN</p>
     * @param SPLUNKUin <p>目的账号 UIN</p>
     */
    public void setSPLUNKUin(String SPLUNKUin) {
        this.SPLUNKUin = SPLUNKUin;
    }

    /**
     * Get <p>地域</p> 
     * @return Region <p>地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
     * @param Region <p>地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>地域</p> 
     * @return Zone <p>地域</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>地域</p>
     * @param Zone <p>地域</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>可用区</p> 
     * @return Az <p>可用区</p>
     */
    public String getAz() {
        return this.Az;
    }

    /**
     * Set <p>可用区</p>
     * @param Az <p>可用区</p>
     */
    public void setAz(String Az) {
        this.Az = Az;
    }

    /**
     * Get <p>所属网络</p> 
     * @return VpcId <p>所属网络</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>所属网络</p>
     * @param VpcId <p>所属网络</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>投递状态，1：健康，2：告警，3：异常</p> 
     * @return InstanceStatus <p>投递状态，1：健康，2：告警，3：异常</p>
     */
    public Long getInstanceStatus() {
        return this.InstanceStatus;
    }

    /**
     * Set <p>投递状态，1：健康，2：告警，3：异常</p>
     * @param InstanceStatus <p>投递状态，1：健康，2：告警，3：异常</p>
     */
    public void setInstanceStatus(Long InstanceStatus) {
        this.InstanceStatus = InstanceStatus;
    }

    /**
     * Get <p>认证方式：0空，1ssl</p> 
     * @return AuthType <p>认证方式：0空，1ssl</p>
     */
    public Long getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>认证方式：0空，1ssl</p>
     * @param AuthType <p>认证方式：0空，1ssl</p>
     */
    public void setAuthType(Long AuthType) {
        this.AuthType = AuthType;
    }

    /**
     * Get <p>是否启用索引器：0/1</p> 
     * @return EnableIndexer <p>是否启用索引器：0/1</p>
     */
    public Long getEnableIndexer() {
        return this.EnableIndexer;
    }

    /**
     * Set <p>是否启用索引器：0/1</p>
     * @param EnableIndexer <p>是否启用索引器：0/1</p>
     */
    public void setEnableIndexer(Long EnableIndexer) {
        this.EnableIndexer = EnableIndexer;
    }

    /**
     * Get <p>数据来源</p> 
     * @return Source <p>数据来源</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>数据来源</p>
     * @param Source <p>数据来源</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    public LogAnalysisSplunkConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAnalysisSplunkConfig(LogAnalysisSplunkConfig source) {
        if (source.NetworkType != null) {
            this.NetworkType = new Long(source.NetworkType);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new Long(source.ServiceType);
        }
        if (source.HECIp != null) {
            this.HECIp = new String(source.HECIp);
        }
        if (source.HECPort != null) {
            this.HECPort = new Long(source.HECPort);
        }
        if (source.HECToken != null) {
            this.HECToken = new String(source.HECToken);
        }
        if (source.CustomUri != null) {
            this.CustomUri = new String(source.CustomUri);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.IndexName != null) {
            this.IndexName = new String(source.IndexName);
        }
        if (source.SPLUNKUin != null) {
            this.SPLUNKUin = new String(source.SPLUNKUin);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.Az != null) {
            this.Az = new String(source.Az);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.InstanceStatus != null) {
            this.InstanceStatus = new Long(source.InstanceStatus);
        }
        if (source.AuthType != null) {
            this.AuthType = new Long(source.AuthType);
        }
        if (source.EnableIndexer != null) {
            this.EnableIndexer = new Long(source.EnableIndexer);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetworkType", this.NetworkType);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "HECIp", this.HECIp);
        this.setParamSimple(map, prefix + "HECPort", this.HECPort);
        this.setParamSimple(map, prefix + "HECToken", this.HECToken);
        this.setParamSimple(map, prefix + "CustomUri", this.CustomUri);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "IndexName", this.IndexName);
        this.setParamSimple(map, prefix + "SPLUNKUin", this.SPLUNKUin);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "Az", this.Az);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "InstanceStatus", this.InstanceStatus);
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);
        this.setParamSimple(map, prefix + "EnableIndexer", this.EnableIndexer);
        this.setParamSimple(map, prefix + "Source", this.Source);

    }
}

