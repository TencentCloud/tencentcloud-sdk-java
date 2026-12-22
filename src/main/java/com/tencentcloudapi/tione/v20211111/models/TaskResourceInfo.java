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

public class TaskResourceInfo extends AbstractModel {

    /**
    * <p>单节点 CPU 资源，单位：1/1000 核</p>
    */
    @SerializedName("CpuNum")
    @Expose
    private Long CpuNum;

    /**
    * <p>单节点内存资源，单位：1 MB</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>单节点 GPU 数量，单位：1/100 卡</p>
    */
    @SerializedName("GpuNum")
    @Expose
    private Long GpuNum;

    /**
    * <p>节点 GPU 类型</p>
    */
    @SerializedName("GpuType")
    @Expose
    private String GpuType;

    /**
    * <p>节点数量</p>
    */
    @SerializedName("InstanceCount")
    @Expose
    private Long InstanceCount;

    /**
    * <p>是否开启 RDMA</p>
    */
    @SerializedName("EnableRDMA")
    @Expose
    private Boolean EnableRDMA;

    /**
     * Get <p>单节点 CPU 资源，单位：1/1000 核</p> 
     * @return CpuNum <p>单节点 CPU 资源，单位：1/1000 核</p>
     */
    public Long getCpuNum() {
        return this.CpuNum;
    }

    /**
     * Set <p>单节点 CPU 资源，单位：1/1000 核</p>
     * @param CpuNum <p>单节点 CPU 资源，单位：1/1000 核</p>
     */
    public void setCpuNum(Long CpuNum) {
        this.CpuNum = CpuNum;
    }

    /**
     * Get <p>单节点内存资源，单位：1 MB</p> 
     * @return Memory <p>单节点内存资源，单位：1 MB</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>单节点内存资源，单位：1 MB</p>
     * @param Memory <p>单节点内存资源，单位：1 MB</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>单节点 GPU 数量，单位：1/100 卡</p> 
     * @return GpuNum <p>单节点 GPU 数量，单位：1/100 卡</p>
     */
    public Long getGpuNum() {
        return this.GpuNum;
    }

    /**
     * Set <p>单节点 GPU 数量，单位：1/100 卡</p>
     * @param GpuNum <p>单节点 GPU 数量，单位：1/100 卡</p>
     */
    public void setGpuNum(Long GpuNum) {
        this.GpuNum = GpuNum;
    }

    /**
     * Get <p>节点 GPU 类型</p> 
     * @return GpuType <p>节点 GPU 类型</p>
     */
    public String getGpuType() {
        return this.GpuType;
    }

    /**
     * Set <p>节点 GPU 类型</p>
     * @param GpuType <p>节点 GPU 类型</p>
     */
    public void setGpuType(String GpuType) {
        this.GpuType = GpuType;
    }

    /**
     * Get <p>节点数量</p> 
     * @return InstanceCount <p>节点数量</p>
     */
    public Long getInstanceCount() {
        return this.InstanceCount;
    }

    /**
     * Set <p>节点数量</p>
     * @param InstanceCount <p>节点数量</p>
     */
    public void setInstanceCount(Long InstanceCount) {
        this.InstanceCount = InstanceCount;
    }

    /**
     * Get <p>是否开启 RDMA</p> 
     * @return EnableRDMA <p>是否开启 RDMA</p>
     */
    public Boolean getEnableRDMA() {
        return this.EnableRDMA;
    }

    /**
     * Set <p>是否开启 RDMA</p>
     * @param EnableRDMA <p>是否开启 RDMA</p>
     */
    public void setEnableRDMA(Boolean EnableRDMA) {
        this.EnableRDMA = EnableRDMA;
    }

    public TaskResourceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TaskResourceInfo(TaskResourceInfo source) {
        if (source.CpuNum != null) {
            this.CpuNum = new Long(source.CpuNum);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.GpuNum != null) {
            this.GpuNum = new Long(source.GpuNum);
        }
        if (source.GpuType != null) {
            this.GpuType = new String(source.GpuType);
        }
        if (source.InstanceCount != null) {
            this.InstanceCount = new Long(source.InstanceCount);
        }
        if (source.EnableRDMA != null) {
            this.EnableRDMA = new Boolean(source.EnableRDMA);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CpuNum", this.CpuNum);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "GpuNum", this.GpuNum);
        this.setParamSimple(map, prefix + "GpuType", this.GpuType);
        this.setParamSimple(map, prefix + "InstanceCount", this.InstanceCount);
        this.setParamSimple(map, prefix + "EnableRDMA", this.EnableRDMA);

    }
}

