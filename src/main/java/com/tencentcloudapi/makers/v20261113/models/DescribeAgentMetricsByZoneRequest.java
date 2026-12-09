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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAgentMetricsByZoneRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>开始时间，Unix 秒（与 EndTime 配合；不传时按 TimeRange 生效）</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>结束时间，Unix 秒</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>快捷时间范围：15min、30min、1hour、6hour、24hour、3day、7day、14day、30day，默认 24hour</p>
    */
    @SerializedName("TimeRange")
    @Expose
    private String TimeRange;

    /**
    * <p>环境过滤：all、production、preview，默认 all</p>
    */
    @SerializedName("Environment")
    @Expose
    private String Environment;

    /**
    * <p>页号（从 0 起，跳过条数 = Offset × Limit），仅作用于 Projects 明细</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>每页项目数上限（1~100，默认 10），仅作用于 Projects 明细</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
     * Get <p>Makers 站点 ID</p> 
     * @return ZoneId <p>Makers 站点 ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers 站点 ID</p>
     * @param ZoneId <p>Makers 站点 ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>开始时间，Unix 秒（与 EndTime 配合；不传时按 TimeRange 生效）</p> 
     * @return StartTime <p>开始时间，Unix 秒（与 EndTime 配合；不传时按 TimeRange 生效）</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间，Unix 秒（与 EndTime 配合；不传时按 TimeRange 生效）</p>
     * @param StartTime <p>开始时间，Unix 秒（与 EndTime 配合；不传时按 TimeRange 生效）</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间，Unix 秒</p> 
     * @return EndTime <p>结束时间，Unix 秒</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间，Unix 秒</p>
     * @param EndTime <p>结束时间，Unix 秒</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>快捷时间范围：15min、30min、1hour、6hour、24hour、3day、7day、14day、30day，默认 24hour</p> 
     * @return TimeRange <p>快捷时间范围：15min、30min、1hour、6hour、24hour、3day、7day、14day、30day，默认 24hour</p>
     */
    public String getTimeRange() {
        return this.TimeRange;
    }

    /**
     * Set <p>快捷时间范围：15min、30min、1hour、6hour、24hour、3day、7day、14day、30day，默认 24hour</p>
     * @param TimeRange <p>快捷时间范围：15min、30min、1hour、6hour、24hour、3day、7day、14day、30day，默认 24hour</p>
     */
    public void setTimeRange(String TimeRange) {
        this.TimeRange = TimeRange;
    }

    /**
     * Get <p>环境过滤：all、production、preview，默认 all</p> 
     * @return Environment <p>环境过滤：all、production、preview，默认 all</p>
     */
    public String getEnvironment() {
        return this.Environment;
    }

    /**
     * Set <p>环境过滤：all、production、preview，默认 all</p>
     * @param Environment <p>环境过滤：all、production、preview，默认 all</p>
     */
    public void setEnvironment(String Environment) {
        this.Environment = Environment;
    }

    /**
     * Get <p>页号（从 0 起，跳过条数 = Offset × Limit），仅作用于 Projects 明细</p> 
     * @return Offset <p>页号（从 0 起，跳过条数 = Offset × Limit），仅作用于 Projects 明细</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>页号（从 0 起，跳过条数 = Offset × Limit），仅作用于 Projects 明细</p>
     * @param Offset <p>页号（从 0 起，跳过条数 = Offset × Limit），仅作用于 Projects 明细</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>每页项目数上限（1~100，默认 10），仅作用于 Projects 明细</p> 
     * @return Limit <p>每页项目数上限（1~100，默认 10），仅作用于 Projects 明细</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>每页项目数上限（1~100，默认 10），仅作用于 Projects 明细</p>
     * @param Limit <p>每页项目数上限（1~100，默认 10），仅作用于 Projects 明细</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    public DescribeAgentMetricsByZoneRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAgentMetricsByZoneRequest(DescribeAgentMetricsByZoneRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.TimeRange != null) {
            this.TimeRange = new String(source.TimeRange);
        }
        if (source.Environment != null) {
            this.Environment = new String(source.Environment);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "TimeRange", this.TimeRange);
        this.setParamSimple(map, prefix + "Environment", this.Environment);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "Limit", this.Limit);

    }
}

