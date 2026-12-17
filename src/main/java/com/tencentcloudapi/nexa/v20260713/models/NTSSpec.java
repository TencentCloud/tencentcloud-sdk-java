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

public class NTSSpec extends AbstractModel {

    /**
    * 是否启用NTS传输服务
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * CPU核数（ntsmaster 与 nts 组件共用）
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * 内存大小(GB)（ntsmaster 与 nts 组件共用）
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * nts 组件节点数（ntsmaster 固定 2 节点）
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
     * Get 是否启用NTS传输服务 
     * @return Enable 是否启用NTS传输服务
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set 是否启用NTS传输服务
     * @param Enable 是否启用NTS传输服务
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get CPU核数（ntsmaster 与 nts 组件共用） 
     * @return Cpu CPU核数（ntsmaster 与 nts 组件共用）
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set CPU核数（ntsmaster 与 nts 组件共用）
     * @param Cpu CPU核数（ntsmaster 与 nts 组件共用）
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get 内存大小(GB)（ntsmaster 与 nts 组件共用） 
     * @return Memory 内存大小(GB)（ntsmaster 与 nts 组件共用）
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set 内存大小(GB)（ntsmaster 与 nts 组件共用）
     * @param Memory 内存大小(GB)（ntsmaster 与 nts 组件共用）
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get nts 组件节点数（ntsmaster 固定 2 节点） 
     * @return NodeCount nts 组件节点数（ntsmaster 固定 2 节点）
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set nts 组件节点数（ntsmaster 固定 2 节点）
     * @param NodeCount nts 组件节点数（ntsmaster 固定 2 节点）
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

    public NTSSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NTSSpec(NTSSpec source) {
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

    }
}

