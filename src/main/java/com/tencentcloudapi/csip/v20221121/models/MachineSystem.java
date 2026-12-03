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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MachineSystem extends AbstractModel {

    /**
    * <p>CPU信息</p>
    */
    @SerializedName("Cpu")
    @Expose
    private String Cpu;

    /**
    * <p>CPU使用率</p>
    */
    @SerializedName("CpuLoad")
    @Expose
    private String CpuLoad;

    /**
    * <p>CPU负载指标</p>
    */
    @SerializedName("CpuLoadNum")
    @Expose
    private String CpuLoadNum;

    /**
    * <p>CPU核数</p>
    */
    @SerializedName("CpuSize")
    @Expose
    private Long CpuSize;

    /**
    * <p>磁盘使用率</p>
    */
    @SerializedName("DiskLoad")
    @Expose
    private String DiskLoad;

    /**
    * <p>磁盘大小(MB)</p>
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>是否新增</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>主机基本信息</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private MachineBaseInfo MachineInfo;

    /**
    * <p>内存使用率</p>
    */
    @SerializedName("MemLoad")
    @Expose
    private String MemLoad;

    /**
    * <p>内存大小(MB)</p>
    */
    @SerializedName("MemSize")
    @Expose
    private Long MemSize;

    /**
    * <p>分区数</p>
    */
    @SerializedName("PartitionCount")
    @Expose
    private Long PartitionCount;

    /**
    * <p>数据更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
     * Get <p>CPU信息</p> 
     * @return Cpu <p>CPU信息</p>
     */
    public String getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>CPU信息</p>
     * @param Cpu <p>CPU信息</p>
     */
    public void setCpu(String Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>CPU使用率</p> 
     * @return CpuLoad <p>CPU使用率</p>
     */
    public String getCpuLoad() {
        return this.CpuLoad;
    }

    /**
     * Set <p>CPU使用率</p>
     * @param CpuLoad <p>CPU使用率</p>
     */
    public void setCpuLoad(String CpuLoad) {
        this.CpuLoad = CpuLoad;
    }

    /**
     * Get <p>CPU负载指标</p> 
     * @return CpuLoadNum <p>CPU负载指标</p>
     */
    public String getCpuLoadNum() {
        return this.CpuLoadNum;
    }

    /**
     * Set <p>CPU负载指标</p>
     * @param CpuLoadNum <p>CPU负载指标</p>
     */
    public void setCpuLoadNum(String CpuLoadNum) {
        this.CpuLoadNum = CpuLoadNum;
    }

    /**
     * Get <p>CPU核数</p> 
     * @return CpuSize <p>CPU核数</p>
     */
    public Long getCpuSize() {
        return this.CpuSize;
    }

    /**
     * Set <p>CPU核数</p>
     * @param CpuSize <p>CPU核数</p>
     */
    public void setCpuSize(Long CpuSize) {
        this.CpuSize = CpuSize;
    }

    /**
     * Get <p>磁盘使用率</p> 
     * @return DiskLoad <p>磁盘使用率</p>
     */
    public String getDiskLoad() {
        return this.DiskLoad;
    }

    /**
     * Set <p>磁盘使用率</p>
     * @param DiskLoad <p>磁盘使用率</p>
     */
    public void setDiskLoad(String DiskLoad) {
        this.DiskLoad = DiskLoad;
    }

    /**
     * Get <p>磁盘大小(MB)</p> 
     * @return DiskSize <p>磁盘大小(MB)</p>
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set <p>磁盘大小(MB)</p>
     * @param DiskSize <p>磁盘大小(MB)</p>
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get <p>首次采集时间（Unix时间戳）</p> 
     * @return FirstTime <p>首次采集时间（Unix时间戳）</p>
     */
    public Long getFirstTime() {
        return this.FirstTime;
    }

    /**
     * Set <p>首次采集时间（Unix时间戳）</p>
     * @param FirstTime <p>首次采集时间（Unix时间戳）</p>
     */
    public void setFirstTime(Long FirstTime) {
        this.FirstTime = FirstTime;
    }

    /**
     * Get <p>是否新增</p> 
     * @return IsNew <p>是否新增</p>
     */
    public Long getIsNew() {
        return this.IsNew;
    }

    /**
     * Set <p>是否新增</p>
     * @param IsNew <p>是否新增</p>
     */
    public void setIsNew(Long IsNew) {
        this.IsNew = IsNew;
    }

    /**
     * Get <p>主机基本信息</p> 
     * @return MachineInfo <p>主机基本信息</p>
     */
    public MachineBaseInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>主机基本信息</p>
     * @param MachineInfo <p>主机基本信息</p>
     */
    public void setMachineInfo(MachineBaseInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    /**
     * Get <p>内存使用率</p> 
     * @return MemLoad <p>内存使用率</p>
     */
    public String getMemLoad() {
        return this.MemLoad;
    }

    /**
     * Set <p>内存使用率</p>
     * @param MemLoad <p>内存使用率</p>
     */
    public void setMemLoad(String MemLoad) {
        this.MemLoad = MemLoad;
    }

    /**
     * Get <p>内存大小(MB)</p> 
     * @return MemSize <p>内存大小(MB)</p>
     */
    public Long getMemSize() {
        return this.MemSize;
    }

    /**
     * Set <p>内存大小(MB)</p>
     * @param MemSize <p>内存大小(MB)</p>
     */
    public void setMemSize(Long MemSize) {
        this.MemSize = MemSize;
    }

    /**
     * Get <p>分区数</p> 
     * @return PartitionCount <p>分区数</p>
     */
    public Long getPartitionCount() {
        return this.PartitionCount;
    }

    /**
     * Set <p>分区数</p>
     * @param PartitionCount <p>分区数</p>
     */
    public void setPartitionCount(Long PartitionCount) {
        this.PartitionCount = PartitionCount;
    }

    /**
     * Get <p>数据更新时间（Unix时间戳）</p> 
     * @return UpdateTime <p>数据更新时间（Unix时间戳）</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>数据更新时间（Unix时间戳）</p>
     * @param UpdateTime <p>数据更新时间（Unix时间戳）</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public MachineSystem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineSystem(MachineSystem source) {
        if (source.Cpu != null) {
            this.Cpu = new String(source.Cpu);
        }
        if (source.CpuLoad != null) {
            this.CpuLoad = new String(source.CpuLoad);
        }
        if (source.CpuLoadNum != null) {
            this.CpuLoadNum = new String(source.CpuLoadNum);
        }
        if (source.CpuSize != null) {
            this.CpuSize = new Long(source.CpuSize);
        }
        if (source.DiskLoad != null) {
            this.DiskLoad = new String(source.DiskLoad);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.MemLoad != null) {
            this.MemLoad = new String(source.MemLoad);
        }
        if (source.MemSize != null) {
            this.MemSize = new Long(source.MemSize);
        }
        if (source.PartitionCount != null) {
            this.PartitionCount = new Long(source.PartitionCount);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "CpuLoad", this.CpuLoad);
        this.setParamSimple(map, prefix + "CpuLoadNum", this.CpuLoadNum);
        this.setParamSimple(map, prefix + "CpuSize", this.CpuSize);
        this.setParamSimple(map, prefix + "DiskLoad", this.DiskLoad);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "MemLoad", this.MemLoad);
        this.setParamSimple(map, prefix + "MemSize", this.MemSize);
        this.setParamSimple(map, prefix + "PartitionCount", this.PartitionCount);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

