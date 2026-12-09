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

public class DescribeCloudFunctionProjectRequestCountRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>开始时间，带显式时区的严格 ISO 8601；跨度上限 32 天</p>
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
    * <p>项目类型：cloud_function、agent</p>
    */
    @SerializedName("ProjectType")
    @Expose
    private String ProjectType;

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
     * Get <p>开始时间，带显式时区的严格 ISO 8601；跨度上限 32 天</p> 
     * @return StartTime <p>开始时间，带显式时区的严格 ISO 8601；跨度上限 32 天</p>
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>开始时间，带显式时区的严格 ISO 8601；跨度上限 32 天</p>
     * @param StartTime <p>开始时间，带显式时区的严格 ISO 8601；跨度上限 32 天</p>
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

    public DescribeCloudFunctionProjectRequestCountRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudFunctionProjectRequestCountRequest(DescribeCloudFunctionProjectRequestCountRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
        if (source.ProjectType != null) {
            this.ProjectType = new String(source.ProjectType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "ProjectType", this.ProjectType);

    }
}

