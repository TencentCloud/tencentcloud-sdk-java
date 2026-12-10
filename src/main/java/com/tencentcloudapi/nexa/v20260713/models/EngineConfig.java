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

public class EngineConfig extends AbstractModel {

    /**
    * <p>引擎类型。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎、WideTable-宽表引擎</p>
    */
    @SerializedName("EngineType")
    @Expose
    private String EngineType;

    /**
    * <p>该引擎的CPU核数，单位：核，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>该引擎的内存大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>该引擎的节点数量，单位：个，仅统计数据面节点，不含管控组件副本</p>
    */
    @SerializedName("NodeCount")
    @Expose
    private Long NodeCount;

    /**
    * <p>该引擎的内核版本，如 1.2507.1.0，取自实例创建时选定的引擎版本；宽表引擎返回上游确认的集群版本</p>
    */
    @SerializedName("KernelVersion")
    @Expose
    private String KernelVersion;

    /**
    * <p>该引擎的磁盘大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>该引擎的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
    */
    @SerializedName("DiskType")
    @Expose
    private String DiskType;

    /**
    * <p>该引擎的内网访问地址（VIP），取该引擎数据面组件的网络记录；无网络记录时为空字符串</p>
    */
    @SerializedName("Vip")
    @Expose
    private String Vip;

    /**
    * <p>该引擎的服务端口，各引擎监听端口不同：Nexa 为 3306、Analysis 为 6008、Search 为 9200；无网络记录时为 0</p>
    */
    @SerializedName("VPort")
    @Expose
    private Long VPort;

    /**
    * <p>该引擎的创建时间，取该引擎下最早创建的组件时间，格式为 YYYY-MM-DD HH:mm:ss</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>该引擎是否开启 TDE 透明数据加密。取值：true-已开启、false-未开启。TDE 归属分析引擎，故仅 Analysis 引擎会返回 true，其余引擎不返回该字段</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EnableEncryption")
    @Expose
    private Boolean EnableEncryption;

    /**
     * Get <p>引擎类型。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎、WideTable-宽表引擎</p> 
     * @return EngineType <p>引擎类型。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎、WideTable-宽表引擎</p>
     */
    public String getEngineType() {
        return this.EngineType;
    }

    /**
     * Set <p>引擎类型。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎、WideTable-宽表引擎</p>
     * @param EngineType <p>引擎类型。取值：Nexa-数据库引擎、Analysis-分析引擎、Search-搜索引擎、WideTable-宽表引擎</p>
     */
    public void setEngineType(String EngineType) {
        this.EngineType = EngineType;
    }

    /**
     * Get <p>该引擎的CPU核数，单位：核，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p> 
     * @return Cpu <p>该引擎的CPU核数，单位：核，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>该引擎的CPU核数，单位：核，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     * @param Cpu <p>该引擎的CPU核数，单位：核，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>该引擎的内存大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p> 
     * @return Memory <p>该引擎的内存大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>该引擎的内存大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     * @param Memory <p>该引擎的内存大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>该引擎的节点数量，单位：个，仅统计数据面节点，不含管控组件副本</p> 
     * @return NodeCount <p>该引擎的节点数量，单位：个，仅统计数据面节点，不含管控组件副本</p>
     */
    public Long getNodeCount() {
        return this.NodeCount;
    }

    /**
     * Set <p>该引擎的节点数量，单位：个，仅统计数据面节点，不含管控组件副本</p>
     * @param NodeCount <p>该引擎的节点数量，单位：个，仅统计数据面节点，不含管控组件副本</p>
     */
    public void setNodeCount(Long NodeCount) {
        this.NodeCount = NodeCount;
    }

    /**
     * Get <p>该引擎的内核版本，如 1.2507.1.0，取自实例创建时选定的引擎版本；宽表引擎返回上游确认的集群版本</p> 
     * @return KernelVersion <p>该引擎的内核版本，如 1.2507.1.0，取自实例创建时选定的引擎版本；宽表引擎返回上游确认的集群版本</p>
     */
    public String getKernelVersion() {
        return this.KernelVersion;
    }

    /**
     * Set <p>该引擎的内核版本，如 1.2507.1.0，取自实例创建时选定的引擎版本；宽表引擎返回上游确认的集群版本</p>
     * @param KernelVersion <p>该引擎的内核版本，如 1.2507.1.0，取自实例创建时选定的引擎版本；宽表引擎返回上游确认的集群版本</p>
     */
    public void setKernelVersion(String KernelVersion) {
        this.KernelVersion = KernelVersion;
    }

