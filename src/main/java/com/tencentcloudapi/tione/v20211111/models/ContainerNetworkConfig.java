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

public class ContainerNetworkConfig extends AbstractModel {

    /**
    * <p>是否开启独立容器网络</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>容器网段，IPv4 私有地址段标准 CIDR；开启时必填</p>
    */
    @SerializedName("ContainerCidr")
    @Expose
    private String ContainerCidr;

    /**
    * <p>RDMA 网段，IPv4 私有地址段标准 CIDR</p>
    */
    @SerializedName("RdmaCidr")
    @Expose
    private String RdmaCidr;

    /**
    * <p>RDMA 网卡（RDMA 设备名，如 mlx5_0）</p>
    */
    @SerializedName("RdmaDeviceList")
    @Expose
    private String [] RdmaDeviceList;

    /**
    * <p>新字段：容器网段配置列表，最多 10 条；非空时以此为准，ContainerCidr 仅为兼容旧调用方保留</p>
    */
    @SerializedName("ContainerCidrConfigList")
    @Expose
    private ContainerCidrConfig [] ContainerCidrConfigList;

    /**
     * Get <p>是否开启独立容器网络</p> 
     * @return Enabled <p>是否开启独立容器网络</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否开启独立容器网络</p>
     * @param Enabled <p>是否开启独立容器网络</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>容器网段，IPv4 私有地址段标准 CIDR；开启时必填</p> 
     * @return ContainerCidr <p>容器网段，IPv4 私有地址段标准 CIDR；开启时必填</p>
     */
    public String getContainerCidr() {
        return this.ContainerCidr;
    }

    /**
     * Set <p>容器网段，IPv4 私有地址段标准 CIDR；开启时必填</p>
     * @param ContainerCidr <p>容器网段，IPv4 私有地址段标准 CIDR；开启时必填</p>
     */
    public void setContainerCidr(String ContainerCidr) {
        this.ContainerCidr = ContainerCidr;
    }

    /**
     * Get <p>RDMA 网段，IPv4 私有地址段标准 CIDR</p> 
     * @return RdmaCidr <p>RDMA 网段，IPv4 私有地址段标准 CIDR</p>
     */
    public String getRdmaCidr() {
        return this.RdmaCidr;
    }

    /**
     * Set <p>RDMA 网段，IPv4 私有地址段标准 CIDR</p>
     * @param RdmaCidr <p>RDMA 网段，IPv4 私有地址段标准 CIDR</p>
     */
    public void setRdmaCidr(String RdmaCidr) {
        this.RdmaCidr = RdmaCidr;
    }

    /**
     * Get <p>RDMA 网卡（RDMA 设备名，如 mlx5_0）</p> 
     * @return RdmaDeviceList <p>RDMA 网卡（RDMA 设备名，如 mlx5_0）</p>
     */
    public String [] getRdmaDeviceList() {
        return this.RdmaDeviceList;
    }

    /**
     * Set <p>RDMA 网卡（RDMA 设备名，如 mlx5_0）</p>
     * @param RdmaDeviceList <p>RDMA 网卡（RDMA 设备名，如 mlx5_0）</p>
     */
    public void setRdmaDeviceList(String [] RdmaDeviceList) {
        this.RdmaDeviceList = RdmaDeviceList;
    }

    /**
     * Get <p>新字段：容器网段配置列表，最多 10 条；非空时以此为准，ContainerCidr 仅为兼容旧调用方保留</p> 
     * @return ContainerCidrConfigList <p>新字段：容器网段配置列表，最多 10 条；非空时以此为准，ContainerCidr 仅为兼容旧调用方保留</p>
     */
    public ContainerCidrConfig [] getContainerCidrConfigList() {
        return this.ContainerCidrConfigList;
    }

    /**
     * Set <p>新字段：容器网段配置列表，最多 10 条；非空时以此为准，ContainerCidr 仅为兼容旧调用方保留</p>
     * @param ContainerCidrConfigList <p>新字段：容器网段配置列表，最多 10 条；非空时以此为准，ContainerCidr 仅为兼容旧调用方保留</p>
     */
    public void setContainerCidrConfigList(ContainerCidrConfig [] ContainerCidrConfigList) {
        this.ContainerCidrConfigList = ContainerCidrConfigList;
    }

    public ContainerNetworkConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ContainerNetworkConfig(ContainerNetworkConfig source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.ContainerCidr != null) {
            this.ContainerCidr = new String(source.ContainerCidr);
        }
        if (source.RdmaCidr != null) {
            this.RdmaCidr = new String(source.RdmaCidr);
        }
        if (source.RdmaDeviceList != null) {
            this.RdmaDeviceList = new String[source.RdmaDeviceList.length];
            for (int i = 0; i < source.RdmaDeviceList.length; i++) {
                this.RdmaDeviceList[i] = new String(source.RdmaDeviceList[i]);
            }
        }
        if (source.ContainerCidrConfigList != null) {
            this.ContainerCidrConfigList = new ContainerCidrConfig[source.ContainerCidrConfigList.length];
            for (int i = 0; i < source.ContainerCidrConfigList.length; i++) {
                this.ContainerCidrConfigList[i] = new ContainerCidrConfig(source.ContainerCidrConfigList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "ContainerCidr", this.ContainerCidr);
        this.setParamSimple(map, prefix + "RdmaCidr", this.RdmaCidr);
        this.setParamArraySimple(map, prefix + "RdmaDeviceList.", this.RdmaDeviceList);
        this.setParamArrayObj(map, prefix + "ContainerCidrConfigList.", this.ContainerCidrConfigList);

    }
}

