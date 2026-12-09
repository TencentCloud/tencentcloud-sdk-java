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

public class DescribeCloudFunctionMetricsRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>开始时间，带显式时区的严格 ISO 8601（Z 或 ±HH:mm）</p>
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * <p>结束时间，格式同 StartTime</p>
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
    * <p>聚合粒度：5min（跨度 ≤ 3 天）、hour（≤ 8 天）、day（≤ 32 天）</p>
    */
    @SerializedName("Interval")
    @Expose
    private String Interval;

    /**
    * <p>非空指标列表：request_count、duration、mem_usage、mem_duration、status_code、path_top、error_rate</p>
    */
    @SerializedName("Metrics")
    @Expose
    private String [] Metrics;

    /**
    * <p>项目 ID，按单项目过滤</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>项目类型：cloud_function、agent</p>
    */
    @SerializedName("ProjectType")
    @Expose
    private String ProjectType;

    /**
    * <p>部署环境 slug（大小写敏感）：Production、Preview</p>
    */
    @SerializedName("Env")
    @Expose
    private String Env;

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
     * Get <p>开始时间，带显式时区的严格 ISO 8601（Z 或 ±HH:mm）</p> 
     * @return StartTime <p>开始时间，带显式时区的严格 ISO 8601（Z 或 ±HH:mm）</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间，带显式时区的严格 ISO 8601（Z 或 ±HH:mm）</p>
     * @param StartTime <p>开始时间，带显式时区的严格 ISO 8601（Z 或 ±HH:mm）</p>
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>结束时间，格式同 StartTime</p> 
     * @return EndTime <p>结束时间，格式同 StartTime</p>
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>结束时间，格式同 StartTime</p>
     * @param EndTime <p>结束时间，格式同 StartTime</p>
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>聚合粒度：5min（跨度 ≤ 3 天）、hour（≤ 8 天）、day（≤ 32 天）</p> 
     * @return Interval <p>聚合粒度：5min（跨度 ≤ 3 天）、hour（≤ 8 天）、day（≤ 32 天）</p>
     */
    public String getInterval() {
        return this.Interval;
    }

    /**
     * Set <p>聚合粒度：5min（跨度 ≤ 3 天）、hour（≤ 8 天）、day（≤ 32 天）</p>
     * @param Interval <p>聚合粒度：5min（跨度 ≤ 3 天）、hour（≤ 8 天）、day（≤ 32 天）</p>
     */
    public void setInterval(String Interval) {
        this.Interval = Interval;
    }

    /**
     * Get <p>非空指标列表：request_count、duration、mem_usage、mem_duration、status_code、path_top、error_rate</p> 
     * @return Metrics <p>非空指标列表：request_count、duration、mem_usage、mem_duration、status_code、path_top、error_rate</p>
     */
    public String [] getMetrics() {
        return this.Metrics;
    }

    /**
     * Set <p>非空指标列表：request_count、duration、mem_usage、mem_duration、status_code、path_top、error_rate</p>
     * @param Metrics <p>非空指标列表：request_count、duration、mem_usage、mem_duration、status_code、path_top、error_rate</p>
     */
    public void setMetrics(String [] Metrics) {
        this.Metrics = Metrics;
    }

    /**
     * Get <p>项目 ID，按单项目过滤</p> 
     * @return ProjectId <p>项目 ID，按单项目过滤</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID，按单项目过滤</p>
     * @param ProjectId <p>项目 ID，按单项目过滤</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>项目类型：cloud_function、agent</p> 
     * @return ProjectType <p>项目类型：cloud_function、agent</p>
     */
    public String getProjectType() {
        return this.ProjectType;
    }

    /**
     * Set <p>项目类型：cloud_function、agent</p>
     * @param ProjectType <p>项目类型：cloud_function、agent</p>
     */
    public void setProjectType(String ProjectType) {
        this.ProjectType = ProjectType;
    }

    /**
     * Get <p>部署环境 slug（大小写敏感）：Production、Preview</p> 
     * @return Env <p>部署环境 slug（大小写敏感）：Production、Preview</p>
     */
    public String getEnv() {
        return this.Env;
    }

    /**
     * Set <p>部署环境 slug（大小写敏感）：Production、Preview</p>
     * @param Env <p>部署环境 slug（大小写敏感）：Production、Preview</p>
     */
    public void setEnv(String Env) {
        this.Env = Env;
    }

    public DescribeCloudFunctionMetricsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudFunctionMetricsRequest(DescribeCloudFunctionMetricsRequest source) {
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
        if (source.Metrics != null) {
            this.Metrics = new String[source.Metrics.length];
            for (int i = 0; i < source.Metrics.length; i++) {
                this.Metrics[i] = new String(source.Metrics[i]);
            }
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.ProjectType != null) {
            this.ProjectType = new String(source.ProjectType);
        }
        if (source.Env != null) {
            this.Env = new String(source.Env);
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
        this.setParamArraySimple(map, prefix + "Metrics.", this.Metrics);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "ProjectType", this.ProjectType);
        this.setParamSimple(map, prefix + "Env", this.Env);

    }
}

