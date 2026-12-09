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

public class DescribeTimingFunctionAnalysisDataRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>开始时间，ISO 8601 带时区</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>结束时间，ISO 8601 带时区</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>时间粒度：min、5min、hour、day</p>
    */
    @SerializedName("Interval")
    @Expose
    private String Interval;

    /**
    * <p>指标名列表：function_requestCount、function_cpuCostTime、function_wallClockTime 及 p50/p90/p99 分位指标</p>
    */
    @SerializedName("MetricNames")
    @Expose
    private String [] MetricNames;

    /**
    * <p>过滤条件列表</p>
    */
    @SerializedName("Filters")
    @Expose
    private AnalysisFilter [] Filters;

    /**
    * <p>统计地域：global、mainland、overseas</p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>项目 ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>部署环境 slug</p>
    */
    @SerializedName("Env")
    @Expose
    private String Env;

    /**
    * <p>指定域名列表</p>
    */
    @SerializedName("Hosts")
    @Expose
    private String [] Hosts;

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
     * Get <p>开始时间，ISO 8601 带时区</p> 
     * @return StartTime <p>开始时间，ISO 8601 带时区</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间，ISO 8601 带时区</p>
     * @param StartTime <p>开始时间，ISO 8601 带时区</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间，ISO 8601 带时区</p> 
     * @return EndTime <p>结束时间，ISO 8601 带时区</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间，ISO 8601 带时区</p>
     * @param EndTime <p>结束时间，ISO 8601 带时区</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>时间粒度：min、5min、hour、day</p> 
     * @return Interval <p>时间粒度：min、5min、hour、day</p>
     */
    public String getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>时间粒度：min、5min、hour、day</p>
     * @param Interval <p>时间粒度：min、5min、hour、day</p>
     */
    public void setInterval(String Interval) {
        this.Interval = Interval;
    }

    /**
     * Get <p>指标名列表：function_requestCount、function_cpuCostTime、function_wallClockTime 及 p50/p90/p99 分位指标</p> 
     * @return MetricNames <p>指标名列表：function_requestCount、function_cpuCostTime、function_wallClockTime 及 p50/p90/p99 分位指标</p>
     */
    public String [] getMetricNames() {
        return this.MetricNames;
    }

    /**
     * Set <p>指标名列表：function_requestCount、function_cpuCostTime、function_wallClockTime 及 p50/p90/p99 分位指标</p>
     * @param MetricNames <p>指标名列表：function_requestCount、function_cpuCostTime、function_wallClockTime 及 p50/p90/p99 分位指标</p>
     */
    public void setMetricNames(String [] MetricNames) {
        this.MetricNames = MetricNames;
    }

    /**
     * Get <p>过滤条件列表</p> 
     * @return Filters <p>过滤条件列表</p>
     */
    public AnalysisFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>过滤条件列表</p>
     * @param Filters <p>过滤条件列表</p>
     */
    public void setFilters(AnalysisFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>统计地域：global、mainland、overseas</p> 
     * @return Area <p>统计地域：global、mainland、overseas</p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>统计地域：global、mainland、overseas</p>
     * @param Area <p>统计地域：global、mainland、overseas</p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>项目 ID</p> 
     * @return ProjectId <p>项目 ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID</p>
     * @param ProjectId <p>项目 ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>部署环境 slug</p> 
     * @return Env <p>部署环境 slug</p>
     */
    public String getEnv() {
        return this.Env;
    }

    /**
     * Set <p>部署环境 slug</p>
     * @param Env <p>部署环境 slug</p>
     */
    public void setEnv(String Env) {
        this.Env = Env;
    }

    /**
     * Get <p>指定域名列表</p> 
     * @return Hosts <p>指定域名列表</p>
     */
    public String [] getHosts() {
        return this.Hosts;
    }

    /**
     * Set <p>指定域名列表</p>
     * @param Hosts <p>指定域名列表</p>
     */
    public void setHosts(String [] Hosts) {
        this.Hosts = Hosts;
    }

    public DescribeTimingFunctionAnalysisDataRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeTimingFunctionAnalysisDataRequest(DescribeTimingFunctionAnalysisDataRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.Interval != null) {
            this.Interval = new String(source.Interval);
        }
        if (source.MetricNames != null) {
            this.MetricNames = new String[source.MetricNames.length];
            for (int i = 0; i < source.MetricNames.length; i++) {
                this.MetricNames[i] = new String(source.MetricNames[i]);
            }
        }
        if (source.Filters != null) {
            this.Filters = new AnalysisFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new AnalysisFilter(source.Filters[i]);
            }
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Env != null) {
            this.Env = new String(source.Env);
        }
        if (source.Hosts != null) {
            this.Hosts = new String[source.Hosts.length];
            for (int i = 0; i < source.Hosts.length; i++) {
                this.Hosts[i] = new String(source.Hosts[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "Interval", this.Interval);
        this.setParamArraySimple(map, prefix + "MetricNames.", this.MetricNames);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Env", this.Env);
        this.setParamArraySimple(map, prefix + "Hosts.", this.Hosts);

    }
}

