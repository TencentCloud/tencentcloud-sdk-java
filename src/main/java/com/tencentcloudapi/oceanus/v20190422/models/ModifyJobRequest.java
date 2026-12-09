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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyJobRequest extends AbstractModel {

    /**
    * <p>作业Id</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>作业名称，支持长度小于50的中文/英文/数字/”-”/”_”/”.”，不能重名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>描述</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>拖拽文件需传入此参数</p>
    */
    @SerializedName("TargetFolderId")
    @Expose
    private String TargetFolderId;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>作业描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>停止持续告警</p>
    */
    @SerializedName("ContinueAlarm")
    @Expose
    private Long ContinueAlarm;

    /**
    * <p>增量作业调度开关</p>
    */
    @SerializedName("ScheduleEnabled")
    @Expose
    private Long ScheduleEnabled;

    /**
     * Get <p>作业Id</p> 
     * @return JobId <p>作业Id</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>作业Id</p>
     * @param JobId <p>作业Id</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>作业名称，支持长度小于50的中文/英文/数字/”-”/”_”/”.”，不能重名</p> 
     * @return Name <p>作业名称，支持长度小于50的中文/英文/数字/”-”/”_”/”.”，不能重名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>作业名称，支持长度小于50的中文/英文/数字/”-”/”_”/”.”，不能重名</p>
     * @param Name <p>作业名称，支持长度小于50的中文/英文/数字/”-”/”_”/”.”，不能重名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>描述</p> 
     * @return Remark <p>描述</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>描述</p>
     * @param Remark <p>描述</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>拖拽文件需传入此参数</p> 
     * @return TargetFolderId <p>拖拽文件需传入此参数</p>
     */
    public String getTargetFolderId() {
        return this.TargetFolderId;
    }

    /**
     * Set <p>拖拽文件需传入此参数</p>
     * @param TargetFolderId <p>拖拽文件需传入此参数</p>
     */
    public void setTargetFolderId(String TargetFolderId) {
        this.TargetFolderId = TargetFolderId;
    }

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return WorkSpaceId <p>工作空间 SerialId</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param WorkSpaceId <p>工作空间 SerialId</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    /**
     * Get <p>作业描述</p> 
     * @return Description <p>作业描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>作业描述</p>
     * @param Description <p>作业描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>停止持续告警</p> 
     * @return ContinueAlarm <p>停止持续告警</p>
     */
    public Long getContinueAlarm() {
        return this.ContinueAlarm;
    }

    /**
     * Set <p>停止持续告警</p>
     * @param ContinueAlarm <p>停止持续告警</p>
     */
    public void setContinueAlarm(Long ContinueAlarm) {
        this.ContinueAlarm = ContinueAlarm;
    }

    /**
     * Get <p>增量作业调度开关</p> 
     * @return ScheduleEnabled <p>增量作业调度开关</p>
     */
    public Long getScheduleEnabled() {
        return this.ScheduleEnabled;
    }

    /**
     * Set <p>增量作业调度开关</p>
     * @param ScheduleEnabled <p>增量作业调度开关</p>
     */
    public void setScheduleEnabled(Long ScheduleEnabled) {
        this.ScheduleEnabled = ScheduleEnabled;
    }

    public ModifyJobRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyJobRequest(ModifyJobRequest source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.TargetFolderId != null) {
            this.TargetFolderId = new String(source.TargetFolderId);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ContinueAlarm != null) {
            this.ContinueAlarm = new Long(source.ContinueAlarm);
        }
        if (source.ScheduleEnabled != null) {
            this.ScheduleEnabled = new Long(source.ScheduleEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "TargetFolderId", this.TargetFolderId);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ContinueAlarm", this.ContinueAlarm);
        this.setParamSimple(map, prefix + "ScheduleEnabled", this.ScheduleEnabled);

    }
}

