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

public class CreateJobConfigRequest extends AbstractModel {

    /**
    * <p>作业Id</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>主类</p>
    */
    @SerializedName("EntrypointClass")
    @Expose
    private String EntrypointClass;

    /**
    * <p>主类入参，需要区分下Sql作业配置，Jar作业配置，Python作业配置，具体参考下面的示例值</p>
    */
    @SerializedName("ProgramArgs")
    @Expose
    private String ProgramArgs;

    /**
    * <p>备注</p>
    */
    @SerializedName("Remark")
    @Expose
    private String Remark;

    /**
    * <p>资源引用数组</p>
    */
    @SerializedName("ResourceRefs")
    @Expose
    private ResourceRef [] ResourceRefs;

    /**
    * <p>作业默认并行度</p>
    */
    @SerializedName("DefaultParallelism")
    @Expose
    private Long DefaultParallelism;

    /**
    * <p>系统参数</p>
    */
    @SerializedName("Properties")
    @Expose
    private Property [] Properties;

    /**
    * <p>1: 作业配置达到上限之后，自动删除可删除的最早版本</p>
    */
    @SerializedName("AutoDelete")
    @Expose
    private Long AutoDelete;

    /**
    * <p>作业使用的 COS 存储桶名</p>
    */
    @SerializedName("COSBucket")
    @Expose
    private String COSBucket;

    /**
    * <p>是否采集作业日志</p>
    */
    @SerializedName("LogCollect")
    @Expose
    private Boolean LogCollect;

    /**
    * <p>JobManager规格</p>
    */
    @SerializedName("JobManagerSpec")
    @Expose
    private Float JobManagerSpec;

    /**
    * <p>TaskManager规格</p>
    */
    @SerializedName("TaskManagerSpec")
    @Expose
    private Float TaskManagerSpec;

    /**
    * <p>CLS日志集ID</p>
    */
    @SerializedName("ClsLogsetId")
    @Expose
    private String ClsLogsetId;

    /**
    * <p>CLS日志主题ID</p>
    */
    @SerializedName("ClsTopicId")
    @Expose
    private String ClsTopicId;

    /**
    * <p>日志采集类型 2：CLS；3：COS</p>
    */
    @SerializedName("LogCollectType")
    @Expose
    private Long LogCollectType;

    /**
    * <p>pyflink作业运行时使用的python版本</p>
    */
    @SerializedName("PythonVersion")
    @Expose
    private String PythonVersion;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>日志级别</p>
    */
    @SerializedName("LogLevel")
    @Expose
    private String LogLevel;

    /**
    * <p>Oceanus 平台恢复作业开关 1:开启 -1: 关闭</p>
    */
    @SerializedName("AutoRecover")
    @Expose
    private Long AutoRecover;

    /**
    * <p>类日志级别</p>
    */
    @SerializedName("ClazzLevels")
    @Expose
    private ClazzLevel [] ClazzLevels;

    /**
    * <p>是否打开专家模式</p>
    */
    @SerializedName("ExpertModeOn")
    @Expose
    private Boolean ExpertModeOn;

    /**
    * <p>专家模式的配置</p>
    */
    @SerializedName("ExpertModeConfiguration")
    @Expose
    private ExpertModeConfiguration ExpertModeConfiguration;

    /**
    * <p>trace链路</p>
    */
    @SerializedName("TraceModeOn")
    @Expose
    private Boolean TraceModeOn;

    /**
    * <p>trace链路配置</p>
    */
    @SerializedName("TraceModeConfiguration")
    @Expose
    private TraceModeConfiguration TraceModeConfiguration;

    /**
    * <p>checkpoint保留个数</p>
    */
    @SerializedName("CheckpointRetainedNum")
    @Expose
    private Long CheckpointRetainedNum;

    /**
    * <p>算子拓扑图</p>
    */
    @SerializedName("JobGraph")
    @Expose
    private JobGraph JobGraph;

    /**
    * <p>es索引名称</p>
    */
    @SerializedName("EsServerlessIndex")
    @Expose
    private String EsServerlessIndex;

    /**
    * <p>es索引空间</p>
    */
    @SerializedName("EsServerlessSpace")
    @Expose
    private String EsServerlessSpace;

    /**
    * <p>flink版本</p>
    */
    @SerializedName("FlinkVersion")
    @Expose
    private String FlinkVersion;

    /**
    * <p>JobManager cpu</p>
    */
    @SerializedName("JobManagerCpu")
    @Expose
    private Float JobManagerCpu;

    /**
    * <p>JobManager 内存</p>
    */
    @SerializedName("JobManagerMem")
    @Expose
    private Float JobManagerMem;

