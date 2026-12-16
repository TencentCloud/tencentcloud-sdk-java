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

public class SqlServerProcessItem extends AbstractModel {

    /**
    * <p>会话ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>登录用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>客户端主机名或 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>所在数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DB")
    @Expose
    private String DB;

    /**
    * <p>命令类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>会话状态，如 running / sleeping / suspended。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>运行时间，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeSec")
    @Expose
    private String TimeSec;

    /**
    * <p>当前执行的 SQL 文本。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Info")
    @Expose
    private String Info;

    /**
     * Get <p>会话ID。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ID <p>会话ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>会话ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ID <p>会话ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>登录用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return User <p>登录用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>登录用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param User <p>登录用户名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>客户端主机名或 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Host <p>客户端主机名或 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>客户端主机名或 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Host <p>客户端主机名或 IP。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>所在数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DB <p>所在数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDB() {
        return this.DB;
    }

    /**
     * Set <p>所在数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DB <p>所在数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDB(String DB) {
        this.DB = DB;
    }

    /**
     * Get <p>命令类型。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Command <p>命令类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>命令类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Command <p>命令类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>会话状态，如 running / sleeping / suspended。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return State <p>会话状态，如 running / sleeping / suspended。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>会话状态，如 running / sleeping / suspended。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param State <p>会话状态，如 running / sleeping / suspended。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setState(String State) {
        this.State = State;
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

    /**
     * Get <p>当前执行的 SQL 文本。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Info <p>当前执行的 SQL 文本。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInfo() {
        return this.Info;
    }

    /**
     * Set <p>当前执行的 SQL 文本。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Info <p>当前执行的 SQL 文本。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInfo(String Info) {
        this.Info = Info;
    }

    public SqlServerProcessItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SqlServerProcessItem(SqlServerProcessItem source) {
        if (source.ID != null) {
            this.ID = new String(source.ID);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.DB != null) {
            this.DB = new String(source.DB);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.TimeSec != null) {
            this.TimeSec = new String(source.TimeSec);
        }
        if (source.Info != null) {
            this.Info = new String(source.Info);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ID", this.ID);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "DB", this.DB);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "TimeSec", this.TimeSec);
        this.setParamSimple(map, prefix + "Info", this.Info);

    }
}

