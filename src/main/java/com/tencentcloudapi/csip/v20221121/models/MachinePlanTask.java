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

public class MachinePlanTask extends AbstractModel {

    /**
    * <p>命令</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>配置路径</p>
    */
    @SerializedName("ConfigPath")
    @Expose
    private String ConfigPath;

    /**
    * <p>执行周期</p>
    */
    @SerializedName("Cycle")
    @Expose
    private String Cycle;

    /**
    * <p>首次采集时间（Unix时间戳）</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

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
    * <p>启用状态，取值：0-未启用，1-启用</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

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
     * Get <p>命令</p> 
     * @return Command <p>命令</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>命令</p>
     * @param Command <p>命令</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>配置路径</p> 
     * @return ConfigPath <p>配置路径</p>
     */
    public String getConfigPath() {
        return this.ConfigPath;
    }

    /**
     * Set <p>配置路径</p>
     * @param ConfigPath <p>配置路径</p>
     */
    public void setConfigPath(String ConfigPath) {
        this.ConfigPath = ConfigPath;
    }

    /**
     * Get <p>执行周期</p> 
     * @return Cycle <p>执行周期</p>
     */
    public String getCycle() {
        return this.Cycle;
    }

    /**
     * Set <p>执行周期</p>
     * @param Cycle <p>执行周期</p>
     */
    public void setCycle(String Cycle) {
        this.Cycle = Cycle;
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
     * Get <p>启用状态，取值：0-未启用，1-启用</p> 
     * @return Status <p>启用状态，取值：0-未启用，1-启用</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>启用状态，取值：0-未启用，1-启用</p>
     * @param Status <p>启用状态，取值：0-未启用，1-启用</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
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

    public MachinePlanTask() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachinePlanTask(MachinePlanTask source) {
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.ConfigPath != null) {
            this.ConfigPath = new String(source.ConfigPath);
        }
        if (source.Cycle != null) {
            this.Cycle = new String(source.Cycle);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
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
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "ConfigPath", this.ConfigPath);
        this.setParamSimple(map, prefix + "Cycle", this.Cycle);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);

    }
}

