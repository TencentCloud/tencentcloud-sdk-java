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
package com.tencentcloudapi.cdb.v20170320.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RoInstanceInfo extends AbstractModel {

    /**
    * <p>RO组对应的主实例的ID</p>
    */
    @SerializedName("MasterInstanceId")
    @Expose
    private String MasterInstanceId;

    /**
    * <p>RO实例在RO组内的状态，可能的值：online-在线，offline-下线</p>
    */
    @SerializedName("RoStatus")
    @Expose
    private String RoStatus;

    /**
    * <p>RO实例在RO组内上一次下线的时间</p>
    */
    @SerializedName("OfflineTime")
    @Expose
    private String OfflineTime;

    /**
    * <p>RO实例在RO组内的权重</p>
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * <p>RO实例所在区域名称，如ap-shanghai</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>RO可用区的正式名称，如 ap-shanghai-2</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>RO实例ID，格式如：cdbro-c1nl9rpv</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>RO实例状态，可能返回值：0-创建中，1-运行中，3-异地RO（仅在使用DescribeDBInstances查询主实例信息时，返回值中异地RO的状态恒等于3，其他场景下无此值），4-删除中</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>实例类型，可能返回值：1-主实例，2-灾备实例，3-只读实例</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private Long InstanceType;

    /**
    * <p>RO实例名称</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>按量计费状态，可能的取值：1-正常，2-欠费</p>
    */
    @SerializedName("HourFeeStatus")
    @Expose
    private Long HourFeeStatus;

    /**
    * <p>RO实例任务状态，可能返回值：<br>0-没有任务<br>1-升级中<br>2-数据导入中<br>3-开放Slave中<br>4-外网访问开通中<br>5-批量操作执行中<br>6-回档中<br>7-外网访问关闭中<br>8-密码修改中<br>9-实例名修改中<br>10-重启中<br>12-自建迁移中<br>13-删除库表中<br>14-灾备实例创建同步中</p>
    */
    @SerializedName("TaskStatus")
    @Expose
    private Long TaskStatus;

    /**
    * <p>RO实例内存大小，单位：MB</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>RO实例硬盘大小，单位：GB</p>
    */
    @SerializedName("Volume")
    @Expose
    private Long Volume;

    /**
    * <p>每次查询数量</p>
    */
    @SerializedName("Qps")
    @Expose
    private Long Qps;

    /**
    * <p>RO实例的内网IP地址</p>
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * <p>RO实例访问端口</p>
    */
    @SerializedName("Vport")
    @Expose
    private Long Vport;

    /**
    * <p>RO实例所在私有网络ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private Long VpcId;

    /**
    * <p>RO实例所在私有网络子网ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private Long SubnetId;

    /**
    * <p>RO实例规格描述，目前可取值 CUSTOM</p>
    */
    @SerializedName("DeviceType")
    @Expose
    private String DeviceType;

    /**
    * <p>RO实例数据库引擎版本，可能返回值：5.1、5.5、5.6、5.7、8.0</p>
    */
    @SerializedName("EngineVersion")
    @Expose
    private String EngineVersion;

    /**
    * <p>RO实例到期时间，时间格式：yyyy-mm-dd hh:mm:ss，如实例为按量计费模式，则此字段值为0000-00-00 00:00:00</p>
    */
    @SerializedName("DeadlineTime")
    @Expose
    private String DeadlineTime;

    /**
    * <p>RO实例计费类型，可能返回值：0-包年包月，1-按量计费，2-后付费月结</p>
    */
    @SerializedName("PayType")
    @Expose
    private Long PayType;

    /**
    * <p>RO延迟复制状态。</p>
    */
    @SerializedName("ReplicationStatus")
    @Expose
    private String ReplicationStatus;

    /**
     * Get <p>RO组对应的主实例的ID</p> 
     * @return MasterInstanceId <p>RO组对应的主实例的ID</p>
     */
    public String getMasterInstanceId() {
        return this.MasterInstanceId;
    }

    /**
     * Set <p>RO组对应的主实例的ID</p>
     * @param MasterInstanceId <p>RO组对应的主实例的ID</p>
     */
    public void setMasterInstanceId(String MasterInstanceId) {
        this.MasterInstanceId = MasterInstanceId;
    }

    /**
     * Get <p>RO实例在RO组内的状态，可能的值：online-在线，offline-下线</p> 
     * @return RoStatus <p>RO实例在RO组内的状态，可能的值：online-在线，offline-下线</p>
     */
    public String getRoStatus() {
        return this.RoStatus;
    }

    /**
     * Set <p>RO实例在RO组内的状态，可能的值：online-在线，offline-下线</p>
     * @param RoStatus <p>RO实例在RO组内的状态，可能的值：online-在线，offline-下线</p>
     */
    public void setRoStatus(String RoStatus) {
        this.RoStatus = RoStatus;
    }

    /**
     * Get <p>RO实例在RO组内上一次下线的时间</p> 
     * @return OfflineTime <p>RO实例在RO组内上一次下线的时间</p>
     */
    public String getOfflineTime() {
        return this.OfflineTime;
    }

    /**
     * Set <p>RO实例在RO组内上一次下线的时间</p>
     * @param OfflineTime <p>RO实例在RO组内上一次下线的时间</p>
     */
    public void setOfflineTime(String OfflineTime) {
        this.OfflineTime = OfflineTime;
    }

    /**
     * Get <p>RO实例在RO组内的权重</p> 
     * @return Weight <p>RO实例在RO组内的权重</p>
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set <p>RO实例在RO组内的权重</p>
     * @param Weight <p>RO实例在RO组内的权重</p>
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get <p>RO实例所在区域名称，如ap-shanghai</p> 
     * @return Region <p>RO实例所在区域名称，如ap-shanghai</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>RO实例所在区域名称，如ap-shanghai</p>
     * @param Region <p>RO实例所在区域名称，如ap-shanghai</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>RO可用区的正式名称，如 ap-shanghai-2</p> 
     * @return Zone <p>RO可用区的正式名称，如 ap-shanghai-2</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>RO可用区的正式名称，如 ap-shanghai-2</p>
     * @param Zone <p>RO可用区的正式名称，如 ap-shanghai-2</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>RO实例ID，格式如：cdbro-c1nl9rpv</p> 
     * @return InstanceId <p>RO实例ID，格式如：cdbro-c1nl9rpv</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>RO实例ID，格式如：cdbro-c1nl9rpv</p>
     * @param InstanceId <p>RO实例ID，格式如：cdbro-c1nl9rpv</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>RO实例状态，可能返回值：0-创建中，1-运行中，3-异地RO（仅在使用DescribeDBInstances查询主实例信息时，返回值中异地RO的状态恒等于3，其他场景下无此值），4-删除中</p> 
     * @return Status <p>RO实例状态，可能返回值：0-创建中，1-运行中，3-异地RO（仅在使用DescribeDBInstances查询主实例信息时，返回值中异地RO的状态恒等于3，其他场景下无此值），4-删除中</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>RO实例状态，可能返回值：0-创建中，1-运行中，3-异地RO（仅在使用DescribeDBInstances查询主实例信息时，返回值中异地RO的状态恒等于3，其他场景下无此值），4-删除中</p>
     * @param Status <p>RO实例状态，可能返回值：0-创建中，1-运行中，3-异地RO（仅在使用DescribeDBInstances查询主实例信息时，返回值中异地RO的状态恒等于3，其他场景下无此值），4-删除中</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>实例类型，可能返回值：1-主实例，2-灾备实例，3-只读实例</p> 
     * @return InstanceType <p>实例类型，可能返回值：1-主实例，2-灾备实例，3-只读实例</p>
     */
    public Long getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>实例类型，可能返回值：1-主实例，2-灾备实例，3-只读实例</p>
     * @param InstanceType <p>实例类型，可能返回值：1-主实例，2-灾备实例，3-只读实例</p>
     */
    public void setInstanceType(Long InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>RO实例名称</p> 
     * @return InstanceName <p>RO实例名称</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>RO实例名称</p>
     * @param InstanceName <p>RO实例名称</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>按量计费状态，可能的取值：1-正常，2-欠费</p> 
     * @return HourFeeStatus <p>按量计费状态，可能的取值：1-正常，2-欠费</p>
     */
    public Long getHourFeeStatus() {
        return this.HourFeeStatus;
    }

    /**
     * Set <p>按量计费状态，可能的取值：1-正常，2-欠费</p>
     * @param HourFeeStatus <p>按量计费状态，可能的取值：1-正常，2-欠费</p>
     */
    public void setHourFeeStatus(Long HourFeeStatus) {
        this.HourFeeStatus = HourFeeStatus;
    }

    /**
     * Get <p>RO实例任务状态，可能返回值：<br>0-没有任务<br>1-升级中<br>2-数据导入中<br>3-开放Slave中<br>4-外网访问开通中<br>5-批量操作执行中<br>6-回档中<br>7-外网访问关闭中<br>8-密码修改中<br>9-实例名修改中<br>10-重启中<br>12-自建迁移中<br>13-删除库表中<br>14-灾备实例创建同步中</p> 
     * @return TaskStatus <p>RO实例任务状态，可能返回值：<br>0-没有任务<br>1-升级中<br>2-数据导入中<br>3-开放Slave中<br>4-外网访问开通中<br>5-批量操作执行中<br>6-回档中<br>7-外网访问关闭中<br>8-密码修改中<br>9-实例名修改中<br>10-重启中<br>12-自建迁移中<br>13-删除库表中<br>14-灾备实例创建同步中</p>
     */
    public Long getTaskStatus() {
        return this.TaskStatus;
    }

    /**
     * Set <p>RO实例任务状态，可能返回值：<br>0-没有任务<br>1-升级中<br>2-数据导入中<br>3-开放Slave中<br>4-外网访问开通中<br>5-批量操作执行中<br>6-回档中<br>7-外网访问关闭中<br>8-密码修改中<br>9-实例名修改中<br>10-重启中<br>12-自建迁移中<br>13-删除库表中<br>14-灾备实例创建同步中</p>
     * @param TaskStatus <p>RO实例任务状态，可能返回值：<br>0-没有任务<br>1-升级中<br>2-数据导入中<br>3-开放Slave中<br>4-外网访问开通中<br>5-批量操作执行中<br>6-回档中<br>7-外网访问关闭中<br>8-密码修改中<br>9-实例名修改中<br>10-重启中<br>12-自建迁移中<br>13-删除库表中<br>14-灾备实例创建同步中</p>
     */
    public void setTaskStatus(Long TaskStatus) {
        this.TaskStatus = TaskStatus;
    }

    /**
     * Get <p>RO实例内存大小，单位：MB</p> 
     * @return Memory <p>RO实例内存大小，单位：MB</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>RO实例内存大小，单位：MB</p>
     * @param Memory <p>RO实例内存大小，单位：MB</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>RO实例硬盘大小，单位：GB</p> 
     * @return Volume <p>RO实例硬盘大小，单位：GB</p>
     */
    public Long getVolume() {
        return this.Volume;
    }

    /**
     * Set <p>RO实例硬盘大小，单位：GB</p>
     * @param Volume <p>RO实例硬盘大小，单位：GB</p>
     */
    public void setVolume(Long Volume) {
        this.Volume = Volume;
    }

    /**
     * Get <p>每次查询数量</p> 
     * @return Qps <p>每次查询数量</p>
     */
    public Long getQps() {
        return this.Qps;
    }

    /**
     * Set <p>每次查询数量</p>
     * @param Qps <p>每次查询数量</p>
     */
    public void setQps(Long Qps) {
        this.Qps = Qps;
    }

    /**
     * Get <p>RO实例的内网IP地址</p> 
     * @return Vip <p>RO实例的内网IP地址</p>
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set <p>RO实例的内网IP地址</p>
     * @param Vip <p>RO实例的内网IP地址</p>
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get <p>RO实例访问端口</p> 
     * @return Vport <p>RO实例访问端口</p>
     */
    public Long getVport() {
        return this.Vport;
    }

    /**
     * Set <p>RO实例访问端口</p>
     * @param Vport <p>RO实例访问端口</p>
     */
    public void setVport(Long Vport) {
        this.Vport = Vport;
    }

    /**
     * Get <p>RO实例所在私有网络ID</p> 
     * @return VpcId <p>RO实例所在私有网络ID</p>
     */
    public Long getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>RO实例所在私有网络ID</p>
     * @param VpcId <p>RO实例所在私有网络ID</p>
     */
    public void setVpcId(Long VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>RO实例所在私有网络子网ID</p> 
     * @return SubnetId <p>RO实例所在私有网络子网ID</p>
     */
    public Long getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>RO实例所在私有网络子网ID</p>
     * @param SubnetId <p>RO实例所在私有网络子网ID</p>
     */
    public void setSubnetId(Long SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>RO实例规格描述，目前可取值 CUSTOM</p> 
     * @return DeviceType <p>RO实例规格描述，目前可取值 CUSTOM</p>
     */
    public String getDeviceType() {
        return this.DeviceType;
    }

    /**
     * Set <p>RO实例规格描述，目前可取值 CUSTOM</p>
     * @param DeviceType <p>RO实例规格描述，目前可取值 CUSTOM</p>
     */
    public void setDeviceType(String DeviceType) {
        this.DeviceType = DeviceType;
    }

    /**
     * Get <p>RO实例数据库引擎版本，可能返回值：5.1、5.5、5.6、5.7、8.0</p> 
     * @return EngineVersion <p>RO实例数据库引擎版本，可能返回值：5.1、5.5、5.6、5.7、8.0</p>
     */
    public String getEngineVersion() {
        return this.EngineVersion;
    }

    /**
     * Set <p>RO实例数据库引擎版本，可能返回值：5.1、5.5、5.6、5.7、8.0</p>
     * @param EngineVersion <p>RO实例数据库引擎版本，可能返回值：5.1、5.5、5.6、5.7、8.0</p>
     */
    public void setEngineVersion(String EngineVersion) {
        this.EngineVersion = EngineVersion;
    }

    /**
     * Get <p>RO实例到期时间，时间格式：yyyy-mm-dd hh:mm:ss，如实例为按量计费模式，则此字段值为0000-00-00 00:00:00</p> 
     * @return DeadlineTime <p>RO实例到期时间，时间格式：yyyy-mm-dd hh:mm:ss，如实例为按量计费模式，则此字段值为0000-00-00 00:00:00</p>
     */
    public String getDeadlineTime() {
        return this.DeadlineTime;
    }

    /**
     * Set <p>RO实例到期时间，时间格式：yyyy-mm-dd hh:mm:ss，如实例为按量计费模式，则此字段值为0000-00-00 00:00:00</p>
     * @param DeadlineTime <p>RO实例到期时间，时间格式：yyyy-mm-dd hh:mm:ss，如实例为按量计费模式，则此字段值为0000-00-00 00:00:00</p>
     */
    public void setDeadlineTime(String DeadlineTime) {
        this.DeadlineTime = DeadlineTime;
    }

    /**
     * Get <p>RO实例计费类型，可能返回值：0-包年包月，1-按量计费，2-后付费月结</p> 
     * @return PayType <p>RO实例计费类型，可能返回值：0-包年包月，1-按量计费，2-后付费月结</p>
     */
    public Long getPayType() {
        return this.PayType;
    }

    /**
     * Set <p>RO实例计费类型，可能返回值：0-包年包月，1-按量计费，2-后付费月结</p>
     * @param PayType <p>RO实例计费类型，可能返回值：0-包年包月，1-按量计费，2-后付费月结</p>
     */
    public void setPayType(Long PayType) {
        this.PayType = PayType;
    }

    /**
     * Get <p>RO延迟复制状态。</p> 
     * @return ReplicationStatus <p>RO延迟复制状态。</p>
     */
    public String getReplicationStatus() {
        return this.ReplicationStatus;
    }

    /**
     * Set <p>RO延迟复制状态。</p>
     * @param ReplicationStatus <p>RO延迟复制状态。</p>
     */
    public void setReplicationStatus(String ReplicationStatus) {
        this.ReplicationStatus = ReplicationStatus;
    }

    public RoInstanceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RoInstanceInfo(RoInstanceInfo source) {
        if (source.MasterInstanceId != null) {
            this.MasterInstanceId = new String(source.MasterInstanceId);
        }
        if (source.RoStatus != null) {
            this.RoStatus = new String(source.RoStatus);
        }
        if (source.OfflineTime != null) {
            this.OfflineTime = new String(source.OfflineTime);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new Long(source.InstanceType);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.HourFeeStatus != null) {
            this.HourFeeStatus = new Long(source.HourFeeStatus);
        }
        if (source.TaskStatus != null) {
            this.TaskStatus = new Long(source.TaskStatus);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.Volume != null) {
            this.Volume = new Long(source.Volume);
        }
        if (source.Qps != null) {
            this.Qps = new Long(source.Qps);
        }
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.Vport != null) {
            this.Vport = new Long(source.Vport);
        }
        if (source.VpcId != null) {
            this.VpcId = new Long(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new Long(source.SubnetId);
        }
        if (source.DeviceType != null) {
            this.DeviceType = new String(source.DeviceType);
        }
        if (source.EngineVersion != null) {
            this.EngineVersion = new String(source.EngineVersion);
        }
        if (source.DeadlineTime != null) {
            this.DeadlineTime = new String(source.DeadlineTime);
        }
        if (source.PayType != null) {
            this.PayType = new Long(source.PayType);
        }
        if (source.ReplicationStatus != null) {
            this.ReplicationStatus = new String(source.ReplicationStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MasterInstanceId", this.MasterInstanceId);
        this.setParamSimple(map, prefix + "RoStatus", this.RoStatus);
        this.setParamSimple(map, prefix + "OfflineTime", this.OfflineTime);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamSimple(map, prefix + "HourFeeStatus", this.HourFeeStatus);
        this.setParamSimple(map, prefix + "TaskStatus", this.TaskStatus);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "Volume", this.Volume);
        this.setParamSimple(map, prefix + "Qps", this.Qps);
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "Vport", this.Vport);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "DeviceType", this.DeviceType);
        this.setParamSimple(map, prefix + "EngineVersion", this.EngineVersion);
        this.setParamSimple(map, prefix + "DeadlineTime", this.DeadlineTime);
        this.setParamSimple(map, prefix + "PayType", this.PayType);
        this.setParamSimple(map, prefix + "ReplicationStatus", this.ReplicationStatus);

    }
}

