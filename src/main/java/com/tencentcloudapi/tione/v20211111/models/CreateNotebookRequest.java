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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateNotebookRequest extends AbstractModel {

    /**
    * <p>名称。不超过60个字符，仅支持中英文、数字、下划线&quot;_&quot;、短横&quot;-&quot;，只能以中英文、数字开头</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>计算资源付费模式 ，可选值为：<br>PREPAID：预付费，即包年包月<br>POSTPAID_BY_HOUR：按小时后付费</p>
    */
    @SerializedName("ChargeType")
    @Expose
    private String ChargeType;

    /**
    * <p>计算资源配置</p>
    */
    @SerializedName("ResourceConf")
    @Expose
    private ResourceConf ResourceConf;

    /**
    * <p>是否上报日志</p>
    */
    @SerializedName("LogEnable")
    @Expose
    private Boolean LogEnable;

    /**
    * <p>是否ROOT权限</p>
    */
    @SerializedName("RootAccess")
    @Expose
    private Boolean RootAccess;

    /**
    * <p>是否自动停止</p>
    */
    @SerializedName("AutoStopping")
    @Expose
    private Boolean AutoStopping;

    /**
    * <p>是否访问公网</p>
    */
    @SerializedName("DirectInternetAccess")
    @Expose
    private Boolean DirectInternetAccess;

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>资源组ID(for预付费)</p>
    */
    @SerializedName("ResourceGroupId")
    @Expose
    private String ResourceGroupId;

    /**
    * <p>Vpc-Id</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网Id</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>存储的类型。取值包含：<br>FREE：预付费的免费存储<br>CLOUD_PREMIUM：高性能云硬盘<br>CLOUD_SSD：SSD云硬盘<br>CFS：CFS存储<br>CFS_TURBO：CFS Turbo存储<br>GooseFSx：GooseFSx存储</p>
    */
    @SerializedName("VolumeSourceType")
    @Expose
    private String VolumeSourceType;

    /**
    * <p>云硬盘存储卷大小，单位GB</p>
    */
    @SerializedName("VolumeSizeInGB")
    @Expose
    private Long VolumeSizeInGB;

    /**
    * <p>CFS存储的配置</p>
    */
    @SerializedName("VolumeSourceCFS")
    @Expose
    private CFSConfig VolumeSourceCFS;

    /**
    * <p>日志配置</p>
    */
    @SerializedName("LogConfig")
    @Expose
    private LogConfig LogConfig;

    /**
    * <p>生命周期脚本的ID</p>
    */
    @SerializedName("LifecycleScriptId")
    @Expose
    private String LifecycleScriptId;

    /**
    * <p>默认GIT存储库的ID</p>
    */
    @SerializedName("DefaultCodeRepoId")
    @Expose
    private String DefaultCodeRepoId;

    /**
    * <p>其他GIT存储库的ID，最多3个</p>
    */
    @SerializedName("AdditionalCodeRepoIds")
    @Expose
    private String [] AdditionalCodeRepoIds;

    /**
    * <p>自动停止时间，单位小时</p>
    */
    @SerializedName("AutomaticStopTime")
    @Expose
    private Long AutomaticStopTime;

    /**
    * <p>标签配置</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>数据存储挂载配置</p>
    */
    @SerializedName("DataConfigs")
    @Expose
    private DataConfig [] DataConfigs;

    /**
    * <p>镜像信息</p>
    */
    @SerializedName("ImageInfo")
    @Expose
    private ImageInfo ImageInfo;

    /**
    * <p>镜像类型，包括SYSTEM、TCR、CCR</p>
    */
    @SerializedName("ImageType")
    @Expose
    private String ImageType;

    /**
    * <p>SSH配置信息</p>
    */
    @SerializedName("SSHConfig")
    @Expose
    private SSHConfig SSHConfig;

    /**
    * <p>GooseFS存储配置</p>
    */
    @SerializedName("VolumeSourceGooseFS")
    @Expose
    private GooseFS VolumeSourceGooseFS;

    /**
    * <p>自定义环境变量</p>
    */
    @SerializedName("Envs")
    @Expose
    private EnvVar [] Envs;

    /**
    * <p>暴露开发机服务端口信息</p>
    */
    @SerializedName("ExposePortConfig")
    @Expose
    private ExposePortConfig ExposePortConfig;

    /**
    * <p>系统盘信息</p>
    */
    @SerializedName("SystemDiskConfig")
    @Expose
    private SystemDiskConfig SystemDiskConfig;

    /**
    * <p>描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Isaac Sim GUI 配置</p>
    */
    @SerializedName("IsaacSimConfig")
    @Expose
    private IsaacSimConfig IsaacSimConfig;

    /**
    * <p>开发机 worker 配置</p>
    */
    @SerializedName("WorkerConfig")
    @Expose
    private WorkerConfig WorkerConfig;

    /**
    * <p>资源供应属性</p>
    */
    @SerializedName("ResourceSupplyAttribute")
    @Expose
    private ResourceSupplyAttribute ResourceSupplyAttribute;

    /**
    * <p>队列ID</p>
    */
    @SerializedName("Queues")
    @Expose
    private String [] Queues;

    /**
     * Get <p>名称。不超过60个字符，仅支持中英文、数字、下划线&quot;_&quot;、短横&quot;-&quot;，只能以中英文、数字开头</p> 
     * @return Name <p>名称。不超过60个字符，仅支持中英文、数字、下划线&quot;_&quot;、短横&quot;-&quot;，只能以中英文、数字开头</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>名称。不超过60个字符，仅支持中英文、数字、下划线&quot;_&quot;、短横&quot;-&quot;，只能以中英文、数字开头</p>
     * @param Name <p>名称。不超过60个字符，仅支持中英文、数字、下划线&quot;_&quot;、短横&quot;-&quot;，只能以中英文、数字开头</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>计算资源付费模式 ，可选值为：<br>PREPAID：预付费，即包年包月<br>POSTPAID_BY_HOUR：按小时后付费</p> 
     * @return ChargeType <p>计算资源付费模式 ，可选值为：<br>PREPAID：预付费，即包年包月<br>POSTPAID_BY_HOUR：按小时后付费</p>
     */
    public String getChargeType() {
        return this.ChargeType;
    }

    /**
     * Set <p>计算资源付费模式 ，可选值为：<br>PREPAID：预付费，即包年包月<br>POSTPAID_BY_HOUR：按小时后付费</p>
     * @param ChargeType <p>计算资源付费模式 ，可选值为：<br>PREPAID：预付费，即包年包月<br>POSTPAID_BY_HOUR：按小时后付费</p>
     */
    public void setChargeType(String ChargeType) {
        this.ChargeType = ChargeType;
    }

    /**
     * Get <p>计算资源配置</p> 
     * @return ResourceConf <p>计算资源配置</p>
     */
    public ResourceConf getResourceConf() {
        return this.ResourceConf;
    }

    /**
     * Set <p>计算资源配置</p>
     * @param ResourceConf <p>计算资源配置</p>
     */
    public void setResourceConf(ResourceConf ResourceConf) {
        this.ResourceConf = ResourceConf;
    }

    /**
     * Get <p>是否上报日志</p> 
     * @return LogEnable <p>是否上报日志</p>
     */
    public Boolean getLogEnable() {
        return this.LogEnable;
    }

    /**
     * Set <p>是否上报日志</p>
     * @param LogEnable <p>是否上报日志</p>
     */
    public void setLogEnable(Boolean LogEnable) {
        this.LogEnable = LogEnable;
    }

    /**
     * Get <p>是否ROOT权限</p> 
     * @return RootAccess <p>是否ROOT权限</p>
     */
    public Boolean getRootAccess() {
        return this.RootAccess;
    }

    /**
     * Set <p>是否ROOT权限</p>
     * @param RootAccess <p>是否ROOT权限</p>
     */
    public void setRootAccess(Boolean RootAccess) {
        this.RootAccess = RootAccess;
    }

    /**
     * Get <p>是否自动停止</p> 
     * @return AutoStopping <p>是否自动停止</p>
     */
    public Boolean getAutoStopping() {
        return this.AutoStopping;
    }

    /**
     * Set <p>是否自动停止</p>
     * @param AutoStopping <p>是否自动停止</p>
     */
    public void setAutoStopping(Boolean AutoStopping) {
        this.AutoStopping = AutoStopping;
    }

    /**
     * Get <p>是否访问公网</p> 
     * @return DirectInternetAccess <p>是否访问公网</p>
     */
    public Boolean getDirectInternetAccess() {
        return this.DirectInternetAccess;
    }

    /**
     * Set <p>是否访问公网</p>
     * @param DirectInternetAccess <p>是否访问公网</p>
     */
    public void setDirectInternetAccess(Boolean DirectInternetAccess) {
        this.DirectInternetAccess = DirectInternetAccess;
    }

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get <p>资源组ID(for预付费)</p> 
     * @return ResourceGroupId <p>资源组ID(for预付费)</p>
     */
    public String getResourceGroupId() {
        return this.ResourceGroupId;
    }

    /**
     * Set <p>资源组ID(for预付费)</p>
     * @param ResourceGroupId <p>资源组ID(for预付费)</p>
     */
    public void setResourceGroupId(String ResourceGroupId) {
        this.ResourceGroupId = ResourceGroupId;
    }

    /**
     * Get <p>Vpc-Id</p> 
     * @return VpcId <p>Vpc-Id</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>Vpc-Id</p>
     * @param VpcId <p>Vpc-Id</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网Id</p> 
     * @return SubnetId <p>子网Id</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网Id</p>
     * @param SubnetId <p>子网Id</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>存储的类型。取值包含：<br>FREE：预付费的免费存储<br>CLOUD_PREMIUM：高性能云硬盘<br>CLOUD_SSD：SSD云硬盘<br>CFS：CFS存储<br>CFS_TURBO：CFS Turbo存储<br>GooseFSx：GooseFSx存储</p> 
     * @return VolumeSourceType <p>存储的类型。取值包含：<br>FREE：预付费的免费存储<br>CLOUD_PREMIUM：高性能云硬盘<br>CLOUD_SSD：SSD云硬盘<br>CFS：CFS存储<br>CFS_TURBO：CFS Turbo存储<br>GooseFSx：GooseFSx存储</p>
     */
    public String getVolumeSourceType() {
        return this.VolumeSourceType;
    }

    /**
     * Set <p>存储的类型。取值包含：<br>FREE：预付费的免费存储<br>CLOUD_PREMIUM：高性能云硬盘<br>CLOUD_SSD：SSD云硬盘<br>CFS：CFS存储<br>CFS_TURBO：CFS Turbo存储<br>GooseFSx：GooseFSx存储</p>
     * @param VolumeSourceType <p>存储的类型。取值包含：<br>FREE：预付费的免费存储<br>CLOUD_PREMIUM：高性能云硬盘<br>CLOUD_SSD：SSD云硬盘<br>CFS：CFS存储<br>CFS_TURBO：CFS Turbo存储<br>GooseFSx：GooseFSx存储</p>
     */
    public void setVolumeSourceType(String VolumeSourceType) {
        this.VolumeSourceType = VolumeSourceType;
    }

    /**
     * Get <p>云硬盘存储卷大小，单位GB</p> 
     * @return VolumeSizeInGB <p>云硬盘存储卷大小，单位GB</p>
     */
    public Long getVolumeSizeInGB() {
        return this.VolumeSizeInGB;
    }

    /**
     * Set <p>云硬盘存储卷大小，单位GB</p>
     * @param VolumeSizeInGB <p>云硬盘存储卷大小，单位GB</p>
     */
    public void setVolumeSizeInGB(Long VolumeSizeInGB) {
        this.VolumeSizeInGB = VolumeSizeInGB;
    }

    /**
     * Get <p>CFS存储的配置</p> 
     * @return VolumeSourceCFS <p>CFS存储的配置</p>
     */
    public CFSConfig getVolumeSourceCFS() {
        return this.VolumeSourceCFS;
    }

    /**
     * Set <p>CFS存储的配置</p>
     * @param VolumeSourceCFS <p>CFS存储的配置</p>
     */
    public void setVolumeSourceCFS(CFSConfig VolumeSourceCFS) {
        this.VolumeSourceCFS = VolumeSourceCFS;
    }

    /**
     * Get <p>日志配置</p> 
     * @return LogConfig <p>日志配置</p>
     */
    public LogConfig getLogConfig() {
        return this.LogConfig;
    }

    /**
     * Set <p>日志配置</p>
     * @param LogConfig <p>日志配置</p>
     */
    public void setLogConfig(LogConfig LogConfig) {
        this.LogConfig = LogConfig;
    }

    /**
     * Get <p>生命周期脚本的ID</p> 
     * @return LifecycleScriptId <p>生命周期脚本的ID</p>
     */
    public String getLifecycleScriptId() {
        return this.LifecycleScriptId;
    }

    /**
     * Set <p>生命周期脚本的ID</p>
     * @param LifecycleScriptId <p>生命周期脚本的ID</p>
     */
    public void setLifecycleScriptId(String LifecycleScriptId) {
        this.LifecycleScriptId = LifecycleScriptId;
    }

    /**
     * Get <p>默认GIT存储库的ID</p> 
     * @return DefaultCodeRepoId <p>默认GIT存储库的ID</p>
     */
    public String getDefaultCodeRepoId() {
        return this.DefaultCodeRepoId;
    }

    /**
     * Set <p>默认GIT存储库的ID</p>
     * @param DefaultCodeRepoId <p>默认GIT存储库的ID</p>
     */
    public void setDefaultCodeRepoId(String DefaultCodeRepoId) {
        this.DefaultCodeRepoId = DefaultCodeRepoId;
    }

    /**
     * Get <p>其他GIT存储库的ID，最多3个</p> 
     * @return AdditionalCodeRepoIds <p>其他GIT存储库的ID，最多3个</p>
     */
    public String [] getAdditionalCodeRepoIds() {
        return this.AdditionalCodeRepoIds;
    }

    /**
     * Set <p>其他GIT存储库的ID，最多3个</p>
     * @param AdditionalCodeRepoIds <p>其他GIT存储库的ID，最多3个</p>
     */
    public void setAdditionalCodeRepoIds(String [] AdditionalCodeRepoIds) {
        this.AdditionalCodeRepoIds = AdditionalCodeRepoIds;
    }

    /**
     * Get <p>自动停止时间，单位小时</p> 
     * @return AutomaticStopTime <p>自动停止时间，单位小时</p>
     */
    public Long getAutomaticStopTime() {
        return this.AutomaticStopTime;
    }

    /**
     * Set <p>自动停止时间，单位小时</p>
     * @param AutomaticStopTime <p>自动停止时间，单位小时</p>
     */
    public void setAutomaticStopTime(Long AutomaticStopTime) {
        this.AutomaticStopTime = AutomaticStopTime;
    }

    /**
     * Get <p>标签配置</p> 
     * @return Tags <p>标签配置</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签配置</p>
     * @param Tags <p>标签配置</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>数据存储挂载配置</p> 
     * @return DataConfigs <p>数据存储挂载配置</p>
     */
    public DataConfig [] getDataConfigs() {
        return this.DataConfigs;
    }

    /**
     * Set <p>数据存储挂载配置</p>
     * @param DataConfigs <p>数据存储挂载配置</p>
     */
    public void setDataConfigs(DataConfig [] DataConfigs) {
        this.DataConfigs = DataConfigs;
    }

    /**
     * Get <p>镜像信息</p> 
     * @return ImageInfo <p>镜像信息</p>
     */
    public ImageInfo getImageInfo() {
        return this.ImageInfo;
    }

    /**
     * Set <p>镜像信息</p>
     * @param ImageInfo <p>镜像信息</p>
     */
    public void setImageInfo(ImageInfo ImageInfo) {
        this.ImageInfo = ImageInfo;
    }

    /**
     * Get <p>镜像类型，包括SYSTEM、TCR、CCR</p> 
     * @return ImageType <p>镜像类型，包括SYSTEM、TCR、CCR</p>
     */
    public String getImageType() {
        return this.ImageType;
    }

    /**
     * Set <p>镜像类型，包括SYSTEM、TCR、CCR</p>
     * @param ImageType <p>镜像类型，包括SYSTEM、TCR、CCR</p>
     */
    public void setImageType(String ImageType) {
        this.ImageType = ImageType;
    }

    /**
     * Get <p>SSH配置信息</p> 
     * @return SSHConfig <p>SSH配置信息</p>
     */
    public SSHConfig getSSHConfig() {
        return this.SSHConfig;
    }

    /**
     * Set <p>SSH配置信息</p>
     * @param SSHConfig <p>SSH配置信息</p>
     */
    public void setSSHConfig(SSHConfig SSHConfig) {
        this.SSHConfig = SSHConfig;
    }

    /**
     * Get <p>GooseFS存储配置</p> 
     * @return VolumeSourceGooseFS <p>GooseFS存储配置</p>
     */
    public GooseFS getVolumeSourceGooseFS() {
        return this.VolumeSourceGooseFS;
    }

    /**
     * Set <p>GooseFS存储配置</p>
     * @param VolumeSourceGooseFS <p>GooseFS存储配置</p>
     */
    public void setVolumeSourceGooseFS(GooseFS VolumeSourceGooseFS) {
        this.VolumeSourceGooseFS = VolumeSourceGooseFS;
    }

    /**
     * Get <p>自定义环境变量</p> 
     * @return Envs <p>自定义环境变量</p>
     */
    public EnvVar [] getEnvs() {
        return this.Envs;
    }

    /**
     * Set <p>自定义环境变量</p>
     * @param Envs <p>自定义环境变量</p>
     */
    public void setEnvs(EnvVar [] Envs) {
        this.Envs = Envs;
    }

    /**
     * Get <p>暴露开发机服务端口信息</p> 
     * @return ExposePortConfig <p>暴露开发机服务端口信息</p>
     */
    public ExposePortConfig getExposePortConfig() {
        return this.ExposePortConfig;
    }

    /**
     * Set <p>暴露开发机服务端口信息</p>
     * @param ExposePortConfig <p>暴露开发机服务端口信息</p>
     */
    public void setExposePortConfig(ExposePortConfig ExposePortConfig) {
        this.ExposePortConfig = ExposePortConfig;
    }

    /**
     * Get <p>系统盘信息</p> 
     * @return SystemDiskConfig <p>系统盘信息</p>
     */
    public SystemDiskConfig getSystemDiskConfig() {
        return this.SystemDiskConfig;
    }

    /**
     * Set <p>系统盘信息</p>
     * @param SystemDiskConfig <p>系统盘信息</p>
     */
    public void setSystemDiskConfig(SystemDiskConfig SystemDiskConfig) {
        this.SystemDiskConfig = SystemDiskConfig;
    }

    /**
     * Get <p>描述</p> 
     * @return Description <p>描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述</p>
     * @param Description <p>描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Isaac Sim GUI 配置</p> 
     * @return IsaacSimConfig <p>Isaac Sim GUI 配置</p>
     */
    public IsaacSimConfig getIsaacSimConfig() {
        return this.IsaacSimConfig;
    }

    /**
     * Set <p>Isaac Sim GUI 配置</p>
     * @param IsaacSimConfig <p>Isaac Sim GUI 配置</p>
     */
    public void setIsaacSimConfig(IsaacSimConfig IsaacSimConfig) {
        this.IsaacSimConfig = IsaacSimConfig;
    }

    /**
     * Get <p>开发机 worker 配置</p> 
     * @return WorkerConfig <p>开发机 worker 配置</p>
     */
    public WorkerConfig getWorkerConfig() {
        return this.WorkerConfig;
    }

    /**
     * Set <p>开发机 worker 配置</p>
     * @param WorkerConfig <p>开发机 worker 配置</p>
     */
    public void setWorkerConfig(WorkerConfig WorkerConfig) {
        this.WorkerConfig = WorkerConfig;
    }

    /**
     * Get <p>资源供应属性</p> 
     * @return ResourceSupplyAttribute <p>资源供应属性</p>
     */
    public ResourceSupplyAttribute getResourceSupplyAttribute() {
        return this.ResourceSupplyAttribute;
    }

    /**
     * Set <p>资源供应属性</p>
     * @param ResourceSupplyAttribute <p>资源供应属性</p>
     */
    public void setResourceSupplyAttribute(ResourceSupplyAttribute ResourceSupplyAttribute) {
        this.ResourceSupplyAttribute = ResourceSupplyAttribute;
    }

    /**
     * Get <p>队列ID</p> 
     * @return Queues <p>队列ID</p>
     */
    public String [] getQueues() {
        return this.Queues;
    }

    /**
     * Set <p>队列ID</p>
     * @param Queues <p>队列ID</p>
     */
    public void setQueues(String [] Queues) {
        this.Queues = Queues;
    }

    public CreateNotebookRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateNotebookRequest(CreateNotebookRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ChargeType != null) {
            this.ChargeType = new String(source.ChargeType);
        }
        if (source.ResourceConf != null) {
            this.ResourceConf = new ResourceConf(source.ResourceConf);
        }
        if (source.LogEnable != null) {
            this.LogEnable = new Boolean(source.LogEnable);
        }
        if (source.RootAccess != null) {
            this.RootAccess = new Boolean(source.RootAccess);
        }
        if (source.AutoStopping != null) {
            this.AutoStopping = new Boolean(source.AutoStopping);
        }
        if (source.DirectInternetAccess != null) {
            this.DirectInternetAccess = new Boolean(source.DirectInternetAccess);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.ResourceGroupId != null) {
            this.ResourceGroupId = new String(source.ResourceGroupId);
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.VolumeSourceType != null) {
            this.VolumeSourceType = new String(source.VolumeSourceType);
        }
        if (source.VolumeSizeInGB != null) {
            this.VolumeSizeInGB = new Long(source.VolumeSizeInGB);
        }
        if (source.VolumeSourceCFS != null) {
            this.VolumeSourceCFS = new CFSConfig(source.VolumeSourceCFS);
        }
        if (source.LogConfig != null) {
            this.LogConfig = new LogConfig(source.LogConfig);
        }
        if (source.LifecycleScriptId != null) {
            this.LifecycleScriptId = new String(source.LifecycleScriptId);
        }
        if (source.DefaultCodeRepoId != null) {
            this.DefaultCodeRepoId = new String(source.DefaultCodeRepoId);
        }
        if (source.AdditionalCodeRepoIds != null) {
            this.AdditionalCodeRepoIds = new String[source.AdditionalCodeRepoIds.length];
            for (int i = 0; i < source.AdditionalCodeRepoIds.length; i++) {
                this.AdditionalCodeRepoIds[i] = new String(source.AdditionalCodeRepoIds[i]);
            }
        }
        if (source.AutomaticStopTime != null) {
            this.AutomaticStopTime = new Long(source.AutomaticStopTime);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.DataConfigs != null) {
            this.DataConfigs = new DataConfig[source.DataConfigs.length];
            for (int i = 0; i < source.DataConfigs.length; i++) {
                this.DataConfigs[i] = new DataConfig(source.DataConfigs[i]);
            }
        }
        if (source.ImageInfo != null) {
            this.ImageInfo = new ImageInfo(source.ImageInfo);
        }
        if (source.ImageType != null) {
            this.ImageType = new String(source.ImageType);
        }
        if (source.SSHConfig != null) {
            this.SSHConfig = new SSHConfig(source.SSHConfig);
        }
        if (source.VolumeSourceGooseFS != null) {
            this.VolumeSourceGooseFS = new GooseFS(source.VolumeSourceGooseFS);
        }
        if (source.Envs != null) {
            this.Envs = new EnvVar[source.Envs.length];
            for (int i = 0; i < source.Envs.length; i++) {
                this.Envs[i] = new EnvVar(source.Envs[i]);
            }
        }
        if (source.ExposePortConfig != null) {
            this.ExposePortConfig = new ExposePortConfig(source.ExposePortConfig);
        }
        if (source.SystemDiskConfig != null) {
            this.SystemDiskConfig = new SystemDiskConfig(source.SystemDiskConfig);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.IsaacSimConfig != null) {
            this.IsaacSimConfig = new IsaacSimConfig(source.IsaacSimConfig);
        }
        if (source.WorkerConfig != null) {
            this.WorkerConfig = new WorkerConfig(source.WorkerConfig);
        }
        if (source.ResourceSupplyAttribute != null) {
            this.ResourceSupplyAttribute = new ResourceSupplyAttribute(source.ResourceSupplyAttribute);
        }
        if (source.Queues != null) {
            this.Queues = new String[source.Queues.length];
            for (int i = 0; i < source.Queues.length; i++) {
                this.Queues[i] = new String(source.Queues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ChargeType", this.ChargeType);
        this.setParamObj(map, prefix + "ResourceConf.", this.ResourceConf);
        this.setParamSimple(map, prefix + "LogEnable", this.LogEnable);
        this.setParamSimple(map, prefix + "RootAccess", this.RootAccess);
        this.setParamSimple(map, prefix + "AutoStopping", this.AutoStopping);
        this.setParamSimple(map, prefix + "DirectInternetAccess", this.DirectInternetAccess);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "ResourceGroupId", this.ResourceGroupId);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "VolumeSourceType", this.VolumeSourceType);
        this.setParamSimple(map, prefix + "VolumeSizeInGB", this.VolumeSizeInGB);
        this.setParamObj(map, prefix + "VolumeSourceCFS.", this.VolumeSourceCFS);
        this.setParamObj(map, prefix + "LogConfig.", this.LogConfig);
        this.setParamSimple(map, prefix + "LifecycleScriptId", this.LifecycleScriptId);
        this.setParamSimple(map, prefix + "DefaultCodeRepoId", this.DefaultCodeRepoId);
        this.setParamArraySimple(map, prefix + "AdditionalCodeRepoIds.", this.AdditionalCodeRepoIds);
        this.setParamSimple(map, prefix + "AutomaticStopTime", this.AutomaticStopTime);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "DataConfigs.", this.DataConfigs);
        this.setParamObj(map, prefix + "ImageInfo.", this.ImageInfo);
        this.setParamSimple(map, prefix + "ImageType", this.ImageType);
        this.setParamObj(map, prefix + "SSHConfig.", this.SSHConfig);
        this.setParamObj(map, prefix + "VolumeSourceGooseFS.", this.VolumeSourceGooseFS);
        this.setParamArrayObj(map, prefix + "Envs.", this.Envs);
        this.setParamObj(map, prefix + "ExposePortConfig.", this.ExposePortConfig);
        this.setParamObj(map, prefix + "SystemDiskConfig.", this.SystemDiskConfig);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamObj(map, prefix + "IsaacSimConfig.", this.IsaacSimConfig);
        this.setParamObj(map, prefix + "WorkerConfig.", this.WorkerConfig);
        this.setParamObj(map, prefix + "ResourceSupplyAttribute.", this.ResourceSupplyAttribute);
        this.setParamArraySimple(map, prefix + "Queues.", this.Queues);

    }
}

