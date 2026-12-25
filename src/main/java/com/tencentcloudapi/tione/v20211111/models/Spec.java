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

public class Spec extends AbstractModel {

    /**
    * <p>计费项标签</p>
    */
    @SerializedName("SpecId")
    @Expose
    private String SpecId;

    /**
    * <p>计费项名称</p>
    */
    @SerializedName("SpecName")
    @Expose
    private String SpecName;

    /**
    * <p>计费项显示名称</p>
    */
    @SerializedName("SpecAlias")
    @Expose
    private String SpecAlias;

    /**
    * <p>是否售罄</p>
    */
    @SerializedName("Available")
    @Expose
    private Boolean Available;

    /**
    * <p>当前资源售罄时，可用的区域有哪些</p>
    */
    @SerializedName("AvailableRegion")
    @Expose
    private String [] AvailableRegion;

    /**
    * <p>当前计费项支持的特性</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SpecFeatures")
    @Expose
    private String [] SpecFeatures;

    /**
    * <p>计费项类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SpecType")
    @Expose
    private String SpecType;

    /**
    * <p>GPU类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GpuType")
    @Expose
    private String GpuType;

    /**
    * <p>计费项pid</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Pid")
    @Expose
    private String Pid;

    /**
    * <p>计费项CategoryId</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CategoryId")
    @Expose
    private String CategoryId;

    /**
    * <p>CPU核数; 单位为1/1000核，比如100表示0.1核</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>内存；单位为1MB</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>总卡数；单位为1/100卡，比如100代表1卡</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Gpu")
    @Expose
    private Long Gpu;

    /**
    * <p>显存；单位为1/100GB，比如100代表1GB</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GpuMemory")
    @Expose
    private Long GpuMemory;

    /**
    * <p>cvm类型</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CVMInstanceType")
    @Expose
    private String CVMInstanceType;

    /**
    * <p>是否被配额限制</p>
    */
    @SerializedName("QuotaAllowed")
    @Expose
    private Boolean QuotaAllowed;

    /**
    * <p>CVM机型实例族</p>
    */
    @SerializedName("InstanceFamily")
    @Expose
    private String InstanceFamily;

    /**
    * <p>本地磁盘信息</p>
    */
    @SerializedName("LocalDiskTypeList")
    @Expose
    private LocalDiskType [] LocalDiskTypeList;

    /**
    * <p>规格对应的额度(非精确)</p>
    */
    @SerializedName("Quota")
    @Expose
    private Long Quota;

    /**
    * <p>支持的集群队列列表</p>
    */
    @SerializedName("SupportedClusterList")
    @Expose
    private ClusterRoomInfo [] SupportedClusterList;

    /**
    * <p>可供货的可用区列表</p>
    */
    @SerializedName("AvailableZones")
    @Expose
    private ZoneInfo [] AvailableZones;

    /**
    * <p>售罄原因</p>
    */
    @SerializedName("SoldOutReason")
    @Expose
    private String SoldOutReason;

    /**
     * Get <p>计费项标签</p> 
     * @return SpecId <p>计费项标签</p>
     */
    public String getSpecId() {
        return this.SpecId;
    }

    /**
     * Set <p>计费项标签</p>
     * @param SpecId <p>计费项标签</p>
     */
    public void setSpecId(String SpecId) {
        this.SpecId = SpecId;
    }

    /**
     * Get <p>计费项名称</p> 
     * @return SpecName <p>计费项名称</p>
     */
    public String getSpecName() {
        return this.SpecName;
    }

    /**
     * Set <p>计费项名称</p>
     * @param SpecName <p>计费项名称</p>
     */
    public void setSpecName(String SpecName) {
        this.SpecName = SpecName;
    }

    /**
     * Get <p>计费项显示名称</p> 
     * @return SpecAlias <p>计费项显示名称</p>
     */
    public String getSpecAlias() {
        return this.SpecAlias;
    }

