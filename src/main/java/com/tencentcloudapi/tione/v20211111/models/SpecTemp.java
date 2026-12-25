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

public class SpecTemp extends AbstractModel {

    /**
    * 规格模版名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 默认取值1.0，范围0.0-10000.0，步长为0.1
    */
    @SerializedName("Cpu")
    @Expose
    private Float Cpu;

    /**
    * 单位G，默认取值1.00，范围0.25-1024000.00，步长为0.25
    */
    @SerializedName("Memory")
    @Expose
    private Float Memory;

    /**
    * 规格模版id，新增可不传，修改必传
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 卡型号
    */
    @SerializedName("GpuType")
    @Expose
    private String GpuType;

    /**
    * 默认取值0.0，范围0.0-1025，步长为0.1（取值在0-1之间时）和1（取值大于等于1时）
    */
    @SerializedName("Gpu")
    @Expose
    private Float Gpu;

    /**
    * 规格模版是否资源充足
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Available")
    @Expose
    private Boolean Available;

    /**
     * Get 规格模版名称 
     * @return Name 规格模版名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 规格模版名称
     * @param Name 规格模版名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 默认取值1.0，范围0.0-10000.0，步长为0.1 
     * @return Cpu 默认取值1.0，范围0.0-10000.0，步长为0.1
     */
    public Float getCpu() {
        return this.Cpu;
    }

    /**
     * Set 默认取值1.0，范围0.0-10000.0，步长为0.1
     * @param Cpu 默认取值1.0，范围0.0-10000.0，步长为0.1
     */
    public void setCpu(Float Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get 单位G，默认取值1.00，范围0.25-1024000.00，步长为0.25 
     * @return Memory 单位G，默认取值1.00，范围0.25-1024000.00，步长为0.25
     */
    public Float getMemory() {
        return this.Memory;
    }

    /**
     * Set 单位G，默认取值1.00，范围0.25-1024000.00，步长为0.25
     * @param Memory 单位G，默认取值1.00，范围0.25-1024000.00，步长为0.25
     */
    public void setMemory(Float Memory) {
        this.Memory = Memory;
    }

    /**
     * Get 规格模版id，新增可不传，修改必传 
     * @return Id 规格模版id，新增可不传，修改必传
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 规格模版id，新增可不传，修改必传
     * @param Id 规格模版id，新增可不传，修改必传
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 卡型号 
     * @return GpuType 卡型号
     */
    public String getGpuType() {
        return this.GpuType;
    }

    /**
     * Set 卡型号
     * @param GpuType 卡型号
     */
    public void setGpuType(String GpuType) {
        this.GpuType = GpuType;
    }

    /**
     * Get 默认取值0.0，范围0.0-1025，步长为0.1（取值在0-1之间时）和1（取值大于等于1时） 
     * @return Gpu 默认取值0.0，范围0.0-1025，步长为0.1（取值在0-1之间时）和1（取值大于等于1时）
     */
    public Float getGpu() {
        return this.Gpu;
    }

    /**
     * Set 默认取值0.0，范围0.0-1025，步长为0.1（取值在0-1之间时）和1（取值大于等于1时）
     * @param Gpu 默认取值0.0，范围0.0-1025，步长为0.1（取值在0-1之间时）和1（取值大于等于1时）
     */
    public void setGpu(Float Gpu) {
        this.Gpu = Gpu;
    }

    /**
     * Get 规格模版是否资源充足
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Available 规格模版是否资源充足
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getAvailable() {
        return this.Available;
    }

    /**
     * Set 规格模版是否资源充足
注意：此字段可能返回 null，表示取不到有效值。
     * @param Available 规格模版是否资源充足
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAvailable(Boolean Available) {
        this.Available = Available;
    }

    public SpecTemp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpecTemp(SpecTemp source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Cpu != null) {
            this.Cpu = new Float(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Float(source.Memory);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.GpuType != null) {
            this.GpuType = new String(source.GpuType);
        }
        if (source.Gpu != null) {
            this.Gpu = new Float(source.Gpu);
        }
        if (source.Available != null) {
            this.Available = new Boolean(source.Available);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "GpuType", this.GpuType);
        this.setParamSimple(map, prefix + "Gpu", this.Gpu);
        this.setParamSimple(map, prefix + "Available", this.Available);

    }
}

