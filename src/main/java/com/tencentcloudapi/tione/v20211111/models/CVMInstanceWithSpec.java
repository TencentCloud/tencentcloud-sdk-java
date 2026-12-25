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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CVMInstanceWithSpec extends AbstractModel {

    /**
    * <p>CVM实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>CVM实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>配置项</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Spec")
    @Expose
    private Spec Spec;

    /**
    * <p>刊例价</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Price")
    @Expose
    private Float Price;

    /**
    * <p>无法纳管原因</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RejectedReasons")
    @Expose
    private String [] RejectedReasons;

    /**
    * <p>相关安全组ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
    * <p>VPC相关信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("VirtualPrivateCloud")
    @Expose
    private VPCInfo VirtualPrivateCloud;

    /**
    * <p>系统盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SystemDisk")
    @Expose
    private SystemDisk SystemDisk;

    /**
    * <p>数据盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataDisks")
    @Expose
    private DataDisk [] DataDisks;

    /**
    * <p>节点的标签信息</p>
    */
    @SerializedName("TagSet")
    @Expose
    private Tag [] TagSet;

    /**
    * <p>本地盘信息</p>
    */
    @SerializedName("LocalDiskTypeList")
    @Expose
    private LocalDiskType [] LocalDiskTypeList;

    /**
    * <p>队列ID</p>
    */
    @SerializedName("Quota")
    @Expose
    private Long Quota;

    /**
     * Get <p>CVM实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id <p>CVM实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>CVM实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id <p>CVM实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>CVM实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>CVM实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>CVM实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>CVM实例名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>配置项</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Spec <p>配置项</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Spec getSpec() {
        return this.Spec;
    }

    /**
     * Set <p>配置项</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Spec <p>配置项</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSpec(Spec Spec) {
        this.Spec = Spec;
    }

    /**
     * Get <p>刊例价</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Price <p>刊例价</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getPrice() {
        return this.Price;
    }

    /**
     * Set <p>刊例价</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Price <p>刊例价</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPrice(Float Price) {
        this.Price = Price;
    }

    /**
     * Get <p>无法纳管原因</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RejectedReasons <p>无法纳管原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getRejectedReasons() {
        return this.RejectedReasons;
    }

    /**
     * Set <p>无法纳管原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param RejectedReasons <p>无法纳管原因</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRejectedReasons(String [] RejectedReasons) {
        this.RejectedReasons = RejectedReasons;
    }

    /**
     * Get <p>相关安全组ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SecurityGroupIds <p>相关安全组ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>相关安全组ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SecurityGroupIds <p>相关安全组ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    /**
     * Get <p>VPC相关信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return VirtualPrivateCloud <p>VPC相关信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public VPCInfo getVirtualPrivateCloud() {
        return this.VirtualPrivateCloud;
    }

    /**
     * Set <p>VPC相关信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param VirtualPrivateCloud <p>VPC相关信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVirtualPrivateCloud(VPCInfo VirtualPrivateCloud) {
        this.VirtualPrivateCloud = VirtualPrivateCloud;
    }

    /**
     * Get <p>系统盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SystemDisk <p>系统盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SystemDisk getSystemDisk() {
        return this.SystemDisk;
    }

    /**
     * Set <p>系统盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SystemDisk <p>系统盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSystemDisk(SystemDisk SystemDisk) {
        this.SystemDisk = SystemDisk;
    }

    /**
     * Get <p>数据盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataDisks <p>数据盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DataDisk [] getDataDisks() {
        return this.DataDisks;
    }

    /**
     * Set <p>数据盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataDisks <p>数据盘信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataDisks(DataDisk [] DataDisks) {
        this.DataDisks = DataDisks;
    }

    /**
     * Get <p>节点的标签信息</p> 
     * @return TagSet <p>节点的标签信息</p>
     */
    public Tag [] getTagSet() {
        return this.TagSet;
    }

    /**
     * Set <p>节点的标签信息</p>
     * @param TagSet <p>节点的标签信息</p>
     */
    public void setTagSet(Tag [] TagSet) {
        this.TagSet = TagSet;
    }

    /**
     * Get <p>本地盘信息</p> 
     * @return LocalDiskTypeList <p>本地盘信息</p>
     */
    public LocalDiskType [] getLocalDiskTypeList() {
        return this.LocalDiskTypeList;
    }

    /**
     * Set <p>本地盘信息</p>
     * @param LocalDiskTypeList <p>本地盘信息</p>
     */
    public void setLocalDiskTypeList(LocalDiskType [] LocalDiskTypeList) {
        this.LocalDiskTypeList = LocalDiskTypeList;
    }

    /**
     * Get <p>队列ID</p> 
     * @return Quota <p>队列ID</p>
     */
    public Long getQuota() {
        return this.Quota;
    }

    /**
     * Set <p>队列ID</p>
     * @param Quota <p>队列ID</p>
     */
    public void setQuota(Long Quota) {
        this.Quota = Quota;
    }

    public CVMInstanceWithSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CVMInstanceWithSpec(CVMInstanceWithSpec source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Spec != null) {
            this.Spec = new Spec(source.Spec);
        }
        if (source.Price != null) {
            this.Price = new Float(source.Price);
        }
        if (source.RejectedReasons != null) {
            this.RejectedReasons = new String[source.RejectedReasons.length];
            for (int i = 0; i < source.RejectedReasons.length; i++) {
                this.RejectedReasons[i] = new String(source.RejectedReasons[i]);
            }
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
        if (source.VirtualPrivateCloud != null) {
            this.VirtualPrivateCloud = new VPCInfo(source.VirtualPrivateCloud);
        }
        if (source.SystemDisk != null) {
            this.SystemDisk = new SystemDisk(source.SystemDisk);
        }
        if (source.DataDisks != null) {
            this.DataDisks = new DataDisk[source.DataDisks.length];
            for (int i = 0; i < source.DataDisks.length; i++) {
                this.DataDisks[i] = new DataDisk(source.DataDisks[i]);
            }
        }
        if (source.TagSet != null) {
            this.TagSet = new Tag[source.TagSet.length];
            for (int i = 0; i < source.TagSet.length; i++) {
                this.TagSet[i] = new Tag(source.TagSet[i]);
            }
        }
        if (source.LocalDiskTypeList != null) {
            this.LocalDiskTypeList = new LocalDiskType[source.LocalDiskTypeList.length];
            for (int i = 0; i < source.LocalDiskTypeList.length; i++) {
                this.LocalDiskTypeList[i] = new LocalDiskType(source.LocalDiskTypeList[i]);
            }
        }
        if (source.Quota != null) {
            this.Quota = new Long(source.Quota);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "Spec.", this.Spec);
        this.setParamSimple(map, prefix + "Price", this.Price);
        this.setParamArraySimple(map, prefix + "RejectedReasons.", this.RejectedReasons);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);
        this.setParamObj(map, prefix + "VirtualPrivateCloud.", this.VirtualPrivateCloud);
        this.setParamObj(map, prefix + "SystemDisk.", this.SystemDisk);
        this.setParamArrayObj(map, prefix + "DataDisks.", this.DataDisks);
        this.setParamArrayObj(map, prefix + "TagSet.", this.TagSet);
        this.setParamArrayObj(map, prefix + "LocalDiskTypeList.", this.LocalDiskTypeList);
        this.setParamSimple(map, prefix + "Quota", this.Quota);

    }
}

