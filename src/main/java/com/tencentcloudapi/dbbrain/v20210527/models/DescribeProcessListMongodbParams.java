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

public class DescribeProcessListMongodbParams extends AbstractModel {

    /**
    * <p>线程的ID，用于筛选线程列表。</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>线程的操作主机地址，用于筛选线程列表。</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>线程的操作数据库，用于筛选线程列表，如果是多个使用 &#39;,&#39; 分割。</p>
    */
    @SerializedName("Db")
    @Expose
    private String Db;

    /**
    * <p>命令过滤条件（本地扩展参数，非 v1 官方入参）。</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>线程的操作时长最小值，单位秒，用于筛选操作时长大于该值的线程列表。</p>
    */
    @SerializedName("Time")
    @Expose
    private Long Time;

    /**
    * <p>命令类型，如果是多个使用 &#39;,&#39; 分割。</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get <p>线程的ID，用于筛选线程列表。</p> 
     * @return Id <p>线程的ID，用于筛选线程列表。</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>线程的ID，用于筛选线程列表。</p>
     * @param Id <p>线程的ID，用于筛选线程列表。</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>线程的操作主机地址，用于筛选线程列表。</p> 
     * @return Host <p>线程的操作主机地址，用于筛选线程列表。</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>线程的操作主机地址，用于筛选线程列表。</p>
     * @param Host <p>线程的操作主机地址，用于筛选线程列表。</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>线程的操作数据库，用于筛选线程列表，如果是多个使用 &#39;,&#39; 分割。</p> 
     * @return Db <p>线程的操作数据库，用于筛选线程列表，如果是多个使用 &#39;,&#39; 分割。</p>
     */
    public String getDb() {
        return this.Db;
    }

    /**
     * Set <p>线程的操作数据库，用于筛选线程列表，如果是多个使用 &#39;,&#39; 分割。</p>
     * @param Db <p>线程的操作数据库，用于筛选线程列表，如果是多个使用 &#39;,&#39; 分割。</p>
     */
    public void setDb(String Db) {
        this.Db = Db;
    }

    /**
     * Get <p>命令过滤条件（本地扩展参数，非 v1 官方入参）。</p> 
     * @return Command <p>命令过滤条件（本地扩展参数，非 v1 官方入参）。</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>命令过滤条件（本地扩展参数，非 v1 官方入参）。</p>
     * @param Command <p>命令过滤条件（本地扩展参数，非 v1 官方入参）。</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>线程的操作时长最小值，单位秒，用于筛选操作时长大于该值的线程列表。</p> 
     * @return Time <p>线程的操作时长最小值，单位秒，用于筛选操作时长大于该值的线程列表。</p>
     */
    public Long getTime() {
        return this.Time;
    }

    /**
     * Set <p>线程的操作时长最小值，单位秒，用于筛选操作时长大于该值的线程列表。</p>
     * @param Time <p>线程的操作时长最小值，单位秒，用于筛选操作时长大于该值的线程列表。</p>
     */
    public void setTime(Long Time) {
        this.Time = Time;
    }

    /**
     * Get <p>命令类型，如果是多个使用 &#39;,&#39; 分割。</p> 
     * @return Type <p>命令类型，如果是多个使用 &#39;,&#39; 分割。</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>命令类型，如果是多个使用 &#39;,&#39; 分割。</p>
     * @param Type <p>命令类型，如果是多个使用 &#39;,&#39; 分割。</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public DescribeProcessListMongodbParams() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeProcessListMongodbParams(DescribeProcessListMongodbParams source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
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
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Db", this.Db);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "Time", this.Time);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

