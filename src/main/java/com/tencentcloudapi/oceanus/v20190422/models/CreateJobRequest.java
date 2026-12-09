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

public class CreateJobRequest extends AbstractModel {

    /**
    * <p>作业名称，允许输入长度小于50个字符的中文、英文、数字、-（横线）、_（下划线）、.（点），且符号必须半角字符。注意作业名不能和现有作业同名</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>作业的类型，1 表示 SQL 作业，2 表示 JAR 作业</p>
    */
    @SerializedName("JobType")
    @Expose
    private Long JobType;

    /**
    * <p>集群的类型，1 表示共享集群，2 表示独享集群</p>
    */
    @SerializedName("ClusterType")
    @Expose
    private Long ClusterType;

    /**
    * <p>当 ClusterType=2 时，必选，用来指定该作业提交的独享集群 ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>设置每 CU 的内存规格，单位为 GB，支持 2、4、8、16（需申请开通白名单后使用）。默认为 4，即 1 CU 对应 4 GB 的运行内存</p>
    */
    @SerializedName("CuMem")
    @Expose
    private Long CuMem;

    /**
    * <p>作业的备注信息，可以随意设置</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>作业名所属文件夹ID，根目录为&quot;root&quot;</p>
    */
    @SerializedName("FolderId")
    @Expose
    private String FolderId;

    /**
    * <p>作业运行的Flink版本</p>
    */
    @SerializedName("FlinkVersion")
    @Expose
    private String FlinkVersion;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>作业标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>作业描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>开启默认告警</p>
    */
    @SerializedName("OpenJobDefaultAlarm")
    @Expose
    private Long OpenJobDefaultAlarm;

    /**
    * <p>用户Uid</p>
    */
    @SerializedName("Uid")
    @Expose
    private Long Uid;

    /**
    * <p>jdk版本</p>
    */
    @SerializedName("JdkVersion")
    @Expose
    private String JdkVersion;

    /**
    * <p>运行模式</p><p>枚举值：</p><ul><li>0： 流</li><li>1： 批</li><li>2： 增量</li></ul>
    */
    @SerializedName("RunningMode")
    @Expose
    private Long RunningMode;

    /**
    * <p>增量作业开启调度</p>
    */
    @SerializedName("ScheduleEnabled")
    @Expose
    private Long ScheduleEnabled;

    /**
     * Get <p>作业名称，允许输入长度小于50个字符的中文、英文、数字、-（横线）、_（下划线）、.（点），且符号必须半角字符。注意作业名不能和现有作业同名</p> 
     * @return Name <p>作业名称，允许输入长度小于50个字符的中文、英文、数字、-（横线）、_（下划线）、.（点），且符号必须半角字符。注意作业名不能和现有作业同名</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>作业名称，允许输入长度小于50个字符的中文、英文、数字、-（横线）、_（下划线）、.（点），且符号必须半角字符。注意作业名不能和现有作业同名</p>
     * @param Name <p>作业名称，允许输入长度小于50个字符的中文、英文、数字、-（横线）、_（下划线）、.（点），且符号必须半角字符。注意作业名不能和现有作业同名</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>作业的类型，1 表示 SQL 作业，2 表示 JAR 作业</p> 
     * @return JobType <p>作业的类型，1 表示 SQL 作业，2 表示 JAR 作业</p>
     */
    public Long getJobType() {
        return this.JobType;
    }

    /**
     * Set <p>作业的类型，1 表示 SQL 作业，2 表示 JAR 作业</p>
     * @param JobType <p>作业的类型，1 表示 SQL 作业，2 表示 JAR 作业</p>
     */
    public void setJobType(Long JobType) {
        this.JobType = JobType;
    }

    /**
     * Get <p>集群的类型，1 表示共享集群，2 表示独享集群</p> 
     * @return ClusterType <p>集群的类型，1 表示共享集群，2 表示独享集群</p>
     */
    public Long getClusterType() {
        return this.ClusterType;
    }

    /**
     * Set <p>集群的类型，1 表示共享集群，2 表示独享集群</p>
     * @param ClusterType <p>集群的类型，1 表示共享集群，2 表示独享集群</p>
     */
    public void setClusterType(Long ClusterType) {
        this.ClusterType = ClusterType;
    }

    /**
     * Get <p>当 ClusterType=2 时，必选，用来指定该作业提交的独享集群 ID</p> 
     * @return ClusterId <p>当 ClusterType=2 时，必选，用来指定该作业提交的独享集群 ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>当 ClusterType=2 时，必选，用来指定该作业提交的独享集群 ID</p>
     * @param ClusterId <p>当 ClusterType=2 时，必选，用来指定该作业提交的独享集群 ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>设置每 CU 的内存规格，单位为 GB，支持 2、4、8、16（需申请开通白名单后使用）。默认为 4，即 1 CU 对应 4 GB 的运行内存</p> 
     * @return CuMem <p>设置每 CU 的内存规格，单位为 GB，支持 2、4、8、16（需申请开通白名单后使用）。默认为 4，即 1 CU 对应 4 GB 的运行内存</p>
     */
    public Long getCuMem() {
        return this.CuMem;
    }

    /**
     * Set <p>设置每 CU 的内存规格，单位为 GB，支持 2、4、8、16（需申请开通白名单后使用）。默认为 4，即 1 CU 对应 4 GB 的运行内存</p>
     * @param CuMem <p>设置每 CU 的内存规格，单位为 GB，支持 2、4、8、16（需申请开通白名单后使用）。默认为 4，即 1 CU 对应 4 GB 的运行内存</p>
     */
    public void setCuMem(Long CuMem) {
        this.CuMem = CuMem;
    }