    /**
     * Set <p>计费项显示名称</p>
     * @param SpecAlias <p>计费项显示名称</p>
     */
    public void setSpecAlias(String SpecAlias) {
        this.SpecAlias = SpecAlias;
    }

    /**
     * Get <p>是否售罄</p> 
     * @return Available <p>是否售罄</p>
     */
    public Boolean getAvailable() {
        return this.Available;
    }

    /**
     * Set <p>是否售罄</p>
     * @param Available <p>是否售罄</p>
     */
    public void setAvailable(Boolean Available) {
        this.Available = Available;
    }

    /**
     * Get <p>当前资源售罄时，可用的区域有哪些</p> 
     * @return AvailableRegion <p>当前资源售罄时，可用的区域有哪些</p>
     */
    public String [] getAvailableRegion() {
        return this.AvailableRegion;
    }

    /**
     * Set <p>当前资源售罄时，可用的区域有哪些</p>
     * @param AvailableRegion <p>当前资源售罄时，可用的区域有哪些</p>
     */
    public void setAvailableRegion(String [] AvailableRegion) {
        this.AvailableRegion = AvailableRegion;
    }

    /**
     * Get <p>当前计费项支持的特性</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SpecFeatures <p>当前计费项支持的特性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getSpecFeatures() {
        return this.SpecFeatures;
    }

    /**
     * Set <p>当前计费项支持的特性</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SpecFeatures <p>当前计费项支持的特性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSpecFeatures(String [] SpecFeatures) {
        this.SpecFeatures = SpecFeatures;
    }

    /**
     * Get <p>计费项类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SpecType <p>计费项类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSpecType() {
        return this.SpecType;
    }

    /**
     * Set <p>计费项类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SpecType <p>计费项类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSpecType(String SpecType) {
        this.SpecType = SpecType;
    }

    /**
     * Get <p>GPU类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GpuType <p>GPU类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGpuType() {
        return this.GpuType;
    }

    /**
     * Set <p>GPU类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GpuType <p>GPU类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGpuType(String GpuType) {
        this.GpuType = GpuType;
    }

    /**
     * Get <p>计费项pid</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Pid <p>计费项pid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPid() {
        return this.Pid;
    }

    /**
     * Set <p>计费项pid</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Pid <p>计费项pid</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPid(String Pid) {
        this.Pid = Pid;
    }

    /**
     * Get <p>计费项CategoryId</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CategoryId <p>计费项CategoryId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCategoryId() {
        return this.CategoryId;
    }

    /**
     * Set <p>计费项CategoryId</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CategoryId <p>计费项CategoryId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCategoryId(String CategoryId) {
        this.CategoryId = CategoryId;
    }

    /**
     * Get <p>CPU核数; 单位为1/1000核，比如100表示0.1核</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cpu <p>CPU核数; 单位为1/1000核，比如100表示0.1核</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>CPU核数; 单位为1/1000核，比如100表示0.1核</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cpu <p>CPU核数; 单位为1/1000核，比如100表示0.1核</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>内存；单位为1MB</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Memory <p>内存；单位为1MB</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>内存；单位为1MB</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Memory <p>内存；单位为1MB</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>总卡数；单位为1/100卡，比如100代表1卡</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Gpu <p>总卡数；单位为1/100卡，比如100代表1卡</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getGpu() {
        return this.Gpu;
    }

    /**
     * Set <p>总卡数；单位为1/100卡，比如100代表1卡</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Gpu <p>总卡数；单位为1/100卡，比如100代表1卡</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGpu(Long Gpu) {
        this.Gpu = Gpu;
    }

    /**
     * Get <p>显存；单位为1/100GB，比如100代表1GB</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GpuMemory <p>显存；单位为1/100GB，比如100代表1GB</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getGpuMemory() {
        return this.GpuMemory;
    }

    /**
     * Set <p>显存；单位为1/100GB，比如100代表1GB</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param GpuMemory <p>显存；单位为1/100GB，比如100代表1GB</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGpuMemory(Long GpuMemory) {
        this.GpuMemory = GpuMemory;
    }

    /**
     * Get <p>cvm类型</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CVMInstanceType <p>cvm类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCVMInstanceType() {
        return this.CVMInstanceType;
    }

    /**
     * Set <p>cvm类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CVMInstanceType <p>cvm类型</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCVMInstanceType(String CVMInstanceType) {
        this.CVMInstanceType = CVMInstanceType;
    }

    /**
     * Get <p>是否被配额限制</p> 
     * @return QuotaAllowed <p>是否被配额限制</p>
     */
    public Boolean getQuotaAllowed() {
        return this.QuotaAllowed;
    }

