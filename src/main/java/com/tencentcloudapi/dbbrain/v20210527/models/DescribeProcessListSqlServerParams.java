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

public class DescribeProcessListSqlServerParams extends AbstractModel {

    /**
    * <p>会话ID过滤条件。</p>
    */
    @SerializedName("SessionId")
    @Expose
    private Long SessionId;

    /**
    * <p>主机名过滤条件，模糊匹配。</p>
    */
    @SerializedName("HostName")
    @Expose
    private String HostName;

    /**
    * <p>登录名过滤条件。</p>
    */
    @SerializedName("LoginName")
    @Expose
    private String LoginName;

    /**
    * <p>数据库名过滤条件。</p>
    */
    @SerializedName("DbName")
    @Expose
    private String DbName;

    /**
    * <p>会话状态过滤条件，如 running / sleeping / suspended。</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>命令类型过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>SQL 文本模糊过滤条件。</p>
    */
    @SerializedName("SqlText")
    @Expose
    private String SqlText;

    /**
    * <p>执行时长阈值（秒）过滤条件，仅返回执行时长不小于该值的会话。</p>
    */
    @SerializedName("Time")
    @Expose
    private Long Time;

    /**
     * Get <p>会话ID过滤条件。</p> 
     * @return SessionId <p>会话ID过滤条件。</p>
     */
    public Long getSessionId() {
        return this.SessionId;
    }

    /**
     * Set <p>会话ID过滤条件。</p>
     * @param SessionId <p>会话ID过滤条件。</p>
     */
    public void setSessionId(Long SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get <p>主机名过滤条件，模糊匹配。</p> 
     * @return HostName <p>主机名过滤条件，模糊匹配。</p>
     */
    public String getHostName() {
        return this.HostName;
    }

    /**
     * Set <p>主机名过滤条件，模糊匹配。</p>
     * @param HostName <p>主机名过滤条件，模糊匹配。</p>
     */
    public void setHostName(String HostName) {
        this.HostName = HostName;
    }

    /**
     * Get <p>登录名过滤条件。</p> 
     * @return LoginName <p>登录名过滤条件。</p>
     */
    public String getLoginName() {
        return this.LoginName;
    }

    /**
     * Set <p>登录名过滤条件。</p>
     * @param LoginName <p>登录名过滤条件。</p>
     */
    public void setLoginName(String LoginName) {
        this.LoginName = LoginName;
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
     * Get <p>会话状态过滤条件，如 running / sleeping / suspended。</p> 
     * @return Status <p>会话状态过滤条件，如 running / sleeping / suspended。</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>会话状态过滤条件，如 running / sleeping / suspended。</p>
     * @param Status <p>会话状态过滤条件，如 running / sleeping / suspended。</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>命令类型过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p> 
     * @return Command <p>命令类型过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>命令类型过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     * @param Command <p>命令类型过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>SQL 文本模糊过滤条件。</p> 
     * @return SqlText <p>SQL 文本模糊过滤条件。</p>
     */
    public String getSqlText() {
        return this.SqlText;
    }

    /**
     * Set <p>SQL 文本模糊过滤条件。</p>
     * @param SqlText <p>SQL 文本模糊过滤条件。</p>
     */
    public void setSqlText(String SqlText) {
        this.SqlText = SqlText;
    }

    /**
     * Get <p>执行时长阈值（秒）过滤条件，仅返回执行时长不小于该值的会话。</p> 
     * @return Time <p>执行时长阈值（秒）过滤条件，仅返回执行时长不小于该值的会话。</p>
     */
    public Long getTime() {
        return this.Time;
    }

    /**
     * Set <p>执行时长阈值（秒）过滤条件，仅返回执行时长不小于该值的会话。</p>
     * @param Time <p>执行时长阈值（秒）过滤条件，仅返回执行时长不小于该值的会话。</p>
     */
    public void setTime(Long Time) {
        this.Time = Time;
    }

    public DescribeProcessListSqlServerParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListSqlServerParams(DescribeProcessListSqlServerParams source) {
        if (source.SessionId != null) {
            this.SessionId = new Long(source.SessionId);
        }
        if (source.HostName != null) {
            this.HostName = new String(source.HostName);
        }
        if (source.LoginName != null) {
            this.LoginName = new String(source.LoginName);
        }
        if (source.DbName != null) {
            this.DbName = new String(source.DbName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.SqlText != null) {
            this.SqlText = new String(source.SqlText);
        }
        if (source.Time != null) {
            this.Time = new Long(source.Time);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "HostName", this.HostName);
        this.setParamSimple(map, prefix + "LoginName", this.LoginName);
        this.setParamSimple(map, prefix + "DbName", this.DbName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "SqlText", this.SqlText);
        this.setParamSimple(map, prefix + "Time", this.Time);

    }
}