    /**
    * <p>jdk版本</p>
    */
    @SerializedName("JdkVersion")
    @Expose
    private String JdkVersion;

    /**
    * <p>TaskManager cpu</p>
    */
    @SerializedName("TaskManagerCpu")
    @Expose
    private Float TaskManagerCpu;

    /**
    * <p>TaskManager 内存</p>
    */
    @SerializedName("TaskManagerMem")
    @Expose
    private Float TaskManagerMem;

    /**
    * <p>0=默认使用老的 1=使用新的</p>
    */
    @SerializedName("UseOldSystemConnector")
    @Expose
    private Long UseOldSystemConnector;

    /**
    * <p>压缩参数</p>
    */
    @SerializedName("ProgramArgsAfterGzip")
    @Expose
    private String ProgramArgsAfterGzip;

    /**
    * <p>checkpoint 超时时间</p><p>单位：秒</p>
    */
    @SerializedName("CheckpointTimeoutSecond")
    @Expose
    private Long CheckpointTimeoutSecond;

    /**
    * <p>checkpoint 间隔时间</p><p>单位：秒</p>
    */
    @SerializedName("CheckpointIntervalSecond")
    @Expose
    private Long CheckpointIntervalSecond;

    /**
    * <p>变量替换模式</p><p>枚举值：</p><ul><li>0： 表变量替换</li><li>1： SQL全局变量替换</li></ul><p>默认值：1</p>
    */
    @SerializedName("VariableReplaceMode")
    @Expose
    private Long VariableReplaceMode;

    /**
    * <p>user</p>
    */
    @SerializedName("OperatorName")
    @Expose
    private String OperatorName;

    /**
    * <p>配置更新范围 0=全量(默认) 1=仅开发 2=仅运维</p>
    */
    @SerializedName("ConfigScope")
    @Expose
    private Long ConfigScope;

    /**
    * <p>状态桶名字</p>
    */
    @SerializedName("StateCOSBucket")
    @Expose
    private String StateCOSBucket;

    /**
    * <p>Session集群SerialId</p>
    */
    @SerializedName("SessionClusterSerialId")
    @Expose
    private String SessionClusterSerialId;

    /**
    * <p>增量作业调度间隔(秒)</p>
    */
    @SerializedName("ScheduleInterval")
    @Expose
    private Long ScheduleInterval;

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
     * Get <p>主类</p> 
     * @return EntrypointClass <p>主类</p>
     */
    public String getEntrypointClass() {
        return this.EntrypointClass;
    }

    /**
     * Set <p>主类</p>
     * @param EntrypointClass <p>主类</p>
     */
    public void setEntrypointClass(String EntrypointClass) {
        this.EntrypointClass = EntrypointClass;
    }

    /**
     * Get <p>主类入参，需要区分下Sql作业配置，Jar作业配置，Python作业配置，具体参考下面的示例值</p> 
     * @return ProgramArgs <p>主类入参，需要区分下Sql作业配置，Jar作业配置，Python作业配置，具体参考下面的示例值</p>
     */
    public String getProgramArgs() {
        return this.ProgramArgs;
    }

    /**
     * Set <p>主类入参，需要区分下Sql作业配置，Jar作业配置，Python作业配置，具体参考下面的示例值</p>
     * @param ProgramArgs <p>主类入参，需要区分下Sql作业配置，Jar作业配置，Python作业配置，具体参考下面的示例值</p>
     */
    public void setProgramArgs(String ProgramArgs) {
        this.ProgramArgs = ProgramArgs;
    }

    /**
     * Get <p>备注</p> 
     * @return Remark <p>备注</p>
     */
    public String getRemark() {
        return this.Remark;
    }

    /**
     * Set <p>备注</p>
     * @param Remark <p>备注</p>
     */
    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    /**
     * Get <p>资源引用数组</p> 
     * @return ResourceRefs <p>资源引用数组</p>
     */
    public ResourceRef [] getResourceRefs() {
        return this.ResourceRefs;
    }

    /**
     * Set <p>资源引用数组</p>
     * @param ResourceRefs <p>资源引用数组</p>
     */
    public void setResourceRefs(ResourceRef [] ResourceRefs) {
        this.ResourceRefs = ResourceRefs;
    }

    /**
     * Get <p>作业默认并行度</p> 
     * @return DefaultParallelism <p>作业默认并行度</p>
     */
    public Long getDefaultParallelism() {
        return this.DefaultParallelism;
    }

    /**
     * Set <p>作业默认并行度</p>
     * @param DefaultParallelism <p>作业默认并行度</p>
     */
    public void setDefaultParallelism(Long DefaultParallelism) {
        this.DefaultParallelism = DefaultParallelism;
    }