    /**
     * Set <p>是否被配额限制</p>
     * @param QuotaAllowed <p>是否被配额限制</p>
     */
    public void setQuotaAllowed(Boolean QuotaAllowed) {
        this.QuotaAllowed = QuotaAllowed;
    }

    /**
     * Get <p>CVM机型实例族</p> 
     * @return InstanceFamily <p>CVM机型实例族</p>
     */
    public String getInstanceFamily() {
        return this.InstanceFamily;
    }

    /**
     * Set <p>CVM机型实例族</p>
     * @param InstanceFamily <p>CVM机型实例族</p>
     */
    public void setInstanceFamily(String InstanceFamily) {
        this.InstanceFamily = InstanceFamily;
    }

    /**
     * Get <p>本地磁盘信息</p> 
     * @return LocalDiskTypeList <p>本地磁盘信息</p>
     */
    public LocalDiskType [] getLocalDiskTypeList() {
        return this.LocalDiskTypeList;
    }

    /**
     * Set <p>本地磁盘信息</p>
     * @param LocalDiskTypeList <p>本地磁盘信息</p>
     */
    public void setLocalDiskTypeList(LocalDiskType [] LocalDiskTypeList) {
        this.LocalDiskTypeList = LocalDiskTypeList;
    }

    /**
     * Get <p>规格对应的额度(非精确)</p> 
     * @return Quota <p>规格对应的额度(非精确)</p>
     */
    public Long getQuota() {
        return this.Quota;
    }

    /**
     * Set <p>规格对应的额度(非精确)</p>
     * @param Quota <p>规格对应的额度(非精确)</p>
     */
    public void setQuota(Long Quota) {
        this.Quota = Quota;
    }

    /**
     * Get <p>支持的集群队列列表</p> 
     * @return SupportedClusterList <p>支持的集群队列列表</p>
     */
    public ClusterRoomInfo [] getSupportedClusterList() {
        return this.SupportedClusterList;
    }

    /**
     * Set <p>支持的集群队列列表</p>
     * @param SupportedClusterList <p>支持的集群队列列表</p>
     */
    public void setSupportedClusterList(ClusterRoomInfo [] SupportedClusterList) {
        this.SupportedClusterList = SupportedClusterList;
    }

    /**
     * Get <p>可供货的可用区列表</p> 
     * @return AvailableZones <p>可供货的可用区列表</p>
     */
    public ZoneInfo [] getAvailableZones() {
        return this.AvailableZones;
    }

    /**
     * Set <p>可供货的可用区列表</p>
     * @param AvailableZones <p>可供货的可用区列表</p>
     */
    public void setAvailableZones(ZoneInfo [] AvailableZones) {
        this.AvailableZones = AvailableZones;
    }

    /**
     * Get <p>售罄原因</p> 
     * @return SoldOutReason <p>售罄原因</p>
     */
    public String getSoldOutReason() {
        return this.SoldOutReason;
    }

    /**
     * Set <p>售罄原因</p>
     * @param SoldOutReason <p>售罄原因</p>
     */
    public void setSoldOutReason(String SoldOutReason) {
        this.SoldOutReason = SoldOutReason;
    }

