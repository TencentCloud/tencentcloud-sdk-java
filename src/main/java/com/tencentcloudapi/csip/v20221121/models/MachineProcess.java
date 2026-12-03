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

public class MachineProcess extends AbstractModel {

    /**
    * <p>进程说明</p>
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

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
    * <p>数字签名，取值：0-无，1-有</p>
    */
    @SerializedName("HasSign")
    @Expose
    private Long HasSign;

    /**
    * <p>是否包安装，取值：0-否，1-是</p>
    */
    @SerializedName("InstallByPackage")
    @Expose
    private Long InstallByPackage;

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
    * <p>名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>软件包名</p>
    */
    @SerializedName("PackageName")
    @Expose
    private String PackageName;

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
    * <p>路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>进程ID</p>
    */
    @SerializedName("Pid")
    @Expose
    private String Pid;

    /**
    * <p>父进程PID</p>
    */
    @SerializedName("Ppid")
    @Expose
    private String Ppid;

    /**
    * <p>启动时间（Unix时间戳）</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>TTY</p>
    */
    @SerializedName("Tty")
    @Expose
    private String Tty;

    /**
    * <p>进程状态</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>数据更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>用户</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
     * Get <p>进程说明</p> 
     * @return Desc <p>进程说明</p>
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set <p>进程说明</p>
     * @param Desc <p>进程说明</p>
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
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
     * Get <p>数字签名，取值：0-无，1-有</p> 
     * @return HasSign <p>数字签名，取值：0-无，1-有</p>
     */
    public Long getHasSign() {
        return this.HasSign;
    }

    /**
     * Set <p>数字签名，取值：0-无，1-有</p>
     * @param HasSign <p>数字签名，取值：0-无，1-有</p>
     */
    public void setHasSign(Long HasSign) {
        this.HasSign = HasSign;
    }

    /**
     * Get <p>是否包安装，取值：0-否，1-是</p> 
     * @return InstallByPackage <p>是否包安装，取值：0-否，1-是</p>
     */
    public Long getInstallByPackage() {
        return this.InstallByPackage;
    }

    /**
     * Set <p>是否包安装，取值：0-否，1-是</p>
     * @param InstallByPackage <p>是否包安装，取值：0-否，1-是</p>
     */
    public void setInstallByPackage(Long InstallByPackage) {
        this.InstallByPackage = InstallByPackage;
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
     * Get <p>软件包名</p> 
     * @return PackageName <p>软件包名</p>
     */
    public String getPackageName() {
        return this.PackageName;
    }

    /**
     * Set <p>软件包名</p>
     * @param PackageName <p>软件包名</p>
     */
    public void setPackageName(String PackageName) {
        this.PackageName = PackageName;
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
     * Get <p>路径</p> 
     * @return Path <p>路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>路径</p>
     * @param Path <p>路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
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
     * @return Tty <p>TTY</p>
     */
    public String getTty() {
        return this.Tty;
    }

    /**
     * Set <p>TTY</p>
     * @param Tty <p>TTY</p>
     */
    public void setTty(String Tty) {
        this.Tty = Tty;
    }

    /**
     * Get <p>进程状态</p> 
     * @return Type <p>进程状态</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>进程状态</p>
     * @param Type <p>进程状态</p>
     */
    public void setType(String Type) {
        this.Type = Type;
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
     * Get <p>用户</p> 
     * @return User <p>用户</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>用户</p>
     * @param User <p>用户</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>版本</p> 
     * @return Version <p>版本</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>版本</p>
     * @param Version <p>版本</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    public MachineProcess() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineProcess(MachineProcess source) {
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.HasSign != null) {
            this.HasSign = new Long(source.HasSign);
        }
        if (source.InstallByPackage != null) {
            this.InstallByPackage = new Long(source.InstallByPackage);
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
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PackageName != null) {
            this.PackageName = new String(source.PackageName);
        }
        if (source.Param != null) {
            this.Param = new String(source.Param);
        }
        if (source.ParentProcessName != null) {
            this.ParentProcessName = new String(source.ParentProcessName);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Pid != null) {
            this.Pid = new String(source.Pid);
        }
        if (source.Ppid != null) {
            this.Ppid = new String(source.Ppid);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.Tty != null) {
            this.Tty = new String(source.Tty);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "HasSign", this.HasSign);
        this.setParamSimple(map, prefix + "InstallByPackage", this.InstallByPackage);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Md5", this.Md5);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PackageName", this.PackageName);
        this.setParamSimple(map, prefix + "Param", this.Param);
        this.setParamSimple(map, prefix + "ParentProcessName", this.ParentProcessName);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "Ppid", this.Ppid);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Tty", this.Tty);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

