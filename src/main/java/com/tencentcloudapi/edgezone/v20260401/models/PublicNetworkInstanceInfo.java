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
package com.tencentcloudapi.edgezone.v20260401.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PublicNetworkInstanceInfo extends AbstractModel {

    /**
    * <p>公网实例ID</p>
    */
    @SerializedName("NetworkInstanceId")
    @Expose
    private String NetworkInstanceId;

    /**
    * <p>可用区ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>公网实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NetworkInstanceName")
    @Expose
    private String NetworkInstanceName;

    /**
    * <p>带宽，单位Mbps</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Bandwidth")
    @Expose
    private Long Bandwidth;

    /**
    * <p>线路信息</p>
    */
    @SerializedName("Line")
    @Expose
    private String Line;

    /**
    * <p>路由模式，枚举值：STATIC、BGP、OSPF</p>
    */
    @SerializedName("RouteMode")
    @Expose
    private String RouteMode;

    /**
    * <p>BGP AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BgpAsNumber")
    @Expose
    private Long BgpAsNumber;

    /**
    * <p>BGP密码</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BgpPassword")
    @Expose
    private String BgpPassword;

    /**
    * <p>关联的物理服务器数量</p>
    */
    @SerializedName("ServerCount")
    @Expose
    private Long ServerCount;

    /**
    * <p>已申请的Ipv4数量</p>
    */
    @SerializedName("Ipv4Count")
    @Expose
    private Long Ipv4Count;

    /**
    * <p>已申请的Ipv6数量</p>
    */
    @SerializedName("Ipv6Count")
    @Expose
    private Long Ipv6Count;

    /**
    * <p>关联的Ipv4网段</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ipv4CidrSet")
    @Expose
    private PublicNetworkSegment [] Ipv4CidrSet;

    /**
    * <p>关联的Ipv6网段</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ipv6CidrSet")
    @Expose
    private PublicNetworkSegment [] Ipv6CidrSet;

    /**
    * <p>公网实例创建时间</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>公网实例修改时间</p>
    */
    @SerializedName("UpdatedAt")
    @Expose
    private String UpdatedAt;

    /**
    * <p>公网实例类型</p><p>枚举值：</p><ul><li>STANDARD： 标准型公网实例</li><li>CUSTOM： 自定义型公网实例</li></ul>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>腾讯侧AS号，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TencentSideAs")
    @Expose
    private Long TencentSideAs;

    /**
    * <p>租户侧AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TenantSideAs")
    @Expose
    private Long TenantSideAs;

    /**
    * <p>BGP邻居remote-as，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NeighborRemoteAs")
    @Expose
    private Long NeighborRemoteAs;

    /**
    * <p>BGP模式邻居地址</p>
    */
    @SerializedName("BgpNeighborAddress")
    @Expose
    private BgpNeighborAddress BgpNeighborAddress;

    /**
    * <p>用户 ID</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>OSPF Area ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OspfAreaId")
    @Expose
    private Long OspfAreaId;

    /**
    * <p>OSPF hello 间隔（秒）</p><p>默认值：1</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OspfHelloInterval")
    @Expose
    private Long OspfHelloInterval;

    /**
    * <p>OSPF dead 间隔（秒）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OspfDeadInterval")
    @Expose
    private Long OspfDeadInterval;

    /**
    * <p>OSPF MD5 认证密码，创建时一次确定，不支持修改和删除</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OspfMd5Password")
    @Expose
    private String OspfMd5Password;

    /**
    * <p>腾讯侧 OSPF router-id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OspfRouterId")
    @Expose
    private String OspfRouterId;

    /**
     * Get <p>公网实例ID</p> 
     * @return NetworkInstanceId <p>公网实例ID</p>
     */
    public String getNetworkInstanceId() {
        return this.NetworkInstanceId;
    }

    /**
     * Set <p>公网实例ID</p>
     * @param NetworkInstanceId <p>公网实例ID</p>
     */
    public void setNetworkInstanceId(String NetworkInstanceId) {
        this.NetworkInstanceId = NetworkInstanceId;
    }

    /**
     * Get <p>可用区ID</p> 
     * @return ZoneId <p>可用区ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>可用区ID</p>
     * @param ZoneId <p>可用区ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>公网实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NetworkInstanceName <p>公网实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNetworkInstanceName() {
        return this.NetworkInstanceName;
    }

    /**
     * Set <p>公网实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NetworkInstanceName <p>公网实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNetworkInstanceName(String NetworkInstanceName) {
        this.NetworkInstanceName = NetworkInstanceName;
    }

    /**
     * Get <p>带宽，单位Mbps</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Bandwidth <p>带宽，单位Mbps</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBandwidth() {
        return this.Bandwidth;
    }

    /**
     * Set <p>带宽，单位Mbps</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Bandwidth <p>带宽，单位Mbps</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBandwidth(Long Bandwidth) {
        this.Bandwidth = Bandwidth;
    }

    /**
     * Get <p>线路信息</p> 
     * @return Line <p>线路信息</p>
     */
    public String getLine() {
        return this.Line;
    }

    /**
     * Set <p>线路信息</p>
     * @param Line <p>线路信息</p>
     */
    public void setLine(String Line) {
        this.Line = Line;
    }

    /**
     * Get <p>路由模式，枚举值：STATIC、BGP、OSPF</p> 
     * @return RouteMode <p>路由模式，枚举值：STATIC、BGP、OSPF</p>
     */
    public String getRouteMode() {
        return this.RouteMode;
    }

    /**
     * Set <p>路由模式，枚举值：STATIC、BGP、OSPF</p>
     * @param RouteMode <p>路由模式，枚举值：STATIC、BGP、OSPF</p>
     */
    public void setRouteMode(String RouteMode) {
        this.RouteMode = RouteMode;
    }

    /**
     * Get <p>BGP AS号</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BgpAsNumber <p>BGP AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBgpAsNumber() {
        return this.BgpAsNumber;
    }

    /**
     * Set <p>BGP AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BgpAsNumber <p>BGP AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBgpAsNumber(Long BgpAsNumber) {
        this.BgpAsNumber = BgpAsNumber;
    }

    /**
     * Get <p>BGP密码</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BgpPassword <p>BGP密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBgpPassword() {
        return this.BgpPassword;
    }

    /**
     * Set <p>BGP密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BgpPassword <p>BGP密码</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBgpPassword(String BgpPassword) {
        this.BgpPassword = BgpPassword;
    }

    /**
     * Get <p>关联的物理服务器数量</p> 
     * @return ServerCount <p>关联的物理服务器数量</p>
     */
    public Long getServerCount() {
        return this.ServerCount;
    }

    /**
     * Set <p>关联的物理服务器数量</p>
     * @param ServerCount <p>关联的物理服务器数量</p>
     */
    public void setServerCount(Long ServerCount) {
        this.ServerCount = ServerCount;
    }

    /**
     * Get <p>已申请的Ipv4数量</p> 
     * @return Ipv4Count <p>已申请的Ipv4数量</p>
     */
    public Long getIpv4Count() {
        return this.Ipv4Count;
    }

    /**
     * Set <p>已申请的Ipv4数量</p>
     * @param Ipv4Count <p>已申请的Ipv4数量</p>
     */
    public void setIpv4Count(Long Ipv4Count) {
        this.Ipv4Count = Ipv4Count;
    }

    /**
     * Get <p>已申请的Ipv6数量</p> 
     * @return Ipv6Count <p>已申请的Ipv6数量</p>
     */
    public Long getIpv6Count() {
        return this.Ipv6Count;
    }

    /**
     * Set <p>已申请的Ipv6数量</p>
     * @param Ipv6Count <p>已申请的Ipv6数量</p>
     */
    public void setIpv6Count(Long Ipv6Count) {
        this.Ipv6Count = Ipv6Count;
    }

    /**
     * Get <p>关联的Ipv4网段</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ipv4CidrSet <p>关联的Ipv4网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PublicNetworkSegment [] getIpv4CidrSet() {
        return this.Ipv4CidrSet;
    }

    /**
     * Set <p>关联的Ipv4网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ipv4CidrSet <p>关联的Ipv4网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIpv4CidrSet(PublicNetworkSegment [] Ipv4CidrSet) {
        this.Ipv4CidrSet = Ipv4CidrSet;
    }

    /**
     * Get <p>关联的Ipv6网段</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ipv6CidrSet <p>关联的Ipv6网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PublicNetworkSegment [] getIpv6CidrSet() {
        return this.Ipv6CidrSet;
    }

    /**
     * Set <p>关联的Ipv6网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ipv6CidrSet <p>关联的Ipv6网段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIpv6CidrSet(PublicNetworkSegment [] Ipv6CidrSet) {
        this.Ipv6CidrSet = Ipv6CidrSet;
    }

    /**
     * Get <p>公网实例创建时间</p> 
     * @return CreatedAt <p>公网实例创建时间</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>公网实例创建时间</p>
     * @param CreatedAt <p>公网实例创建时间</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>公网实例修改时间</p> 
     * @return UpdatedAt <p>公网实例修改时间</p>
     */
    public String getUpdatedAt() {
        return this.UpdatedAt;
    }

    /**
     * Set <p>公网实例修改时间</p>
     * @param UpdatedAt <p>公网实例修改时间</p>
     */
    public void setUpdatedAt(String UpdatedAt) {
        this.UpdatedAt = UpdatedAt;
    }

    /**
     * Get <p>公网实例类型</p><p>枚举值：</p><ul><li>STANDARD： 标准型公网实例</li><li>CUSTOM： 自定义型公网实例</li></ul> 
     * @return InstanceType <p>公网实例类型</p><p>枚举值：</p><ul><li>STANDARD： 标准型公网实例</li><li>CUSTOM： 自定义型公网实例</li></ul>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>公网实例类型</p><p>枚举值：</p><ul><li>STANDARD： 标准型公网实例</li><li>CUSTOM： 自定义型公网实例</li></ul>
     * @param InstanceType <p>公网实例类型</p><p>枚举值：</p><ul><li>STANDARD： 标准型公网实例</li><li>CUSTOM： 自定义型公网实例</li></ul>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>腾讯侧AS号，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TencentSideAs <p>腾讯侧AS号，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTencentSideAs() {
        return this.TencentSideAs;
    }

    /**
     * Set <p>腾讯侧AS号，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TencentSideAs <p>腾讯侧AS号，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTencentSideAs(Long TencentSideAs) {
        this.TencentSideAs = TencentSideAs;
    }

    /**
     * Get <p>租户侧AS号</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TenantSideAs <p>租户侧AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTenantSideAs() {
        return this.TenantSideAs;
    }

    /**
     * Set <p>租户侧AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TenantSideAs <p>租户侧AS号</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTenantSideAs(Long TenantSideAs) {
        this.TenantSideAs = TenantSideAs;
    }

    /**
     * Get <p>BGP邻居remote-as，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NeighborRemoteAs <p>BGP邻居remote-as，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getNeighborRemoteAs() {
        return this.NeighborRemoteAs;
    }

    /**
     * Set <p>BGP邻居remote-as，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NeighborRemoteAs <p>BGP邻居remote-as，仅BGP模式有值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNeighborRemoteAs(Long NeighborRemoteAs) {
        this.NeighborRemoteAs = NeighborRemoteAs;
    }

    /**
     * Get <p>BGP模式邻居地址</p> 
     * @return BgpNeighborAddress <p>BGP模式邻居地址</p>
     */
    public BgpNeighborAddress getBgpNeighborAddress() {
        return this.BgpNeighborAddress;
    }

    /**
     * Set <p>BGP模式邻居地址</p>
     * @param BgpNeighborAddress <p>BGP模式邻居地址</p>
     */
    public void setBgpNeighborAddress(BgpNeighborAddress BgpNeighborAddress) {
        this.BgpNeighborAddress = BgpNeighborAddress;
    }

    /**
     * Get <p>用户 ID</p> 
     * @return AppId <p>用户 ID</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>用户 ID</p>
     * @param AppId <p>用户 ID</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>OSPF Area ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OspfAreaId <p>OSPF Area ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getOspfAreaId() {
        return this.OspfAreaId;
    }

    /**
     * Set <p>OSPF Area ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OspfAreaId <p>OSPF Area ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOspfAreaId(Long OspfAreaId) {
        this.OspfAreaId = OspfAreaId;
    }

    /**
     * Get <p>OSPF hello 间隔（秒）</p><p>默认值：1</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OspfHelloInterval <p>OSPF hello 间隔（秒）</p><p>默认值：1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getOspfHelloInterval() {
        return this.OspfHelloInterval;
    }

    /**
     * Set <p>OSPF hello 间隔（秒）</p><p>默认值：1</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OspfHelloInterval <p>OSPF hello 间隔（秒）</p><p>默认值：1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOspfHelloInterval(Long OspfHelloInterval) {
        this.OspfHelloInterval = OspfHelloInterval;
    }

    /**
     * Get <p>OSPF dead 间隔（秒）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OspfDeadInterval <p>OSPF dead 间隔（秒）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getOspfDeadInterval() {
        return this.OspfDeadInterval;
    }

    /**
     * Set <p>OSPF dead 间隔（秒）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OspfDeadInterval <p>OSPF dead 间隔（秒）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOspfDeadInterval(Long OspfDeadInterval) {
        this.OspfDeadInterval = OspfDeadInterval;
    }

    /**
     * Get <p>OSPF MD5 认证密码，创建时一次确定，不支持修改和删除</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OspfMd5Password <p>OSPF MD5 认证密码，创建时一次确定，不支持修改和删除</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOspfMd5Password() {
        return this.OspfMd5Password;
    }

    /**
     * Set <p>OSPF MD5 认证密码，创建时一次确定，不支持修改和删除</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OspfMd5Password <p>OSPF MD5 认证密码，创建时一次确定，不支持修改和删除</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOspfMd5Password(String OspfMd5Password) {
        this.OspfMd5Password = OspfMd5Password;
    }

    /**
     * Get <p>腾讯侧 OSPF router-id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OspfRouterId <p>腾讯侧 OSPF router-id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOspfRouterId() {
        return this.OspfRouterId;
    }

    /**
     * Set <p>腾讯侧 OSPF router-id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OspfRouterId <p>腾讯侧 OSPF router-id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOspfRouterId(String OspfRouterId) {
        this.OspfRouterId = OspfRouterId;
    }

    public PublicNetworkInstanceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublicNetworkInstanceInfo(PublicNetworkInstanceInfo source) {
        if (source.NetworkInstanceId != null) {
            this.NetworkInstanceId = new String(source.NetworkInstanceId);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NetworkInstanceName != null) {
            this.NetworkInstanceName = new String(source.NetworkInstanceName);
        }
        if (source.Bandwidth != null) {
            this.Bandwidth = new Long(source.Bandwidth);
        }
        if (source.Line != null) {
            this.Line = new String(source.Line);
        }
        if (source.RouteMode != null) {
            this.RouteMode = new String(source.RouteMode);
        }
        if (source.BgpAsNumber != null) {
            this.BgpAsNumber = new Long(source.BgpAsNumber);
        }
        if (source.BgpPassword != null) {
            this.BgpPassword = new String(source.BgpPassword);
        }
        if (source.ServerCount != null) {
            this.ServerCount = new Long(source.ServerCount);
        }
        if (source.Ipv4Count != null) {
            this.Ipv4Count = new Long(source.Ipv4Count);
        }
        if (source.Ipv6Count != null) {
            this.Ipv6Count = new Long(source.Ipv6Count);
        }
        if (source.Ipv4CidrSet != null) {
            this.Ipv4CidrSet = new PublicNetworkSegment[source.Ipv4CidrSet.length];
            for (int i = 0; i < source.Ipv4CidrSet.length; i++) {
                this.Ipv4CidrSet[i] = new PublicNetworkSegment(source.Ipv4CidrSet[i]);
            }
        }
        if (source.Ipv6CidrSet != null) {
            this.Ipv6CidrSet = new PublicNetworkSegment[source.Ipv6CidrSet.length];
            for (int i = 0; i < source.Ipv6CidrSet.length; i++) {
                this.Ipv6CidrSet[i] = new PublicNetworkSegment(source.Ipv6CidrSet[i]);
            }
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.UpdatedAt != null) {
            this.UpdatedAt = new String(source.UpdatedAt);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.TencentSideAs != null) {
            this.TencentSideAs = new Long(source.TencentSideAs);
        }
        if (source.TenantSideAs != null) {
            this.TenantSideAs = new Long(source.TenantSideAs);
        }
        if (source.NeighborRemoteAs != null) {
            this.NeighborRemoteAs = new Long(source.NeighborRemoteAs);
        }
        if (source.BgpNeighborAddress != null) {
            this.BgpNeighborAddress = new BgpNeighborAddress(source.BgpNeighborAddress);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.OspfAreaId != null) {
            this.OspfAreaId = new Long(source.OspfAreaId);
        }
        if (source.OspfHelloInterval != null) {
            this.OspfHelloInterval = new Long(source.OspfHelloInterval);
        }
        if (source.OspfDeadInterval != null) {
            this.OspfDeadInterval = new Long(source.OspfDeadInterval);
        }
        if (source.OspfMd5Password != null) {
            this.OspfMd5Password = new String(source.OspfMd5Password);
        }
        if (source.OspfRouterId != null) {
            this.OspfRouterId = new String(source.OspfRouterId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetworkInstanceId", this.NetworkInstanceId);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NetworkInstanceName", this.NetworkInstanceName);
        this.setParamSimple(map, prefix + "Bandwidth", this.Bandwidth);
        this.setParamSimple(map, prefix + "Line", this.Line);
        this.setParamSimple(map, prefix + "RouteMode", this.RouteMode);
        this.setParamSimple(map, prefix + "BgpAsNumber", this.BgpAsNumber);
        this.setParamSimple(map, prefix + "BgpPassword", this.BgpPassword);
        this.setParamSimple(map, prefix + "ServerCount", this.ServerCount);
        this.setParamSimple(map, prefix + "Ipv4Count", this.Ipv4Count);
        this.setParamSimple(map, prefix + "Ipv6Count", this.Ipv6Count);
        this.setParamArrayObj(map, prefix + "Ipv4CidrSet.", this.Ipv4CidrSet);
        this.setParamArrayObj(map, prefix + "Ipv6CidrSet.", this.Ipv6CidrSet);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "UpdatedAt", this.UpdatedAt);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "TencentSideAs", this.TencentSideAs);
        this.setParamSimple(map, prefix + "TenantSideAs", this.TenantSideAs);
        this.setParamSimple(map, prefix + "NeighborRemoteAs", this.NeighborRemoteAs);
        this.setParamObj(map, prefix + "BgpNeighborAddress.", this.BgpNeighborAddress);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "OspfAreaId", this.OspfAreaId);
        this.setParamSimple(map, prefix + "OspfHelloInterval", this.OspfHelloInterval);
        this.setParamSimple(map, prefix + "OspfDeadInterval", this.OspfDeadInterval);
        this.setParamSimple(map, prefix + "OspfMd5Password", this.OspfMd5Password);
        this.setParamSimple(map, prefix + "OspfRouterId", this.OspfRouterId);

    }
}

