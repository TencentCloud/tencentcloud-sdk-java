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
package com.tencentcloudapi.tke.v20180525.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GPUArgs extends AbstractModel {

    /**
    * <p>CUDA版本信息</p>
    */
    @SerializedName("CUDA")
    @Expose
    private DriverVersion CUDA;

    /**
    * <p>cuDNN版本信息</p>
    */
    @SerializedName("CUDNN")
    @Expose
    private CUDNN CUDNN;

    /**
    * <p>自定义GPU驱动信息</p>
    */
    @SerializedName("CustomDriver")
    @Expose
    private CustomDriver CustomDriver;

    /**
    * <p>GPU驱动版本信息</p>
    */
    @SerializedName("Driver")
    @Expose
    private DriverVersion Driver;

    /**
    * <p>是否启用MIG特性</p>
    */
    @SerializedName("MIGEnable")
    @Expose
    private Boolean MIGEnable;

    /**
     * Get <p>CUDA版本信息</p> 
     * @return CUDA <p>CUDA版本信息</p>
     */
    public DriverVersion getCUDA() {
        return this.CUDA;
    }

    /**
     * Set <p>CUDA版本信息</p>
     * @param CUDA <p>CUDA版本信息</p>
     */
    public void setCUDA(DriverVersion CUDA) {
        this.CUDA = CUDA;
    }

    /**
     * Get <p>cuDNN版本信息</p> 
     * @return CUDNN <p>cuDNN版本信息</p>
     */
    public CUDNN getCUDNN() {
        return this.CUDNN;
    }

    /**
     * Set <p>cuDNN版本信息</p>
     * @param CUDNN <p>cuDNN版本信息</p>
     */
    public void setCUDNN(CUDNN CUDNN) {
        this.CUDNN = CUDNN;
    }

    /**
     * Get <p>自定义GPU驱动信息</p> 
     * @return CustomDriver <p>自定义GPU驱动信息</p>
     */
    public CustomDriver getCustomDriver() {
        return this.CustomDriver;
    }

    /**
     * Set <p>自定义GPU驱动信息</p>
     * @param CustomDriver <p>自定义GPU驱动信息</p>
     */
    public void setCustomDriver(CustomDriver CustomDriver) {
        this.CustomDriver = CustomDriver;
    }

    /**
     * Get <p>GPU驱动版本信息</p> 
     * @return Driver <p>GPU驱动版本信息</p>
     */
    public DriverVersion getDriver() {
        return this.Driver;
    }

    /**
     * Set <p>GPU驱动版本信息</p>
     * @param Driver <p>GPU驱动版本信息</p>
     */
    public void setDriver(DriverVersion Driver) {
        this.Driver = Driver;
    }

    /**
     * Get <p>是否启用MIG特性</p> 
     * @return MIGEnable <p>是否启用MIG特性</p>
     */
    public Boolean getMIGEnable() {
        return this.MIGEnable;
    }

    /**
     * Set <p>是否启用MIG特性</p>
     * @param MIGEnable <p>是否启用MIG特性</p>
     */
    public void setMIGEnable(Boolean MIGEnable) {
        this.MIGEnable = MIGEnable;
    }

    public GPUArgs() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GPUArgs(GPUArgs source) {
        if (source.CUDA != null) {
            this.CUDA = new DriverVersion(source.CUDA);
        }
        if (source.CUDNN != null) {
            this.CUDNN = new CUDNN(source.CUDNN);
        }
        if (source.CustomDriver != null) {
            this.CustomDriver = new CustomDriver(source.CustomDriver);
        }
        if (source.Driver != null) {
            this.Driver = new DriverVersion(source.Driver);
        }
        if (source.MIGEnable != null) {
            this.MIGEnable = new Boolean(source.MIGEnable);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "CUDA.", this.CUDA);
        this.setParamObj(map, prefix + "CUDNN.", this.CUDNN);
        this.setParamObj(map, prefix + "CustomDriver.", this.CustomDriver);
        this.setParamObj(map, prefix + "Driver.", this.Driver);
        this.setParamSimple(map, prefix + "MIGEnable", this.MIGEnable);

    }
}