    /**
     * Get <p>作业的备注信息，可以随意设置</p> 
     * @return Remark <p>作业的备注信息，可以随意设置</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>作业的备注信息，可以随意设置</p>
     * @param Remark <p>作业的备注信息，可以随意设置</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>作业名所属文件夹ID，根目录为&quot;root&quot;</p> 
     * @return FolderId <p>作业名所属文件夹ID，根目录为&quot;root&quot;</p>
     */
    public String getFolderId() {
        return this.FolderId;
    }

    /**
     * Set <p>作业名所属文件夹ID，根目录为&quot;root&quot;</p>
     * @param FolderId <p>作业名所属文件夹ID，根目录为&quot;root&quot;</p>
     */
    public void setFolderId(String FolderId) {
        this.FolderId = FolderId;
    }

    /**
     * Get <p>作业运行的Flink版本</p> 
     * @return FlinkVersion <p>作业运行的Flink版本</p>
     */
    public String getFlinkVersion() {
        return this.FlinkVersion;
    }

    /**
     * Set <p>作业运行的Flink版本</p>
     * @param FlinkVersion <p>作业运行的Flink版本</p>
     */
    public void setFlinkVersion(String FlinkVersion) {
        this.FlinkVersion = FlinkVersion;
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
     * Get <p>作业标签</p> 
     * @return Tags <p>作业标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>作业标签</p>
     * @param Tags <p>作业标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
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
     * Get <p>开启默认告警</p> 
     * @return OpenJobDefaultAlarm <p>开启默认告警</p>
     */
    public Long getOpenJobDefaultAlarm() {
        return this.OpenJobDefaultAlarm;
    }

    /**
     * Set <p>开启默认告警</p>
     * @param OpenJobDefaultAlarm <p>开启默认告警</p>
     */
    public void setOpenJobDefaultAlarm(Long OpenJobDefaultAlarm) {
        this.OpenJobDefaultAlarm = OpenJobDefaultAlarm;
    }

    /**
     * Get <p>用户Uid</p> 
     * @return Uid <p>用户Uid</p>
     */
    public Long getUid() {
        return this.Uid;
    }

    /**
     * Set <p>用户Uid</p>
     * @param Uid <p>用户Uid</p>
     */
    public void setUid(Long Uid) {
        this.Uid = Uid;
    }

    /**
     * Get <p>jdk版本</p> 
     * @return JdkVersion <p>jdk版本</p>
     */
    public String getJdkVersion() {
        return this.JdkVersion;
    }

    /**
     * Set <p>jdk版本</p>
     * @param JdkVersion <p>jdk版本</p>
     */
    public void setJdkVersion(String JdkVersion) {
        this.JdkVersion = JdkVersion;
    }

    /**
     * Get <p>运行模式</p><p>枚举值：</p><ul><li>0： 流</li><li>1： 批</li><li>2： 增量</li></ul> 
     * @return RunningMode <p>运行模式</p><p>枚举值：</p><ul><li>0： 流</li><li>1： 批</li><li>2： 增量</li></ul>
     */
    public Long getRunningMode() {
        return this.RunningMode;
    }

    /**
     * Set <p>运行模式</p><p>枚举值：</p><ul><li>0： 流</li><li>1： 批</li><li>2： 增量</li></ul>
     * @param RunningMode <p>运行模式</p><p>枚举值：</p><ul><li>0： 流</li><li>1： 批</li><li>2： 增量</li></ul>
     */
    public void setRunningMode(Long RunningMode) {
        this.RunningMode = RunningMode;
    }

    /**
     * Get <p>增量作业开启调度</p> 
     * @return ScheduleEnabled <p>增量作业开启调度</p>
     */
    public Long getScheduleEnabled() {
        return this.ScheduleEnabled;
    }

    /**
     * Set <p>增量作业开启调度</p>
     * @param ScheduleEnabled <p>增量作业开启调度</p>
     */
    public void setScheduleEnabled(Long ScheduleEnabled) {
        this.ScheduleEnabled = ScheduleEnabled;
    }

    public CreateJobRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateJobRequest(CreateJobRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.JobType != null) {
            this.JobType = new Long(source.JobType);
        }
        if (source.ClusterType != null) {
            this.ClusterType = new Long(source.ClusterType);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.CuMem != null) {
            this.CuMem = new Long(source.CuMem);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.FolderId != null) {
            this.FolderId = new String(source.FolderId);
        }
        if (source.FlinkVersion != null) {
            this.FlinkVersion = new String(source.FlinkVersion);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.OpenJobDefaultAlarm != null) {
            this.OpenJobDefaultAlarm = new Long(source.OpenJobDefaultAlarm);
        }
        if (source.Uid != null) {
            this.Uid = new Long(source.Uid);
        }
        if (source.JdkVersion != null) {
            this.JdkVersion = new String(source.JdkVersion);
        }
        if (source.RunningMode != null) {
            this.RunningMode = new Long(source.RunningMode);
        }
        if (source.ScheduleEnabled != null) {
            this.ScheduleEnabled = new Long(source.ScheduleEnabled);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "JobType", this.JobType);
        this.setParamSimple(map, prefix + "ClusterType", this.ClusterType);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "CuMem", this.CuMem);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamSimple(map, prefix + "FolderId", this.FolderId);
        this.setParamSimple(map, prefix + "FlinkVersion", this.FlinkVersion);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "OpenJobDefaultAlarm", this.OpenJobDefaultAlarm);
        this.setParamSimple(map, prefix + "Uid", this.Uid);
        this.setParamSimple(map, prefix + "JdkVersion", this.JdkVersion);
        this.setParamSimple(map, prefix + "RunningMode", this.RunningMode);
        this.setParamSimple(map, prefix + "ScheduleEnabled", this.ScheduleEnabled);

    }
}

