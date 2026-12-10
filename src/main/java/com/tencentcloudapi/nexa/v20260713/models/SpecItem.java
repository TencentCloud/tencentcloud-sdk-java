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

public class SpecItem extends AbstractModel {

    /**
    * <p>规格编码，格式为 {CPU}C{内存}G，如 1C2G。宽表引擎下同一编码可能对应云盘和本地盘两种档位，需结合 StorageType 区分</p>
    */
    @SerializedName("SpecCode")
    @Expose
    private String SpecCode;

    /**
    * <p>规格名称。宽表引擎当前不返回名称，该字段为空字符串</p>
    */
    @SerializedName("SpecName")
    @Expose
    private String SpecName;

    /**
    * <p>CPU 核数</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>内存大小(GB)</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>默认磁盘大小(GB)</p>
    */
    @SerializedName("Disk")
    @Expose
    private Long Disk;

    /**
    * <p>磁盘大小下限(GB)，创建实例时 DiskSize 的取值下限</p>
    */
    @SerializedName("DiskMin")
    @Expose
    private Long DiskMin;

    /**
    * <p>磁盘大小上限(GB)，创建实例时 DiskSize 的取值上限</p>
    */
    @SerializedName("DiskMax")
    @Expose
    private Long DiskMax;

    /**
    * <p>节点数下限，创建实例时 NodeCount 的取值下限</p>
    */
    @SerializedName("NodeMin")
    @Expose
    private Long NodeMin;

    /**
    * <p>节点数上限，创建实例时 NodeCount 的取值上限</p>
    */
    @SerializedName("NodeMax")
    @Expose
    private Long NodeMax;

    /**
    * <p>支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。宽表引擎固定返回空数组，盘型请看 StorageType</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DiskTypes")
    @Expose
    private String [] DiskTypes;

    /**
    * <p>宽表盘型，仅 Engine=WideTable 时返回。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>宽表规格类型（CPU:内存），仅 Engine=WideTable 时返回。取值：1:2、1:4，仅供展示筛选，创建实例时无需传入</p>
    */
    @SerializedName("SpecType")
    @Expose
    private String SpecType;

    /**
     * Get <p>规格编码，格式为 {CPU}C{内存}G，如 1C2G。宽表引擎下同一编码可能对应云盘和本地盘两种档位，需结合 StorageType 区分</p> 
     * @return SpecCode <p>规格编码，格式为 {CPU}C{内存}G，如 1C2G。宽表引擎下同一编码可能对应云盘和本地盘两种档位，需结合 StorageType 区分</p>
     */
    public String getSpecCode() {
        return this.SpecCode;
    }

    /**
     * Set <p>规格编码，格式为 {CPU}C{内存}G，如 1C2G。宽表引擎下同一编码可能对应云盘和本地盘两种档位，需结合 StorageType 区分</p>
     * @param SpecCode <p>规格编码，格式为 {CPU}C{内存}G，如 1C2G。宽表引擎下同一编码可能对应云盘和本地盘两种档位，需结合 StorageType 区分</p>
     */
    public void setSpecCode(String SpecCode) {
        this.SpecCode = SpecCode;
    }

    /**
     * Get <p>规格名称。宽表引擎当前不返回名称，该字段为空字符串</p> 
     * @return SpecName <p>规格名称。宽表引擎当前不返回名称，该字段为空字符串</p>
     */
    public String getSpecName() {
        return this.SpecName;
    }

    /**
     * Set <p>规格名称。宽表引擎当前不返回名称，该字段为空字符串</p>
     * @param SpecName <p>规格名称。宽表引擎当前不返回名称，该字段为空字符串</p>
     */
    public void setSpecName(String SpecName) {
        this.SpecName = SpecName;
    }

    /**
     * Get <p>CPU 核数</p> 
     * @return Cpu <p>CPU 核数</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>CPU 核数</p>
     * @param Cpu <p>CPU 核数</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>内存大小(GB)</p> 
     * @return Memory <p>内存大小(GB)</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>内存大小(GB)</p>
     * @param Memory <p>内存大小(GB)</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>默认磁盘大小(GB)</p> 
     * @return Disk <p>默认磁盘大小(GB)</p>
     */
    public Long getDisk() {
        return this.Disk;
    }

    /**
     * Set <p>默认磁盘大小(GB)</p>
     * @param Disk <p>默认磁盘大小(GB)</p>
     */
    public void setDisk(Long Disk) {
        this.Disk = Disk;
    }

    /**
     * Get <p>磁盘大小下限(GB)，创建实例时 DiskSize 的取值下限</p> 
     * @return DiskMin <p>磁盘大小下限(GB)，创建实例时 DiskSize 的取值下限</p>
     */
    public Long getDiskMin() {
        return this.DiskMin;
    }

    /**
     * Set <p>磁盘大小下限(GB)，创建实例时 DiskSize 的取值下限</p>
     * @param DiskMin <p>磁盘大小下限(GB)，创建实例时 DiskSize 的取值下限</p>
     */
    public void setDiskMin(Long DiskMin) {
        this.DiskMin = DiskMin;
    }

