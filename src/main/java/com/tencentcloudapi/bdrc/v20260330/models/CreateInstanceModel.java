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
package com.tencentcloudapi.bdrc.v20260330.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateInstanceModel extends AbstractModel {

    /**
    * <p>源CVM ID</p>
    */
    @SerializedName("SourceInstanceId")
    @Expose
    private String SourceInstanceId;

    /**
    * <p>实例计费模式</p>
    */
    @SerializedName("InstanceChargeType")
    @Expose
    private String InstanceChargeType;

    /**
    * <p>实例所在的位置。通过该参数可以指定实例所属可用区，所属项目等属性。</p>
    */
    @SerializedName("Placement")
    @Expose
    private Placement Placement;

    /**
    * <p>镜像ID</p>
    */
    @SerializedName("ImageId")
    @Expose
    private String ImageId;

    /**
    * <p>指定系统盘规格</p>
    */
    @SerializedName("SystemDisk")
    @Expose
    private DiskModel SystemDisk;

    /**
    * <p>预付费模式，即包年包月相关参数设置。通过该参数可以指定包年包月实例的购买时长、是否设置自动续费等属性。若指定实例的付费模式为预付费则该参数必传。</p>
    */
    @SerializedName("InstanceChargePrepaid")
    @Expose
    private InstanceChargePrepaid InstanceChargePrepaid;

    /**
    * <p>实例类型</p>
    */
    @SerializedName("InstanceType")
    @Expose
    private String InstanceType;

    /**
    * <p>指定数据盘规格列表</p>
    */
    @SerializedName("DataDisks")
    @Expose
    private DiskModel [] DataDisks;

    /**
    * <p>私有网络相关信息配置</p>
    */
    @SerializedName("VirtualPrivateCloud")
    @Expose
    private VirtualPrivateCloud VirtualPrivateCloud;

    /**
    * <p>公网带宽相关信息设置</p>
    */
    @SerializedName("InternetAccessible")
    @Expose
    private InternetAccessible InternetAccessible;

    /**
    * <p>实例显示名称。不传则新实例名为&quot;未命名&quot;。最大长度不能超60个字节。</p>
    */
    @SerializedName("InstanceName")
    @Expose
    private String InstanceName;

    /**
    * <p>实例登录设置</p>
    */
    @SerializedName("LoginSettings")
    @Expose
    private LoginSettings LoginSettings;

    /**
    * <p>增强服务配置</p>
    */
    @SerializedName("EnhancedService")
    @Expose
    private EnhancedService EnhancedService;

    /**
    * <p>竞价实例最高出价</p>
    */
    @SerializedName("SpotPrice")
    @Expose
    private String SpotPrice;

    /**
    * <p>实例主机名</p>
    */
    @SerializedName("HostName")
    @Expose
    private String HostName;

    /**
    * <p>提供给实例使用的用户数据</p>
    */
    @SerializedName("UserData")
    @Expose
    private String UserData;

    /**
    * <p>放置群组ID</p>
    */
    @SerializedName("DisasterRecoverGroupIds")
    @Expose
    private String [] DisasterRecoverGroupIds;

    /**
    * <p>关机计费模式，默认关机收费（KEEP_CHARGING / STOP_CHARGING），仅 CreateInstanceCopyPair 场景生效</p>
    */
    @SerializedName("StoppedMode")
    @Expose
    private String StoppedMode;

    /**
    * <p>容灾演练使用的复制对ID，仅 CreateInstanceDrillPairs 场景生效</p>
    */
    @SerializedName("CopyPairId")
    @Expose
    private String CopyPairId;

    /**
    * <p>容灾演练的恢复时间点，仅 CreateInstanceDrillPairs 场景生效</p>
    */
    @SerializedName("RecoveryTime")
    @Expose
    private String RecoveryTime;

    /**
    * <p>创建复制对场景使用，目标端加密盘使用的 KMS ID 信息，只有生产端 CVM 包含加密盘时需要传。</p>
    */
    @SerializedName("DiskKmsInfos")
    @Expose
    private DiskKmsInfo [] DiskKmsInfos;

    /**
    * <p>实例所属安全组。若不指定该参数，则绑定指定项目下的默认安全组，如默认安全组不存在则将自动创建。</p>
    */
    @SerializedName("SecurityGroupIds")
    @Expose
    private String [] SecurityGroupIds;

    /**
     * Get <p>源CVM ID</p> 
     * @return SourceInstanceId <p>源CVM ID</p>
     */
    public String getSourceInstanceId() {
        return this.SourceInstanceId;
    }

    /**
     * Set <p>源CVM ID</p>
     * @param SourceInstanceId <p>源CVM ID</p>
     */
    public void setSourceInstanceId(String SourceInstanceId) {
        this.SourceInstanceId = SourceInstanceId;
    }

    /**
     * Get <p>实例计费模式</p> 
     * @return InstanceChargeType <p>实例计费模式</p>
     */
    public String getInstanceChargeType() {
        return this.InstanceChargeType;
    }

    /**
     * Set <p>实例计费模式</p>
     * @param InstanceChargeType <p>实例计费模式</p>
     */
    public void setInstanceChargeType(String InstanceChargeType) {
        this.InstanceChargeType = InstanceChargeType;
    }

    /**
     * Get <p>实例所在的位置。通过该参数可以指定实例所属可用区，所属项目等属性。</p> 
     * @return Placement <p>实例所在的位置。通过该参数可以指定实例所属可用区，所属项目等属性。</p>
     */
    public Placement getPlacement() {
        return this.Placement;
    }

    /**
     * Set <p>实例所在的位置。通过该参数可以指定实例所属可用区，所属项目等属性。</p>
     * @param Placement <p>实例所在的位置。通过该参数可以指定实例所属可用区，所属项目等属性。</p>
     */
    public void setPlacement(Placement Placement) {
        this.Placement = Placement;
    }

    /**
     * Get <p>镜像ID</p> 
     * @return ImageId <p>镜像ID</p>
     */
    public String getImageId() {
        return this.ImageId;
    }

    /**
     * Set <p>镜像ID</p>
     * @param ImageId <p>镜像ID</p>
     */
    public void setImageId(String ImageId) {
        this.ImageId = ImageId;
    }

    /**
     * Get <p>指定系统盘规格</p> 
     * @return SystemDisk <p>指定系统盘规格</p>
     */
    public DiskModel getSystemDisk() {
        return this.SystemDisk;
    }

    /**
     * Set <p>指定系统盘规格</p>
     * @param SystemDisk <p>指定系统盘规格</p>
     */
    public void setSystemDisk(DiskModel SystemDisk) {
        this.SystemDisk = SystemDisk;
    }

    /**
     * Get <p>预付费模式，即包年包月相关参数设置。通过该参数可以指定包年包月实例的购买时长、是否设置自动续费等属性。若指定实例的付费模式为预付费则该参数必传。</p> 
     * @return InstanceChargePrepaid <p>预付费模式，即包年包月相关参数设置。通过该参数可以指定包年包月实例的购买时长、是否设置自动续费等属性。若指定实例的付费模式为预付费则该参数必传。</p>
     */
    public InstanceChargePrepaid getInstanceChargePrepaid() {
        return this.InstanceChargePrepaid;
    }

    /**
     * Set <p>预付费模式，即包年包月相关参数设置。通过该参数可以指定包年包月实例的购买时长、是否设置自动续费等属性。若指定实例的付费模式为预付费则该参数必传。</p>
     * @param InstanceChargePrepaid <p>预付费模式，即包年包月相关参数设置。通过该参数可以指定包年包月实例的购买时长、是否设置自动续费等属性。若指定实例的付费模式为预付费则该参数必传。</p>
     */
    public void setInstanceChargePrepaid(InstanceChargePrepaid InstanceChargePrepaid) {
        this.InstanceChargePrepaid = InstanceChargePrepaid;
    }

    /**
     * Get <p>实例类型</p> 
     * @return InstanceType <p>实例类型</p>
     */
    public String getInstanceType() {
        return this.InstanceType;
    }

    /**
     * Set <p>实例类型</p>
     * @param InstanceType <p>实例类型</p>
     */
    public void setInstanceType(String InstanceType) {
        this.InstanceType = InstanceType;
    }

    /**
     * Get <p>指定数据盘规格列表</p> 
     * @return DataDisks <p>指定数据盘规格列表</p>
     */
    public DiskModel [] getDataDisks() {
        return this.DataDisks;
    }

    /**
     * Set <p>指定数据盘规格列表</p>
     * @param DataDisks <p>指定数据盘规格列表</p>
     */
    public void setDataDisks(DiskModel [] DataDisks) {
        this.DataDisks = DataDisks;
    }

    /**
     * Get <p>私有网络相关信息配置</p> 
     * @return VirtualPrivateCloud <p>私有网络相关信息配置</p>
     */
    public VirtualPrivateCloud getVirtualPrivateCloud() {
        return this.VirtualPrivateCloud;
    }

    /**
     * Set <p>私有网络相关信息配置</p>
     * @param VirtualPrivateCloud <p>私有网络相关信息配置</p>
     */
    public void setVirtualPrivateCloud(VirtualPrivateCloud VirtualPrivateCloud) {
        this.VirtualPrivateCloud = VirtualPrivateCloud;
    }

    /**
     * Get <p>公网带宽相关信息设置</p> 
     * @return InternetAccessible <p>公网带宽相关信息设置</p>
     */
    public InternetAccessible getInternetAccessible() {
        return this.InternetAccessible;
    }

    /**
     * Set <p>公网带宽相关信息设置</p>
     * @param InternetAccessible <p>公网带宽相关信息设置</p>
     */
    public void setInternetAccessible(InternetAccessible InternetAccessible) {
        this.InternetAccessible = InternetAccessible;
    }

    /**
     * Get <p>实例显示名称。不传则新实例名为&quot;未命名&quot;。最大长度不能超60个字节。</p> 
     * @return InstanceName <p>实例显示名称。不传则新实例名为&quot;未命名&quot;。最大长度不能超60个字节。</p>
     */
    public String getInstanceName() {
        return this.InstanceName;
    }

    /**
     * Set <p>实例显示名称。不传则新实例名为&quot;未命名&quot;。最大长度不能超60个字节。</p>
     * @param InstanceName <p>实例显示名称。不传则新实例名为&quot;未命名&quot;。最大长度不能超60个字节。</p>
     */
    public void setInstanceName(String InstanceName) {
        this.InstanceName = InstanceName;
    }

    /**
     * Get <p>实例登录设置</p> 
     * @return LoginSettings <p>实例登录设置</p>
     */
    public LoginSettings getLoginSettings() {
        return this.LoginSettings;
    }

    /**
     * Set <p>实例登录设置</p>
     * @param LoginSettings <p>实例登录设置</p>
     */
    public void setLoginSettings(LoginSettings LoginSettings) {
        this.LoginSettings = LoginSettings;
    }

    /**
     * Get <p>增强服务配置</p> 
     * @return EnhancedService <p>增强服务配置</p>
     */
    public EnhancedService getEnhancedService() {
        return this.EnhancedService;
    }

    /**
     * Set <p>增强服务配置</p>
     * @param EnhancedService <p>增强服务配置</p>
     */
    public void setEnhancedService(EnhancedService EnhancedService) {
        this.EnhancedService = EnhancedService;
    }

    /**
     * Get <p>竞价实例最高出价</p> 
     * @return SpotPrice <p>竞价实例最高出价</p>
     */
    public String getSpotPrice() {
        return this.SpotPrice;
    }

    /**
     * Set <p>竞价实例最高出价</p>
     * @param SpotPrice <p>竞价实例最高出价</p>
     */
    public void setSpotPrice(String SpotPrice) {
        this.SpotPrice = SpotPrice;
    }

    /**
     * Get <p>实例主机名</p> 
     * @return HostName <p>实例主机名</p>
     */
    public String getHostName() {
        return this.HostName;
    }

    /**
     * Set <p>实例主机名</p>
     * @param HostName <p>实例主机名</p>
     */
    public void setHostName(String HostName) {
        this.HostName = HostName;
    }

    /**
     * Get <p>提供给实例使用的用户数据</p> 
     * @return UserData <p>提供给实例使用的用户数据</p>
     */
    public String getUserData() {
        return this.UserData;
    }

    /**
     * Set <p>提供给实例使用的用户数据</p>
     * @param UserData <p>提供给实例使用的用户数据</p>
     */
    public void setUserData(String UserData) {
        this.UserData = UserData;
    }

    /**
     * Get <p>放置群组ID</p> 
     * @return DisasterRecoverGroupIds <p>放置群组ID</p>
     */
    public String [] getDisasterRecoverGroupIds() {
        return this.DisasterRecoverGroupIds;
    }

    /**
     * Set <p>放置群组ID</p>
     * @param DisasterRecoverGroupIds <p>放置群组ID</p>
     */
    public void setDisasterRecoverGroupIds(String [] DisasterRecoverGroupIds) {
        this.DisasterRecoverGroupIds = DisasterRecoverGroupIds;
    }

    /**
     * Get <p>关机计费模式，默认关机收费（KEEP_CHARGING / STOP_CHARGING），仅 CreateInstanceCopyPair 场景生效</p> 
     * @return StoppedMode <p>关机计费模式，默认关机收费（KEEP_CHARGING / STOP_CHARGING），仅 CreateInstanceCopyPair 场景生效</p>
     */
    public String getStoppedMode() {
        return this.StoppedMode;
    }

    /**
     * Set <p>关机计费模式，默认关机收费（KEEP_CHARGING / STOP_CHARGING），仅 CreateInstanceCopyPair 场景生效</p>
     * @param StoppedMode <p>关机计费模式，默认关机收费（KEEP_CHARGING / STOP_CHARGING），仅 CreateInstanceCopyPair 场景生效</p>
     */
    public void setStoppedMode(String StoppedMode) {
        this.StoppedMode = StoppedMode;
    }

    /**
     * Get <p>容灾演练使用的复制对ID，仅 CreateInstanceDrillPairs 场景生效</p> 
     * @return CopyPairId <p>容灾演练使用的复制对ID，仅 CreateInstanceDrillPairs 场景生效</p>
     */
    public String getCopyPairId() {
        return this.CopyPairId;
    }

    /**
     * Set <p>容灾演练使用的复制对ID，仅 CreateInstanceDrillPairs 场景生效</p>
     * @param CopyPairId <p>容灾演练使用的复制对ID，仅 CreateInstanceDrillPairs 场景生效</p>
     */
    public void setCopyPairId(String CopyPairId) {
        this.CopyPairId = CopyPairId;
    }

    /**
     * Get <p>容灾演练的恢复时间点，仅 CreateInstanceDrillPairs 场景生效</p> 
     * @return RecoveryTime <p>容灾演练的恢复时间点，仅 CreateInstanceDrillPairs 场景生效</p>
     */
    public String getRecoveryTime() {
        return this.RecoveryTime;
    }

    /**
     * Set <p>容灾演练的恢复时间点，仅 CreateInstanceDrillPairs 场景生效</p>
     * @param RecoveryTime <p>容灾演练的恢复时间点，仅 CreateInstanceDrillPairs 场景生效</p>
     */
    public void setRecoveryTime(String RecoveryTime) {
        this.RecoveryTime = RecoveryTime;
    }

    /**
     * Get <p>创建复制对场景使用，目标端加密盘使用的 KMS ID 信息，只有生产端 CVM 包含加密盘时需要传。</p> 
     * @return DiskKmsInfos <p>创建复制对场景使用，目标端加密盘使用的 KMS ID 信息，只有生产端 CVM 包含加密盘时需要传。</p>
     */
    public DiskKmsInfo [] getDiskKmsInfos() {
        return this.DiskKmsInfos;
    }

    /**
     * Set <p>创建复制对场景使用，目标端加密盘使用的 KMS ID 信息，只有生产端 CVM 包含加密盘时需要传。</p>
     * @param DiskKmsInfos <p>创建复制对场景使用，目标端加密盘使用的 KMS ID 信息，只有生产端 CVM 包含加密盘时需要传。</p>
     */
    public void setDiskKmsInfos(DiskKmsInfo [] DiskKmsInfos) {
        this.DiskKmsInfos = DiskKmsInfos;
    }

    /**
     * Get <p>实例所属安全组。若不指定该参数，则绑定指定项目下的默认安全组，如默认安全组不存在则将自动创建。</p> 
     * @return SecurityGroupIds <p>实例所属安全组。若不指定该参数，则绑定指定项目下的默认安全组，如默认安全组不存在则将自动创建。</p>
     */
    public String [] getSecurityGroupIds() {
        return this.SecurityGroupIds;
    }

    /**
     * Set <p>实例所属安全组。若不指定该参数，则绑定指定项目下的默认安全组，如默认安全组不存在则将自动创建。</p>
     * @param SecurityGroupIds <p>实例所属安全组。若不指定该参数，则绑定指定项目下的默认安全组，如默认安全组不存在则将自动创建。</p>
     */
    public void setSecurityGroupIds(String [] SecurityGroupIds) {
        this.SecurityGroupIds = SecurityGroupIds;
    }

    public CreateInstanceModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateInstanceModel(CreateInstanceModel source) {
        if (source.SourceInstanceId != null) {
            this.SourceInstanceId = new String(source.SourceInstanceId);
        }
        if (source.InstanceChargeType != null) {
            this.InstanceChargeType = new String(source.InstanceChargeType);
        }
        if (source.Placement != null) {
            this.Placement = new Placement(source.Placement);
        }
        if (source.ImageId != null) {
            this.ImageId = new String(source.ImageId);
        }
        if (source.SystemDisk != null) {
            this.SystemDisk = new DiskModel(source.SystemDisk);
        }
        if (source.InstanceChargePrepaid != null) {
            this.InstanceChargePrepaid = new InstanceChargePrepaid(source.InstanceChargePrepaid);
        }
        if (source.InstanceType != null) {
            this.InstanceType = new String(source.InstanceType);
        }
        if (source.DataDisks != null) {
            this.DataDisks = new DiskModel[source.DataDisks.length];
            for (int i = 0; i < source.DataDisks.length; i++) {
                this.DataDisks[i] = new DiskModel(source.DataDisks[i]);
            }
        }
        if (source.VirtualPrivateCloud != null) {
            this.VirtualPrivateCloud = new VirtualPrivateCloud(source.VirtualPrivateCloud);
        }
        if (source.InternetAccessible != null) {
            this.InternetAccessible = new InternetAccessible(source.InternetAccessible);
        }
        if (source.InstanceName != null) {
            this.InstanceName = new String(source.InstanceName);
        }
        if (source.LoginSettings != null) {
            this.LoginSettings = new LoginSettings(source.LoginSettings);
        }
        if (source.EnhancedService != null) {
            this.EnhancedService = new EnhancedService(source.EnhancedService);
        }
        if (source.SpotPrice != null) {
            this.SpotPrice = new String(source.SpotPrice);
        }
        if (source.HostName != null) {
            this.HostName = new String(source.HostName);
        }
        if (source.UserData != null) {
            this.UserData = new String(source.UserData);
        }
        if (source.DisasterRecoverGroupIds != null) {
            this.DisasterRecoverGroupIds = new String[source.DisasterRecoverGroupIds.length];
            for (int i = 0; i < source.DisasterRecoverGroupIds.length; i++) {
                this.DisasterRecoverGroupIds[i] = new String(source.DisasterRecoverGroupIds[i]);
            }
        }
        if (source.StoppedMode != null) {
            this.StoppedMode = new String(source.StoppedMode);
        }
        if (source.CopyPairId != null) {
            this.CopyPairId = new String(source.CopyPairId);
        }
        if (source.RecoveryTime != null) {
            this.RecoveryTime = new String(source.RecoveryTime);
        }
        if (source.DiskKmsInfos != null) {
            this.DiskKmsInfos = new DiskKmsInfo[source.DiskKmsInfos.length];
            for (int i = 0; i < source.DiskKmsInfos.length; i++) {
                this.DiskKmsInfos[i] = new DiskKmsInfo(source.DiskKmsInfos[i]);
            }
        }
        if (source.SecurityGroupIds != null) {
            this.SecurityGroupIds = new String[source.SecurityGroupIds.length];
            for (int i = 0; i < source.SecurityGroupIds.length; i++) {
                this.SecurityGroupIds[i] = new String(source.SecurityGroupIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceInstanceId", this.SourceInstanceId);
        this.setParamSimple(map, prefix + "InstanceChargeType", this.InstanceChargeType);
        this.setParamObj(map, prefix + "Placement.", this.Placement);
        this.setParamSimple(map, prefix + "ImageId", this.ImageId);
        this.setParamObj(map, prefix + "SystemDisk.", this.SystemDisk);
        this.setParamObj(map, prefix + "InstanceChargePrepaid.", this.InstanceChargePrepaid);
        this.setParamSimple(map, prefix + "InstanceType", this.InstanceType);
        this.setParamArrayObj(map, prefix + "DataDisks.", this.DataDisks);
        this.setParamObj(map, prefix + "VirtualPrivateCloud.", this.VirtualPrivateCloud);
        this.setParamObj(map, prefix + "InternetAccessible.", this.InternetAccessible);
        this.setParamSimple(map, prefix + "InstanceName", this.InstanceName);
        this.setParamObj(map, prefix + "LoginSettings.", this.LoginSettings);
        this.setParamObj(map, prefix + "EnhancedService.", this.EnhancedService);
        this.setParamSimple(map, prefix + "SpotPrice", this.SpotPrice);
        this.setParamSimple(map, prefix + "HostName", this.HostName);
        this.setParamSimple(map, prefix + "UserData", this.UserData);
        this.setParamArraySimple(map, prefix + "DisasterRecoverGroupIds.", this.DisasterRecoverGroupIds);
        this.setParamSimple(map, prefix + "StoppedMode", this.StoppedMode);
        this.setParamSimple(map, prefix + "CopyPairId", this.CopyPairId);
        this.setParamSimple(map, prefix + "RecoveryTime", this.RecoveryTime);
        this.setParamArrayObj(map, prefix + "DiskKmsInfos.", this.DiskKmsInfos);
        this.setParamArraySimple(map, prefix + "SecurityGroupIds.", this.SecurityGroupIds);

    }
}

