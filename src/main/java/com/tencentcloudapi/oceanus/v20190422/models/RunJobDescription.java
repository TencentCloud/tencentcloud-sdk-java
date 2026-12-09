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

public class RunJobDescription extends AbstractModel {

    /**
    * <p>作业Id</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>运行类型，1：启动，2：恢复</p>
    */
    @SerializedName("RunType")
    @Expose
    private Long RunType;

    /**
    * <p>兼容旧版 SQL 类型作业启动参数：指定数据源消费起始时间点（建议传值）<br>保证参数为 LATEST、EARLIEST、T+Timestamp （例:T1557394288000）</p>
    */
    @SerializedName("StartMode")
    @Expose
    private String StartMode;

    /**
    * <p>当前作业的某个版本<br>（不传默认为非草稿的作业版本）</p>
    */
    @SerializedName("JobConfigVersion")
    @Expose
    private Long JobConfigVersion;

    /**
    * <p>Savepoint路径</p>
    */
    @SerializedName("SavepointPath")
    @Expose
    private String SavepointPath;

    /**
    * <p>Savepoint的Id</p>
    */
    @SerializedName("SavepointId")
    @Expose
    private String SavepointId;

    /**
    * <p>使用历史版本系统依赖</p>
    */
    @SerializedName("UseOldSystemConnector")
    @Expose
    private Boolean UseOldSystemConnector;

    /**
    * <p>自定义时间戳</p>
    */
    @SerializedName("CustomTimestamp")
    @Expose
    private Long CustomTimestamp;

    /**
    * <p>timestamp; latest-offset;  earliest-offset; 任选一种</p>
    */
    @SerializedName("KafkaScanMode")
    @Expose
    private String KafkaScanMode;

    /**
    * <p>变量</p>
    */
    @SerializedName("RuntimeVars")
    @Expose
    private RuntimeVar [] RuntimeVars;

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
     * Get <p>运行类型，1：启动，2：恢复</p> 
     * @return RunType <p>运行类型，1：启动，2：恢复</p>
     */
    public Long getRunType() {
        return this.RunType;
    }

    /**
     * Set <p>运行类型，1：启动，2：恢复</p>
     * @param RunType <p>运行类型，1：启动，2：恢复</p>
     */
    public void setRunType(Long RunType) {
        this.RunType = RunType;
    }

    /**
     * Get <p>兼容旧版 SQL 类型作业启动参数：指定数据源消费起始时间点（建议传值）<br>保证参数为 LATEST、EARLIEST、T+Timestamp （例:T1557394288000）</p> 
     * @return StartMode <p>兼容旧版 SQL 类型作业启动参数：指定数据源消费起始时间点（建议传值）<br>保证参数为 LATEST、EARLIEST、T+Timestamp （例:T1557394288000）</p>
     */
    public String getStartMode() {
        return this.StartMode;
    }

    /**
     * Set <p>兼容旧版 SQL 类型作业启动参数：指定数据源消费起始时间点（建议传值）<br>保证参数为 LATEST、EARLIEST、T+Timestamp （例:T1557394288000）</p>
     * @param StartMode <p>兼容旧版 SQL 类型作业启动参数：指定数据源消费起始时间点（建议传值）<br>保证参数为 LATEST、EARLIEST、T+Timestamp （例:T1557394288000）</p>
     */
    public void setStartMode(String StartMode) {
        this.StartMode = StartMode;
    }

    /**
     * Get <p>当前作业的某个版本<br>（不传默认为非草稿的作业版本）</p> 
     * @return JobConfigVersion <p>当前作业的某个版本<br>（不传默认为非草稿的作业版本）</p>
     */
    public Long getJobConfigVersion() {
        return this.JobConfigVersion;
    }

    /**
     * Set <p>当前作业的某个版本<br>（不传默认为非草稿的作业版本）</p>
     * @param JobConfigVersion <p>当前作业的某个版本<br>（不传默认为非草稿的作业版本）</p>
     */
    public void setJobConfigVersion(Long JobConfigVersion) {
        this.JobConfigVersion = JobConfigVersion;
    }

    /**
     * Get <p>Savepoint路径</p> 
     * @return SavepointPath <p>Savepoint路径</p>
     */
    public String getSavepointPath() {
        return this.SavepointPath;
    }

    /**
     * Set <p>Savepoint路径</p>
     * @param SavepointPath <p>Savepoint路径</p>
     */
    public void setSavepointPath(String SavepointPath) {
        this.SavepointPath = SavepointPath;
    }

