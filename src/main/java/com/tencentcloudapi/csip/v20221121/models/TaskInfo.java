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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TaskInfo extends AbstractModel {

    /**
    * <p>检测时间</p>
    */
    @SerializedName("ScanTime")
    @Expose
    private String ScanTime;

    /**
    * <p>任务ID</p>
    */
    @SerializedName("TaskID")
    @Expose
    private String TaskID;

    /**
    * <p>任务状态</p><p>枚举值：</p><ul><li>completed： 任务完成</li><li>failed： 任务失败</li><li>running： 任务进行中</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>任务进度</p>
    */
    @SerializedName("Progress")
    @Expose
    private Long Progress;

    /**
    * <p>子任务总数量</p>
    */
    @SerializedName("SubTaskTotal")
    @Expose
    private Long SubTaskTotal;

    /**
    * <p>已完成的子任务数量</p>
    */
    @SerializedName("SubTaskFinished")
    @Expose
    private Long SubTaskFinished;

    /**
     * Get <p>检测时间</p> 
     * @return ScanTime <p>检测时间</p>
     */
    public String getScanTime() {
        return this.ScanTime;
    }

    /**
     * Set <p>检测时间</p>
     * @param ScanTime <p>检测时间</p>
     */
    public void setScanTime(String ScanTime) {
        this.ScanTime = ScanTime;
    }

    /**
     * Get <p>任务ID</p> 
     * @return TaskID <p>任务ID</p>
     */
    public String getTaskID() {
        return this.TaskID;
    }

    /**
     * Set <p>任务ID</p>
     * @param TaskID <p>任务ID</p>
     */
    public void setTaskID(String TaskID) {
        this.TaskID = TaskID;
    }

    /**
     * Get <p>任务状态</p><p>枚举值：</p><ul><li>completed： 任务完成</li><li>failed： 任务失败</li><li>running： 任务进行中</li></ul> 
     * @return Status <p>任务状态</p><p>枚举值：</p><ul><li>completed： 任务完成</li><li>failed： 任务失败</li><li>running： 任务进行中</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>任务状态</p><p>枚举值：</p><ul><li>completed： 任务完成</li><li>failed： 任务失败</li><li>running： 任务进行中</li></ul>
     * @param Status <p>任务状态</p><p>枚举值：</p><ul><li>completed： 任务完成</li><li>failed： 任务失败</li><li>running： 任务进行中</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>任务进度</p> 
     * @return Progress <p>任务进度</p>
     */
    public Long getProgress() {
        return this.Progress;
    }

    /**
     * Set <p>任务进度</p>
     * @param Progress <p>任务进度</p>
     */
    public void setProgress(Long Progress) {
        this.Progress = Progress;
    }

    /**
     * Get <p>子任务总数量</p> 
     * @return SubTaskTotal <p>子任务总数量</p>
     */
    public Long getSubTaskTotal() {
        return this.SubTaskTotal;
    }

    /**
     * Set <p>子任务总数量</p>
     * @param SubTaskTotal <p>子任务总数量</p>
     */
    public void setSubTaskTotal(Long SubTaskTotal) {
        this.SubTaskTotal = SubTaskTotal;
    }

    /**
     * Get <p>已完成的子任务数量</p> 
     * @return SubTaskFinished <p>已完成的子任务数量</p>
     */
    public Long getSubTaskFinished() {
        return this.SubTaskFinished;
    }

    /**
     * Set <p>已完成的子任务数量</p>
     * @param SubTaskFinished <p>已完成的子任务数量</p>
     */
    public void setSubTaskFinished(Long SubTaskFinished) {
        this.SubTaskFinished = SubTaskFinished;
    }

    public TaskInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TaskInfo(TaskInfo source) {
        if (source.ScanTime != null) {
            this.ScanTime = new String(source.ScanTime);
        }
        if (source.TaskID != null) {
            this.TaskID = new String(source.TaskID);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Progress != null) {
            this.Progress = new Long(source.Progress);
        }
        if (source.SubTaskTotal != null) {
            this.SubTaskTotal = new Long(source.SubTaskTotal);
        }
        if (source.SubTaskFinished != null) {
            this.SubTaskFinished = new Long(source.SubTaskFinished);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScanTime", this.ScanTime);
        this.setParamSimple(map, prefix + "TaskID", this.TaskID);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Progress", this.Progress);
        this.setParamSimple(map, prefix + "SubTaskTotal", this.SubTaskTotal);
        this.setParamSimple(map, prefix + "SubTaskFinished", this.SubTaskFinished);

    }
}

