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
package com.tencentcloudapi.edgezone.v20260401.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyPublicNetworkInstanceRequest extends AbstractModel {

    /**
    * <p>公网实例 ID</p>
    */
    @SerializedName("NetworkInstanceId")
    @Expose
    private String NetworkInstanceId;

    /**
    * <p>新实例名称</p>
    */
    @SerializedName("NetworkInstanceName")
    @Expose
    private String NetworkInstanceName;

    /**
    * <p>新带宽</p>
    */
    @SerializedName("Bandwidth")
    @Expose
    private Long Bandwidth;

    /**
    * <p>BGP AS号，仅BGP模式实例可修改，仅允许无服务器时修改</p>
    */
    @SerializedName("BgpAsNumber")
    @Expose
    private Long BgpAsNumber;

    /**
    * <p>BGP认证密码，传空字符串表示清除密码，仅BGP模式实例可修改，仅允许无服务器时修改</p>
    */
    @SerializedName("BgpPassword")
    @Expose
    private String BgpPassword;

    /**
    * <p>OSPF Area ID，十进制整数。下发时转成点分格式（如 100 → 0.0.0.100），用于 OSPFv2/OSPFv3 接口的 area 配置</p>
    */
    @SerializedName("OspfAreaId")
    @Expose
    private Long OspfAreaId;

    /**
    * <p>OSPF hello 报文间隔（秒）。dead 间隔不单独入参，由它派生：dead = hello × 10</p>
    */
    @SerializedName("OspfHelloInterval")
    @Expose
    private Long OspfHelloInterval;

    /**
     * Get <p>公网实例 ID</p> 
     * @return NetworkInstanceId <p>公网实例 ID</p>
     */
    public String getNetworkInstanceId() {
        return this.NetworkInstanceId;
    }

    /**
     * Set <p>公网实例 ID</p>
     * @param NetworkInstanceId <p>公网实例 ID</p>
     */
    public void setNetworkInstanceId(String NetworkInstanceId) {
        this.NetworkInstanceId = NetworkInstanceId;
    }

    /**
     * Get <p>新实例名称</p> 
     * @return NetworkInstanceName <p>新实例名称</p>
     */
    public String getNetworkInstanceName() {
        return this.NetworkInstanceName;
    }

    /**
     * Set <p>新实例名称</p>
     * @param NetworkInstanceName <p>新实例名称</p>
     */
    public void setNetworkInstanceName(String NetworkInstanceName) {
        this.NetworkInstanceName = NetworkInstanceName;
    }

    /**
     * Get <p>新带宽</p> 
     * @return Bandwidth <p>新带宽</p>
     */
    public Long getBandwidth() {
        return this.Bandwidth;
    }

    /**
     * Set <p>新带宽</p>
     * @param Bandwidth <p>新带宽</p>
     */
    public void setBandwidth(Long Bandwidth) {
        this.Bandwidth = Bandwidth;
    }

    /**
     * Get <p>BGP AS号，仅BGP模式实例可修改，仅允许无服务器时修改</p> 
     * @return BgpAsNumber <p>BGP AS号，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     */
    public Long getBgpAsNumber() {
        return this.BgpAsNumber;
    }

    /**
     * Set <p>BGP AS号，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     * @param BgpAsNumber <p>BGP AS号，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     */
    public void setBgpAsNumber(Long BgpAsNumber) {
        this.BgpAsNumber = BgpAsNumber;
    }

    /**
     * Get <p>BGP认证密码，传空字符串表示清除密码，仅BGP模式实例可修改，仅允许无服务器时修改</p> 
     * @return BgpPassword <p>BGP认证密码，传空字符串表示清除密码，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     */
    public String getBgpPassword() {
        return this.BgpPassword;
    }

    /**
     * Set <p>BGP认证密码，传空字符串表示清除密码，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     * @param BgpPassword <p>BGP认证密码，传空字符串表示清除密码，仅BGP模式实例可修改，仅允许无服务器时修改</p>
     */
    public void setBgpPassword(String BgpPassword) {
        this.BgpPassword = BgpPassword;
    }

    /**
     * Get <p>OSPF Area ID，十进制整数。下发时转成点分格式（如 100 → 0.0.0.100），用于 OSPFv2/OSPFv3 接口的 area 配置</p> 
     * @return OspfAreaId <p>OSPF Area ID，十进制整数。下发时转成点分格式（如 100 → 0.0.0.100），用于 OSPFv2/OSPFv3 接口的 area 配置</p>
     */
    public Long getOspfAreaId() {
        return this.OspfAreaId;
    }

    /**
     * Set <p>OSPF Area ID，十进制整数。下发时转成点分格式（如 100 → 0.0.0.100），用于 OSPFv2/OSPFv3 接口的 area 配置</p>
     * @param OspfAreaId <p>OSPF Area ID，十进制整数。下发时转成点分格式（如 100 → 0.0.0.100），用于 OSPFv2/OSPFv3 接口的 area 配置</p>
     */
    public void setOspfAreaId(Long OspfAreaId) {
        this.OspfAreaId = OspfAreaId;
    }

    /**
     * Get <p>OSPF hello 报文间隔（秒）。dead 间隔不单独入参，由它派生：dead = hello × 10</p> 
     * @return OspfHelloInterval <p>OSPF hello 报文间隔（秒）。dead 间隔不单独入参，由它派生：dead = hello × 10</p>
     */
    public Long getOspfHelloInterval() {
        return this.OspfHelloInterval;
    }

    /**
     * Set <p>OSPF hello 报文间隔（秒）。dead 间隔不单独入参，由它派生：dead = hello × 10</p>
     * @param OspfHelloInterval <p>OSPF hello 报文间隔（秒）。dead 间隔不单独入参，由它派生：dead = hello × 10</p>
     */
    public void setOspfHelloInterval(Long OspfHelloInterval) {
        this.OspfHelloInterval = OspfHelloInterval;
    }

    public ModifyPublicNetworkInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPublicNetworkInstanceRequest(ModifyPublicNetworkInstanceRequest source) {
        if (source.NetworkInstanceId != null) {
            this.NetworkInstanceId = new String(source.NetworkInstanceId);
        }
        if (source.NetworkInstanceName != null) {
            this.NetworkInstanceName = new String(source.NetworkInstanceName);
        }
        if (source.Bandwidth != null) {
            this.Bandwidth = new Long(source.Bandwidth);
        }
        if (source.BgpAsNumber != null) {
            this.BgpAsNumber = new Long(source.BgpAsNumber);
        }
        if (source.BgpPassword != null) {
            this.BgpPassword = new String(source.BgpPassword);
        }
        if (source.OspfAreaId != null) {
            this.OspfAreaId = new Long(source.OspfAreaId);
        }
        if (source.OspfHelloInterval != null) {
            this.OspfHelloInterval = new Long(source.OspfHelloInterval);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NetworkInstanceId", this.NetworkInstanceId);
        this.setParamSimple(map, prefix + "NetworkInstanceName", this.NetworkInstanceName);
        this.setParamSimple(map, prefix + "Bandwidth", this.Bandwidth);
        this.setParamSimple(map, prefix + "BgpAsNumber", this.BgpAsNumber);
        this.setParamSimple(map, prefix + "BgpPassword", this.BgpPassword);
        this.setParamSimple(map, prefix + "OspfAreaId", this.OspfAreaId);
        this.setParamSimple(map, prefix + "OspfHelloInterval", this.OspfHelloInterval);

    }
}