    /**
     * Get <p>Savepoint的Id</p> 
     * @return SavepointId <p>Savepoint的Id</p>
     */
    public String getSavepointId() {
        return this.SavepointId;
    }

    /**
     * Set <p>Savepoint的Id</p>
     * @param SavepointId <p>Savepoint的Id</p>
     */
    public void setSavepointId(String SavepointId) {
        this.SavepointId = SavepointId;
    }

    /**
     * Get <p>使用历史版本系统依赖</p> 
     * @return UseOldSystemConnector <p>使用历史版本系统依赖</p>
     */
    public Boolean getUseOldSystemConnector() {
        return this.UseOldSystemConnector;
    }

    /**
     * Set <p>使用历史版本系统依赖</p>
     * @param UseOldSystemConnector <p>使用历史版本系统依赖</p>
     */
    public void setUseOldSystemConnector(Boolean UseOldSystemConnector) {
        this.UseOldSystemConnector = UseOldSystemConnector;
    }

    /**
     * Get <p>自定义时间戳</p> 
     * @return CustomTimestamp <p>自定义时间戳</p>
     */
    public Long getCustomTimestamp() {
        return this.CustomTimestamp;
    }

    /**
     * Set <p>自定义时间戳</p>
     * @param CustomTimestamp <p>自定义时间戳</p>
     */
    public void setCustomTimestamp(Long CustomTimestamp) {
        this.CustomTimestamp = CustomTimestamp;
    }

    /**
     * Get <p>timestamp; latest-offset;  earliest-offset; 任选一种</p> 
     * @return KafkaScanMode <p>timestamp; latest-offset;  earliest-offset; 任选一种</p>
     */
    public String getKafkaScanMode() {
        return this.KafkaScanMode;
    }

    /**
     * Set <p>timestamp; latest-offset;  earliest-offset; 任选一种</p>
     * @param KafkaScanMode <p>timestamp; latest-offset;  earliest-offset; 任选一种</p>
     */
    public void setKafkaScanMode(String KafkaScanMode) {
        this.KafkaScanMode = KafkaScanMode;
    }

    /**
     * Get <p>变量</p> 
     * @return RuntimeVars <p>变量</p>
     */
    public RuntimeVar [] getRuntimeVars() {
        return this.RuntimeVars;
    }

    /**
     * Set <p>变量</p>
     * @param RuntimeVars <p>变量</p>
     */
    public void setRuntimeVars(RuntimeVar [] RuntimeVars) {
        this.RuntimeVars = RuntimeVars;
    }

    public RunJobDescription() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RunJobDescription(RunJobDescription source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.RunType != null) {
            this.RunType = new Long(source.RunType);
        }
        if (source.StartMode != null) {
            this.StartMode = new String(source.StartMode);
        }
        if (source.JobConfigVersion != null) {
            this.JobConfigVersion = new Long(source.JobConfigVersion);
        }
        if (source.SavepointPath != null) {
            this.SavepointPath = new String(source.SavepointPath);
        }
        if (source.SavepointId != null) {
            this.SavepointId = new String(source.SavepointId);
        }
        if (source.UseOldSystemConnector != null) {
            this.UseOldSystemConnector = new Boolean(source.UseOldSystemConnector);
        }
        if (source.CustomTimestamp != null) {
            this.CustomTimestamp = new Long(source.CustomTimestamp);
        }
        if (source.KafkaScanMode != null) {
            this.KafkaScanMode = new String(source.KafkaScanMode);
        }
        if (source.RuntimeVars != null) {
            this.RuntimeVars = new RuntimeVar[source.RuntimeVars.length];
            for (int i = 0; i < source.RuntimeVars.length; i++) {
                this.RuntimeVars[i] = new RuntimeVar(source.RuntimeVars[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "RunType", this.RunType);
        this.setParamSimple(map, prefix + "StartMode", this.StartMode);
        this.setParamSimple(map, prefix + "JobConfigVersion", this.JobConfigVersion);
        this.setParamSimple(map, prefix + "SavepointPath", this.SavepointPath);
        this.setParamSimple(map, prefix + "SavepointId", this.SavepointId);
        this.setParamSimple(map, prefix + "UseOldSystemConnector", this.UseOldSystemConnector);
        this.setParamSimple(map, prefix + "CustomTimestamp", this.CustomTimestamp);
        this.setParamSimple(map, prefix + "KafkaScanMode", this.KafkaScanMode);
        this.setParamArrayObj(map, prefix + "RuntimeVars.", this.RuntimeVars);

    }
}