    /**
     * Get <p>系统参数</p> 
     * @return Properties <p>系统参数</p>
     */
    public Property [] getProperties() {
        return this.Properties;
    }

    /**
     * Set <p>系统参数</p>
     * @param Properties <p>系统参数</p>
     */
    public void setProperties(Property [] Properties) {
        this.Properties = Properties;
    }

    /**
     * Get <p>1: 作业配置达到上限之后，自动删除可删除的最早版本</p> 
     * @return AutoDelete <p>1: 作业配置达到上限之后，自动删除可删除的最早版本</p>
     */
    public Long getAutoDelete() {
        return this.AutoDelete;
    }

    /**
     * Set <p>1: 作业配置达到上限之后，自动删除可删除的最早版本</p>
     * @param AutoDelete <p>1: 作业配置达到上限之后，自动删除可删除的最早版本</p>
     */
    public void setAutoDelete(Long AutoDelete) {
        this.AutoDelete = AutoDelete;
    }

    /**
     * Get <p>作业使用的 COS 存储桶名</p> 
     * @return COSBucket <p>作业使用的 COS 存储桶名</p>
     */
    public String getCOSBucket() {
        return this.COSBucket;
    }

    /**
     * Set <p>作业使用的 COS 存储桶名</p>
     * @param COSBucket <p>作业使用的 COS 存储桶名</p>
     */
    public void setCOSBucket(String COSBucket) {
        this.COSBucket = COSBucket;
    }

    /**
     * Get <p>是否采集作业日志</p> 
     * @return LogCollect <p>是否采集作业日志</p>
     */
    public Boolean getLogCollect() {
        return this.LogCollect;
    }

    /**
     * Set <p>是否采集作业日志</p>
     * @param LogCollect <p>是否采集作业日志</p>
     */
    public void setLogCollect(Boolean LogCollect) {
        this.LogCollect = LogCollect;
    }

    /**
     * Get <p>JobManager规格</p> 
     * @return JobManagerSpec <p>JobManager规格</p>
     */
    public Float getJobManagerSpec() {
        return this.JobManagerSpec;
    }

    /**
     * Set <p>JobManager规格</p>
     * @param JobManagerSpec <p>JobManager规格</p>
     */
    public void setJobManagerSpec(Float JobManagerSpec) {
        this.JobManagerSpec = JobManagerSpec;
    }

    /**
     * Get <p>TaskManager规格</p> 
     * @return TaskManagerSpec <p>TaskManager规格</p>
     */
    public Float getTaskManagerSpec() {
        return this.TaskManagerSpec;
    }

    /**
     * Set <p>TaskManager规格</p>
     * @param TaskManagerSpec <p>TaskManager规格</p>
     */
    public void setTaskManagerSpec(Float TaskManagerSpec) {
        this.TaskManagerSpec = TaskManagerSpec;
    }

    /**
     * Get <p>CLS日志集ID</p> 
     * @return ClsLogsetId <p>CLS日志集ID</p>
     */
    public String getClsLogsetId() {
        return this.ClsLogsetId;
    }

    /**
     * Set <p>CLS日志集ID</p>
     * @param ClsLogsetId <p>CLS日志集ID</p>
     */
    public void setClsLogsetId(String ClsLogsetId) {
        this.ClsLogsetId = ClsLogsetId;
    }

    /**
     * Get <p>CLS日志主题ID</p> 
     * @return ClsTopicId <p>CLS日志主题ID</p>
     */
    public String getClsTopicId() {
        return this.ClsTopicId;
    }

    /**
     * Set <p>CLS日志主题ID</p>
     * @param ClsTopicId <p>CLS日志主题ID</p>
     */
    public void setClsTopicId(String ClsTopicId) {
        this.ClsTopicId = ClsTopicId;
    }

    /**
     * Get <p>日志采集类型 2：CLS；3：COS</p> 
     * @return LogCollectType <p>日志采集类型 2：CLS；3：COS</p>
     */
    public Long getLogCollectType() {
        return this.LogCollectType;
    }

    /**
     * Set <p>日志采集类型 2：CLS；3：COS</p>
     * @param LogCollectType <p>日志采集类型 2：CLS；3：COS</p>
     */
    public void setLogCollectType(Long LogCollectType) {
        this.LogCollectType = LogCollectType;
    }

    /**
     * Get <p>pyflink作业运行时使用的python版本</p> 
     * @return PythonVersion <p>pyflink作业运行时使用的python版本</p>
     */
    public String getPythonVersion() {
        return this.PythonVersion;
    }

