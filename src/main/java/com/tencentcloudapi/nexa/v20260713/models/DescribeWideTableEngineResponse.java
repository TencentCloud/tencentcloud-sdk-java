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

public class DescribeWideTableEngineResponse extends AbstractModel {

    /**
    * <p>是否已启用并建成宽表引擎。为 false 时其余字段均为空值或 0</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>宽表集群字符集，创建时固定为 utf8mb4</p>
    */
    @SerializedName("Charset")
    @Expose
    private String Charset;

    /**
    * <p>宽表引擎内网连接地址（VIP），未启用时为空</p>
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * <p>宽表引擎连接端口，固定为 4408；未启用时为 0</p>
    */
    @SerializedName("VPort")
    @Expose
    private Long VPort;

    /**
    * <p>宽表引擎状态。取值：creating-创建中、running-运行中、modifying-变配中、restarting-重启中、modifying_params-改参中、removing-摘除中、removed-已摘除</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * <p>宽表集群创建时间，格式 YYYY-MM-DD HH:mm:ss；未启用时为空</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>宽表集群内核版本（上游 TDSQL-B 创建的版本），上游不可达时为空</p>
    */
    @SerializedName("KernelVersion")
    @Expose
    private String KernelVersion;

    /**
    * <p>宽表单节点 CPU 核数，上游不可达时为 0</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>宽表单节点内存(GB)，上游不可达时为 0</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>宽表数据节点数量，上游不可达时为 0</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * <p>宽表数据节点明细，仅包含数据节点（hybrid），MC 管控节点不展示；上游不可达时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeItems")
    @Expose
    private WideTableNodeInfo [] NodeItems;

    /**
    * <p>上游 TDSQL-B 是否不可达。为 true 时 KernelVersion、Cpu、Memory、NodeCount、NodeItems 等上游来源字段为零值，本地字段（Status、Vip、VPort、StorageType 等）仍可用</p>
    */
    @SerializedName("UpstreamUnreachable")
    @Expose
    private Boolean UpstreamUnreachable;

    /**
    * <p>宽表集群实例ID（TDSQL-B 侧，tdsql3- 开头），与请求中的 Nexa 实例ID 不同；未启用时为空</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>宽表集群所在地域，未启用时为空</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>宽表集群归属的应用ID，未启用时为 0</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>是否已启用并建成宽表引擎。为 false 时其余字段均为空值或 0</p> 
     * @return Enabled <p>是否已启用并建成宽表引擎。为 false 时其余字段均为空值或 0</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否已启用并建成宽表引擎。为 false 时其余字段均为空值或 0</p>
     * @param Enabled <p>是否已启用并建成宽表引擎。为 false 时其余字段均为空值或 0</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>宽表集群字符集，创建时固定为 utf8mb4</p> 
     * @return Charset <p>宽表集群字符集，创建时固定为 utf8mb4</p>
     */
    public String getCharset() {
        return this.Charset;
    }

    /**
     * Set <p>宽表集群字符集，创建时固定为 utf8mb4</p>
     * @param Charset <p>宽表集群字符集，创建时固定为 utf8mb4</p>
     */
    public void setCharset(String Charset) {
        this.Charset = Charset;
    }

    /**
     * Get <p>宽表引擎内网连接地址（VIP），未启用时为空</p> 
     * @return Vip <p>宽表引擎内网连接地址（VIP），未启用时为空</p>
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set <p>宽表引擎内网连接地址（VIP），未启用时为空</p>
     * @param Vip <p>宽表引擎内网连接地址（VIP），未启用时为空</p>
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get <p>宽表引擎连接端口，固定为 4408；未启用时为 0</p> 
     * @return VPort <p>宽表引擎连接端口，固定为 4408；未启用时为 0</p>
     */
    public Long getVPort() {
        return this.VPort;
    }

    /**
     * Set <p>宽表引擎连接端口，固定为 4408；未启用时为 0</p>
     * @param VPort <p>宽表引擎连接端口，固定为 4408；未启用时为 0</p>
     */
    public void setVPort(Long VPort) {
        this.VPort = VPort;
    }

    /**
     * Get <p>宽表引擎状态。取值：creating-创建中、running-运行中、modifying-变配中、restarting-重启中、modifying_params-改参中、removing-摘除中、removed-已摘除</p> 
     * @return Status <p>宽表引擎状态。取值：creating-创建中、running-运行中、modifying-变配中、restarting-重启中、modifying_params-改参中、removing-摘除中、removed-已摘除</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>宽表引擎状态。取值：creating-创建中、running-运行中、modifying-变配中、restarting-重启中、modifying_params-改参中、removing-摘除中、removed-已摘除</p>
     * @param Status <p>宽表引擎状态。取值：creating-创建中、running-运行中、modifying-变配中、restarting-重启中、modifying_params-改参中、removing-摘除中、removed-已摘除</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p> 
     * @return StorageType <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     * @param StorageType <p>宽表存储类型。取值：CLOUD_SSD-云盘、LOCAL_SSD-本地SSD盘</p>
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get <p>宽表集群创建时间，格式 YYYY-MM-DD HH:mm:ss；未启用时为空</p> 
     * @return CreateTime <p>宽表集群创建时间，格式 YYYY-MM-DD HH:mm:ss；未启用时为空</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>宽表集群创建时间，格式 YYYY-MM-DD HH:mm:ss；未启用时为空</p>
     * @param CreateTime <p>宽表集群创建时间，格式 YYYY-MM-DD HH:mm:ss；未启用时为空</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>宽表集群内核版本（上游 TDSQL-B 创建的版本），上游不可达时为空</p> 
     * @return KernelVersion <p>宽表集群内核版本（上游 TDSQL-B 创建的版本），上游不可达时为空</p>
     */
    public String getKernelVersion() {
        return this.KernelVersion;
    }

