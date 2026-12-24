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
package com.tencentcloudapi.ioa.v20220601.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class NetDevRadiusInfo extends AbstractModel {

    /**
    * <p>名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>IP地址</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

    /**
    * <p>员工认证端口</p>
    */
    @SerializedName("EmployeeAuthPort")
    @Expose
    private Long EmployeeAuthPort;

    /**
    * <p>员工计费端口</p>
    */
    @SerializedName("EmployeeAccountingPort")
    @Expose
    private Long EmployeeAccountingPort;

    /**
    * <p>访客认证端口</p>
    */
    @SerializedName("GuestAuthPort")
    @Expose
    private Long GuestAuthPort;

    /**
    * <p>访客计费端口</p>
    */
    @SerializedName("GuestAccountingPort")
    @Expose
    private Long GuestAccountingPort;

    /**
    * <p>有线计费端口</p>
    */
    @SerializedName("WiredAccountingPort")
    @Expose
    private Long WiredAccountingPort;

    /**
    * <p>有线认证端口</p>
    */
    @SerializedName("WiredAuthPort")
    @Expose
    private Long WiredAuthPort;

    /**
     * Get <p>名称</p> 
     * @return Name <p>名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称</p>
     * @param Name <p>名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>IP地址</p> 
     * @return Ip <p>IP地址</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>IP地址</p>
     * @param Ip <p>IP地址</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
    }

    /**
     * Get <p>员工认证端口</p> 
     * @return EmployeeAuthPort <p>员工认证端口</p>
     */
    public Long getEmployeeAuthPort() {
        return this.EmployeeAuthPort;
    }

    /**
     * Set <p>员工认证端口</p>
     * @param EmployeeAuthPort <p>员工认证端口</p>
     */
    public void setEmployeeAuthPort(Long EmployeeAuthPort) {
        this.EmployeeAuthPort = EmployeeAuthPort;
    }

    /**
     * Get <p>员工计费端口</p> 
     * @return EmployeeAccountingPort <p>员工计费端口</p>
     */
    public Long getEmployeeAccountingPort() {
        return this.EmployeeAccountingPort;
    }

    /**
     * Set <p>员工计费端口</p>
     * @param EmployeeAccountingPort <p>员工计费端口</p>
     */
    public void setEmployeeAccountingPort(Long EmployeeAccountingPort) {
        this.EmployeeAccountingPort = EmployeeAccountingPort;
    }

    /**
     * Get <p>访客认证端口</p> 
     * @return GuestAuthPort <p>访客认证端口</p>
     */
    public Long getGuestAuthPort() {
        return this.GuestAuthPort;
    }

    /**
     * Set <p>访客认证端口</p>
     * @param GuestAuthPort <p>访客认证端口</p>
     */
    public void setGuestAuthPort(Long GuestAuthPort) {
        this.GuestAuthPort = GuestAuthPort;
    }

    /**
     * Get <p>访客计费端口</p> 
     * @return GuestAccountingPort <p>访客计费端口</p>
     */
    public Long getGuestAccountingPort() {
        return this.GuestAccountingPort;
    }

    /**
     * Set <p>访客计费端口</p>
     * @param GuestAccountingPort <p>访客计费端口</p>
     */
    public void setGuestAccountingPort(Long GuestAccountingPort) {
        this.GuestAccountingPort = GuestAccountingPort;
    }

    /**
     * Get <p>有线计费端口</p> 
     * @return WiredAccountingPort <p>有线计费端口</p>
     */
    public Long getWiredAccountingPort() {
        return this.WiredAccountingPort;
    }

    /**
     * Set <p>有线计费端口</p>
     * @param WiredAccountingPort <p>有线计费端口</p>
     */
    public void setWiredAccountingPort(Long WiredAccountingPort) {
        this.WiredAccountingPort = WiredAccountingPort;
    }

    /**
     * Get <p>有线认证端口</p> 
     * @return WiredAuthPort <p>有线认证端口</p>
     */
    public Long getWiredAuthPort() {
        return this.WiredAuthPort;
    }

    /**
     * Set <p>有线认证端口</p>
     * @param WiredAuthPort <p>有线认证端口</p>
     */
    public void setWiredAuthPort(Long WiredAuthPort) {
        this.WiredAuthPort = WiredAuthPort;
    }

    public NetDevRadiusInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NetDevRadiusInfo(NetDevRadiusInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.EmployeeAuthPort != null) {
            this.EmployeeAuthPort = new Long(source.EmployeeAuthPort);
        }
        if (source.EmployeeAccountingPort != null) {
            this.EmployeeAccountingPort = new Long(source.EmployeeAccountingPort);
        }
        if (source.GuestAuthPort != null) {
            this.GuestAuthPort = new Long(source.GuestAuthPort);
        }
        if (source.GuestAccountingPort != null) {
            this.GuestAccountingPort = new Long(source.GuestAccountingPort);
        }
        if (source.WiredAccountingPort != null) {
            this.WiredAccountingPort = new Long(source.WiredAccountingPort);
        }
        if (source.WiredAuthPort != null) {
            this.WiredAuthPort = new Long(source.WiredAuthPort);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "EmployeeAuthPort", this.EmployeeAuthPort);
        this.setParamSimple(map, prefix + "EmployeeAccountingPort", this.EmployeeAccountingPort);
        this.setParamSimple(map, prefix + "GuestAuthPort", this.GuestAuthPort);
        this.setParamSimple(map, prefix + "GuestAccountingPort", this.GuestAccountingPort);
        this.setParamSimple(map, prefix + "WiredAccountingPort", this.WiredAccountingPort);
        this.setParamSimple(map, prefix + "WiredAuthPort", this.WiredAuthPort);

    }
}

