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

public class MySqlProcessItem extends AbstractModel {

    /**
    * <p>线程ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ID")
    @Expose
    private String ID;

    /**
    * <p>线程的操作账号名。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>线程的操作主机地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>线程的操作数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DB")
    @Expose
    private String DB;

    /**
    * <p>线程的操作状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>线程的执行类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>线程的操作时长，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Time")
    @Expose
    private String Time;

    /**
    * <p>线程的操作语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Info")
    @Expose
    private String Info;

    /**
    * <p>SQL 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlType")
    @Expose
    private String SqlType;

    /**
    * <p>节点ID（仅 TDStore 产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeId")
    @Expose
    private String NodeId;

    /**
     * Get <p>线程ID。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ID <p>线程ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Set <p>线程ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ID <p>线程ID。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setID(String ID) {
        this.ID = ID;
    }

    /**
     * Get <p>线程的操作账号名。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return User <p>线程的操作账号名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>线程的操作账号名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param User <p>线程的操作账号名。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>线程的操作主机地址。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Host <p>线程的操作主机地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>线程的操作主机地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Host <p>线程的操作主机地址。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>线程的操作数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DB <p>线程的操作数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDB() {
        return this.DB;
    }

    /**
     * Set <p>线程的操作数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DB <p>线程的操作数据库。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDB(String DB) {
        this.DB = DB;
    }

    /**
     * Get <p>线程的操作状态。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return State <p>线程的操作状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set <p>线程的操作状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param State <p>线程的操作状态。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * Get <p>线程的执行类型。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Command <p>线程的执行类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>线程的执行类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Command <p>线程的执行类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>线程的操作时长，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Time <p>线程的操作时长，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTime() {
        return this.Time;
    }

    /**
     * Set <p>线程的操作时长，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Time <p>线程的操作时长，单位秒。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTime(String Time) {
        this.Time = Time;
    }

    /**
     * Get <p>线程的操作语句。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Info <p>线程的操作语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInfo() {
        return this.Info;
    }

    /**
     * Set <p>线程的操作语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Info <p>线程的操作语句。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInfo(String Info) {
        this.Info = Info;
    }

    /**
     * Get <p>SQL 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlType <p>SQL 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlType() {
        return this.SqlType;
    }

    /**
     * Set <p>SQL 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlType <p>SQL 类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlType(String SqlType) {
        this.SqlType = SqlType;
    }

    /**
     * Get <p>节点ID（仅 TDStore 产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeId <p>节点ID（仅 TDStore 产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNodeId() {
        return this.NodeId;
    }

    /**
     * Set <p>节点ID（仅 TDStore 产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeId <p>节点ID（仅 TDStore 产品返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeId(String NodeId) {
        this.NodeId = NodeId;
    }

    public MySqlProcessItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MySqlProcessItem(MySqlProcessItem source) {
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
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.Time != null) {
            this.Time = new String(source.Time);
        }
        if (source.Info != null) {
            this.Info = new String(source.Info);
        }
        if (source.SqlType != null) {
            this.SqlType = new String(source.SqlType);
        }
        if (source.NodeId != null) {
            this.NodeId = new String(source.NodeId);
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
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "Time", this.Time);
        this.setParamSimple(map, prefix + "Info", this.Info);
        this.setParamSimple(map, prefix + "SqlType", this.SqlType);
        this.setParamSimple(map, prefix + "NodeId", this.NodeId);

    }
}

