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
package com.tencentcloudapi.cetcd.v20220325.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateEtcdInstanceRequest extends AbstractModel {

    /**
    * <p>etcd实例名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>etcd所属vpc</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>etcd对外提供访问ip地址所在子网</p>
    */
    @SerializedName("ServiceSubnetId")
    @Expose
    private String ServiceSubnetId;

    /**
    * <p>etcd部署子网</p>
    */
    @SerializedName("SubnetIds")
    @Expose
    private String [] SubnetIds;

    /**
    * <p>etcd版本</p>
    */
    @SerializedName("EtcdVersion")
    @Expose
    private String EtcdVersion;

    /**
    * <p>etcd节点个数，可选范围: 1, 3, 5</p>
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * <p>etcd集群描述信息</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>节点cpu</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>节点内存</p>
    */
    @SerializedName("Mem")
    @Expose
    private Long Mem;

    /**
    * <p>节点存储类型</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>高级设置</p>
    */
    @SerializedName("AdvancedSettings")
    @Expose
    private EtcdAdvancedSettings AdvancedSettings;

    /**
    * <p>实例绑定安全组列表</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>腾讯云标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>付费类型：<br>PREPAID 预付费<br>POSTPAID_BY_HOUR 后付费按小时付费</p>
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>预付费相关配置</p>
    */
    @SerializedName("ChargePrepaid")
    @Expose
    private ChargePrepaidConfig ChargePrepaid;

    /**
    * <p>存储大小GB</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>删除保护，true 删除保护开启；false删除保护关闭</p>
    */
    @SerializedName("DeletionProtection")
    @Expose
    private Boolean DeletionProtection;

    /**
     * Get <p>etcd实例名称</p> 
     * @return Name <p>etcd实例名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>etcd实例名称</p>
     * @param Name <p>etcd实例名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>etcd所属vpc</p> 
     * @return VpcId <p>etcd所属vpc</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>etcd所属vpc</p>
     * @param VpcId <p>etcd所属vpc</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>etcd对外提供访问ip地址所在子网</p> 
     * @return ServiceSubnetId <p>etcd对外提供访问ip地址所在子网</p>
     */
    public String getServiceSubnetId() {
        return this.ServiceSubnetId;
    }

    /**
     * Set <p>etcd对外提供访问ip地址所在子网</p>
     * @param ServiceSubnetId <p>etcd对外提供访问ip地址所在子网</p>
     */
    public void setServiceSubnetId(String ServiceSubnetId) {
        this.ServiceSubnetId = ServiceSubnetId;
    }

    /**
     * Get <p>etcd部署子网</p> 
     * @return SubnetIds <p>etcd部署子网</p>
     */
    public String [] getSubnetIds() {
        return this.SubnetIds;
    }

    /**
     * Set <p>etcd部署子网</p>
     * @param SubnetIds <p>etcd部署子网</p>
     */
    public void setSubnetIds(String [] SubnetIds) {
        this.SubnetIds = SubnetIds;
    }

    /**
     * Get <p>etcd版本</p> 
     * @return EtcdVersion <p>etcd版本</p>
     */
    public String getEtcdVersion() {
        return this.EtcdVersion;
    }

    /**
     * Set <p>etcd版本</p>
     * @param EtcdVersion <p>etcd版本</p>
     */
    public void setEtcdVersion(String EtcdVersion) {
        this.EtcdVersion = EtcdVersion;
    }

    /**
     * Get <p>etcd节点个数，可选范围: 1, 3, 5</p> 
     * @return Size <p>etcd节点个数，可选范围: 1, 3, 5</p>
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set <p>etcd节点个数，可选范围: 1, 3, 5</p>
     * @param Size <p>etcd节点个数，可选范围: 1, 3, 5</p>
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get <p>etcd集群描述信息</p> 
     * @return Description <p>etcd集群描述信息</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>etcd集群描述信息</p>
     * @param Description <p>etcd集群描述信息</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>节点cpu</p> 
     * @return Cpu <p>节点cpu</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>节点cpu</p>
     * @param Cpu <p>节点cpu</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>节点内存</p> 
     * @return Mem <p>节点内存</p>
     */
    public Long getMem() {
        return this.Mem;
    }

    /**
     * Set <p>节点内存</p>
     * @param Mem <p>节点内存</p>
     */
    public void setMem(Long Mem) {
        this.Mem = Mem;
    }

    /**
     * Get <p>节点存储类型</p> 
     * @return StorageType <p>节点存储类型</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>节点存储类型</p>
     * @param StorageType <p>节点存储类型</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>高级设置</p> 
     * @return AdvancedSettings <p>高级设置</p>
     */
    public EtcdAdvancedSettings getAdvancedSettings() {
        return this.AdvancedSettings;
    }

    /**
     * Set <p>高级设置</p>
     * @param AdvancedSettings <p>高级设置</p>
     */
    public void setAdvancedSettings(EtcdAdvancedSettings AdvancedSettings) {
        this.AdvancedSettings = AdvancedSettings;
    }

    /**
     * Get <p>实例绑定安全组列表</p> 
     * @return SecurityGroupIds <p>实例绑定安全组列表</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>实例绑定安全组列表</p>
     * @param SecurityGroupIds <p>实例绑定安全组列表</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>腾讯云标签</p> 
     * @return Tags <p>腾讯云标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>腾讯云标签</p>
     * @param Tags <p>腾讯云标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>付费类型：<br>PREPAID 预付费<br>POSTPAID_BY_HOUR 后付费按小时付费</p> 
     * @return ChargeType <p>付费类型：<br>PREPAID 预付费<br>POSTPAID_BY_HOUR 后付费按小时付费</p>
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>付费类型：<br>PREPAID 预付费<br>POSTPAID_BY_HOUR 后付费按小时付费</p>
     * @param ChargeType <p>付费类型：<br>PREPAID 预付费<br>POSTPAID_BY_HOUR 后付费按小时付费</p>
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>预付费相关配置</p> 
     * @return ChargePrepaid <p>预付费相关配置</p>
     */
    public ChargePrepaidConfig getChargePrepaid() {
        return this.ChargePrepaid;
    }

    /**
     * Set <p>预付费相关配置</p>
     * @param ChargePrepaid <p>预付费相关配置</p>
     */
    public void setChargePrepaid(ChargePrepaidConfig ChargePrepaid) {
        this.ChargePrepaid = ChargePrepaid;
    }

    /**
     * Get <p>存储大小GB</p> 
     * @return DiskSize <p>存储大小GB</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>存储大小GB</p>
     * @param DiskSize <p>存储大小GB</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>删除保护，true 删除保护开启；false删除保护关闭</p> 
     * @return DeletionProtection <p>删除保护，true 删除保护开启；false删除保护关闭</p>
     */
    public Boolean getDeletionProtection() {
        return this.DeletionProtection;
    }

    /**
     * Set <p>删除保护，true 删除保护开启；false删除保护关闭</p>
     * @param DeletionProtection <p>删除保护，true 删除保护开启；false删除保护关闭</p>
     */
    public void setDeletionProtection(Boolean DeletionProtection) {
        this.DeletionProtection = DeletionProtection;
    }

    public CreateEtcdInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEtcdInstanceRequest(CreateEtcdInstanceRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.ServiceSubnetId != null) {
            this.ServiceSubnetId = new String(source.ServiceSubnetId);
        }
        if (source.SubnetIds != null) {
            this.SubnetIds = new String[source.SubnetIds.length];
            for (int i = 0; i < source.SubnetIds.length; i++) {
                this.SubnetIds[i] = new String(source.SubnetIds[i]);
            }
        }
        if (source.EtcdVersion != null) {
            this.EtcdVersion = new String(source.EtcdVersion);
        }
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Mem != null) {
            this.Mem = new Long(source.Mem);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.AdvancedSettings != null) {
            this.AdvancedSettings = new EtcdAdvancedSettings(source.AdvancedSettings);
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
        if (source.ChargePrepaid != null) {
            this.ChargePrepaid = new ChargePrepaidConfig(source.ChargePrepaid);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.DeletionProtection != null) {
            this.DeletionProtection = new Boolean(source.DeletionProtection);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "ServiceSubnetId", this.ServiceSubnetId);
        this.setParamArraySimple(map, prefix + "SubnetIds.", this.SubnetIds);
        this.setParamSimple(map, prefix + "EtcdVersion", this.EtcdVersion);
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Mem", this.Mem);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamObj(map, prefix + "AdvancedSettings.", this.AdvancedSettings);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamObj(map, prefix + "ChargePrepaid.", this.ChargePrepaid);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "DeletionProtection", this.DeletionProtection);

    }
}