    public Spec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Spec(Spec source) {
        if (source.SpecId != null) {
            this.SpecId = new String(source.SpecId);
        }
        if (source.SpecName != null) {
            this.SpecName = new String(source.SpecName);
        }
        if (source.SpecAlias != null) {
            this.SpecAlias = new String(source.SpecAlias);
        }
        if (source.Available != null) {
            this.Available = new Boolean(source.Available);
        }
        if (source.AvailableRegion != null) {
            this.AvailableRegion = new String[source.AvailableRegion.length];
            for (int i = 0; i < source.AvailableRegion.length; i++) {
                this.AvailableRegion[i] = new String(source.AvailableRegion[i]);
            }
        }
        if (source.SpecFeatures != null) {
            this.SpecFeatures = new String[source.SpecFeatures.length];
            for (int i = 0; i < source.SpecFeatures.length; i++) {
                this.SpecFeatures[i] = new String(source.SpecFeatures[i]);
            }
        }
        if (source.SpecType != null) {
            this.SpecType = new String(source.SpecType);
        }
        if (source.GpuType != null) {
            this.GpuType = new String(source.GpuType);
        }
        if (source.Pid != null) {
            this.Pid = new String(source.Pid);
        }
        if (source.CategoryId != null) {
            this.CategoryId = new String(source.CategoryId);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.Gpu != null) {
            this.Gpu = new Long(source.Gpu);
        }
        if (source.GpuMemory != null) {
            this.GpuMemory = new Long(source.GpuMemory);
        }
        if (source.CVMInstanceType != null) {
            this.CVMInstanceType = new String(source.CVMInstanceType);
        }
        if (source.QuotaAllowed != null) {
            this.QuotaAllowed = new Boolean(source.QuotaAllowed);
        }
        if (source.InstanceFamily != null) {
            this.InstanceFamily = new String(source.InstanceFamily);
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
        if (source.SupportedClusterList != null) {
            this.SupportedClusterList = new ClusterRoomInfo[source.SupportedClusterList.length];
            for (int i = 0; i < source.SupportedClusterList.length; i++) {
                this.SupportedClusterList[i] = new ClusterRoomInfo(source.SupportedClusterList[i]);
            }
        }
        if (source.AvailableZones != null) {
            this.AvailableZones = new ZoneInfo[source.AvailableZones.length];
            for (int i = 0; i < source.AvailableZones.length; i++) {
                this.AvailableZones[i] = new ZoneInfo(source.AvailableZones[i]);
            }
        }
        if (source.SoldOutReason != null) {
            this.SoldOutReason = new String(source.SoldOutReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SpecId", this.SpecId);
        this.setParamSimple(map, prefix + "SpecName", this.SpecName);
        this.setParamSimple(map, prefix + "SpecAlias", this.SpecAlias);
        this.setParamSimple(map, prefix + "Available", this.Available);
        this.setParamArraySimple(map, prefix + "AvailableRegion.", this.AvailableRegion);
        this.setParamArraySimple(map, prefix + "SpecFeatures.", this.SpecFeatures);
        this.setParamSimple(map, prefix + "SpecType", this.SpecType);
        this.setParamSimple(map, prefix + "GpuType", this.GpuType);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "CategoryId", this.CategoryId);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "Gpu", this.Gpu);
        this.setParamSimple(map, prefix + "GpuMemory", this.GpuMemory);
        this.setParamSimple(map, prefix + "CVMInstanceType", this.CVMInstanceType);
        this.setParamSimple(map, prefix + "QuotaAllowed", this.QuotaAllowed);
        this.setParamSimple(map, prefix + "InstanceFamily", this.InstanceFamily);
        this.setParamArrayObj(map, prefix + "LocalDiskTypeList.", this.LocalDiskTypeList);
        this.setParamSimple(map, prefix + "Quota", this.Quota);
        this.setParamArrayObj(map, prefix + "SupportedClusterList.", this.SupportedClusterList);
        this.setParamArrayObj(map, prefix + "AvailableZones.", this.AvailableZones);
        this.setParamSimple(map, prefix + "SoldOutReason", this.SoldOutReason);

    }
}

