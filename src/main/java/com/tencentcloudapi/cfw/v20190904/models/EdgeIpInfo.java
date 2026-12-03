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
package com.tencentcloudapi.cfw.v20190904.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EdgeIpInfo extends AbstractModel {

    /**
    * <p>公网IP</p>
    */
    @SerializedName("PublicIp")
    @Expose
    private String PublicIp;

    /**
    * <p>公网 IP 类型 1 公网,2 弹性,3 弹性ipv6,4 anycastIP, 6 HighQualityEIP</p>
    */
    @SerializedName("PublicIpType")
    @Expose
    private Long PublicIpType;

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>实例名</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>内网IP</p>
    */
    @SerializedName("IntranetIp")
    @Expose
    private String IntranetIp;

    /**
    * <p>资产类型</p>
    */
    @SerializedName("AssetType")
    @Expose
    private String AssetType;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>风险端口数</p>
    */
    @SerializedName("PortRiskCount")
    @Expose
    private Long PortRiskCount;

    /**
    * <p>最近扫描时间</p>
    */
    @SerializedName("LastScanTime")
    @Expose
    private String LastScanTime;

    /**
    * <p>是否为region eip<br>0 不为region eip，不能选择串行<br>1 为region eip 可以选择串行</p>
    */
    @SerializedName("IsRegionEip")
    @Expose
    private Long IsRegionEip;

    /**
    * <p>EIP 所关联的VPC</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>0: 该地域暂未支持串行<br>1: 该用户未在该地域配置串行带宽<br>2: 该用户已在该地域配置串行带宽，可以开启串行开关</p><ol start="3"><li>该地域可以支持串行，但是未部署公共集群</li></ol>
    */
    @SerializedName("IsSerialRegion")
    @Expose
    private Long IsSerialRegion;

    /**
    * <p>0: 不是公网CLB 可以开启串行开关<br>1: 是公网CLB 不可以开启串行开关</p>
    */
    @SerializedName("IsPublicClb")
    @Expose
    private Long IsPublicClb;

    /**
    * <p>0: 开启开关时提示要创建私有连接。<br>1: 关闭该开关时提示删除私有连接。<br>如果大于 1: 关闭开关 、开启开关不需提示创建删除私有连接。</p>
    */
    @SerializedName("EndpointBindEipNum")
    @Expose
    private Long EndpointBindEipNum;

    /**
    * <p>扫描深度</p>
    */
    @SerializedName("ScanMode")
    @Expose
    private String ScanMode;

    /**
    * <p>扫描状态</p>
    */
    @SerializedName("ScanStatus")
    @Expose
    private Long ScanStatus;

    /**
    * <p>开关状态<br>0 : 关闭<br>1 : 开启<br>2 : 开启中<br>3 : 关闭中<br>4 : 异常</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>私有连接ID</p>
    */
    @SerializedName("EndpointId")
    @Expose
    private String EndpointId;

    /**
    * <p>私有连接IP</p>
    */
    @SerializedName("EndpointIp")
    @Expose
    private String EndpointIp;

    /**
    * <p>0 : 旁路<br>1 : 串行<br>2 : 正在模式切换</p>
    */
    @SerializedName("SwitchMode")
    @Expose
    private Long SwitchMode;

    /**
    * <p>开关权重</p>
    */
    @SerializedName("SwitchWeight")
    @Expose
    private Long SwitchWeight;

    /**
    * <p>域名化CLB的域名</p>
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * <p>IP超量状态</p>
    */
    @SerializedName("OverUsedStatus")
    @Expose
    private Long OverUsedStatus;

    /**
    * <p>0 都不支持<br>1 支持旁路<br>2 支持串行<br>3 旁路串行都支持</p>
    */
    @SerializedName("SwitchSupportType")
    @Expose
    private Long SwitchSupportType;

    /**
    * <p>资产状态展示</p><p>枚举值：</p><ul><li>0： 资产状态未同步</li><li>1： 资产状态已同步</li></ul>
    */
    @SerializedName("EipChecked")
    @Expose
    private Long EipChecked;

    /**
     * Get <p>公网IP</p> 
     * @return PublicIp <p>公网IP</p>
     */
    public String getPublicIp() {
        return this.PublicIp;
    }

    /**
     * Set <p>公网IP</p>
     * @param PublicIp <p>公网IP</p>
     */
    public void setPublicIp(String PublicIp) {
        this.PublicIp = PublicIp;
    }

    /**
     * Get <p>公网 IP 类型 1 公网,2 弹性,3 弹性ipv6,4 anycastIP, 6 HighQualityEIP</p> 
     * @return PublicIpType <p>公网 IP 类型 1 公网,2 弹性,3 弹性ipv6,4 anycastIP, 6 HighQualityEIP</p>
     */
    public Long getPublicIpType() {
        return this.PublicIpType;
    }

    /**
     * Set <p>公网 IP 类型 1 公网,2 弹性,3 弹性ipv6,4 anycastIP, 6 HighQualityEIP</p>
     * @param PublicIpType <p>公网 IP 类型 1 公网,2 弹性,3 弹性ipv6,4 anycastIP, 6 HighQualityEIP</p>
     */
    public void setPublicIpType(Long PublicIpType) {
        this.PublicIpType = PublicIpType;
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
     * Get <p>实例名</p> 
     * @return InstanceName <p>实例名</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例名</p>
     * @param InstanceName <p>实例名</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>内网IP</p> 
     * @return IntranetIp <p>内网IP</p>
     */
    public String getIntranetIp() {
        return this.IntranetIp;
    }

    /**
     * Set <p>内网IP</p>
     * @param IntranetIp <p>内网IP</p>
     */
    public void setIntranetIp(String IntranetIp) {
        this.IntranetIp = IntranetIp;
    }

    /**
     * Get <p>资产类型</p> 
     * @return AssetType <p>资产类型</p>
     */
    public String getAssetType() {
        return this.AssetType;
    }

    /**
     * Set <p>资产类型</p>
     * @param AssetType <p>资产类型</p>
     */
    public void setAssetType(String AssetType) {
        this.AssetType = AssetType;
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
     * Get <p>风险端口数</p> 
     * @return PortRiskCount <p>风险端口数</p>
     */
    public Long getPortRiskCount() {
        return this.PortRiskCount;
    }

    /**
     * Set <p>风险端口数</p>
     * @param PortRiskCount <p>风险端口数</p>
     */
    public void setPortRiskCount(Long PortRiskCount) {
        this.PortRiskCount = PortRiskCount;
    }

    /**
     * Get <p>最近扫描时间</p> 
     * @return LastScanTime <p>最近扫描时间</p>
     */
    public String getLastScanTime() {
        return this.LastScanTime;
    }

    /**
     * Set <p>最近扫描时间</p>
     * @param LastScanTime <p>最近扫描时间</p>
     */
    public void setLastScanTime(String LastScanTime) {
        this.LastScanTime = LastScanTime;
    }

    /**
     * Get <p>是否为region eip<br>0 不为region eip，不能选择串行<br>1 为region eip 可以选择串行</p> 
     * @return IsRegionEip <p>是否为region eip<br>0 不为region eip，不能选择串行<br>1 为region eip 可以选择串行</p>
     */
    public Long getIsRegionEip() {
        return this.IsRegionEip;
    }

    /**
     * Set <p>是否为region eip<br>0 不为region eip，不能选择串行<br>1 为region eip 可以选择串行</p>
     * @param IsRegionEip <p>是否为region eip<br>0 不为region eip，不能选择串行<br>1 为region eip 可以选择串行</p>
     */
    public void setIsRegionEip(Long IsRegionEip) {
        this.IsRegionEip = IsRegionEip;
    }

    /**
     * Get <p>EIP 所关联的VPC</p> 
     * @return VpcId <p>EIP 所关联的VPC</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>EIP 所关联的VPC</p>
     * @param VpcId <p>EIP 所关联的VPC</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>0: 该地域暂未支持串行<br>1: 该用户未在该地域配置串行带宽<br>2: 该用户已在该地域配置串行带宽，可以开启串行开关</p><ol start="3"><li>该地域可以支持串行，但是未部署公共集群</li></ol> 
     * @return IsSerialRegion <p>0: 该地域暂未支持串行<br>1: 该用户未在该地域配置串行带宽<br>2: 该用户已在该地域配置串行带宽，可以开启串行开关</p><ol start="3"><li>该地域可以支持串行，但是未部署公共集群</li></ol>
     */
    public Long getIsSerialRegion() {
        return this.IsSerialRegion;
    }

    /**
     * Set <p>0: 该地域暂未支持串行<br>1: 该用户未在该地域配置串行带宽<br>2: 该用户已在该地域配置串行带宽，可以开启串行开关</p><ol start="3"><li>该地域可以支持串行，但是未部署公共集群</li></ol>
     * @param IsSerialRegion <p>0: 该地域暂未支持串行<br>1: 该用户未在该地域配置串行带宽<br>2: 该用户已在该地域配置串行带宽，可以开启串行开关</p><ol start="3"><li>该地域可以支持串行，但是未部署公共集群</li></ol>
     */
    public void setIsSerialRegion(Long IsSerialRegion) {
        this.IsSerialRegion = IsSerialRegion;
    }

    /**
     * Get <p>0: 不是公网CLB 可以开启串行开关<br>1: 是公网CLB 不可以开启串行开关</p> 
     * @return IsPublicClb <p>0: 不是公网CLB 可以开启串行开关<br>1: 是公网CLB 不可以开启串行开关</p>
     */
    public Long getIsPublicClb() {
        return this.IsPublicClb;
    }

    /**
     * Set <p>0: 不是公网CLB 可以开启串行开关<br>1: 是公网CLB 不可以开启串行开关</p>
     * @param IsPublicClb <p>0: 不是公网CLB 可以开启串行开关<br>1: 是公网CLB 不可以开启串行开关</p>
     */
    public void setIsPublicClb(Long IsPublicClb) {
        this.IsPublicClb = IsPublicClb;
    }

    /**
     * Get <p>0: 开启开关时提示要创建私有连接。<br>1: 关闭该开关时提示删除私有连接。<br>如果大于 1: 关闭开关 、开启开关不需提示创建删除私有连接。</p> 
     * @return EndpointBindEipNum <p>0: 开启开关时提示要创建私有连接。<br>1: 关闭该开关时提示删除私有连接。<br>如果大于 1: 关闭开关 、开启开关不需提示创建删除私有连接。</p>
     */
    public Long getEndpointBindEipNum() {
        return this.EndpointBindEipNum;
    }

    /**
     * Set <p>0: 开启开关时提示要创建私有连接。<br>1: 关闭该开关时提示删除私有连接。<br>如果大于 1: 关闭开关 、开启开关不需提示创建删除私有连接。</p>
     * @param EndpointBindEipNum <p>0: 开启开关时提示要创建私有连接。<br>1: 关闭该开关时提示删除私有连接。<br>如果大于 1: 关闭开关 、开启开关不需提示创建删除私有连接。</p>
     */
    public void setEndpointBindEipNum(Long EndpointBindEipNum) {
        this.EndpointBindEipNum = EndpointBindEipNum;
    }

    /**
     * Get <p>扫描深度</p> 
     * @return ScanMode <p>扫描深度</p>
     */
    public String getScanMode() {
        return this.ScanMode;
    }

    /**
     * Set <p>扫描深度</p>
     * @param ScanMode <p>扫描深度</p>
     */
    public void setScanMode(String ScanMode) {
        this.ScanMode = ScanMode;
    }

    /**
     * Get <p>扫描状态</p> 
     * @return ScanStatus <p>扫描状态</p>
     */
    public Long getScanStatus() {
        return this.ScanStatus;
    }

    /**
     * Set <p>扫描状态</p>
     * @param ScanStatus <p>扫描状态</p>
     */
    public void setScanStatus(Long ScanStatus) {
        this.ScanStatus = ScanStatus;
    }

    /**
     * Get <p>开关状态<br>0 : 关闭<br>1 : 开启<br>2 : 开启中<br>3 : 关闭中<br>4 : 异常</p> 
     * @return Status <p>开关状态<br>0 : 关闭<br>1 : 开启<br>2 : 开启中<br>3 : 关闭中<br>4 : 异常</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>开关状态<br>0 : 关闭<br>1 : 开启<br>2 : 开启中<br>3 : 关闭中<br>4 : 异常</p>
     * @param Status <p>开关状态<br>0 : 关闭<br>1 : 开启<br>2 : 开启中<br>3 : 关闭中<br>4 : 异常</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>私有连接ID</p> 
     * @return EndpointId <p>私有连接ID</p>
     */
    public String getEndpointId() {
        return this.EndpointId;
    }

    /**
     * Set <p>私有连接ID</p>
     * @param EndpointId <p>私有连接ID</p>
     */
    public void setEndpointId(String EndpointId) {
        this.EndpointId = EndpointId;
    }

    /**
     * Get <p>私有连接IP</p> 
     * @return EndpointIp <p>私有连接IP</p>
     */
    public String getEndpointIp() {
        return this.EndpointIp;
    }

    /**
     * Set <p>私有连接IP</p>
     * @param EndpointIp <p>私有连接IP</p>
     */
    public void setEndpointIp(String EndpointIp) {
        this.EndpointIp = EndpointIp;
    }

    /**
     * Get <p>0 : 旁路<br>1 : 串行<br>2 : 正在模式切换</p> 
     * @return SwitchMode <p>0 : 旁路<br>1 : 串行<br>2 : 正在模式切换</p>
     */
    public Long getSwitchMode() {
        return this.SwitchMode;
    }

    /**
     * Set <p>0 : 旁路<br>1 : 串行<br>2 : 正在模式切换</p>
     * @param SwitchMode <p>0 : 旁路<br>1 : 串行<br>2 : 正在模式切换</p>
     */
    public void setSwitchMode(Long SwitchMode) {
        this.SwitchMode = SwitchMode;
    }

    /**
     * Get <p>开关权重</p> 
     * @return SwitchWeight <p>开关权重</p>
     */
    public Long getSwitchWeight() {
        return this.SwitchWeight;
    }

    /**
     * Set <p>开关权重</p>
     * @param SwitchWeight <p>开关权重</p>
     */
    public void setSwitchWeight(Long SwitchWeight) {
        this.SwitchWeight = SwitchWeight;
    }

    /**
     * Get <p>域名化CLB的域名</p> 
     * @return Domain <p>域名化CLB的域名</p>
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>域名化CLB的域名</p>
     * @param Domain <p>域名化CLB的域名</p>
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get <p>IP超量状态</p> 
     * @return OverUsedStatus <p>IP超量状态</p>
     */
    public Long getOverUsedStatus() {
        return this.OverUsedStatus;
    }

    /**
     * Set <p>IP超量状态</p>
     * @param OverUsedStatus <p>IP超量状态</p>
     */
    public void setOverUsedStatus(Long OverUsedStatus) {
        this.OverUsedStatus = OverUsedStatus;
    }

    /**
     * Get <p>0 都不支持<br>1 支持旁路<br>2 支持串行<br>3 旁路串行都支持</p> 
     * @return SwitchSupportType <p>0 都不支持<br>1 支持旁路<br>2 支持串行<br>3 旁路串行都支持</p>
     */
    public Long getSwitchSupportType() {
        return this.SwitchSupportType;
    }

    /**
     * Set <p>0 都不支持<br>1 支持旁路<br>2 支持串行<br>3 旁路串行都支持</p>
     * @param SwitchSupportType <p>0 都不支持<br>1 支持旁路<br>2 支持串行<br>3 旁路串行都支持</p>
     */
    public void setSwitchSupportType(Long SwitchSupportType) {
        this.SwitchSupportType = SwitchSupportType;
    }

    /**
     * Get <p>资产状态展示</p><p>枚举值：</p><ul><li>0： 资产状态未同步</li><li>1： 资产状态已同步</li></ul> 
     * @return EipChecked <p>资产状态展示</p><p>枚举值：</p><ul><li>0： 资产状态未同步</li><li>1： 资产状态已同步</li></ul>
     */
    public Long getEipChecked() {
        return this.EipChecked;
    }

    /**
     * Set <p>资产状态展示</p><p>枚举值：</p><ul><li>0： 资产状态未同步</li><li>1： 资产状态已同步</li></ul>
     * @param EipChecked <p>资产状态展示</p><p>枚举值：</p><ul><li>0： 资产状态未同步</li><li>1： 资产状态已同步</li></ul>
     */
    public void setEipChecked(Long EipChecked) {
        this.EipChecked = EipChecked;
    }

    public EdgeIpInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EdgeIpInfo(EdgeIpInfo source) {
        if (source.PublicIp != null) {
            this.PublicIp = new String(source.PublicIp);
        }
        if (source.PublicIpType != null) {
            this.PublicIpType = new Long(source.PublicIpType);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.IntranetIp != null) {
            this.IntranetIp = new String(source.IntranetIp);
        }
        if (source.AssetType != null) {
            this.AssetType = new String(source.AssetType);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.PortRiskCount != null) {
            this.PortRiskCount = new Long(source.PortRiskCount);
        }
        if (source.LastScanTime != null) {
            this.LastScanTime = new String(source.LastScanTime);
        }
        if (source.IsRegionEip != null) {
            this.IsRegionEip = new Long(source.IsRegionEip);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.IsSerialRegion != null) {
            this.IsSerialRegion = new Long(source.IsSerialRegion);
        }
        if (source.IsPublicClb != null) {
            this.IsPublicClb = new Long(source.IsPublicClb);
        }
        if (source.EndpointBindEipNum != null) {
            this.EndpointBindEipNum = new Long(source.EndpointBindEipNum);
        }
        if (source.ScanMode != null) {
            this.ScanMode = new String(source.ScanMode);
        }
        if (source.ScanStatus != null) {
            this.ScanStatus = new Long(source.ScanStatus);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.EndpointId != null) {
            this.EndpointId = new String(source.EndpointId);
        }
        if (source.EndpointIp != null) {
            this.EndpointIp = new String(source.EndpointIp);
        }
        if (source.SwitchMode != null) {
            this.SwitchMode = new Long(source.SwitchMode);
        }
        if (source.SwitchWeight != null) {
            this.SwitchWeight = new Long(source.SwitchWeight);
        }
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.OverUsedStatus != null) {
            this.OverUsedStatus = new Long(source.OverUsedStatus);
        }
        if (source.SwitchSupportType != null) {
            this.SwitchSupportType = new Long(source.SwitchSupportType);
        }
        if (source.EipChecked != null) {
            this.EipChecked = new Long(source.EipChecked);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PublicIp", this.PublicIp);
        this.setParamSimple(map, prefix + "PublicIpType", this.PublicIpType);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "IntranetIp", this.IntranetIp);
        this.setParamSimple(map, prefix + "AssetType", this.AssetType);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "PortRiskCount", this.PortRiskCount);
        this.setParamSimple(map, prefix + "LastScanTime", this.LastScanTime);
        this.setParamSimple(map, prefix + "IsRegionEip", this.IsRegionEip);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "IsSerialRegion", this.IsSerialRegion);
        this.setParamSimple(map, prefix + "IsPublicClb", this.IsPublicClb);
        this.setParamSimple(map, prefix + "EndpointBindEipNum", this.EndpointBindEipNum);
        this.setParamSimple(map, prefix + "ScanMode", this.ScanMode);
        this.setParamSimple(map, prefix + "ScanStatus", this.ScanStatus);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "EndpointId", this.EndpointId);
        this.setParamSimple(map, prefix + "EndpointIp", this.EndpointIp);
        this.setParamSimple(map, prefix + "SwitchMode", this.SwitchMode);
        this.setParamSimple(map, prefix + "SwitchWeight", this.SwitchWeight);
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "OverUsedStatus", this.OverUsedStatus);
        this.setParamSimple(map, prefix + "SwitchSupportType", this.SwitchSupportType);
        this.setParamSimple(map, prefix + "EipChecked", this.EipChecked);

    }
}