    /**
     * Set <p>pyflink作业运行时使用的python版本</p>
     * @param PythonVersion <p>pyflink作业运行时使用的python版本</p>
     */
    public void setPythonVersion(String PythonVersion) {
        this.PythonVersion = PythonVersion;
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
     * Get <p>日志级别</p> 
     * @return LogLevel <p>日志级别</p>
     */
    public String getLogLevel() {
        return this.LogLevel;
    }

    /**
     * Set <p>日志级别</p>
     * @param LogLevel <p>日志级别</p>
     */
    public void setLogLevel(String LogLevel) {
        this.LogLevel = LogLevel;
    }

    /**
     * Get <p>Oceanus 平台恢复作业开关 1:开启 -1: 关闭</p> 
     * @return AutoRecover <p>Oceanus 平台恢复作业开关 1:开启 -1: 关闭</p>
     */
    public Long getAutoRecover() {
        return this.AutoRecover;
    }

    /**
     * Set <p>Oceanus 平台恢复作业开关 1:开启 -1: 关闭</p>
     * @param AutoRecover <p>Oceanus 平台恢复作业开关 1:开启 -1: 关闭</p>
     */
    public void setAutoRecover(Long AutoRecover) {
        this.AutoRecover = AutoRecover;
    }

    /**
     * Get <p>类日志级别</p> 
     * @return ClazzLevels <p>类日志级别</p>
     */
    public ClazzLevel [] getClazzLevels() {
        return this.ClazzLevels;
    }

    /**
     * Set <p>类日志级别</p>
     * @param ClazzLevels <p>类日志级别</p>
     */
    public void setClazzLevels(ClazzLevel [] ClazzLevels) {
        this.ClazzLevels = ClazzLevels;
    }

    /**
     * Get <p>是否打开专家模式</p> 
     * @return ExpertModeOn <p>是否打开专家模式</p>
     */
    public Boolean getExpertModeOn() {
        return this.ExpertModeOn;
    }

    /**
     * Set <p>是否打开专家模式</p>
     * @param ExpertModeOn <p>是否打开专家模式</p>
     */
    public void setExpertModeOn(Boolean ExpertModeOn) {
        this.ExpertModeOn = ExpertModeOn;
    }

    /**
     * Get <p>专家模式的配置</p> 
     * @return ExpertModeConfiguration <p>专家模式的配置</p>
     */
    public ExpertModeConfiguration getExpertModeConfiguration() {
        return this.ExpertModeConfiguration;
    }

    /**
     * Set <p>专家模式的配置</p>
     * @param ExpertModeConfiguration <p>专家模式的配置</p>
     */
    public void setExpertModeConfiguration(ExpertModeConfiguration ExpertModeConfiguration) {
        this.ExpertModeConfiguration = ExpertModeConfiguration;
    }

    /**
     * Get <p>trace链路</p> 
     * @return TraceModeOn <p>trace链路</p>
     */
    public Boolean getTraceModeOn() {
        return this.TraceModeOn;
    }

    /**
     * Set <p>trace链路</p>
     * @param TraceModeOn <p>trace链路</p>
     */
    public void setTraceModeOn(Boolean TraceModeOn) {
        this.TraceModeOn = TraceModeOn;
    }

    /**
     * Get <p>trace链路配置</p> 
     * @return TraceModeConfiguration <p>trace链路配置</p>
     */
    public TraceModeConfiguration getTraceModeConfiguration() {
        return this.TraceModeConfiguration;
    }

    /**
     * Set <p>trace链路配置</p>
     * @param TraceModeConfiguration <p>trace链路配置</p>
     */
    public void setTraceModeConfiguration(TraceModeConfiguration TraceModeConfiguration) {
        this.TraceModeConfiguration = TraceModeConfiguration;
    }

    /**
     * Get <p>checkpoint保留个数</p> 
     * @return CheckpointRetainedNum <p>checkpoint保留个数</p>
     */
    public Long getCheckpointRetainedNum() {
        return this.CheckpointRetainedNum;
    }

    /**
     * Set <p>checkpoint保留个数</p>
     * @param CheckpointRetainedNum <p>checkpoint保留个数</p>
     */
    public void setCheckpointRetainedNum(Long CheckpointRetainedNum) {
        this.CheckpointRetainedNum = CheckpointRetainedNum;
    }

    /**
     * Get <p>算子拓扑图</p> 
     * @return JobGraph <p>算子拓扑图</p>
     */
    public JobGraph getJobGraph() {
        return this.JobGraph;
    }

    /**
     * Set <p>算子拓扑图</p>
     * @param JobGraph <p>算子拓扑图</p>
     */
    public void setJobGraph(JobGraph JobGraph) {
        this.JobGraph = JobGraph;
    }

    /**
     * Get <p>es索引名称</p> 
     * @return EsServerlessIndex <p>es索引名称</p>
     */
    public String getEsServerlessIndex() {
        return this.EsServerlessIndex;
    }

    /**
     * Set <p>es索引名称</p>
     * @param EsServerlessIndex <p>es索引名称</p>
     */
    public void setEsServerlessIndex(String EsServerlessIndex) {
        this.EsServerlessIndex = EsServerlessIndex;
    }

    /**
     * Get <p>es索引空间</p> 
     * @return EsServerlessSpace <p>es索引空间</p>
     */
    public String getEsServerlessSpace() {
        return this.EsServerlessSpace;
    }

    /**
     * Set <p>es索引空间</p>
     * @param EsServerlessSpace <p>es索引空间</p>
     */
    public void setEsServerlessSpace(String EsServerlessSpace) {
        this.EsServerlessSpace = EsServerlessSpace;
    }

    /**
     * Get <p>flink版本</p> 
     * @return FlinkVersion <p>flink版本</p>
     */
    public String getFlinkVersion() {
        return this.FlinkVersion;
    }

    /**
     * Set <p>flink版本</p>
     * @param FlinkVersion <p>flink版本</p>
     */
    public void setFlinkVersion(String FlinkVersion) {
        this.FlinkVersion = FlinkVersion;
    }

    /**
     * Get <p>JobManager cpu</p> 
     * @return JobManagerCpu <p>JobManager cpu</p>
     */
    public Float getJobManagerCpu() {
        return this.JobManagerCpu;
    }

    /**
     * Set <p>JobManager cpu</p>
     * @param JobManagerCpu <p>JobManager cpu</p>
     */
    public void setJobManagerCpu(Float JobManagerCpu) {
        this.JobManagerCpu = JobManagerCpu;
    }

    /**
     * Get <p>JobManager 内存</p> 
     * @return JobManagerMem <p>JobManager 内存</p>
     */
    public Float getJobManagerMem() {
        return this.JobManagerMem;
    }

    /**
     * Set <p>JobManager 内存</p>
     * @param JobManagerMem <p>JobManager 内存</p>
     */
    public void setJobManagerMem(Float JobManagerMem) {
        this.JobManagerMem = JobManagerMem;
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
     * Get <p>TaskManager cpu</p> 
     * @return TaskManagerCpu <p>TaskManager cpu</p>
     */
    public Float getTaskManagerCpu() {
        return this.TaskManagerCpu;
    }

    /**
     * Set <p>TaskManager cpu</p>
     * @param TaskManagerCpu <p>TaskManager cpu</p>
     */
    public void setTaskManagerCpu(Float TaskManagerCpu) {
        this.TaskManagerCpu = TaskManagerCpu;
    }

    /**
     * Get <p>TaskManager 内存</p> 
     * @return TaskManagerMem <p>TaskManager 内存</p>
     */
    public Float getTaskManagerMem() {
        return this.TaskManagerMem;
    }

    /**
     * Set <p>TaskManager 内存</p>
     * @param TaskManagerMem <p>TaskManager 内存</p>
     */
    public void setTaskManagerMem(Float TaskManagerMem) {
        this.TaskManagerMem = TaskManagerMem;
    }

    /**
     * Get <p>0=默认使用老的 1=使用新的</p> 
     * @return UseOldSystemConnector <p>0=默认使用老的 1=使用新的</p>
     */
    public Long getUseOldSystemConnector() {
        return this.UseOldSystemConnector;
    }

    /**
     * Set <p>0=默认使用老的 1=使用新的</p>
     * @param UseOldSystemConnector <p>0=默认使用老的 1=使用新的</p>
     */
    public void setUseOldSystemConnector(Long UseOldSystemConnector) {
        this.UseOldSystemConnector = UseOldSystemConnector;
    }

    /**
     * Get <p>压缩参数</p> 
     * @return ProgramArgsAfterGzip <p>压缩参数</p>
     */
    public String getProgramArgsAfterGzip() {
        return this.ProgramArgsAfterGzip;
    }

    /**
     * Set <p>压缩参数</p>
     * @param ProgramArgsAfterGzip <p>压缩参数</p>
     */
    public void setProgramArgsAfterGzip(String ProgramArgsAfterGzip) {
        this.ProgramArgsAfterGzip = ProgramArgsAfterGzip;
    }

    /**
     * Get <p>checkpoint 超时时间</p><p>单位：秒</p> 
     * @return CheckpointTimeoutSecond <p>checkpoint 超时时间</p><p>单位：秒</p>
     */
    public Long getCheckpointTimeoutSecond() {
        return this.CheckpointTimeoutSecond;
    }

    /**
     * Set <p>checkpoint 超时时间</p><p>单位：秒</p>
     * @param CheckpointTimeoutSecond <p>checkpoint 超时时间</p><p>单位：秒</p>
     */
    public void setCheckpointTimeoutSecond(Long CheckpointTimeoutSecond) {
        this.CheckpointTimeoutSecond = CheckpointTimeoutSecond;
    }

    /**
     * Get <p>checkpoint 间隔时间</p><p>单位：秒</p> 
     * @return CheckpointIntervalSecond <p>checkpoint 间隔时间</p><p>单位：秒</p>
     */
    public Long getCheckpointIntervalSecond() {
        return this.CheckpointIntervalSecond;
    }

    /**
     * Set <p>checkpoint 间隔时间</p><p>单位：秒</p>
     * @param CheckpointIntervalSecond <p>checkpoint 间隔时间</p><p>单位：秒</p>
     */
    public void setCheckpointIntervalSecond(Long CheckpointIntervalSecond) {
        this.CheckpointIntervalSecond = CheckpointIntervalSecond;
    }

    /**
     * Get <p>变量替换模式</p><p>枚举值：</p><ul><li>0： 表变量替换</li><li>1： SQL全局变量替换</li></ul><p>默认值：1</p> 
     * @return VariableReplaceMode <p>变量替换模式</p><p>枚举值：</p><ul><li>0： 表变量替换</li><li>1： SQL全局变量替换</li></ul><p>默认值：1</p>
     */
    public Long getVariableReplaceMode() {
        return this.VariableReplaceMode;
    }

    /**
     * Set <p>变量替换模式</p><p>枚举值：</p><ul><li>0： 表变量替换</li><li>1： SQL全局变量替换</li></ul><p>默认值：1</p>
     * @param VariableReplaceMode <p>变量替换模式</p><p>枚举值：</p><ul><li>0： 表变量替换</li><li>1： SQL全局变量替换</li></ul><p>默认值：1</p>
     */
    public void setVariableReplaceMode(Long VariableReplaceMode) {
        this.VariableReplaceMode = VariableReplaceMode;
    }

    /**
     * Get <p>user</p> 
     * @return OperatorName <p>user</p>
     */
    public String getOperatorName() {
        return this.OperatorName;
    }

    /**
     * Set <p>user</p>
     * @param OperatorName <p>user</p>
     */
    public void setOperatorName(String OperatorName) {
        this.OperatorName = OperatorName;
    }

    /**
     * Get <p>配置更新范围 0=全量(默认) 1=仅开发 2=仅运维</p> 
     * @return ConfigScope <p>配置更新范围 0=全量(默认) 1=仅开发 2=仅运维</p>
     */
    public Long getConfigScope() {
        return this.ConfigScope;
    }

    /**
     * Set <p>配置更新范围 0=全量(默认) 1=仅开发 2=仅运维</p>
     * @param ConfigScope <p>配置更新范围 0=全量(默认) 1=仅开发 2=仅运维</p>
     */
    public void setConfigScope(Long ConfigScope) {
        this.ConfigScope = ConfigScope;
    }

    /**
     * Get <p>状态桶名字</p> 
     * @return StateCOSBucket <p>状态桶名字</p>
     */
    public String getStateCOSBucket() {
        return this.StateCOSBucket;
    }

    /**
     * Set <p>状态桶名字</p>
     * @param StateCOSBucket <p>状态桶名字</p>
     */
    public void setStateCOSBucket(String StateCOSBucket) {
        this.StateCOSBucket = StateCOSBucket;
    }

    /**
     * Get <p>Session集群SerialId</p> 
     * @return SessionClusterSerialId <p>Session集群SerialId</p>
     */
    public String getSessionClusterSerialId() {
        return this.SessionClusterSerialId;
    }

    /**
     * Set <p>Session集群SerialId</p>
     * @param SessionClusterSerialId <p>Session集群SerialId</p>
     */
    public void setSessionClusterSerialId(String SessionClusterSerialId) {
        this.SessionClusterSerialId = SessionClusterSerialId;
    }

    /**
     * Get <p>增量作业调度间隔(秒)</p> 
     * @return ScheduleInterval <p>增量作业调度间隔(秒)</p>
     */
    public Long getScheduleInterval() {
        return this.ScheduleInterval;
    }

    /**
     * Set <p>增量作业调度间隔(秒)</p>
     * @param ScheduleInterval <p>增量作业调度间隔(秒)</p>
     */
    public void setScheduleInterval(Long ScheduleInterval) {
        this.ScheduleInterval = ScheduleInterval;
    }

    public CreateJobConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateJobConfigRequest(CreateJobConfigRequest source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.EntrypointClass != null) {
            this.EntrypointClass = new String(source.EntrypointClass);
        }
        if (source.ProgramArgs != null) {
            this.ProgramArgs = new String(source.ProgramArgs);
        }
        if (source.Remark != null) {
            this.Remark = new String(source.Remark);
        }
        if (source.ResourceRefs != null) {
            this.ResourceRefs = new ResourceRef[source.ResourceRefs.length];
            for (int i = 0; i < source.ResourceRefs.length; i++) {
                this.ResourceRefs[i] = new ResourceRef(source.ResourceRefs[i]);
            }
        }
        if (source.DefaultParallelism != null) {
            this.DefaultParallelism = new Long(source.DefaultParallelism);
        }
        if (source.Properties != null) {
            this.Properties = new Property[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new Property(source.Properties[i]);
            }
        }
        if (source.AutoDelete != null) {
            this.AutoDelete = new Long(source.AutoDelete);
        }
        if (source.COSBucket != null) {
            this.COSBucket = new String(source.COSBucket);
        }
        if (source.LogCollect != null) {
            this.LogCollect = new Boolean(source.LogCollect);
        }
        if (source.JobManagerSpec != null) {
            this.JobManagerSpec = new Float(source.JobManagerSpec);
        }
        if (source.TaskManagerSpec != null) {
            this.TaskManagerSpec = new Float(source.TaskManagerSpec);
        }
        if (source.ClsLogsetId != null) {
            this.ClsLogsetId = new String(source.ClsLogsetId);
        }
        if (source.ClsTopicId != null) {
            this.ClsTopicId = new String(source.ClsTopicId);
        }
        if (source.LogCollectType != null) {
            this.LogCollectType = new Long(source.LogCollectType);
        }
        if (source.PythonVersion != null) {
            this.PythonVersion = new String(source.PythonVersion);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.LogLevel != null) {
            this.LogLevel = new String(source.LogLevel);
        }
        if (source.AutoRecover != null) {
            this.AutoRecover = new Long(source.AutoRecover);
        }
        if (source.ClazzLevels != null) {
            this.ClazzLevels = new ClazzLevel[source.ClazzLevels.length];
            for (int i = 0; i < source.ClazzLevels.length; i++) {
                this.ClazzLevels[i] = new ClazzLevel(source.ClazzLevels[i]);
            }
        }
        if (source.ExpertModeOn != null) {
            this.ExpertModeOn = new Boolean(source.ExpertModeOn);
        }
        if (source.ExpertModeConfiguration != null) {
            this.ExpertModeConfiguration = new ExpertModeConfiguration(source.ExpertModeConfiguration);
        }
        if (source.TraceModeOn != null) {
            this.TraceModeOn = new Boolean(source.TraceModeOn);
        }
        if (source.TraceModeConfiguration != null) {
            this.TraceModeConfiguration = new TraceModeConfiguration(source.TraceModeConfiguration);
        }
        if (source.CheckpointRetainedNum != null) {
            this.CheckpointRetainedNum = new Long(source.CheckpointRetainedNum);
        }
        if (source.JobGraph != null) {
            this.JobGraph = new JobGraph(source.JobGraph);
        }
        if (source.EsServerlessIndex != null) {
            this.EsServerlessIndex = new String(source.EsServerlessIndex);
        }
        if (source.EsServerlessSpace != null) {
            this.EsServerlessSpace = new String(source.EsServerlessSpace);
        }
        if (source.FlinkVersion != null) {
            this.FlinkVersion = new String(source.FlinkVersion);
        }
        if (source.JobManagerCpu != null) {
            this.JobManagerCpu = new Float(source.JobManagerCpu);
        }
        if (source.JobManagerMem != null) {
            this.JobManagerMem = new Float(source.JobManagerMem);
        }
        if (source.JdkVersion != null) {
            this.JdkVersion = new String(source.JdkVersion);
        }
        if (source.TaskManagerCpu != null) {
            this.TaskManagerCpu = new Float(source.TaskManagerCpu);
        }
        if (source.TaskManagerMem != null) {
            this.TaskManagerMem = new Float(source.TaskManagerMem);
        }
        if (source.UseOldSystemConnector != null) {
            this.UseOldSystemConnector = new Long(source.UseOldSystemConnector);
        }
        if (source.ProgramArgsAfterGzip != null) {
            this.ProgramArgsAfterGzip = new String(source.ProgramArgsAfterGzip);
        }
        if (source.CheckpointTimeoutSecond != null) {
            this.CheckpointTimeoutSecond = new Long(source.CheckpointTimeoutSecond);
        }
        if (source.CheckpointIntervalSecond != null) {
            this.CheckpointIntervalSecond = new Long(source.CheckpointIntervalSecond);
        }
        if (source.VariableReplaceMode != null) {
            this.VariableReplaceMode = new Long(source.VariableReplaceMode);
        }
        if (source.OperatorName != null) {
            this.OperatorName = new String(source.OperatorName);
        }
        if (source.ConfigScope != null) {
            this.ConfigScope = new Long(source.ConfigScope);
        }
        if (source.StateCOSBucket != null) {
            this.StateCOSBucket = new String(source.StateCOSBucket);
        }
        if (source.SessionClusterSerialId != null) {
            this.SessionClusterSerialId = new String(source.SessionClusterSerialId);
        }
        if (source.ScheduleInterval != null) {
            this.ScheduleInterval = new Long(source.ScheduleInterval);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "EntrypointClass", this.EntrypointClass);
        this.setParamSimple(map, prefix + "ProgramArgs", this.ProgramArgs);
        this.setParamSimple(map, prefix + "Remark", this.Remark);
        this.setParamArrayObj(map, prefix + "ResourceRefs.", this.ResourceRefs);
        this.setParamSimple(map, prefix + "DefaultParallelism", this.DefaultParallelism);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);
        this.setParamSimple(map, prefix + "AutoDelete", this.AutoDelete);
        this.setParamSimple(map, prefix + "COSBucket", this.COSBucket);
        this.setParamSimple(map, prefix + "LogCollect", this.LogCollect);
        this.setParamSimple(map, prefix + "JobManagerSpec", this.JobManagerSpec);
        this.setParamSimple(map, prefix + "TaskManagerSpec", this.TaskManagerSpec);
        this.setParamSimple(map, prefix + "ClsLogsetId", this.ClsLogsetId);
        this.setParamSimple(map, prefix + "ClsTopicId", this.ClsTopicId);
        this.setParamSimple(map, prefix + "LogCollectType", this.LogCollectType);
        this.setParamSimple(map, prefix + "PythonVersion", this.PythonVersion);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamSimple(map, prefix + "LogLevel", this.LogLevel);
        this.setParamSimple(map, prefix + "AutoRecover", this.AutoRecover);
        this.setParamArrayObj(map, prefix + "ClazzLevels.", this.ClazzLevels);
        this.setParamSimple(map, prefix + "ExpertModeOn", this.ExpertModeOn);
        this.setParamObj(map, prefix + "ExpertModeConfiguration.", this.ExpertModeConfiguration);
        this.setParamSimple(map, prefix + "TraceModeOn", this.TraceModeOn);
        this.setParamObj(map, prefix + "TraceModeConfiguration.", this.TraceModeConfiguration);
        this.setParamSimple(map, prefix + "CheckpointRetainedNum", this.CheckpointRetainedNum);
        this.setParamObj(map, prefix + "JobGraph.", this.JobGraph);
        this.setParamSimple(map, prefix + "EsServerlessIndex", this.EsServerlessIndex);
        this.setParamSimple(map, prefix + "EsServerlessSpace", this.EsServerlessSpace);
        this.setParamSimple(map, prefix + "FlinkVersion", this.FlinkVersion);
        this.setParamSimple(map, prefix + "JobManagerCpu", this.JobManagerCpu);
        this.setParamSimple(map, prefix + "JobManagerMem", this.JobManagerMem);
        this.setParamSimple(map, prefix + "JdkVersion", this.JdkVersion);
        this.setParamSimple(map, prefix + "TaskManagerCpu", this.TaskManagerCpu);
        this.setParamSimple(map, prefix + "TaskManagerMem", this.TaskManagerMem);
        this.setParamSimple(map, prefix + "UseOldSystemConnector", this.UseOldSystemConnector);
        this.setParamSimple(map, prefix + "ProgramArgsAfterGzip", this.ProgramArgsAfterGzip);
        this.setParamSimple(map, prefix + "CheckpointTimeoutSecond", this.CheckpointTimeoutSecond);
        this.setParamSimple(map, prefix + "CheckpointIntervalSecond", this.CheckpointIntervalSecond);
        this.setParamSimple(map, prefix + "VariableReplaceMode", this.VariableReplaceMode);
        this.setParamSimple(map, prefix + "OperatorName", this.OperatorName);
        this.setParamSimple(map, prefix + "ConfigScope", this.ConfigScope);
        this.setParamSimple(map, prefix + "StateCOSBucket", this.StateCOSBucket);
        this.setParamSimple(map, prefix + "SessionClusterSerialId", this.SessionClusterSerialId);
        this.setParamSimple(map, prefix + "ScheduleInterval", this.ScheduleInterval);

    }
}

