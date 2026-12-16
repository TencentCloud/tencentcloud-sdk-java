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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogStore extends AbstractModel {

    /**
    * <p>日志库所属站点 ID 。</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>日志库 ID 。</p>
    */
    @SerializedName("LogStoreId")
    @Expose
    private String LogStoreId;

    /**
    * <p>日志类型。取值有：</p><ul><li>l7-access-logs ：七层访问日志；</li><li>web-attack ：托管规则日志。</li></ul><p></p>
    */
    @SerializedName("LogType")
    @Expose
    private String LogType;

    /**
    * <p>数据区域。取值有：</p><ul><li>mainland ：中国大陆；</li><li>overseas ：全球（不含中国大陆）。</li></ul><p></p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>日志库当前存储量，单位：<code>Byte</code> 。</p>
    */
    @SerializedName("UsedStorageSize")
    @Expose
    private Long UsedStorageSize;

    /**
    * <p>日志库内日志留存时长，单位：天。取值有：</p><ul><li>31；</li><li>183；</li><li>365。</li></ul><p></p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
    * <p>日志库内日志来源明细列表。</p>
    */
    @SerializedName("DataSources")
    @Expose
    private LogStoreDataSource [] DataSources;

    /**
    * <p>创建时间。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>更新时间。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>日志库所属站点 ID 。</p> 
     * @return ZoneId <p>日志库所属站点 ID 。</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>日志库所属站点 ID 。</p>
     * @param ZoneId <p>日志库所属站点 ID 。</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>日志库 ID 。</p> 
     * @return LogStoreId <p>日志库 ID 。</p>
     */
    public String getLogStoreId() {
        return this.LogStoreId;
    }

    /**
     * Set <p>日志库 ID 。</p>
     * @param LogStoreId <p>日志库 ID 。</p>
     */
    public void setLogStoreId(String LogStoreId) {
        this.LogStoreId = LogStoreId;
    }

    /**
     * Get <p>日志类型。取值有：</p><ul><li>l7-access-logs ：七层访问日志；</li><li>web-attack ：托管规则日志。</li></ul><p></p> 
     * @return LogType <p>日志类型。取值有：</p><ul><li>l7-access-logs ：七层访问日志；</li><li>web-attack ：托管规则日志。</li></ul><p></p>
     */
    public String getLogType() {
        return this.LogType;
    }

    /**
     * Set <p>日志类型。取值有：</p><ul><li>l7-access-logs ：七层访问日志；</li><li>web-attack ：托管规则日志。</li></ul><p></p>
     * @param LogType <p>日志类型。取值有：</p><ul><li>l7-access-logs ：七层访问日志；</li><li>web-attack ：托管规则日志。</li></ul><p></p>
     */
    public void setLogType(String LogType) {
        this.LogType = LogType;
    }

    /**
     * Get <p>数据区域。取值有：</p><ul><li>mainland ：中国大陆；</li><li>overseas ：全球（不含中国大陆）。</li></ul><p></p> 
     * @return Area <p>数据区域。取值有：</p><ul><li>mainland ：中国大陆；</li><li>overseas ：全球（不含中国大陆）。</li></ul><p></p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>数据区域。取值有：</p><ul><li>mainland ：中国大陆；</li><li>overseas ：全球（不含中国大陆）。</li></ul><p></p>
     * @param Area <p>数据区域。取值有：</p><ul><li>mainland ：中国大陆；</li><li>overseas ：全球（不含中国大陆）。</li></ul><p></p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>日志库当前存储量，单位：<code>Byte</code> 。</p> 
     * @return UsedStorageSize <p>日志库当前存储量，单位：<code>Byte</code> 。</p>
     */
    public Long getUsedStorageSize() {
        return this.UsedStorageSize;
    }

    /**
     * Set <p>日志库当前存储量，单位：<code>Byte</code> 。</p>
     * @param UsedStorageSize <p>日志库当前存储量，单位：<code>Byte</code> 。</p>
     */
    public void setUsedStorageSize(Long UsedStorageSize) {
        this.UsedStorageSize = UsedStorageSize;
    }

    /**
     * Get <p>日志库内日志留存时长，单位：天。取值有：</p><ul><li>31；</li><li>183；</li><li>365。</li></ul><p></p> 
     * @return RetentionDays <p>日志库内日志留存时长，单位：天。取值有：</p><ul><li>31；</li><li>183；</li><li>365。</li></ul><p></p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>日志库内日志留存时长，单位：天。取值有：</p><ul><li>31；</li><li>183；</li><li>365。</li></ul><p></p>
     * @param RetentionDays <p>日志库内日志留存时长，单位：天。取值有：</p><ul><li>31；</li><li>183；</li><li>365。</li></ul><p></p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    /**
     * Get <p>日志库内日志来源明细列表。</p> 
     * @return DataSources <p>日志库内日志来源明细列表。</p>
     */
    public LogStoreDataSource [] getDataSources() {
        return this.DataSources;
    }

    /**
     * Set <p>日志库内日志来源明细列表。</p>
     * @param DataSources <p>日志库内日志来源明细列表。</p>
     */
    public void setDataSources(LogStoreDataSource [] DataSources) {
        this.DataSources = DataSources;
    }

    /**
     * Get <p>创建时间。</p> 
     * @return CreateTime <p>创建时间。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间。</p>
     * @param CreateTime <p>创建时间。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>更新时间。</p> 
     * @return UpdateTime <p>更新时间。</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间。</p>
     * @param UpdateTime <p>更新时间。</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public LogStore() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogStore(LogStore source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.LogStoreId != null) {
            this.LogStoreId = new String(source.LogStoreId);
        }
        if (source.LogType != null) {
            this.LogType = new String(source.LogType);
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.UsedStorageSize != null) {
            this.UsedStorageSize = new Long(source.UsedStorageSize);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
        if (source.DataSources != null) {
            this.DataSources = new LogStoreDataSource[source.DataSources.length];
            for (int i = 0; i < source.DataSources.length; i++) {
                this.DataSources[i] = new LogStoreDataSource(source.DataSources[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "LogStoreId", this.LogStoreId);
        this.setParamSimple(map, prefix + "LogType", this.LogType);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "UsedStorageSize", this.UsedStorageSize);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);
        this.setParamArrayObj(map, prefix + "DataSources.", this.DataSources);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

