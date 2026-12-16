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

public class PostgresProcessItem extends AbstractModel {

    /**
    * <p>进程ID（后端进程 pid）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PID")
    @Expose
    private String PID;

    /**
    * <p>客户端 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>客户端端口。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClientPort")
    @Expose
    private String ClientPort;

    /**
    * <p>数据库名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DB")
    @Expose
    private String DB;

    /**
    * <p>用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>SQL 语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Info")
    @Expose
    private String Info;

    /**
    * <p>应用名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AppName")
    @Expose
    private String AppName;

    /**
    * <p>语句开始时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StatementStart")
    @Expose
    private String StatementStart;

    /**
    * <p>会话状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>SQL ID（模板 ID）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlId")
    @Expose
    private String SqlId;

    /**
    * <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeSec")
    @Expose
    private String TimeSec;

    /**
     * Get <p>进程ID（后端进程 pid）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PID <p>进程ID（后端进程 pid）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPID() {
        return this.PID;
    }

    /**
     * Set <p>进程ID（后端进程 pid）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PID <p>进程ID（后端进程 pid）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPID(String PID) {
        this.PID = PID;
    }

    /**
     * Get <p>客户端 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Host <p>客户端 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>客户端 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Host <p>客户端 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>客户端端口。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClientPort <p>客户端端口。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClientPort() {
        return this.ClientPort;
    }

    /**
     * Set <p>客户端端口。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClientPort <p>客户端端口。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClientPort(String ClientPort) {
        this.ClientPort = ClientPort;
    }

    /**
     * Get <p>数据库名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DB <p>数据库名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDB() {
        return this.DB;
    }

    /**
     * Set <p>数据库名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DB <p>数据库名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDB(String DB) {
        this.DB = DB;
    }

    /**
     * Get <p>用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return User <p>用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param User <p>用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>SQL 语句。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Info <p>SQL 语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInfo() {
        return this.Info;
    }

    /**
     * Set <p>SQL 语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Info <p>SQL 语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInfo(String Info) {
        this.Info = Info;
    }

    /**
     * Get <p>应用名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AppName <p>应用名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAppName() {
        return this.AppName;
    }

    /**
     * Set <p>应用名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AppName <p>应用名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAppName(String AppName) {
        this.AppName = AppName;
    }

    /**
     * Get <p>语句开始时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StatementStart <p>语句开始时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatementStart() {
        return this.StatementStart;
    }

    /**
     * Set <p>语句开始时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StatementStart <p>语句开始时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatementStart(String StatementStart) {
        this.StatementStart = StatementStart;
    }

    /**
     * Get <p>会话状态。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return State <p>会话状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>会话状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param State <p>会话状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * Get <p>SQL ID（模板 ID）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlId <p>SQL ID（模板 ID）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlId() {
        return this.SqlId;
    }

    /**
     * Set <p>SQL ID（模板 ID）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlId <p>SQL ID（模板 ID）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlId(String SqlId) {
        this.SqlId = SqlId;
    }

    /**
     * Get <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeSec <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTimeSec() {
        return this.TimeSec;
    }

    /**
     * Set <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeSec <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeSec(String TimeSec) {
        this.TimeSec = TimeSec;
    }

    public PostgresProcessItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PostgresProcessItem(PostgresProcessItem source) {
        if (source.PID != null) {
            this.PID = new String(source.PID);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.ClientPort != null) {
            this.ClientPort = new String(source.ClientPort);
        }
        if (source.DB != null) {
            this.DB = new String(source.DB);
        }
        if (source.User != null) {
            this.User = new String(source.User);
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
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.SqlId != null) {
            this.SqlId = new String(source.SqlId);
        }
        if (source.TimeSec != null) {
            this.TimeSec = new String(source.TimeSec);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PID", this.PID);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "ClientPort", this.ClientPort);
        this.setParamSimple(map, prefix + "DB", this.DB);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Info", this.Info);
        this.setParamSimple(map, prefix + "AppName", this.AppName);
        this.setParamSimple(map, prefix + "StatementStart", this.StatementStart);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "SqlId", this.SqlId);
        this.setParamSimple(map, prefix + "TimeSec", this.TimeSec);

    }
}

