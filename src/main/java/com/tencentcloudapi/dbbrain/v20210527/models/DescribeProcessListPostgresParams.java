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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeProcessListPostgresParams extends AbstractModel {

    /**
    * <p>会话状态过滤条件。</p>
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>进程ID过滤条件。</p>
    */
    @SerializedName("Pid")
    @Expose
    private Long Pid;

    /**
    * <p>主机地址过滤条件。</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>数据库名过滤条件。</p>
    */
    @SerializedName("DbName")
    @Expose
    private String DbName;

    /**
    * <p>用户名过滤条件。</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>SQL信息过滤条件。</p>
    */
    @SerializedName("Info")
    @Expose
    private String Info;

    /**
    * <p>应用名过滤条件。</p>
    */
    @SerializedName("AppName")
    @Expose
    private String AppName;

    /**
    * <p>语句开始时间过滤条件。</p>
    */
    @SerializedName("StatementStart")
    @Expose
    private String StatementStart;

    /**
     * Get <p>会话状态过滤条件。</p> 
     * @return State <p>会话状态过滤条件。</p>
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>会话状态过滤条件。</p>
     * @param State <p>会话状态过滤条件。</p>
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * Get <p>进程ID过滤条件。</p> 
     * @return Pid <p>进程ID过滤条件。</p>
     */
    public Long getPid() {
        return this.Pid;
    }

    /**
     * Set <p>进程ID过滤条件。</p>
     * @param Pid <p>进程ID过滤条件。</p>
     */
    public void setPid(Long Pid) {
        this.Pid = Pid;
    }

    /**
     * Get <p>主机地址过滤条件。</p> 
     * @return Host <p>主机地址过滤条件。</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>主机地址过滤条件。</p>
     * @param Host <p>主机地址过滤条件。</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>数据库名过滤条件。</p> 
     * @return DbName <p>数据库名过滤条件。</p>
     */
    public String getDbName() {
        return this.DbName;
    }

    /**
     * Set <p>数据库名过滤条件。</p>
     * @param DbName <p>数据库名过滤条件。</p>
     */
    public void setDbName(String DbName) {
        this.DbName = DbName;
    }

    /**
     * Get <p>用户名过滤条件。</p> 
     * @return UserName <p>用户名过滤条件。</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>用户名过滤条件。</p>
     * @param UserName <p>用户名过滤条件。</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>SQL信息过滤条件。</p> 
     * @return Info <p>SQL信息过滤条件。</p>
     */
    public String getInfo() {
        return this.Info;
    }

    /**
     * Set <p>SQL信息过滤条件。</p>
     * @param Info <p>SQL信息过滤条件。</p>
     */
    public void setInfo(String Info) {
        this.Info = Info;
    }

    /**
     * Get <p>应用名过滤条件。</p> 
     * @return AppName <p>应用名过滤条件。</p>
     */
    public String getAppName() {
        return this.AppName;
    }

    /**
     * Set <p>应用名过滤条件。</p>
     * @param AppName <p>应用名过滤条件。</p>
     */
    public void setAppName(String AppName) {
        this.AppName = AppName;
    }

    /**
     * Get <p>语句开始时间过滤条件。</p> 
     * @return StatementStart <p>语句开始时间过滤条件。</p>
     */
    public String getStatementStart() {
        return this.StatementStart;
    }

    /**
     * Set <p>语句开始时间过滤条件。</p>
     * @param StatementStart <p>语句开始时间过滤条件。</p>
     */
    public void setStatementStart(String StatementStart) {
        this.StatementStart = StatementStart;
    }

    public DescribeProcessListPostgresParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListPostgresParams(DescribeProcessListPostgresParams source) {
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.Pid != null) {
            this.Pid = new Long(source.Pid);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.DbName != null) {
            this.DbName = new String(source.DbName);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.Info != null) {
            this.Info = new String(source.Info);
        }
        if (source.AppName != null) {
            this.AppName = new String(source.AppName);
        }
        if (source.StatementStart != null) {
            this.StatementStart = new String(source.StatementStart);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "DbName", this.DbName);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "Info", this.Info);
        this.setParamSimple(map, prefix + "AppName", this.AppName);
        this.setParamSimple(map, prefix + "StatementStart", this.StatementStart);

    }
}

