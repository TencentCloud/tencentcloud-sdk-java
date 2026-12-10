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
    * <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘；兼容别名 CLOUD_HSSD、CLOUD_TCS（内部归一化为对应盘型）。必填，且该盘型须出现在上游档位目录中，否则返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>单节点 CPU 核数（整数核），必填。Cpu 与 Memory 必须命中 DescribeSpecs（Engine=WideTable）返回的档位，且内存需为 CPU 的 2 倍或 4 倍，否则返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>单节点内存大小，单位：GB，必填。需与 Cpu 组成上游档位目录中真实存在的规格。</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>单节点磁盘容量，单位：GB，必填；须落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间，实例总容量 = 单节点容量 × 节点数。</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>宽表数据节点数：基础版（DeployMode=SingleNode）必须为 1；高可用版（DeployMode=HighAvailability）必须至少 3，须显式传入。超出该档位的节点数范围时返回 InvalidParameterValue.Spec。</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
     * Get <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘；兼容别名 CLOUD_HSSD、CLOUD_TCS（内部归一化为对应盘型）。必填，且该盘型须出现在上游档位目录中，否则返回 InvalidParameterValue.Spec。</p> 
     * @return StorageType <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘；兼容别名 CLOUD_HSSD、CLOUD_TCS（内部归一化为对应盘型）。必填，且该盘型须出现在上游档位目录中，否则返回 InvalidParameterValue.Spec。</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘；兼容别名 CLOUD_HSSD、CLOUD_TCS（内部归一化为对应盘型）。必填，且该盘型须出现在上游档位目录中，否则返回 InvalidParameterValue.Spec。</p>
     * @param StorageType <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘；兼容别名 CLOUD_HSSD、CLOUD_TCS（内部归一化为对应盘型）。必填，且该盘型须出现在上游档位目录中，否则返回 InvalidParameterValue.Spec。</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>单节点 CPU 核数（整数核），必填。Cpu 与 Memory 必须命中 DescribeSpecs（Engine=WideTable）返回的档位，且内存需为 CPU 的 2 倍或 4 倍，否则返回 InvalidParameterValue.Spec。</p> 
     * @return Cpu <p>单节点 CPU 核数（整数核），必填。Cpu 与 Memory 必须命中 DescribeSpecs（Engine=WideTable）返回的档位，且内存需为 CPU 的 2 倍或 4 倍，否则返回 InvalidParameterValue.Spec。</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>单节点 CPU 核数（整数核），必填。Cpu 与 Memory 必须命中 DescribeSpecs（Engine=WideTable）返回的档位，且内存需为 CPU 的 2 倍或 4 倍，否则返回 InvalidParameterValue.Spec。</p>
     * @param Cpu <p>单节点 CPU 核数（整数核），必填。Cpu 与 Memory 必须命中 DescribeSpecs（Engine=WideTable）返回的档位，且内存需为 CPU 的 2 倍或 4 倍，否则返回 InvalidParameterValue.Spec。</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>单节点内存大小，单位：GB，必填。需与 Cpu 组成上游档位目录中真实存在的规格。</p> 
     * @return Memory <p>单节点内存大小，单位：GB，必填。需与 Cpu 组成上游档位目录中真实存在的规格。</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>单节点内存大小，单位：GB，必填。需与 Cpu 组成上游档位目录中真实存在的规格。</p>
     * @param Memory <p>单节点内存大小，单位：GB，必填。需与 Cpu 组成上游档位目录中真实存在的规格。</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>单节点磁盘容量，单位：GB，必填；须落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间，实例总容量 = 单节点容量 × 节点数。</p> 
     * @return DiskSize <p>单节点磁盘容量，单位：GB，必填；须落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间，实例总容量 = 单节点容量 × 节点数。</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>单节点磁盘容量，单位：GB，必填；须落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间，实例总容量 = 单节点容量 × 节点数。</p>
     * @param DiskSize <p>单节点磁盘容量，单位：GB，必填；须落在该档位的磁盘上下限（DescribeSpecs 返回的 DiskMin～DiskMax）之间，实例总容量 = 单节点容量 × 节点数。</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>宽表数据节点数：基础版（DeployMode=SingleNode）必须为 1；高可用版（DeployMode=HighAvailability）必须至少 3，须显式传入。超出该档位的节点数范围时返回 InvalidParameterValue.Spec。</p> 
     * @return NodeCount <p>宽表数据节点数：基础版（DeployMode=SingleNode）必须为 1；高可用版（DeployMode=HighAvailability）必须至少 3，须显式传入。超出该档位的节点数范围时返回 InvalidParameterValue.Spec。</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>宽表数据节点数：基础版（DeployMode=SingleNode）必须为 1；高可用版（DeployMode=HighAvailability）必须至少 3，须显式传入。超出该档位的节点数范围时返回 InvalidParameterValue.Spec。</p>
     * @param NodeCount <p>宽表数据节点数：基础版（DeployMode=SingleNode）必须为 1；高可用版（DeployMode=HighAvailability）必须至少 3，须显式传入。超出该档位的节点数范围时返回 InvalidParameterValue.Spec。</p>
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

