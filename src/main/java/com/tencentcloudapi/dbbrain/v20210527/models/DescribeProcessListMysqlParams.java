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

public class DescribeProcessListMysqlParams extends AbstractModel {

    /**
    * <p>用户名过滤条件。</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>主机地址过滤条件。</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>数据库名过滤条件。</p>
    */
    @SerializedName("Db")
    @Expose
    private String Db;

    /**
    * <p>命令过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>执行时间阈值（秒）过滤条件。</p>
    */
    @SerializedName("Time")
    @Expose
    private Long Time;

    /**
    * <p>会话ID过滤条件。</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>会话状态过滤条件。</p>
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * <p>SQL信息过滤条件。</p>
    */
    @SerializedName("Info")
    @Expose
    private String Info;

    /**
    * <p>会话统计维度，目前仅支持 SqlTag。示例：[{&quot;Dimension&quot;:&quot;SqlTag&quot;,&quot;Data&quot;:[&quot;p=position&quot;,&quot;c=idCard&quot;]}]。</p>
    */
    @SerializedName("StatDimensions")
    @Expose
    private StatDimension [] StatDimensions;

    /**
     * Get <p>用户名过滤条件。</p> 
     * @return User <p>用户名过滤条件。</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>用户名过滤条件。</p>
     * @param User <p>用户名过滤条件。</p>
     */
    public void setUser(String User) {
        this.User = User;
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
     * @return Db <p>数据库名过滤条件。</p>
     */
    public String getDb() {
        return this.Db;
    }

    /**
     * Set <p>数据库名过滤条件。</p>
     * @param Db <p>数据库名过滤条件。</p>
     */
    public void setDb(String Db) {
        this.Db = Db;
    }

    /**
     * Get <p>命令过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p> 
     * @return Command <p>命令过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>命令过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     * @param Command <p>命令过滤条件，支持 &quot;Not Sleep&quot; 表示非睡眠连接。</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>执行时间阈值（秒）过滤条件。</p> 
     * @return Time <p>执行时间阈值（秒）过滤条件。</p>
     */
    public Long getTime() {
        return this.Time;
    }

    /**
     * Set <p>执行时间阈值（秒）过滤条件。</p>
     * @param Time <p>执行时间阈值（秒）过滤条件。</p>
     */
    public void setTime(Long Time) {
        this.Time = Time;
    }

    /**
     * Get <p>会话ID过滤条件。</p> 
     * @return Id <p>会话ID过滤条件。</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>会话ID过滤条件。</p>
     * @param Id <p>会话ID过滤条件。</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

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
     * Get <p>会话统计维度，目前仅支持 SqlTag。示例：[{&quot;Dimension&quot;:&quot;SqlTag&quot;,&quot;Data&quot;:[&quot;p=position&quot;,&quot;c=idCard&quot;]}]。</p> 
     * @return StatDimensions <p>会话统计维度，目前仅支持 SqlTag。示例：[{&quot;Dimension&quot;:&quot;SqlTag&quot;,&quot;Data&quot;:[&quot;p=position&quot;,&quot;c=idCard&quot;]}]。</p>
     */
    public StatDimension [] getStatDimensions() {
        return this.StatDimensions;
    }

    /**
     * Set <p>会话统计维度，目前仅支持 SqlTag。示例：[{&quot;Dimension&quot;:&quot;SqlTag&quot;,&quot;Data&quot;:[&quot;p=position&quot;,&quot;c=idCard&quot;]}]。</p>
     * @param StatDimensions <p>会话统计维度，目前仅支持 SqlTag。示例：[{&quot;Dimension&quot;:&quot;SqlTag&quot;,&quot;Data&quot;:[&quot;p=position&quot;,&quot;c=idCard&quot;]}]。</p>
     */
    public void setStatDimensions(StatDimension [] StatDimensions) {
        this.StatDimensions = StatDimensions;
    }

    public DescribeProcessListMysqlParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListMysqlParams(DescribeProcessListMysqlParams source) {
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Db != null) {
            this.Db = new String(source.Db);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.Time != null) {
            this.Time = new Long(source.Time);
        }
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.Info != null) {
            this.Info = new String(source.Info);
        }
        if (source.StatDimensions != null) {
            this.StatDimensions = new StatDimension[source.StatDimensions.length];
            for (int i = 0; i < source.StatDimensions.length; i++) {
                this.StatDimensions[i] = new StatDimension(source.StatDimensions[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Db", this.Db);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "Time", this.Time);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "Info", this.Info);
        this.setParamArrayObj(map, prefix + "StatDimensions.", this.StatDimensions);

    }
}

