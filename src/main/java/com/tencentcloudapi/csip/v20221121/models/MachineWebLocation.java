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

public class MachineWebLocation extends AbstractModel {

    /**
    * <p>启动命令</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>绑定IP</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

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
    * <p>主目录</p>
    */
    @SerializedName("MainPath")
    @Expose
    private String MainPath;

    /**
    * <p>主目录所有者</p>
    */
    @SerializedName("MainPathOwner")
    @Expose
    private String MainPathOwner;

    /**
    * <p>域名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>路径数</p>
    */
    @SerializedName("PathCount")
    @Expose
    private Long PathCount;

    /**
    * <p>拥有者权限</p>
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * <p>端口</p>
    */
    @SerializedName("Port")
    @Expose
    private String Port;

    /**
    * <p>协议</p>
    */
    @SerializedName("Proto")
    @Expose
    private String Proto;

    /**
    * <p>安全模块状态，取值：0-未启用，1-启用，999-空（仅nginx）</p>
    */
    @SerializedName("SafeStatus")
    @Expose
    private Long SafeStatus;

    /**
    * <p>服务类型</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>数据更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>运行用户</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>Web站点ID</p>
    */
    @SerializedName("WebId")
    @Expose
    private String WebId;

    /**
     * Get <p>启动命令</p> 
     * @return Command <p>启动命令</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>启动命令</p>
     * @param Command <p>启动命令</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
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
     * Get <p>绑定IP</p> 
     * @return Ip <p>绑定IP</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>绑定IP</p>
     * @param Ip <p>绑定IP</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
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
     * Get <p>主目录</p> 
     * @return MainPath <p>主目录</p>
     */
    public String getMainPath() {
        return this.MainPath;
    }

    /**
     * Set <p>主目录</p>
     * @param MainPath <p>主目录</p>
     */
    public void setMainPath(String MainPath) {
        this.MainPath = MainPath;
    }

    /**
     * Get <p>主目录所有者</p> 
     * @return MainPathOwner <p>主目录所有者</p>
     */
    public String getMainPathOwner() {
        return this.MainPathOwner;
    }

    /**
     * Set <p>主目录所有者</p>
     * @param MainPathOwner <p>主目录所有者</p>
     */
    public void setMainPathOwner(String MainPathOwner) {
        this.MainPathOwner = MainPathOwner;
    }

    /**
     * Get <p>域名</p> 
     * @return Name <p>域名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>域名</p>
     * @param Name <p>域名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>路径数</p> 
     * @return PathCount <p>路径数</p>
     */
    public Long getPathCount() {
        return this.PathCount;
    }

    /**
     * Set <p>路径数</p>
     * @param PathCount <p>路径数</p>
     */
    public void setPathCount(Long PathCount) {
        this.PathCount = PathCount;
    }

    /**
     * Get <p>拥有者权限</p> 
     * @return Permission <p>拥有者权限</p>
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set <p>拥有者权限</p>
     * @param Permission <p>拥有者权限</p>
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get <p>端口</p> 
     * @return Port <p>端口</p>
     */
    public String getPort() {
        return this.Port;
    }

    /**
     * Set <p>端口</p>
     * @param Port <p>端口</p>
     */
    public void setPort(String Port) {
        this.Port = Port;
    }

    /**
     * Get <p>协议</p> 
     * @return Proto <p>协议</p>
     */
    public String getProto() {
        return this.Proto;
    }

    /**
     * Set <p>协议</p>
     * @param Proto <p>协议</p>
     */
    public void setProto(String Proto) {
        this.Proto = Proto;
    }

    /**
     * Get <p>安全模块状态，取值：0-未启用，1-启用，999-空（仅nginx）</p> 
     * @return SafeStatus <p>安全模块状态，取值：0-未启用，1-启用，999-空（仅nginx）</p>
     */
    public Long getSafeStatus() {
        return this.SafeStatus;
    }

    /**
     * Set <p>安全模块状态，取值：0-未启用，1-启用，999-空（仅nginx）</p>
     * @param SafeStatus <p>安全模块状态，取值：0-未启用，1-启用，999-空（仅nginx）</p>
     */
    public void setSafeStatus(Long SafeStatus) {
        this.SafeStatus = SafeStatus;
    }

    /**
     * Get <p>服务类型</p> 
     * @return ServiceType <p>服务类型</p>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>服务类型</p>
     * @param ServiceType <p>服务类型</p>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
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

    /**
     * Get <p>运行用户</p> 
     * @return User <p>运行用户</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>运行用户</p>
     * @param User <p>运行用户</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>Web站点ID</p> 
     * @return WebId <p>Web站点ID</p>
     */
    public String getWebId() {
        return this.WebId;
    }

    /**
     * Set <p>Web站点ID</p>
     * @param WebId <p>Web站点ID</p>
     */
    public void setWebId(String WebId) {
        this.WebId = WebId;
    }

    public MachineWebLocation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineWebLocation(MachineWebLocation source) {
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.MainPath != null) {
            this.MainPath = new String(source.MainPath);
        }
        if (source.MainPathOwner != null) {
            this.MainPathOwner = new String(source.MainPathOwner);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PathCount != null) {
            this.PathCount = new Long(source.PathCount);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.Proto != null) {
            this.Proto = new String(source.Proto);
        }
        if (source.SafeStatus != null) {
            this.SafeStatus = new Long(source.SafeStatus);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new String(source.ServiceType);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.WebId != null) {
            this.WebId = new String(source.WebId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "MainPath", this.MainPath);
        this.setParamSimple(map, prefix + "MainPathOwner", this.MainPathOwner);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PathCount", this.PathCount);
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Proto", this.Proto);
        this.setParamSimple(map, prefix + "SafeStatus", this.SafeStatus);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "WebId", this.WebId);

    }
}

