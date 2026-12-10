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
package com.tencentcloudapi.nexa.v20260713.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InstanceListItem extends AbstractModel {

    /**
    * <p>实例ID，全局唯一，格式为 tdsqlnexa- 加 10 位 base36 字符，如 tdsqlnexa-3wu8sxzosu</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>实例名称，长度 0-64 个字符；创建时未指定则由系统自动生成</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>实例状态。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>实例状态的中文描述，与 Status 一一对应，如 创建中、运行中</p>
    */
    @SerializedName("StatusDesc")
    @Expose
    private String StatusDesc;

    /**
    * <p>实例所在地域，如 ap-guangzhou</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>实例主可用区，如 ap-guangzhou-7</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>实例的可用区列表，单可用区实例为单元素，多可用区实例返回多个可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Zones")
    @Expose
    private String [] Zones;

    /**
    * <p>实例所属私有网络ID，如 vpc-777724wx</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>实例所属子网ID，如 subnet-f2mnqyt4</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>实例的内网访问地址（VIP），控制台与业务连接使用该地址</p>
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * <p>实例的内网服务端口，固定为 3306（MySQL 协议业务端口）</p>
    */
    @SerializedName("VPort")
    @Expose
    private Long VPort;

    /**
    * <p>实例CPU核数，单位：核，取数据库引擎（runtime 组件）的规格</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>实例内存大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>实例磁盘大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>实例磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
    */
    @SerializedName("DiskType")
    @Expose
    private String DiskType;

    /**
    * <p>可用性配置。取值：HighAvailability-高可用版、SingleNode-单节点版</p>
    */
    @SerializedName("DeployMode")
    @Expose
    private String DeployMode;

    /**
    * <p>该实例已启用的引擎配置列表，未启用的引擎不返回；无引擎信息时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Engines")
    @Expose
    private EngineConfig [] Engines;

    /**
    * <p>实例创建时间，格式为 YYYY-MM-DD HH:mm:ss</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>当前状态下允许对该实例执行的操作名称列表，用于控制台按钮展示；当前状态不满足前置条件的操作不会出现在列表中</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AllowedActions")
    @Expose
    private String [] AllowedActions;

    /**
     * Get <p>实例ID，全局唯一，格式为 tdsqlnexa- 加 10 位 base36 字符，如 tdsqlnexa-3wu8sxzosu</p> 
     * @return InstanceId <p>实例ID，全局唯一，格式为 tdsqlnexa- 加 10 位 base36 字符，如 tdsqlnexa-3wu8sxzosu</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID，全局唯一，格式为 tdsqlnexa- 加 10 位 base36 字符，如 tdsqlnexa-3wu8sxzosu</p>
     * @param InstanceId <p>实例ID，全局唯一，格式为 tdsqlnexa- 加 10 位 base36 字符，如 tdsqlnexa-3wu8sxzosu</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>实例名称，长度 0-64 个字符；创建时未指定则由系统自动生成</p> 
     * @return InstanceName <p>实例名称，长度 0-64 个字符；创建时未指定则由系统自动生成</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例名称，长度 0-64 个字符；创建时未指定则由系统自动生成</p>
     * @param InstanceName <p>实例名称，长度 0-64 个字符；创建时未指定则由系统自动生成</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>实例状态。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁</p> 
     * @return Status <p>实例状态。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>实例状态。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁</p>
     * @param Status <p>实例状态。取值：creating-创建中、running-运行中、modifying-变配中、adding_engines-添加引擎中、removing_engines-移除引擎中、modifying_dashboard-变更Dashboard中、isolating-隔离中、isolated-已隔离、destroying-销毁中、destroyed-已销毁</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>实例状态的中文描述，与 Status 一一对应，如 创建中、运行中</p> 
     * @return StatusDesc <p>实例状态的中文描述，与 Status 一一对应，如 创建中、运行中</p>
     */
    public String getStatusDesc() {
        return this.StatusDesc;
    }

    /**
     * Set <p>实例状态的中文描述，与 Status 一一对应，如 创建中、运行中</p>
     * @param StatusDesc <p>实例状态的中文描述，与 Status 一一对应，如 创建中、运行中</p>
     */
    public void setStatusDesc(String StatusDesc) {
        this.StatusDesc = StatusDesc;
    }

    /**
     * Get <p>实例所在地域，如 ap-guangzhou</p> 
     * @return Region <p>实例所在地域，如 ap-guangzhou</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>实例所在地域，如 ap-guangzhou</p>
     * @param Region <p>实例所在地域，如 ap-guangzhou</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>实例主可用区，如 ap-guangzhou-7</p> 
     * @return Zone <p>实例主可用区，如 ap-guangzhou-7</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>实例主可用区，如 ap-guangzhou-7</p>
     * @param Zone <p>实例主可用区，如 ap-guangzhou-7</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>实例的可用区列表，单可用区实例为单元素，多可用区实例返回多个可用区</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Zones <p>实例的可用区列表，单可用区实例为单元素，多可用区实例返回多个可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getZones() {
        return this.Zones;
    }

    /**
     * Set <p>实例的可用区列表，单可用区实例为单元素，多可用区实例返回多个可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Zones <p>实例的可用区列表，单可用区实例为单元素，多可用区实例返回多个可用区</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setZones(String [] Zones) {
        this.Zones = Zones;
    }

    /**
     * Get <p>实例所属私有网络ID，如 vpc-777724wx</p> 
     * @return VpcId <p>实例所属私有网络ID，如 vpc-777724wx</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>实例所属私有网络ID，如 vpc-777724wx</p>
     * @param VpcId <p>实例所属私有网络ID，如 vpc-777724wx</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>实例所属子网ID，如 subnet-f2mnqyt4</p> 
     * @return SubnetId <p>实例所属子网ID，如 subnet-f2mnqyt4</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>实例所属子网ID，如 subnet-f2mnqyt4</p>
     * @param SubnetId <p>实例所属子网ID，如 subnet-f2mnqyt4</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>实例的内网访问地址（VIP），控制台与业务连接使用该地址</p> 
     * @return Vip <p>实例的内网访问地址（VIP），控制台与业务连接使用该地址</p>
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set <p>实例的内网访问地址（VIP），控制台与业务连接使用该地址</p>
     * @param Vip <p>实例的内网访问地址（VIP），控制台与业务连接使用该地址</p>
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get <p>实例的内网服务端口，固定为 3306（MySQL 协议业务端口）</p> 
     * @return VPort <p>实例的内网服务端口，固定为 3306（MySQL 协议业务端口）</p>
     */
    public Long getVPort() {
        return this.VPort;
    }

    /**
     * Set <p>实例的内网服务端口，固定为 3306（MySQL 协议业务端口）</p>
     * @param VPort <p>实例的内网服务端口，固定为 3306（MySQL 协议业务端口）</p>
     */
    public void setVPort(Long VPort) {
        this.VPort = VPort;
    }

    /**
     * Get <p>实例CPU核数，单位：核，取数据库引擎（runtime 组件）的规格</p> 
     * @return Cpu <p>实例CPU核数，单位：核，取数据库引擎（runtime 组件）的规格</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>实例CPU核数，单位：核，取数据库引擎（runtime 组件）的规格</p>
     * @param Cpu <p>实例CPU核数，单位：核，取数据库引擎（runtime 组件）的规格</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>实例内存大小，单位：GB，取数据库引擎（runtime 组件）的规格</p> 
     * @return Memory <p>实例内存大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>实例内存大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     * @param Memory <p>实例内存大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>实例磁盘大小，单位：GB，取数据库引擎（runtime 组件）的规格</p> 
     * @return DiskSize <p>实例磁盘大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>实例磁盘大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     * @param DiskSize <p>实例磁盘大小，单位：GB，取数据库引擎（runtime 组件）的规格</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>实例磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p> 
     * @return DiskType <p>实例磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     */
    public String getDiskType() {
        return this.DiskType;
    }

    /**
     * Set <p>实例磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     * @param DiskType <p>实例磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     */
    public void setDiskType(String DiskType) {
        this.DiskType = DiskType;
    }

    /**
     * Get <p>可用性配置。取值：HighAvailability-高可用版、SingleNode-单节点版</p> 
     * @return DeployMode <p>可用性配置。取值：HighAvailability-高可用版、SingleNode-单节点版</p>
     */
    public String getDeployMode() {
        return this.DeployMode;
    }

    /**
     * Set <p>可用性配置。取值：HighAvailability-高可用版、SingleNode-单节点版</p>
     * @param DeployMode <p>可用性配置。取值：HighAvailability-高可用版、SingleNode-单节点版</p>
     */
    public void setDeployMode(String DeployMode) {
        this.DeployMode = DeployMode;
    }

    /**
     * Get <p>该实例已启用的引擎配置列表，未启用的引擎不返回；无引擎信息时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Engines <p>该实例已启用的引擎配置列表，未启用的引擎不返回；无引擎信息时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EngineConfig [] getEngines() {
        return this.Engines;
    }

    /**
     * Set <p>该实例已启用的引擎配置列表，未启用的引擎不返回；无引擎信息时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Engines <p>该实例已启用的引擎配置列表，未启用的引擎不返回；无引擎信息时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngines(EngineConfig [] Engines) {
        this.Engines = Engines;
    }

    /**
     * Get <p>实例创建时间，格式为 YYYY-MM-DD HH:mm:ss</p> 
     * @return CreateTime <p>实例创建时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>实例创建时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     * @param CreateTime <p>实例创建时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>当前状态下允许对该实例执行的操作名称列表，用于控制台按钮展示；当前状态不满足前置条件的操作不会出现在列表中</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AllowedActions <p>当前状态下允许对该实例执行的操作名称列表，用于控制台按钮展示；当前状态不满足前置条件的操作不会出现在列表中</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getAllowedActions() {
        return this.AllowedActions;
    }

    /**
     * Set <p>当前状态下允许对该实例执行的操作名称列表，用于控制台按钮展示；当前状态不满足前置条件的操作不会出现在列表中</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AllowedActions <p>当前状态下允许对该实例执行的操作名称列表，用于控制台按钮展示；当前状态不满足前置条件的操作不会出现在列表中</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAllowedActions(String [] AllowedActions) {
        this.AllowedActions = AllowedActions;
    }

    public InstanceListItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceListItem(InstanceListItem source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StatusDesc != null) {
            this.StatusDesc = new String(source.StatusDesc);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.Zones != null) {
            this.Zones = new String[source.Zones.length];
            for (int i = 0; i < source.Zones.length; i++) {
                this.Zones[i] = new String(source.Zones[i]);
            }
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.VPort != null) {
            this.VPort = new Long(source.VPort);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.DiskType != null) {
            this.DiskType = new String(source.DiskType);
        }
        if (source.DeployMode != null) {
            this.DeployMode = new String(source.DeployMode);
        }
        if (source.Engines != null) {
            this.Engines = new EngineConfig[source.Engines.length];
            for (int i = 0; i < source.Engines.length; i++) {
                this.Engines[i] = new EngineConfig(source.Engines[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.AllowedActions != null) {
            this.AllowedActions = new String[source.AllowedActions.length];
            for (int i = 0; i < source.AllowedActions.length; i++) {
                this.AllowedActions[i] = new String(source.AllowedActions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StatusDesc", this.StatusDesc);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamArraySimple(map, prefix + "Zones.", this.Zones);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "VPort", this.VPort);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "DiskType", this.DiskType);
        this.setParamSimple(map, prefix + "DeployMode", this.DeployMode);
        this.setParamArrayObj(map, prefix + "Engines.", this.Engines);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArraySimple(map, prefix + "AllowedActions.", this.AllowedActions);

    }
}

