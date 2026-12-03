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

public class MachinePort extends AbstractModel {

    /**
    * <p>绑定IP</p>
    */
    @SerializedName("BindIp")
    @Expose
    private String BindIp;

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>所属分组</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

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
    * <p>进程MD5</p>
    */
    @SerializedName("Md5")
    @Expose
    private String Md5;

    /**
    * <p>启动参数</p>
    */
    @SerializedName("Param")
    @Expose
    private String Param;

    /**
    * <p>父进程名</p>
    */
    @SerializedName("ParentProcessName")
    @Expose
    private String ParentProcessName;

    /**
    * <p>进程ID</p>
    */
    @SerializedName("Pid")
    @Expose
    private String Pid;

    /**
    * <p>端口</p>
    */
    @SerializedName("Port")
    @Expose
    private String Port;

    /**
    * <p>父进程PID</p>
    */
    @SerializedName("Ppid")
    @Expose
    private String Ppid;

    /**
    * <p>进程名称</p>
    */
    @SerializedName("ProcessName")
    @Expose
    private String ProcessName;

    /**
    * <p>进程路径</p>
    */
    @SerializedName("ProcessPath")
    @Expose
    private String ProcessPath;

    /**
    * <p>进程版本</p>
    */
    @SerializedName("ProcessVersion")
    @Expose
    private String ProcessVersion;

    /**
    * <p>协议</p>
    */
    @SerializedName("Proto")
    @Expose
    private String Proto;

    /**
    * <p>启动时间（Unix时间戳）</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>TTY</p>
    */
    @SerializedName("Teletype")
    @Expose
    private String Teletype;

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
     * Get <p>绑定IP</p> 
     * @return BindIp <p>绑定IP</p>
     */
    public String getBindIp() {
        return this.BindIp;
    }

    /**
     * Set <p>绑定IP</p>
     * @param BindIp <p>绑定IP</p>
     */
    public void setBindIp(String BindIp) {
        this.BindIp = BindIp;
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
     * Get <p>所属分组</p> 
     * @return GroupName <p>所属分组</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>所属分组</p>
     * @param GroupName <p>所属分组</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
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
     * Get <p>进程MD5</p> 
     * @return Md5 <p>进程MD5</p>
     */
    public String getMd5() {
        return this.Md5;
    }

    /**
     * Set <p>进程MD5</p>
     * @param Md5 <p>进程MD5</p>
     */
    public void setMd5(String Md5) {
        this.Md5 = Md5;
    }

    /**
     * Get <p>启动参数</p> 
     * @return Param <p>启动参数</p>
     */
    public String getParam() {
        return this.Param;
    }

    /**
     * Set <p>启动参数</p>
     * @param Param <p>启动参数</p>
     */
    public void setParam(String Param) {
        this.Param = Param;
    }

    /**
     * Get <p>父进程名</p> 
     * @return ParentProcessName <p>父进程名</p>
     */
    public String getParentProcessName() {
        return this.ParentProcessName;
    }

    /**
     * Set <p>父进程名</p>
     * @param ParentProcessName <p>父进程名</p>
     */
    public void setParentProcessName(String ParentProcessName) {
        this.ParentProcessName = ParentProcessName;
    }

    /**
     * Get <p>进程ID</p> 
     * @return Pid <p>进程ID</p>
     */
    public String getPid() {
        return this.Pid;
    }

    /**
     * Set <p>进程ID</p>
     * @param Pid <p>进程ID</p>
     */
    public void setPid(String Pid) {
        this.Pid = Pid;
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
     * Get <p>父进程PID</p> 
     * @return Ppid <p>父进程PID</p>
     */
    public String getPpid() {
        return this.Ppid;
    }

    /**
     * Set <p>父进程PID</p>
     * @param Ppid <p>父进程PID</p>
     */
    public void setPpid(String Ppid) {
        this.Ppid = Ppid;
    }

    /**
     * Get <p>进程名称</p> 
     * @return ProcessName <p>进程名称</p>
     */
    public String getProcessName() {
        return this.ProcessName;
    }

    /**
     * Set <p>进程名称</p>
     * @param ProcessName <p>进程名称</p>
     */
    public void setProcessName(String ProcessName) {
        this.ProcessName = ProcessName;
    }

    /**
     * Get <p>进程路径</p> 
     * @return ProcessPath <p>进程路径</p>
     */
    public String getProcessPath() {
        return this.ProcessPath;
    }

    /**
     * Set <p>进程路径</p>
     * @param ProcessPath <p>进程路径</p>
     */
    public void setProcessPath(String ProcessPath) {
        this.ProcessPath = ProcessPath;
    }

    /**
     * Get <p>进程版本</p> 
     * @return ProcessVersion <p>进程版本</p>
     */
    public String getProcessVersion() {
        return this.ProcessVersion;
    }

    /**
     * Set <p>进程版本</p>
     * @param ProcessVersion <p>进程版本</p>
     */
    public void setProcessVersion(String ProcessVersion) {
        this.ProcessVersion = ProcessVersion;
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
     * Get <p>启动时间（Unix时间戳）</p> 
     * @return StartTime <p>启动时间（Unix时间戳）</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>启动时间（Unix时间戳）</p>
     * @param StartTime <p>启动时间（Unix时间戳）</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>TTY</p> 
     * @return Teletype <p>TTY</p>
     */
    public String getTeletype() {
        return this.Teletype;
    }

    /**
     * Set <p>TTY</p>
     * @param Teletype <p>TTY</p>
     */
    public void setTeletype(String Teletype) {
        this.Teletype = Teletype;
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

    public MachinePort() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachinePort(MachinePort source) {
        if (source.BindIp != null) {
            this.BindIp = new String(source.BindIp);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Md5 != null) {
            this.Md5 = new String(source.Md5);
        }
        if (source.Param != null) {
            this.Param = new String(source.Param);
        }
        if (source.ParentProcessName != null) {
            this.ParentProcessName = new String(source.ParentProcessName);
        }
        if (source.Pid != null) {
            this.Pid = new String(source.Pid);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.Ppid != null) {
            this.Ppid = new String(source.Ppid);
        }
        if (source.ProcessName != null) {
            this.ProcessName = new String(source.ProcessName);
        }
        if (source.ProcessPath != null) {
            this.ProcessPath = new String(source.ProcessPath);
        }
        if (source.ProcessVersion != null) {
            this.ProcessVersion = new String(source.ProcessVersion);
        }
        if (source.Proto != null) {
            this.Proto = new String(source.Proto);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.Teletype != null) {
            this.Teletype = new String(source.Teletype);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindIp", this.BindIp);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Md5", this.Md5);
        this.setParamSimple(map, prefix + "Param", this.Param);
        this.setParamSimple(map, prefix + "ParentProcessName", this.ParentProcessName);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Ppid", this.Ppid);
        this.setParamSimple(map, prefix + "ProcessName", this.ProcessName);
        this.setParamSimple(map, prefix + "ProcessPath", this.ProcessPath);
        this.setParamSimple(map, prefix + "ProcessVersion", this.ProcessVersion);
        this.setParamSimple(map, prefix + "Proto", this.Proto);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Teletype", this.Teletype);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);

    }
}

