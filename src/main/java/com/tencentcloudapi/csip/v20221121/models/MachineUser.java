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

public class MachineUser extends AbstractModel {

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>GID</p>
    */
    @SerializedName("Gid")
    @Expose
    private String Gid;

    /**
    * <p>Home目录</p>
    */
    @SerializedName("HomePath")
    @Expose
    private String HomePath;

    /**
    * <p>是否域账号</p>
    */
    @SerializedName("IsDomain")
    @Expose
    private Long IsDomain;

    /**
    * <p>是否新增</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>是否root</p>
    */
    @SerializedName("IsRoot")
    @Expose
    private Long IsRoot;

    /**
    * <p>是否允许SSH远程登录</p>
    */
    @SerializedName("IsSshLogin")
    @Expose
    private Long IsSshLogin;

    /**
    * <p>是否有sudo权限</p>
    */
    @SerializedName("IsSudo")
    @Expose
    private Long IsSudo;

    /**
    * <p>最近登录时间（Unix时间戳）</p>
    */
    @SerializedName("LastLoginTime")
    @Expose
    private Long LastLoginTime;

    /**
    * <p>登录方式</p>
    */
    @SerializedName("LoginType")
    @Expose
    private String LoginType;

    /**
    * <p>主机基本信息</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private MachineBaseInfo MachineInfo;

    /**
    * <p>名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>密码修改时间</p>
    */
    @SerializedName("PasswordChangeTime")
    @Expose
    private String PasswordChangeTime;

    /**
    * <p>密码到期时间</p>
    */
    @SerializedName("PasswordDueTime")
    @Expose
    private String PasswordDueTime;

    /**
    * <p>密码锁定时间（天）</p>
    */
    @SerializedName("PasswordLockDays")
    @Expose
    private Long PasswordLockDays;

    /**
    * <p>密码状态</p>
    */
    @SerializedName("PasswordStatus")
    @Expose
    private Long PasswordStatus;

    /**
    * <p>默认shell路径</p>
    */
    @SerializedName("Shell")
    @Expose
    private String Shell;

    /**
    * <p>shell登录性</p>
    */
    @SerializedName("ShellLoginStatus")
    @Expose
    private Long ShellLoginStatus;

    /**
    * <p>状态</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>UID</p>
    */
    @SerializedName("Uid")
    @Expose
    private String Uid;

    /**
    * <p>数据更新时间（Unix时间戳）</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>账号类型，取值：0-访客，1-标准，2-管理员</p>
    */
    @SerializedName("UserType")
    @Expose
    private Long UserType;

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
     * Get <p>GID</p> 
     * @return Gid <p>GID</p>
     */
    public String getGid() {
        return this.Gid;
    }

    /**
     * Set <p>GID</p>
     * @param Gid <p>GID</p>
     */
    public void setGid(String Gid) {
        this.Gid = Gid;
    }

    /**
     * Get <p>Home目录</p> 
     * @return HomePath <p>Home目录</p>
     */
    public String getHomePath() {
        return this.HomePath;
    }

    /**
     * Set <p>Home目录</p>
     * @param HomePath <p>Home目录</p>
     */
    public void setHomePath(String HomePath) {
        this.HomePath = HomePath;
    }

    /**
     * Get <p>是否域账号</p> 
     * @return IsDomain <p>是否域账号</p>
     */
    public Long getIsDomain() {
        return this.IsDomain;
    }

