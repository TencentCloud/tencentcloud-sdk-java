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

public class SearchSpec extends AbstractModel {

    /**
    * 是否启用搜索引擎
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * CPU核数
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * 内存大小(GB)
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * 节点数量
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * 磁盘大小(GB)，不传时使用默认值
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * 存储类型，不传时默认云盘（CLOUD_SSD）
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * 是否启用 SearchDashboard 组件，默认关闭
    */
    @SerializedName("EnableDashboard")
    @Expose
    private Boolean EnableDashboard;

    /**
     * Get 是否启用搜索引擎 
     * @return Enable 是否启用搜索引擎
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set 是否启用搜索引擎
     * @param Enable 是否启用搜索引擎
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get CPU核数 
     * @return Cpu CPU核数
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set CPU核数
     * @param Cpu CPU核数
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get 内存大小(GB) 
     * @return Memory 内存大小(GB)
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set 内存大小(GB)
     * @param Memory 内存大小(GB)
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get 节点数量 
     * @return NodeCount 节点数量
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set 节点数量
     * @param NodeCount 节点数量
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get 磁盘大小(GB)，不传时使用默认值 
     * @return DiskSize 磁盘大小(GB)，不传时使用默认值
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set 磁盘大小(GB)，不传时使用默认值
     * @param DiskSize 磁盘大小(GB)，不传时使用默认值
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get 存储类型，不传时默认云盘（CLOUD_SSD） 
     * @return StorageType 存储类型，不传时默认云盘（CLOUD_SSD）
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set 存储类型，不传时默认云盘（CLOUD_SSD）
     * @param StorageType 存储类型，不传时默认云盘（CLOUD_SSD）
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get 是否启用 SearchDashboard 组件，默认关闭 
     * @return EnableDashboard 是否启用 SearchDashboard 组件，默认关闭
     */
    public Boolean getEnableDashboard() {
        return this.EnableDashboard;
    }

    /**
     * Set 是否启用 SearchDashboard 组件，默认关闭
     * @param EnableDashboard 是否启用 SearchDashboard 组件，默认关闭
     */
    public void setEnableDashboard(Boolean EnableDashboard) {
        this.EnableDashboard = EnableDashboard;
    }

    public SearchSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SearchSpec(SearchSpec source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.NodeCount != null) {
            this.NodeCount = new Long(source.NodeCount);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.EnableDashboard != null) {
            this.EnableDashboard = new Boolean(source.EnableDashboard);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "EnableDashboard", this.EnableDashboard);

    }
}

