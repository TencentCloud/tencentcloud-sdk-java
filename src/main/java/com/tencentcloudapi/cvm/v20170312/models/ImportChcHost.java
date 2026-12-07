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
package com.tencentcloudapi.cvm.v20170312.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImportChcHost extends AbstractModel {

    /**
    * <p>服务器设备序列号</p>
    */
    @SerializedName("SerialNumber")
    @Expose
    private String SerialNumber;

    /**
    * <p>服务器核心数</p>
    */
    @SerializedName("Cpu")
    @Expose
    private Long Cpu;

    /**
    * <p>服务器内存大小</p><p>单位：GB</p>
    */
    @SerializedName("Memory")
    @Expose
    private Long Memory;

    /**
    * <p>服务器硬盘描述</p>
    */
    @SerializedName("Disk")
    @Expose
    private String Disk;

    /**
    * <p>服务器网卡带宽</p><p>枚举值：</p><ul><li>1G： 1Gbps</li><li>10G： 10Gbps</li><li>25G： 25Gbps</li><li>50G： 50Gbps</li><li>100G： 100Gbps</li><li>200G： 200Gbps</li></ul>
    */
    @SerializedName("NetworkCardBandwidth")
    @Expose
    private String NetworkCardBandwidth;

    /**
    * <p>服务器硬件架构</p><p>枚举值：</p><ul><li>X86： x86 架构</li><li>ARM： ARM 架构</li></ul>
    */
    @SerializedName("Architecture")
    @Expose
    private String Architecture;

    /**
    * <p>服务器启动模式</p><p>枚举值：</p><ul><li>LEGACY： Legacy BIOS 启动方式</li><li>UEFI： UEFI 启动方式</li></ul><p>如 BIOS 中修改了启动模式，请调用 ModifyChcAttribute 接口进行修改</p>
    */
    @SerializedName("BootMode")
    @Expose
    private String BootMode;

    /**
    * <p>服务器设备型号</p>
    */
    @SerializedName("DeviceType")
    @Expose
    private String DeviceType;

    /**
    * <p>服务器带外账号</p><p>无带外时传空字符串</p>
    */
    @SerializedName("BmcUser")
    @Expose
    private String BmcUser;

    /**
    * <p>服务器带外密码</p><p>无带外时传空字符串</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
     * Get <p>服务器设备序列号</p> 
     * @return SerialNumber <p>服务器设备序列号</p>
     */
    public String getSerialNumber() {
        return this.SerialNumber;
    }

    /**
     * Set <p>服务器设备序列号</p>
     * @param SerialNumber <p>服务器设备序列号</p>
     */
    public void setSerialNumber(String SerialNumber) {
        this.SerialNumber = SerialNumber;
    }

    /**
     * Get <p>服务器核心数</p> 
     * @return Cpu <p>服务器核心数</p>
     */
    public Long getCpu() {
        return this.Cpu;
    }

    /**
     * Set <p>服务器核心数</p>
     * @param Cpu <p>服务器核心数</p>
     */
    public void setCpu(Long Cpu) {
        this.Cpu = Cpu;
    }

    /**
     * Get <p>服务器内存大小</p><p>单位：GB</p> 
     * @return Memory <p>服务器内存大小</p><p>单位：GB</p>
     */
    public Long getMemory() {
        return this.Memory;
    }

    /**
     * Set <p>服务器内存大小</p><p>单位：GB</p>
     * @param Memory <p>服务器内存大小</p><p>单位：GB</p>
     */
    public void setMemory(Long Memory) {
        this.Memory = Memory;
    }

    /**
     * Get <p>服务器硬盘描述</p> 
     * @return Disk <p>服务器硬盘描述</p>
     */
    public String getDisk() {
        return this.Disk;
    }

    /**
     * Set <p>服务器硬盘描述</p>
     * @param Disk <p>服务器硬盘描述</p>
     */
    public void setDisk(String Disk) {
        this.Disk = Disk;
    }

    /**
     * Get <p>服务器网卡带宽</p><p>枚举值：</p><ul><li>1G： 1Gbps</li><li>10G： 10Gbps</li><li>25G： 25Gbps</li><li>50G： 50Gbps</li><li>100G： 100Gbps</li><li>200G： 200Gbps</li></ul> 
     * @return NetworkCardBandwidth <p>服务器网卡带宽</p><p>枚举值：</p><ul><li>1G： 1Gbps</li><li>10G： 10Gbps</li><li>25G： 25Gbps</li><li>50G： 50Gbps</li><li>100G： 100Gbps</li><li>200G： 200Gbps</li></ul>
     */
    public String getNetworkCardBandwidth() {
        return this.NetworkCardBandwidth;
    }

    /**
     * Set <p>服务器网卡带宽</p><p>枚举值：</p><ul><li>1G： 1Gbps</li><li>10G： 10Gbps</li><li>25G： 25Gbps</li><li>50G： 50Gbps</li><li>100G： 100Gbps</li><li>200G： 200Gbps</li></ul>
     * @param NetworkCardBandwidth <p>服务器网卡带宽</p><p>枚举值：</p><ul><li>1G： 1Gbps</li><li>10G： 10Gbps</li><li>25G： 25Gbps</li><li>50G： 50Gbps</li><li>100G： 100Gbps</li><li>200G： 200Gbps</li></ul>
     */
    public void setNetworkCardBandwidth(String NetworkCardBandwidth) {
        this.NetworkCardBandwidth = NetworkCardBandwidth;
    }

    /**
     * Get <p>服务器硬件架构</p><p>枚举值：</p><ul><li>X86： x86 架构</li><li>ARM： ARM 架构</li></ul> 
     * @return Architecture <p>服务器硬件架构</p><p>枚举值：</p><ul><li>X86： x86 架构</li><li>ARM： ARM 架构</li></ul>
     */
    public String getArchitecture() {
        return this.Architecture;
    }

    /**
     * Set <p>服务器硬件架构</p><p>枚举值：</p><ul><li>X86： x86 架构</li><li>ARM： ARM 架构</li></ul>
     * @param Architecture <p>服务器硬件架构</p><p>枚举值：</p><ul><li>X86： x86 架构</li><li>ARM： ARM 架构</li></ul>
     */
    public void setArchitecture(String Architecture) {
        this.Architecture = Architecture;
    }

    /**
     * Get <p>服务器启动模式</p><p>枚举值：</p><ul><li>LEGACY： Legacy BIOS 启动方式</li><li>UEFI： UEFI 启动方式</li></ul><p>如 BIOS 中修改了启动模式，请调用 ModifyChcAttribute 接口进行修改</p> 
     * @return BootMode <p>服务器启动模式</p><p>枚举值：</p><ul><li>LEGACY： Legacy BIOS 启动方式</li><li>UEFI： UEFI 启动方式</li></ul><p>如 BIOS 中修改了启动模式，请调用 ModifyChcAttribute 接口进行修改</p>
     */
    public String getBootMode() {
        return this.BootMode;
    }

    /**
     * Set <p>服务器启动模式</p><p>枚举值：</p><ul><li>LEGACY： Legacy BIOS 启动方式</li><li>UEFI： UEFI 启动方式</li></ul><p>如 BIOS 中修改了启动模式，请调用 ModifyChcAttribute 接口进行修改</p>
     * @param BootMode <p>服务器启动模式</p><p>枚举值：</p><ul><li>LEGACY： Legacy BIOS 启动方式</li><li>UEFI： UEFI 启动方式</li></ul><p>如 BIOS 中修改了启动模式，请调用 ModifyChcAttribute 接口进行修改</p>
     */
    public void setBootMode(String BootMode) {
        this.BootMode = BootMode;
    }

    /**
     * Get <p>服务器设备型号</p> 
     * @return DeviceType <p>服务器设备型号</p>
     */
    public String getDeviceType() {
        return this.DeviceType;
    }

    /**
     * Set <p>服务器设备型号</p>
     * @param DeviceType <p>服务器设备型号</p>
     */
    public void setDeviceType(String DeviceType) {
        this.DeviceType = DeviceType;
    }

    /**
     * Get <p>服务器带外账号</p><p>无带外时传空字符串</p> 
     * @return BmcUser <p>服务器带外账号</p><p>无带外时传空字符串</p>
     */
    public String getBmcUser() {
        return this.BmcUser;
    }

    /**
     * Set <p>服务器带外账号</p><p>无带外时传空字符串</p>
     * @param BmcUser <p>服务器带外账号</p><p>无带外时传空字符串</p>
     */
    public void setBmcUser(String BmcUser) {
        this.BmcUser = BmcUser;
    }

    /**
     * Get <p>服务器带外密码</p><p>无带外时传空字符串</p> 
     * @return Password <p>服务器带外密码</p><p>无带外时传空字符串</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>服务器带外密码</p><p>无带外时传空字符串</p>
     * @param Password <p>服务器带外密码</p><p>无带外时传空字符串</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    public ImportChcHost() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImportChcHost(ImportChcHost source) {
        if (source.SerialNumber != null) {
            this.SerialNumber = new String(source.SerialNumber);
        }
        if (source.Cpu != null) {
            this.Cpu = new Long(source.Cpu);
        }
        if (source.Memory != null) {
            this.Memory = new Long(source.Memory);
        }
        if (source.Disk != null) {
            this.Disk = new String(source.Disk);
        }
        if (source.NetworkCardBandwidth != null) {
            this.NetworkCardBandwidth = new String(source.NetworkCardBandwidth);
        }
        if (source.Architecture != null) {
            this.Architecture = new String(source.Architecture);
        }
        if (source.BootMode != null) {
            this.BootMode = new String(source.BootMode);
        }
        if (source.DeviceType != null) {
            this.DeviceType = new String(source.DeviceType);
        }
        if (source.BmcUser != null) {
            this.BmcUser = new String(source.BmcUser);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SerialNumber", this.SerialNumber);
        this.setParamSimple(map, prefix + "Cpu", this.Cpu);
        this.setParamSimple(map, prefix + "Memory", this.Memory);
        this.setParamSimple(map, prefix + "Disk", this.Disk);
        this.setParamSimple(map, prefix + "NetworkCardBandwidth", this.NetworkCardBandwidth);
        this.setParamSimple(map, prefix + "Architecture", this.Architecture);
        this.setParamSimple(map, prefix + "BootMode", this.BootMode);
        this.setParamSimple(map, prefix + "DeviceType", this.DeviceType);
        this.setParamSimple(map, prefix + "BmcUser", this.BmcUser);
        this.setParamSimple(map, prefix + "Password", this.Password);

    }
}

