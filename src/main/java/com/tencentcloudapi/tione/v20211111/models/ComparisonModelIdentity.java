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

public class ComparisonModelIdentity extends AbstractModel {

    /**
    * 供应商名称，取基线中保存的快照，不读取配置管理中的模型当前值
    */
    @SerializedName("SupplierName")
    @Expose
    private String SupplierName;

    /**
    * 模型名称
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 模型版本，历史基线为空时按空值参与匹配，不与非空值合并
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * 模型卡型，历史基线为空时按空值参与匹配，不与非空值合并
    */
    @SerializedName("GPUType")
    @Expose
    private String GPUType;

    /**
     * Get 供应商名称，取基线中保存的快照，不读取配置管理中的模型当前值 
     * @return SupplierName 供应商名称，取基线中保存的快照，不读取配置管理中的模型当前值
     */
    public String getSupplierName() {
        return this.SupplierName;
    }

    /**
     * Set 供应商名称，取基线中保存的快照，不读取配置管理中的模型当前值
     * @param SupplierName 供应商名称，取基线中保存的快照，不读取配置管理中的模型当前值
     */
    public void setSupplierName(String SupplierName) {
        this.SupplierName = SupplierName;
    }

    /**
     * Get 模型名称 
     * @return ModelName 模型名称
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型名称
     * @param ModelName 模型名称
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 模型版本，历史基线为空时按空值参与匹配，不与非空值合并 
     * @return Version 模型版本，历史基线为空时按空值参与匹配，不与非空值合并
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set 模型版本，历史基线为空时按空值参与匹配，不与非空值合并
     * @param Version 模型版本，历史基线为空时按空值参与匹配，不与非空值合并
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get 模型卡型，历史基线为空时按空值参与匹配，不与非空值合并 
     * @return GPUType 模型卡型，历史基线为空时按空值参与匹配，不与非空值合并
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * Set 模型卡型，历史基线为空时按空值参与匹配，不与非空值合并
     * @param GPUType 模型卡型，历史基线为空时按空值参与匹配，不与非空值合并
     */
    public void setGPUType(String GPUType) {
        this.GPUType = GPUType;
    }

    public ComparisonModelIdentity() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonModelIdentity(ComparisonModelIdentity source) {
        if (source.SupplierName != null) {
            this.SupplierName = new String(source.SupplierName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.GPUType != null) {
            this.GPUType = new String(source.GPUType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SupplierName", this.SupplierName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "GPUType", this.GPUType);

    }
}

