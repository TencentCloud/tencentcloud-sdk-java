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

public class WideTableSpec extends AbstractModel {

    /**
    * 存储类型：直管新建支持 CLOUD_HSSD（增强 SSD）与 LOCAL_SSD（本地 SSD）；转发沿用 CLOUD_SSD、LOCAL_SSD 及原有别名
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * CPU核数（整数核）
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * 内存大小(GB)，整数
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * 单节点磁盘容量(GB)
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * 宽表数据节点数：基础版必须为1；高可用版必须至少3，须显式传入
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
     * Get 存储类型：直管新建支持 CLOUD_HSSD（增强 SSD）与 LOCAL_SSD（本地 SSD）；转发沿用 CLOUD_SSD、LOCAL_SSD 及原有别名 
     * @return StorageType 存储类型：直管新建支持 CLOUD_HSSD（增强 SSD）与 LOCAL_SSD（本地 SSD）；转发沿用 CLOUD_SSD、LOCAL_SSD 及原有别名
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set 存储类型：直管新建支持 CLOUD_HSSD（增强 SSD）与 LOCAL_SSD（本地 SSD）；转发沿用 CLOUD_SSD、LOCAL_SSD 及原有别名
     * @param StorageType 存储类型：直管新建支持 CLOUD_HSSD（增强 SSD）与 LOCAL_SSD（本地 SSD）；转发沿用 CLOUD_SSD、LOCAL_SSD 及原有别名
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get CPU核数（整数核） 
     * @return Cpu CPU核数（整数核）
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set CPU核数（整数核）
     * @param Cpu CPU核数（整数核）
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get 内存大小(GB)，整数 
     * @return Memory 内存大小(GB)，整数
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set 内存大小(GB)，整数
     * @param Memory 内存大小(GB)，整数
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get 单节点磁盘容量(GB) 
     * @return DiskSize 单节点磁盘容量(GB)
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set 单节点磁盘容量(GB)
     * @param DiskSize 单节点磁盘容量(GB)
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get 宽表数据节点数：基础版必须为1；高可用版必须至少3，须显式传入 
     * @return NodeCount 宽表数据节点数：基础版必须为1；高可用版必须至少3，须显式传入
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set 宽表数据节点数：基础版必须为1；高可用版必须至少3，须显式传入
     * @param NodeCount 宽表数据节点数：基础版必须为1；高可用版必须至少3，须显式传入
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    public WideTableSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WideTableSpec(WideTableSpec source) {
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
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
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);

    }
}