    /**
     * Set <p>宽表集群内核版本（上游 TDSQL-B 创建的版本），上游不可达时为空</p>
     * @param KernelVersion <p>宽表集群内核版本（上游 TDSQL-B 创建的版本），上游不可达时为空</p>
     */
    public void setKernelVersion(String KernelVersion) {
        this.KernelVersion = KernelVersion;
    }

    /**
     * Get <p>宽表单节点 CPU 核数，上游不可达时为 0</p> 
     * @return Cpu <p>宽表单节点 CPU 核数，上游不可达时为 0</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>宽表单节点 CPU 核数，上游不可达时为 0</p>
     * @param Cpu <p>宽表单节点 CPU 核数，上游不可达时为 0</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>宽表单节点内存(GB)，上游不可达时为 0</p> 
     * @return Memory <p>宽表单节点内存(GB)，上游不可达时为 0</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>宽表单节点内存(GB)，上游不可达时为 0</p>
     * @param Memory <p>宽表单节点内存(GB)，上游不可达时为 0</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>宽表数据节点数量，上游不可达时为 0</p> 
     * @return NodeCount <p>宽表数据节点数量，上游不可达时为 0</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>宽表数据节点数量，上游不可达时为 0</p>
     * @param NodeCount <p>宽表数据节点数量，上游不可达时为 0</p>
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get <p>宽表数据节点明细，仅包含数据节点（hybrid），MC 管控节点不展示；上游不可达时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeItems <p>宽表数据节点明细，仅包含数据节点（hybrid），MC 管控节点不展示；上游不可达时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public WideTableNodeInfo [] getNodeItems() {
        return this.NodeItems;
    }

    /**
     * Set <p>宽表数据节点明细，仅包含数据节点（hybrid），MC 管控节点不展示；上游不可达时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeItems <p>宽表数据节点明细，仅包含数据节点（hybrid），MC 管控节点不展示；上游不可达时为空数组</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeItems(WideTableNodeInfo [] NodeItems) {
        this.NodeItems = NodeItems;
    }

    /**
     * Get <p>上游 TDSQL-B 是否不可达。为 true 时 KernelVersion、Cpu、Memory、NodeCount、NodeItems 等上游来源字段为零值，本地字段（Status、Vip、VPort、StorageType 等）仍可用</p> 
     * @return UpstreamUnreachable <p>上游 TDSQL-B 是否不可达。为 true 时 KernelVersion、Cpu、Memory、NodeCount、NodeItems 等上游来源字段为零值，本地字段（Status、Vip、VPort、StorageType 等）仍可用</p>
     */
    public Boolean getUpstreamUnreachable() {
        return this.UpstreamUnreachable;
    }

    /**
     * Set <p>上游 TDSQL-B 是否不可达。为 true 时 KernelVersion、Cpu、Memory、NodeCount、NodeItems 等上游来源字段为零值，本地字段（Status、Vip、VPort、StorageType 等）仍可用</p>
     * @param UpstreamUnreachable <p>上游 TDSQL-B 是否不可达。为 true 时 KernelVersion、Cpu、Memory、NodeCount、NodeItems 等上游来源字段为零值，本地字段（Status、Vip、VPort、StorageType 等）仍可用</p>
     */
    public void setUpstreamUnreachable(Boolean UpstreamUnreachable) {
        this.UpstreamUnreachable = UpstreamUnreachable;
    }

    /**
     * Get <p>宽表集群实例ID（TDSQL-B 侧，tdsql3- 开头），与请求中的 Nexa 实例ID 不同；未启用时为空</p> 
     * @return InstanceId <p>宽表集群实例ID（TDSQL-B 侧，tdsql3- 开头），与请求中的 Nexa 实例ID 不同；未启用时为空</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>宽表集群实例ID（TDSQL-B 侧，tdsql3- 开头），与请求中的 Nexa 实例ID 不同；未启用时为空</p>
     * @param InstanceId <p>宽表集群实例ID（TDSQL-B 侧，tdsql3- 开头），与请求中的 Nexa 实例ID 不同；未启用时为空</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>宽表集群所在地域，未启用时为空</p> 
     * @return Region <p>宽表集群所在地域，未启用时为空</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>宽表集群所在地域，未启用时为空</p>
     * @param Region <p>宽表集群所在地域，未启用时为空</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>宽表集群归属的应用ID，未启用时为 0</p> 
     * @return AppId <p>宽表集群归属的应用ID，未启用时为 0</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>宽表集群归属的应用ID，未启用时为 0</p>
     * @param AppId <p>宽表集群归属的应用ID，未启用时为 0</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeWideTableEngineResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeWideTableEngineResponse(DescribeWideTableEngineResponse source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.Charset != null) {
            this.Charset = new String(source.Charset);
        }
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.VPort != null) {
            this.VPort = new Long(source.VPort);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.KernelVersion != null) {
            this.KernelVersion = new String(source.KernelVersion);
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
        if (source.NodeItems != null) {
            this.NodeItems = new WideTableNodeInfo[source.NodeItems.length];
            for (int i = 0; i < source.NodeItems.length; i++) {
                this.NodeItems[i] = new WideTableNodeInfo(source.NodeItems[i]);
            }
        }
        if (source.UpstreamUnreachable != null) {
            this.UpstreamUnreachable = new Boolean(source.UpstreamUnreachable);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "Charset", this.Charset);
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "VPort", this.VPort);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "KernelVersion", this.KernelVersion);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamArrayObj(map, prefix + "NodeItems.", this.NodeItems);
        this.setParamSimple(map, prefix + "UpstreamUnreachable", this.UpstreamUnreachable);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