    /**
     * Get <p>该引擎的磁盘大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p> 
     * @return DiskSize <p>该引擎的磁盘大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>该引擎的磁盘大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     * @param DiskSize <p>该引擎的磁盘大小，单位：GB，取该引擎数据面组件的规格；无数据面组件时取管控组件的规格</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>该引擎的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p> 
     * @return DiskType <p>该引擎的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     */
    public String getDiskType() {
        return this.DiskType;
    }

    /**
     * Set <p>该引擎的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     * @param DiskType <p>该引擎的磁盘类型。取值：CLOUD_PREMIUM-高性能云盘、CLOUD_SSD-云盘、CLOUD_HSSD-增强型云盘</p>
     */
    public void setDiskType(String DiskType) {
        this.DiskType = DiskType;
    }

    /**
     * Get <p>该引擎的内网访问地址（VIP），取该引擎数据面组件的网络记录；无网络记录时为空字符串</p> 
     * @return Vip <p>该引擎的内网访问地址（VIP），取该引擎数据面组件的网络记录；无网络记录时为空字符串</p>
     */
    public String getVip() {
        return this.Vip;
    }

    /**
     * Set <p>该引擎的内网访问地址（VIP），取该引擎数据面组件的网络记录；无网络记录时为空字符串</p>
     * @param Vip <p>该引擎的内网访问地址（VIP），取该引擎数据面组件的网络记录；无网络记录时为空字符串</p>
     */
    public void setVip(String Vip) {
        this.Vip = Vip;
    }

    /**
     * Get <p>该引擎的服务端口，各引擎监听端口不同：Nexa 为 3306、Analysis 为 6008、Search 为 9200；无网络记录时为 0</p> 
     * @return VPort <p>该引擎的服务端口，各引擎监听端口不同：Nexa 为 3306、Analysis 为 6008、Search 为 9200；无网络记录时为 0</p>
     */
    public Long getVPort() {
        return this.VPort;
    }

    /**
     * Set <p>该引擎的服务端口，各引擎监听端口不同：Nexa 为 3306、Analysis 为 6008、Search 为 9200；无网络记录时为 0</p>
     * @param VPort <p>该引擎的服务端口，各引擎监听端口不同：Nexa 为 3306、Analysis 为 6008、Search 为 9200；无网络记录时为 0</p>
     */
    public void setVPort(Long VPort) {
        this.VPort = VPort;
    }

    /**
     * Get <p>该引擎的创建时间，取该引擎下最早创建的组件时间，格式为 YYYY-MM-DD HH:mm:ss</p> 
     * @return CreateTime <p>该引擎的创建时间，取该引擎下最早创建的组件时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>该引擎的创建时间，取该引擎下最早创建的组件时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     * @param CreateTime <p>该引擎的创建时间，取该引擎下最早创建的组件时间，格式为 YYYY-MM-DD HH:mm:ss</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>该引擎是否开启 TDE 透明数据加密。取值：true-已开启、false-未开启。TDE 归属分析引擎，故仅 Analysis 引擎会返回 true，其余引擎不返回该字段</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EnableEncryption <p>该引擎是否开启 TDE 透明数据加密。取值：true-已开启、false-未开启。TDE 归属分析引擎，故仅 Analysis 引擎会返回 true，其余引擎不返回该字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getEnableEncryption() {
        return this.EnableEncryption;
    }

    /**
     * Set <p>该引擎是否开启 TDE 透明数据加密。取值：true-已开启、false-未开启。TDE 归属分析引擎，故仅 Analysis 引擎会返回 true，其余引擎不返回该字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EnableEncryption <p>该引擎是否开启 TDE 透明数据加密。取值：true-已开启、false-未开启。TDE 归属分析引擎，故仅 Analysis 引擎会返回 true，其余引擎不返回该字段</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnableEncryption(Boolean EnableEncryption) {
        this.EnableEncryption = EnableEncryption;
    }

    public EngineConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EngineConfig(EngineConfig source) {
        if (source.EngineType != null) {
            this.EngineType = new String(source.EngineType);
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
        if (source.KernelVersion != null) {
            this.KernelVersion = new String(source.KernelVersion);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.DiskType != null) {
            this.DiskType = new String(source.DiskType);
        }
        if (source.Vip != null) {
            this.Vip = new String(source.Vip);
        }
        if (source.VPort != null) {
            this.VPort = new Long(source.VPort);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.EnableEncryption != null) {
            this.EnableEncryption = new Boolean(source.EnableEncryption);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EngineType", this.EngineType);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "NodeCount", this.NodeCount);
        this.setParamSimple(map, prefix + "KernelVersion", this.KernelVersion);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "DiskType", this.DiskType);
        this.setParamSimple(map, prefix + "Vip", this.Vip);
        this.setParamSimple(map, prefix + "VPort", this.VPort);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "EnableEncryption", this.EnableEncryption);

    }
}