    /**
     * Set <p>是否域账号</p>
     * @param IsDomain <p>是否域账号</p>
     */
    public void setIsDomain(Long IsDomain) {
        this.IsDomain = IsDomain;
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
     * Get <p>是否root</p> 
     * @return IsRoot <p>是否root</p>
     */
    public Long getIsRoot() {
        return this.IsRoot;
    }

    /**
     * Set <p>是否root</p>
     * @param IsRoot <p>是否root</p>
     */
    public void setIsRoot(Long IsRoot) {
        this.IsRoot = IsRoot;
    }

    /**
     * Get <p>是否允许SSH远程登录</p> 
     * @return IsSshLogin <p>是否允许SSH远程登录</p>
     */
    public Long getIsSshLogin() {
        return this.IsSshLogin;
    }

    /**
     * Set <p>是否允许SSH远程登录</p>
     * @param IsSshLogin <p>是否允许SSH远程登录</p>
     */
    public void setIsSshLogin(Long IsSshLogin) {
        this.IsSshLogin = IsSshLogin;
    }

    /**
     * Get <p>是否有sudo权限</p> 
     * @return IsSudo <p>是否有sudo权限</p>
     */
    public Long getIsSudo() {
        return this.IsSudo;
    }

    /**
     * Set <p>是否有sudo权限</p>
     * @param IsSudo <p>是否有sudo权限</p>
     */
    public void setIsSudo(Long IsSudo) {
        this.IsSudo = IsSudo;
    }

    /**
     * Get <p>最近登录时间（Unix时间戳）</p> 
     * @return LastLoginTime <p>最近登录时间（Unix时间戳）</p>
     */
    public Long getLastLoginTime() {
        return this.LastLoginTime;
    }

    /**
     * Set <p>最近登录时间（Unix时间戳）</p>
     * @param LastLoginTime <p>最近登录时间（Unix时间戳）</p>
     */
    public void setLastLoginTime(Long LastLoginTime) {
        this.LastLoginTime = LastLoginTime;
    }

    /**
     * Get <p>登录方式</p> 
     * @return LoginType <p>登录方式</p>
     */
    public String getLoginType() {
        return this.LoginType;
    }

    /**
     * Set <p>登录方式</p>
     * @param LoginType <p>登录方式</p>
     */
    public void setLoginType(String LoginType) {
        this.LoginType = LoginType;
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
     * Get <p>密码修改时间</p> 
     * @return PasswordChangeTime <p>密码修改时间</p>
     */
    public String getPasswordChangeTime() {
        return this.PasswordChangeTime;
    }

    /**
     * Set <p>密码修改时间</p>
     * @param PasswordChangeTime <p>密码修改时间</p>
     */
    public void setPasswordChangeTime(String PasswordChangeTime) {
        this.PasswordChangeTime = PasswordChangeTime;
    }

    /**
     * Get <p>密码到期时间</p> 
     * @return PasswordDueTime <p>密码到期时间</p>
     */
    public String getPasswordDueTime() {
        return this.PasswordDueTime;
    }

    /**
     * Set <p>密码到期时间</p>
     * @param PasswordDueTime <p>密码到期时间</p>
     */
    public void setPasswordDueTime(String PasswordDueTime) {
        this.PasswordDueTime = PasswordDueTime;
    }

    /**
     * Get <p>密码锁定时间（天）</p> 
     * @return PasswordLockDays <p>密码锁定时间（天）</p>
     */
    public Long getPasswordLockDays() {
        return this.PasswordLockDays;
    }

    /**
     * Set <p>密码锁定时间（天）</p>
     * @param PasswordLockDays <p>密码锁定时间（天）</p>
     */
    public void setPasswordLockDays(Long PasswordLockDays) {
        this.PasswordLockDays = PasswordLockDays;
    }

    /**
     * Get <p>密码状态</p> 
     * @return PasswordStatus <p>密码状态</p>
     */
    public Long getPasswordStatus() {
        return this.PasswordStatus;
    }

    /**
     * Set <p>密码状态</p>
     * @param PasswordStatus <p>密码状态</p>
     */
    public void setPasswordStatus(Long PasswordStatus) {
        this.PasswordStatus = PasswordStatus;
    }

    /**
     * Get <p>默认shell路径</p> 
     * @return Shell <p>默认shell路径</p>
     */
    public String getShell() {
        return this.Shell;
    }

    /**
     * Set <p>默认shell路径</p>
     * @param Shell <p>默认shell路径</p>
     */
    public void setShell(String Shell) {
        this.Shell = Shell;
    }

    /**
     * Get <p>shell登录性</p> 
     * @return ShellLoginStatus <p>shell登录性</p>
     */
    public Long getShellLoginStatus() {
        return this.ShellLoginStatus;
    }

    /**
     * Set <p>shell登录性</p>
     * @param ShellLoginStatus <p>shell登录性</p>
     */
    public void setShellLoginStatus(Long ShellLoginStatus) {
        this.ShellLoginStatus = ShellLoginStatus;
    }

    /**
     * Get <p>状态</p> 
     * @return Status <p>状态</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态</p>
     * @param Status <p>状态</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>UID</p> 
     * @return Uid <p>UID</p>
     */
    public String getUid() {
        return this.Uid;
    }

    /**
     * Set <p>UID</p>
     * @param Uid <p>UID</p>
     */
    public void setUid(String Uid) {
        this.Uid = Uid;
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
     * Get <p>账号类型，取值：0-访客，1-标准，2-管理员</p> 
     * @return UserType <p>账号类型，取值：0-访客，1-标准，2-管理员</p>
     */
    public Long getUserType() {
        return this.UserType;
    }

    /**
     * Set <p>账号类型，取值：0-访客，1-标准，2-管理员</p>
     * @param UserType <p>账号类型，取值：0-访客，1-标准，2-管理员</p>
     */
    public void setUserType(Long UserType) {
        this.UserType = UserType;
    }

    public MachineUser() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineUser(MachineUser source) {
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Gid != null) {
            this.Gid = new String(source.Gid);
        }
        if (source.HomePath != null) {
            this.HomePath = new String(source.HomePath);
        }
        if (source.IsDomain != null) {
            this.IsDomain = new Long(source.IsDomain);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.IsRoot != null) {
            this.IsRoot = new Long(source.IsRoot);
        }
        if (source.IsSshLogin != null) {
            this.IsSshLogin = new Long(source.IsSshLogin);
        }
        if (source.IsSudo != null) {
            this.IsSudo = new Long(source.IsSudo);
        }
        if (source.LastLoginTime != null) {
            this.LastLoginTime = new Long(source.LastLoginTime);
        }
        if (source.LoginType != null) {
            this.LoginType = new String(source.LoginType);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PasswordChangeTime != null) {
            this.PasswordChangeTime = new String(source.PasswordChangeTime);
        }
        if (source.PasswordDueTime != null) {
            this.PasswordDueTime = new String(source.PasswordDueTime);
        }
        if (source.PasswordLockDays != null) {
            this.PasswordLockDays = new Long(source.PasswordLockDays);
        }
        if (source.PasswordStatus != null) {
            this.PasswordStatus = new Long(source.PasswordStatus);
        }
        if (source.Shell != null) {
            this.Shell = new String(source.Shell);
        }
        if (source.ShellLoginStatus != null) {
            this.ShellLoginStatus = new Long(source.ShellLoginStatus);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Uid != null) {
            this.Uid = new String(source.Uid);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.UserType != null) {
            this.UserType = new Long(source.UserType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Gid", this.Gid);
        this.setParamSimple(map, prefix + "HomePath", this.HomePath);
        this.setParamSimple(map, prefix + "IsDomain", this.IsDomain);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamSimple(map, prefix + "IsRoot", this.IsRoot);
        this.setParamSimple(map, prefix + "IsSshLogin", this.IsSshLogin);
        this.setParamSimple(map, prefix + "IsSudo", this.IsSudo);
        this.setParamSimple(map, prefix + "LastLoginTime", this.LastLoginTime);
        this.setParamSimple(map, prefix + "LoginType", this.LoginType);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PasswordChangeTime", this.PasswordChangeTime);
        this.setParamSimple(map, prefix + "PasswordDueTime", this.PasswordDueTime);
        this.setParamSimple(map, prefix + "PasswordLockDays", this.PasswordLockDays);
        this.setParamSimple(map, prefix + "PasswordStatus", this.PasswordStatus);
        this.setParamSimple(map, prefix + "Shell", this.Shell);
        this.setParamSimple(map, prefix + "ShellLoginStatus", this.ShellLoginStatus);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Uid", this.Uid);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "UserType", this.UserType);

    }
}