    /**
     * Get <p>磁盘大小上限(GB)，创建实例时 DiskSize 的取值上限</p> 
     * @return DiskMax <p>磁盘大小上限(GB)，创建实例时 DiskSize 的取值上限</p>
     */
    public Long getDiskMax() {
        return this.DiskMax;
    }

    /**
     * Set <p>磁盘大小上限(GB)，创建实例时 DiskSize 的取值上限</p>
     * @param DiskMax <p>磁盘大小上限(GB)，创建实例时 DiskSize 的取值上限</p>
     */
    public void setDiskMax(Long DiskMax) {
        this.DiskMax = DiskMax;
    }

    /**
     * Get <p>节点数下限，创建实例时 NodeCount 的取值下限</p> 
     * @return NodeMin <p>节点数下限，创建实例时 NodeCount 的取值下限</p>
     */
    public Long getNodeMin() {
        return this.NodeMin;
    }

    /**
     * Set <p>节点数下限，创建实例时 NodeCount 的取值下限</p>
     * @param NodeMin <p>节点数下限，创建实例时 NodeCount 的取值下限</p>
     */
    public void setNodeMin(Long NodeMin) {
        this.NodeMin = NodeMin;
    }

    /**
     * Get <p>节点数上限，创建实例时 NodeCount 的取值上限</p> 
     * @return NodeMax <p>节点数上限，创建实例时 NodeCount 的取值上限</p>
     */
    public Long getNodeMax() {
        return this.NodeMax;
    }

    /**
     * Set <p>节点数上限，创建实例时 NodeCount 的取值上限</p>
     * @param NodeMax <p>节点数上限，创建实例时 NodeCount 的取值上限</p>
     */
    public void setNodeMax(Long NodeMax) {
        this.NodeMax = NodeMax;
    }

    /**
     * Get <p>支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。宽表引擎固定返回空数组，盘型请看 StorageType</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DiskTypes <p>支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。宽表引擎固定返回空数组，盘型请看 StorageType</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getDiskTypes() {
        return this.DiskTypes;
    }

    /**
     * Set <p>支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。宽表引擎固定返回空数组，盘型请看 StorageType</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DiskTypes <p>支持的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘。宽表引擎固定返回空数组，盘型请看 StorageType</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDiskTypes(String [] DiskTypes) {
        this.DiskTypes = DiskTypes;
    }

    /**
     * Get <p>宽表盘型，仅 Engine=WideTable 时返回。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p> 
     * @return StorageType <p>宽表盘型，仅 Engine=WideTable 时返回。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>宽表盘型，仅 Engine=WideTable 时返回。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     * @param StorageType <p>宽表盘型，仅 Engine=WideTable 时返回。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>宽表规格类型（CPU:内存），仅 Engine=WideTable 时返回。取值：1:2、1:4，仅供展示筛选，创建实例时无需传入</p> 
     * @return SpecType <p>宽表规格类型（CPU:内存），仅 Engine=WideTable 时返回。取值：1:2、1:4，仅供展示筛选，创建实例时无需传入</p>
     */
    public String getSpecType() {
        return this.SpecType;
    }

    /**
     * Set <p>宽表规格类型（CPU:内存），仅 Engine=WideTable 时返回。取值：1:2、1:4，仅供展示筛选，创建实例时无需传入</p>
     * @param SpecType <p>宽表规格类型（CPU:内存），仅 Engine=WideTable 时返回。取值：1:2、1:4，仅供展示筛选，创建实例时无需传入</p>
     */
    public void setSpecType(String SpecType) {
        this.SpecType = SpecType;
    }

    public SpecItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpecItem(SpecItem source) {
        if (source.SpecCode != null) {
            this.SpecCode = new String(source.SpecCode);
        }
        if (source.SpecName != null) {
            this.SpecName = new String(source.SpecName);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.Disk != null) {
            this.Disk = new Long(source.Disk);
        }
        if (source.DiskMin != null) {
            this.DiskMin = new Long(source.DiskMin);
        }
        if (source.DiskMax != null) {
            this.DiskMax = new Long(source.DiskMax);
        }
        if (source.NodeMin != null) {
            this.NodeMin = new Long(source.NodeMin);
        }
        if (source.NodeMax != null) {
            this.NodeMax = new Long(source.NodeMax);
        }
        if (source.DiskTypes != null) {
            this.DiskTypes = new String[source.DiskTypes.length];
            for (int i = 0; i < source.DiskTypes.length; i++) {
                this.DiskTypes[i] = new String(source.DiskTypes[i]);
            }
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.SpecType != null) {
            this.SpecType = new String(source.SpecType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SpecCode", this.SpecCode);
        this.setParamSimple(map, prefix + "SpecName", this.SpecName);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "Disk", this.Disk);
        this.setParamSimple(map, prefix + "DiskMin", this.DiskMin);
        this.setParamSimple(map, prefix + "DiskMax", this.DiskMax);
        this.setParamSimple(map, prefix + "NodeMin", this.NodeMin);
        this.setParamSimple(map, prefix + "NodeMax", this.NodeMax);
        this.setParamArraySimple(map, prefix + "DiskTypes.", this.DiskTypes);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "SpecType", this.SpecType);

    }
}

