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
package com.tencentcloudapi.goosefs.v20220519.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ClusterInfo extends AbstractModel {

    /**
    * <p>集群ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>集群名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>子网所在的可用区</p>
    */
    @SerializedName("Zone")
    @Expose
    private String Zone;

    /**
    * <p>集群类型, 可填goosefs</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>集群状态 ACTIVE(运行中), CREATING(创建中), DESTROYING(销毁中), FAIL(创建失败),Expanding(扩容中)</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>vpc ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新属性时间</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>Tag数组</p>
    */
    @SerializedName("Tag")
    @Expose
    private Tag [] Tag;

    /**
    * <p>集群版本号</p>
    */
    @SerializedName("SoftVersion")
    @Expose
    private String SoftVersion;

    /**
    * <p>集群部署模式</p>
    */
    @SerializedName("ClusterDeployType")
    @Expose
    private String ClusterDeployType;

    /**
    * <p>集群容量，master 托管模式时=纳管 worker 容量</p>
    */
    @SerializedName("DataCapacity")
    @Expose
    private Long DataCapacity;

    /**
    * <p>master 节点数量</p>
    */
    @SerializedName("MasterNodeCount")
    @Expose
    private Long MasterNodeCount;

    /**
    * <p>worker 节点数量</p>
    */
    @SerializedName("WorkerNodeCount")
    @Expose
    private Long WorkerNodeCount;

    /**
    * <p>client 节点数</p>
    */
    @SerializedName("ClientNodeCount")
    @Expose
    private Long ClientNodeCount;

    /**
    * <p>拥有者Uin</p>
    */
    @SerializedName("OwnerUin")
    @Expose
    private Long OwnerUin;

    /**
     * Get <p>集群ID</p> 
     * @return ClusterId <p>集群ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群ID</p>
     * @param ClusterId <p>集群ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>集群名</p> 
     * @return Name <p>集群名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>集群名</p>
     * @param Name <p>集群名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>子网所在的可用区</p> 
     * @return Zone <p>子网所在的可用区</p>
     */
    public String getZone() {
        return this.Zone;
    }

    /**
     * Set <p>子网所在的可用区</p>
     * @param Zone <p>子网所在的可用区</p>
     */
    public void setZone(String Zone) {
        this.Zone = Zone;
    }

    /**
     * Get <p>集群类型, 可填goosefs</p> 
     * @return Type <p>集群类型, 可填goosefs</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>集群类型, 可填goosefs</p>
     * @param Type <p>集群类型, 可填goosefs</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>集群状态 ACTIVE(运行中), CREATING(创建中), DESTROYING(销毁中), FAIL(创建失败),Expanding(扩容中)</p> 
     * @return Status <p>集群状态 ACTIVE(运行中), CREATING(创建中), DESTROYING(销毁中), FAIL(创建失败),Expanding(扩容中)</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>集群状态 ACTIVE(运行中), CREATING(创建中), DESTROYING(销毁中), FAIL(创建失败),Expanding(扩容中)</p>
     * @param Status <p>集群状态 ACTIVE(运行中), CREATING(创建中), DESTROYING(销毁中), FAIL(创建失败),Expanding(扩容中)</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>vpc ID</p> 
     * @return VpcId <p>vpc ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>vpc ID</p>
     * @param VpcId <p>vpc ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网ID</p> 
     * @return SubnetId <p>子网ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网ID</p>
     * @param SubnetId <p>子网ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新属性时间</p> 
     * @return ModifyTime <p>更新属性时间</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>更新属性时间</p>
     * @param ModifyTime <p>更新属性时间</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>Tag数组</p> 
     * @return Tag <p>Tag数组</p>
     */
    public Tag [] getTag() {
        return this.Tag;
    }

    /**
     * Set <p>Tag数组</p>
     * @param Tag <p>Tag数组</p>
     */
    public void setTag(Tag [] Tag) {
        this.Tag = Tag;
    }

    /**
     * Get <p>集群版本号</p> 
     * @return SoftVersion <p>集群版本号</p>
     */
    public String getSoftVersion() {
        return this.SoftVersion;
    }

    /**
     * Set <p>集群版本号</p>
     * @param SoftVersion <p>集群版本号</p>
     */
    public void setSoftVersion(String SoftVersion) {
        this.SoftVersion = SoftVersion;
    }

    /**
     * Get <p>集群部署模式</p> 
     * @return ClusterDeployType <p>集群部署模式</p>
     */
    public String getClusterDeployType() {
        return this.ClusterDeployType;
    }

    /**
     * Set <p>集群部署模式</p>
     * @param ClusterDeployType <p>集群部署模式</p>
     */
    public void setClusterDeployType(String ClusterDeployType) {
        this.ClusterDeployType = ClusterDeployType;
    }

    /**
     * Get <p>集群容量，master 托管模式时=纳管 worker 容量</p> 
     * @return DataCapacity <p>集群容量，master 托管模式时=纳管 worker 容量</p>
     */
    public Long getDataCapacity() {
        return this.DataCapacity;
    }

    /**
     * Set <p>集群容量，master 托管模式时=纳管 worker 容量</p>
     * @param DataCapacity <p>集群容量，master 托管模式时=纳管 worker 容量</p>
     */
    public void setDataCapacity(Long DataCapacity) {
        this.DataCapacity = DataCapacity;
    }

    /**
     * Get <p>master 节点数量</p> 
     * @return MasterNodeCount <p>master 节点数量</p>
     */
    public Long getMasterNodeCount() {
        return this.MasterNodeCount;
    }

    /**
     * Set <p>master 节点数量</p>
     * @param MasterNodeCount <p>master 节点数量</p>
     */
    public void setMasterNodeCount(Long MasterNodeCount) {
        this.MasterNodeCount = MasterNodeCount;
    }

    /**
     * Get <p>worker 节点数量</p> 
     * @return WorkerNodeCount <p>worker 节点数量</p>
     */
    public Long getWorkerNodeCount() {
        return this.WorkerNodeCount;
    }

    /**
     * Set <p>worker 节点数量</p>
     * @param WorkerNodeCount <p>worker 节点数量</p>
     */
    public void setWorkerNodeCount(Long WorkerNodeCount) {
        this.WorkerNodeCount = WorkerNodeCount;
    }

    /**
     * Get <p>client 节点数</p> 
     * @return ClientNodeCount <p>client 节点数</p>
     */
    public Long getClientNodeCount() {
        return this.ClientNodeCount;
    }

    /**
     * Set <p>client 节点数</p>
     * @param ClientNodeCount <p>client 节点数</p>
     */
    public void setClientNodeCount(Long ClientNodeCount) {
        this.ClientNodeCount = ClientNodeCount;
    }

    /**
     * Get <p>拥有者Uin</p> 
     * @return OwnerUin <p>拥有者Uin</p>
     */
    public Long getOwnerUin() {
        return this.OwnerUin;
    }

    /**
     * Set <p>拥有者Uin</p>
     * @param OwnerUin <p>拥有者Uin</p>
     */
    public void setOwnerUin(Long OwnerUin) {
        this.OwnerUin = OwnerUin;
    }

    public ClusterInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ClusterInfo(ClusterInfo source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Zone != null) {
            this.Zone = new String(source.Zone);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Tag != null) {
            this.Tag = new Tag[source.Tag.length];
            for (int i = 0; i < source.Tag.length; i++) {
                this.Tag[i] = new Tag(source.Tag[i]);
            }
        }
        if (source.SoftVersion != null) {
            this.SoftVersion = new String(source.SoftVersion);
        }
        if (source.ClusterDeployType != null) {
            this.ClusterDeployType = new String(source.ClusterDeployType);
        }
        if (source.DataCapacity != null) {
            this.DataCapacity = new Long(source.DataCapacity);
        }
        if (source.MasterNodeCount != null) {
            this.MasterNodeCount = new Long(source.MasterNodeCount);
        }
        if (source.WorkerNodeCount != null) {
            this.WorkerNodeCount = new Long(source.WorkerNodeCount);
        }
        if (source.ClientNodeCount != null) {
            this.ClientNodeCount = new Long(source.ClientNodeCount);
        }
        if (source.OwnerUin != null) {
            this.OwnerUin = new Long(source.OwnerUin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Zone", this.Zone);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamArrayObj(map, prefix + "Tag.", this.Tag);
        this.setParamSimple(map, prefix + "SoftVersion", this.SoftVersion);
        this.setParamSimple(map, prefix + "ClusterDeployType", this.ClusterDeployType);
        this.setParamSimple(map, prefix + "DataCapacity", this.DataCapacity);
        this.setParamSimple(map, prefix + "MasterNodeCount", this.MasterNodeCount);
        this.setParamSimple(map, prefix + "WorkerNodeCount", this.WorkerNodeCount);
        this.setParamSimple(map, prefix + "ClientNodeCount", this.ClientNodeCount);
        this.setParamSimple(map, prefix + "OwnerUin", this.OwnerUin);

    }
}

