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
package com.tencentcloudapi.es.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpgradeInstanceRequest extends AbstractModel {

    /**
    * <p>实例ID</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>目标ES版本，支持：”6.4.3“, &quot;6.8.2&quot;，&quot;7.5.1&quot;, &quot;7.10.1&quot;, &quot;7.14.2&quot;</p>
    */
    @SerializedName("EsVersion")
    @Expose
    private String EsVersion;

    /**
    * <p>是否只做升级检查，默认值为false</p>
    */
    @SerializedName("CheckOnly")
    @Expose
    private Boolean CheckOnly;

    /**
    * <p>目标商业特性版本：<li>oss 开源版</li><li>basic 基础版</li>当前仅在5.6.4升级6.x版本时使用，默认值为basic</p>
    */
    @SerializedName("LicenseType")
    @Expose
    private String LicenseType;

    /**
    * <p>6.8（及以上版本）基础版是否开启xpack security认证<li>1：不开启</li><li>2：开启</li></p>
    */
    @SerializedName("BasicSecurityType")
    @Expose
    private Long BasicSecurityType;

    /**
    * <p>升级方式：<li>scale 蓝绿变更</li><li>restart 滚动重启</li>默认值为scale</p>
    */
    @SerializedName("UpgradeMode")
    @Expose
    private String UpgradeMode;

    /**
    * <p>升级版本前是否对集群进行备份，默认不备份</p>
    */
    @SerializedName("CosBackup")
    @Expose
    private Boolean CosBackup;

    /**
    * <p>滚动模式时，是否跳过检查，进行强制重启。默认值为false</p>
    */
    @SerializedName("SkipCheckForceRestart")
    @Expose
    private Boolean SkipCheckForceRestart;

    /**
    * <p>cvm延迟上架参数</p>
    */
    @SerializedName("CvmDelayOnlineTime")
    @Expose
    private Long CvmDelayOnlineTime;

    /**
    * <p>分片迁移并发数</p>
    */
    @SerializedName("ShardAllocationConcurrents")
    @Expose
    private Long ShardAllocationConcurrents;

    /**
    * <p>分片迁移并发速度</p>
    */
    @SerializedName("ShardAllocationBytes")
    @Expose
    private Long ShardAllocationBytes;

    /**
    * <p>是否开启置放群组异步任务</p>
    */
    @SerializedName("EnableScheduleRecoverGroup")
    @Expose
    private Boolean EnableScheduleRecoverGroup;

    /**
    * <p>置放群组异步任务时间段</p>
    */
    @SerializedName("EnableScheduleOperationDuration")
    @Expose
    private EnableScheduleOperationDuration EnableScheduleOperationDuration;

    /**
    * <p>是否启用灰度升级功能</p>
    */
    @SerializedName("EnableGrayUpgrade")
    @Expose
    private Boolean EnableGrayUpgrade;

    /**
    * <p>是否接受灰度流程导致集群不健康风险，如yellow状态</p>
    */
    @SerializedName("AcceptUnhealthyRisk")
    @Expose
    private Boolean AcceptUnhealthyRisk;

    /**
     * Get <p>实例ID</p> 
     * @return InstanceId <p>实例ID</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>实例ID</p>
     * @param InstanceId <p>实例ID</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>目标ES版本，支持：”6.4.3“, &quot;6.8.2&quot;，&quot;7.5.1&quot;, &quot;7.10.1&quot;, &quot;7.14.2&quot;</p> 
     * @return EsVersion <p>目标ES版本，支持：”6.4.3“, &quot;6.8.2&quot;，&quot;7.5.1&quot;, &quot;7.10.1&quot;, &quot;7.14.2&quot;</p>
     */
    public String getEsVersion() {
        return this.EsVersion;
    }

    /**
     * Set <p>目标ES版本，支持：”6.4.3“, &quot;6.8.2&quot;，&quot;7.5.1&quot;, &quot;7.10.1&quot;, &quot;7.14.2&quot;</p>
     * @param EsVersion <p>目标ES版本，支持：”6.4.3“, &quot;6.8.2&quot;，&quot;7.5.1&quot;, &quot;7.10.1&quot;, &quot;7.14.2&quot;</p>
     */
    public void setEsVersion(String EsVersion) {
        this.EsVersion = EsVersion;
    }

    /**
     * Get <p>是否只做升级检查，默认值为false</p> 
     * @return CheckOnly <p>是否只做升级检查，默认值为false</p>
     */
    public Boolean getCheckOnly() {
        return this.CheckOnly;
    }

    /**
     * Set <p>是否只做升级检查，默认值为false</p>
     * @param CheckOnly <p>是否只做升级检查，默认值为false</p>
     */
    public void setCheckOnly(Boolean CheckOnly) {
        this.CheckOnly = CheckOnly;
    }

    /**
     * Get <p>目标商业特性版本：<li>oss 开源版</li><li>basic 基础版</li>当前仅在5.6.4升级6.x版本时使用，默认值为basic</p> 
     * @return LicenseType <p>目标商业特性版本：<li>oss 开源版</li><li>basic 基础版</li>当前仅在5.6.4升级6.x版本时使用，默认值为basic</p>
     */
    public String getLicenseType() {
        return this.LicenseType;
    }

    /**
     * Set <p>目标商业特性版本：<li>oss 开源版</li><li>basic 基础版</li>当前仅在5.6.4升级6.x版本时使用，默认值为basic</p>
     * @param LicenseType <p>目标商业特性版本：<li>oss 开源版</li><li>basic 基础版</li>当前仅在5.6.4升级6.x版本时使用，默认值为basic</p>
     */
    public void setLicenseType(String LicenseType) {
        this.LicenseType = LicenseType;
    }

    /**
     * Get <p>6.8（及以上版本）基础版是否开启xpack security认证<li>1：不开启</li><li>2：开启</li></p> 
     * @return BasicSecurityType <p>6.8（及以上版本）基础版是否开启xpack security认证<li>1：不开启</li><li>2：开启</li></p>
     */
    public Long getBasicSecurityType() {
        return this.BasicSecurityType;
    }

    /**
     * Set <p>6.8（及以上版本）基础版是否开启xpack security认证<li>1：不开启</li><li>2：开启</li></p>
     * @param BasicSecurityType <p>6.8（及以上版本）基础版是否开启xpack security认证<li>1：不开启</li><li>2：开启</li></p>
     */
    public void setBasicSecurityType(Long BasicSecurityType) {
        this.BasicSecurityType = BasicSecurityType;
    }

    /**
     * Get <p>升级方式：<li>scale 蓝绿变更</li><li>restart 滚动重启</li>默认值为scale</p> 
     * @return UpgradeMode <p>升级方式：<li>scale 蓝绿变更</li><li>restart 滚动重启</li>默认值为scale</p>
     */
    public String getUpgradeMode() {
        return this.UpgradeMode;
    }

    /**
     * Set <p>升级方式：<li>scale 蓝绿变更</li><li>restart 滚动重启</li>默认值为scale</p>
     * @param UpgradeMode <p>升级方式：<li>scale 蓝绿变更</li><li>restart 滚动重启</li>默认值为scale</p>
     */
    public void setUpgradeMode(String UpgradeMode) {
        this.UpgradeMode = UpgradeMode;
    }

    /**
     * Get <p>升级版本前是否对集群进行备份，默认不备份</p> 
     * @return CosBackup <p>升级版本前是否对集群进行备份，默认不备份</p>
     */
    public Boolean getCosBackup() {
        return this.CosBackup;
    }

    /**
     * Set <p>升级版本前是否对集群进行备份，默认不备份</p>
     * @param CosBackup <p>升级版本前是否对集群进行备份，默认不备份</p>
     */
    public void setCosBackup(Boolean CosBackup) {
        this.CosBackup = CosBackup;
    }

    /**
     * Get <p>滚动模式时，是否跳过检查，进行强制重启。默认值为false</p> 
     * @return SkipCheckForceRestart <p>滚动模式时，是否跳过检查，进行强制重启。默认值为false</p>
     */
    public Boolean getSkipCheckForceRestart() {
        return this.SkipCheckForceRestart;
    }

    /**
     * Set <p>滚动模式时，是否跳过检查，进行强制重启。默认值为false</p>
     * @param SkipCheckForceRestart <p>滚动模式时，是否跳过检查，进行强制重启。默认值为false</p>
     */
    public void setSkipCheckForceRestart(Boolean SkipCheckForceRestart) {
        this.SkipCheckForceRestart = SkipCheckForceRestart;
    }

    /**
     * Get <p>cvm延迟上架参数</p> 
     * @return CvmDelayOnlineTime <p>cvm延迟上架参数</p>
     */
    public Long getCvmDelayOnlineTime() {
        return this.CvmDelayOnlineTime;
    }

    /**
     * Set <p>cvm延迟上架参数</p>
     * @param CvmDelayOnlineTime <p>cvm延迟上架参数</p>
     */
    public void setCvmDelayOnlineTime(Long CvmDelayOnlineTime) {
        this.CvmDelayOnlineTime = CvmDelayOnlineTime;
    }

    /**
     * Get <p>分片迁移并发数</p> 
     * @return ShardAllocationConcurrents <p>分片迁移并发数</p>
     */
    public Long getShardAllocationConcurrents() {
        return this.ShardAllocationConcurrents;
    }

    /**
     * Set <p>分片迁移并发数</p>
     * @param ShardAllocationConcurrents <p>分片迁移并发数</p>
     */
    public void setShardAllocationConcurrents(Long ShardAllocationConcurrents) {
        this.ShardAllocationConcurrents = ShardAllocationConcurrents;
    }

    /**
     * Get <p>分片迁移并发速度</p> 
     * @return ShardAllocationBytes <p>分片迁移并发速度</p>
     */
    public Long getShardAllocationBytes() {
        return this.ShardAllocationBytes;
    }

    /**
     * Set <p>分片迁移并发速度</p>
     * @param ShardAllocationBytes <p>分片迁移并发速度</p>
     */
    public void setShardAllocationBytes(Long ShardAllocationBytes) {
        this.ShardAllocationBytes = ShardAllocationBytes;
    }

    /**
     * Get <p>是否开启置放群组异步任务</p> 
     * @return EnableScheduleRecoverGroup <p>是否开启置放群组异步任务</p>
     */
    public Boolean getEnableScheduleRecoverGroup() {
        return this.EnableScheduleRecoverGroup;
    }

    /**
     * Set <p>是否开启置放群组异步任务</p>
     * @param EnableScheduleRecoverGroup <p>是否开启置放群组异步任务</p>
     */
    public void setEnableScheduleRecoverGroup(Boolean EnableScheduleRecoverGroup) {
        this.EnableScheduleRecoverGroup = EnableScheduleRecoverGroup;
    }

    /**
     * Get <p>置放群组异步任务时间段</p> 
     * @return EnableScheduleOperationDuration <p>置放群组异步任务时间段</p>
     */
    public EnableScheduleOperationDuration getEnableScheduleOperationDuration() {
        return this.EnableScheduleOperationDuration;
    }

    /**
     * Set <p>置放群组异步任务时间段</p>
     * @param EnableScheduleOperationDuration <p>置放群组异步任务时间段</p>
     */
    public void setEnableScheduleOperationDuration(EnableScheduleOperationDuration EnableScheduleOperationDuration) {
        this.EnableScheduleOperationDuration = EnableScheduleOperationDuration;
    }

    /**
     * Get <p>是否启用灰度升级功能</p> 
     * @return EnableGrayUpgrade <p>是否启用灰度升级功能</p>
     */
    public Boolean getEnableGrayUpgrade() {
        return this.EnableGrayUpgrade;
    }

    /**
     * Set <p>是否启用灰度升级功能</p>
     * @param EnableGrayUpgrade <p>是否启用灰度升级功能</p>
     */
    public void setEnableGrayUpgrade(Boolean EnableGrayUpgrade) {
        this.EnableGrayUpgrade = EnableGrayUpgrade;
    }

    /**
     * Get <p>是否接受灰度流程导致集群不健康风险，如yellow状态</p> 
     * @return AcceptUnhealthyRisk <p>是否接受灰度流程导致集群不健康风险，如yellow状态</p>
     */
    public Boolean getAcceptUnhealthyRisk() {
        return this.AcceptUnhealthyRisk;
    }

    /**
     * Set <p>是否接受灰度流程导致集群不健康风险，如yellow状态</p>
     * @param AcceptUnhealthyRisk <p>是否接受灰度流程导致集群不健康风险，如yellow状态</p>
     */
    public void setAcceptUnhealthyRisk(Boolean AcceptUnhealthyRisk) {
        this.AcceptUnhealthyRisk = AcceptUnhealthyRisk;
    }

    public UpgradeInstanceRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpgradeInstanceRequest(UpgradeInstanceRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.EsVersion != null) {
            this.EsVersion = new String(source.EsVersion);
        }
        if (source.CheckOnly != null) {
            this.CheckOnly = new Boolean(source.CheckOnly);
        }
        if (source.LicenseType != null) {
            this.LicenseType = new String(source.LicenseType);
        }
        if (source.BasicSecurityType != null) {
            this.BasicSecurityType = new Long(source.BasicSecurityType);
        }
        if (source.UpgradeMode != null) {
            this.UpgradeMode = new String(source.UpgradeMode);
        }
        if (source.CosBackup != null) {
            this.CosBackup = new Boolean(source.CosBackup);
        }
        if (source.SkipCheckForceRestart != null) {
            this.SkipCheckForceRestart = new Boolean(source.SkipCheckForceRestart);
        }
        if (source.CvmDelayOnlineTime != null) {
            this.CvmDelayOnlineTime = new Long(source.CvmDelayOnlineTime);
        }
        if (source.ShardAllocationConcurrents != null) {
            this.ShardAllocationConcurrents = new Long(source.ShardAllocationConcurrents);
        }
        if (source.ShardAllocationBytes != null) {
            this.ShardAllocationBytes = new Long(source.ShardAllocationBytes);
        }
        if (source.EnableScheduleRecoverGroup != null) {
            this.EnableScheduleRecoverGroup = new Boolean(source.EnableScheduleRecoverGroup);
        }
        if (source.EnableScheduleOperationDuration != null) {
            this.EnableScheduleOperationDuration = new EnableScheduleOperationDuration(source.EnableScheduleOperationDuration);
        }
        if (source.EnableGrayUpgrade != null) {
            this.EnableGrayUpgrade = new Boolean(source.EnableGrayUpgrade);
        }
        if (source.AcceptUnhealthyRisk != null) {
            this.AcceptUnhealthyRisk = new Boolean(source.AcceptUnhealthyRisk);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "EsVersion", this.EsVersion);
        this.setParamSimple(map, prefix + "CheckOnly", this.CheckOnly);
        this.setParamSimple(map, prefix + "LicenseType", this.LicenseType);
        this.setParamSimple(map, prefix + "BasicSecurityType", this.BasicSecurityType);
        this.setParamSimple(map, prefix + "UpgradeMode", this.UpgradeMode);
        this.setParamSimple(map, prefix + "CosBackup", this.CosBackup);
        this.setParamSimple(map, prefix + "SkipCheckForceRestart", this.SkipCheckForceRestart);
        this.setParamSimple(map, prefix + "CvmDelayOnlineTime", this.CvmDelayOnlineTime);
        this.setParamSimple(map, prefix + "ShardAllocationConcurrents", this.ShardAllocationConcurrents);
        this.setParamSimple(map, prefix + "ShardAllocationBytes", this.ShardAllocationBytes);
        this.setParamSimple(map, prefix + "EnableScheduleRecoverGroup", this.EnableScheduleRecoverGroup);
        this.setParamObj(map, prefix + "EnableScheduleOperationDuration.", this.EnableScheduleOperationDuration);
        this.setParamSimple(map, prefix + "EnableGrayUpgrade", this.EnableGrayUpgrade);
        this.setParamSimple(map, prefix + "AcceptUnhealthyRisk", this.AcceptUnhealthyRisk);

    }
}

