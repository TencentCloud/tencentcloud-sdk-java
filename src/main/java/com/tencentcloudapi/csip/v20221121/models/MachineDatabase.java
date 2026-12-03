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

public class MachineDatabase extends AbstractModel {

    /**
    * <p>绑定IP</p>
    */
    @SerializedName("BindIp")
    @Expose
    private String BindIp;

    /**
    * <p>配置文件路径</p>
    */
    @SerializedName("ConfigPath")
    @Expose
    private String ConfigPath;

    /**
    * <p>数据路径</p>
    */
    @SerializedName("DataPath")
    @Expose
    private String DataPath;

    /**
    * <p>数据库ID</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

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
    * <p>日志文件路径</p>
    */
    @SerializedName("LogPath")
    @Expose
    private String LogPath;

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
    * <p>版本</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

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
     * Get <p>配置文件路径</p> 
     * @return ConfigPath <p>配置文件路径</p>
     */
    public String getConfigPath() {
        return this.ConfigPath;
    }

    /**
     * Set <p>配置文件路径</p>
     * @param ConfigPath <p>配置文件路径</p>
     */
    public void setConfigPath(String ConfigPath) {
        this.ConfigPath = ConfigPath;
    }

    /**
     * Get <p>数据路径</p> 
     * @return DataPath <p>数据路径</p>
     */
    public String getDataPath() {
        return this.DataPath;
    }

    /**
     * Set <p>数据路径</p>
     * @param DataPath <p>数据路径</p>
     */
    public void setDataPath(String DataPath) {
        this.DataPath = DataPath;
    }

    /**
     * Get <p>数据库ID</p> 
     * @return DatabaseId <p>数据库ID</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>数据库ID</p>
     * @param DatabaseId <p>数据库ID</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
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
     * Get <p>日志文件路径</p> 
     * @return LogPath <p>日志文件路径</p>
     */
    public String getLogPath() {
        return this.LogPath;
    }

    /**
     * Set <p>日志文件路径</p>
     * @param LogPath <p>日志文件路径</p>
     */
    public void setLogPath(String LogPath) {
        this.LogPath = LogPath;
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

    public MachineDatabase() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineDatabase(MachineDatabase source) {
        if (source.BindIp != null) {
            this.BindIp = new String(source.BindIp);
        }
        if (source.ConfigPath != null) {
            this.ConfigPath = new String(source.ConfigPath);
        }
        if (source.DataPath != null) {
            this.DataPath = new String(source.DataPath);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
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
        if (source.LogPath != null) {
            this.LogPath = new String(source.LogPath);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.Proto != null) {
            this.Proto = new String(source.Proto);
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
        this.setParamSimple(map, prefix + "BindIp", this.BindIp);
        this.setParamSimple(map, prefix + "ConfigPath", this.ConfigPath);
        this.setParamSimple(map, prefix + "DataPath", this.DataPath);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamSimple(map, prefix + "LogPath", this.LogPath);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Proto", this.Proto);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

