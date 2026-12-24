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

public class SyncAccessConfig extends AbstractModel {

    /**
    * <p>账号 AppId</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>账号 UIN</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>账号昵称</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>账号所属集团成员 ID</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String MemberId;

    /**
    * <p>是否已配置日志接入。任一产品已配置即为已配置</p>枚举值：0：未配置1：已配置
    */
    @SerializedName("IsConfig")
    @Expose
    private Long IsConfig;

    /**
    * <p>是否存在创建中的主题。存储天数变更不算创建中</p>枚举值：0：不存在1：存在
    */
    @SerializedName("ExistCreating")
    @Expose
    private Long ExistCreating;

    /**
    * <p>按产品给出的接入配置状态。产品范围是本次结果中出现过的产品</p>
    */
    @SerializedName("ProductAccessStatus")
    @Expose
    private ProductAccessStatus [] ProductAccessStatus;

    /**
    * <p>地域是否与当前账号一致。当前固定返回 true</p>
    */
    @SerializedName("IsSameRegion")
    @Expose
    private Boolean IsSameRegion;

    /**
    * <p>当前写入的日志格式版本。无版本记录为 V1</p>枚举值：V1：老版V2：新版
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>升级阶段。为空表示未在升级，升级中版本仍是当前写入版本</p>枚举值：空：未在升级PREPARING：创建新版资源HANDOVER：切换中
    */
    @SerializedName("MigrationPhase")
    @Expose
    private String MigrationPhase;

    /**
     * Get <p>账号 AppId</p> 
     * @return AppId <p>账号 AppId</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>账号 AppId</p>
     * @param AppId <p>账号 AppId</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>账号 UIN</p> 
     * @return Uin <p>账号 UIN</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>账号 UIN</p>
     * @param Uin <p>账号 UIN</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>账号昵称</p> 
     * @return NickName <p>账号昵称</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>账号昵称</p>
     * @param NickName <p>账号昵称</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>账号所属集团成员 ID</p> 
     * @return MemberId <p>账号所属集团成员 ID</p>
     */
    public String getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>账号所属集团成员 ID</p>
     * @param MemberId <p>账号所属集团成员 ID</p>
     */
    public void setMemberId(String MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>是否已配置日志接入。任一产品已配置即为已配置</p>枚举值：0：未配置1：已配置 
     * @return IsConfig <p>是否已配置日志接入。任一产品已配置即为已配置</p>枚举值：0：未配置1：已配置
     */
    public Long getIsConfig() {
        return this.IsConfig;
    }

    /**
     * Set <p>是否已配置日志接入。任一产品已配置即为已配置</p>枚举值：0：未配置1：已配置
     * @param IsConfig <p>是否已配置日志接入。任一产品已配置即为已配置</p>枚举值：0：未配置1：已配置
     */
    public void setIsConfig(Long IsConfig) {
        this.IsConfig = IsConfig;
    }

    /**
     * Get <p>是否存在创建中的主题。存储天数变更不算创建中</p>枚举值：0：不存在1：存在 
     * @return ExistCreating <p>是否存在创建中的主题。存储天数变更不算创建中</p>枚举值：0：不存在1：存在
     */
    public Long getExistCreating() {
        return this.ExistCreating;
    }

    /**
     * Set <p>是否存在创建中的主题。存储天数变更不算创建中</p>枚举值：0：不存在1：存在
     * @param ExistCreating <p>是否存在创建中的主题。存储天数变更不算创建中</p>枚举值：0：不存在1：存在
     */
    public void setExistCreating(Long ExistCreating) {
        this.ExistCreating = ExistCreating;
    }

    /**
     * Get <p>按产品给出的接入配置状态。产品范围是本次结果中出现过的产品</p> 
     * @return ProductAccessStatus <p>按产品给出的接入配置状态。产品范围是本次结果中出现过的产品</p>
     */
    public ProductAccessStatus [] getProductAccessStatus() {
        return this.ProductAccessStatus;
    }

    /**
     * Set <p>按产品给出的接入配置状态。产品范围是本次结果中出现过的产品</p>
     * @param ProductAccessStatus <p>按产品给出的接入配置状态。产品范围是本次结果中出现过的产品</p>
     */
    public void setProductAccessStatus(ProductAccessStatus [] ProductAccessStatus) {
        this.ProductAccessStatus = ProductAccessStatus;
    }

    /**
     * Get <p>地域是否与当前账号一致。当前固定返回 true</p> 
     * @return IsSameRegion <p>地域是否与当前账号一致。当前固定返回 true</p>
     */
    public Boolean getIsSameRegion() {
        return this.IsSameRegion;
    }

    /**
     * Set <p>地域是否与当前账号一致。当前固定返回 true</p>
     * @param IsSameRegion <p>地域是否与当前账号一致。当前固定返回 true</p>
     */
    public void setIsSameRegion(Boolean IsSameRegion) {
        this.IsSameRegion = IsSameRegion;
    }

    /**
     * Get <p>当前写入的日志格式版本。无版本记录为 V1</p>枚举值：V1：老版V2：新版 
     * @return Version <p>当前写入的日志格式版本。无版本记录为 V1</p>枚举值：V1：老版V2：新版
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>当前写入的日志格式版本。无版本记录为 V1</p>枚举值：V1：老版V2：新版
     * @param Version <p>当前写入的日志格式版本。无版本记录为 V1</p>枚举值：V1：老版V2：新版
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>升级阶段。为空表示未在升级，升级中版本仍是当前写入版本</p>枚举值：空：未在升级PREPARING：创建新版资源HANDOVER：切换中 
     * @return MigrationPhase <p>升级阶段。为空表示未在升级，升级中版本仍是当前写入版本</p>枚举值：空：未在升级PREPARING：创建新版资源HANDOVER：切换中
     */
    public String getMigrationPhase() {
        return this.MigrationPhase;
    }

    /**
     * Set <p>升级阶段。为空表示未在升级，升级中版本仍是当前写入版本</p>枚举值：空：未在升级PREPARING：创建新版资源HANDOVER：切换中
     * @param MigrationPhase <p>升级阶段。为空表示未在升级，升级中版本仍是当前写入版本</p>枚举值：空：未在升级PREPARING：创建新版资源HANDOVER：切换中
     */
    public void setMigrationPhase(String MigrationPhase) {
        this.MigrationPhase = MigrationPhase;
    }

    public SyncAccessConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SyncAccessConfig(SyncAccessConfig source) {
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.MemberId != null) {
            this.MemberId = new String(source.MemberId);
        }
        if (source.IsConfig != null) {
            this.IsConfig = new Long(source.IsConfig);
        }
        if (source.ExistCreating != null) {
            this.ExistCreating = new Long(source.ExistCreating);
        }
        if (source.ProductAccessStatus != null) {
            this.ProductAccessStatus = new ProductAccessStatus[source.ProductAccessStatus.length];
            for (int i = 0; i < source.ProductAccessStatus.length; i++) {
                this.ProductAccessStatus[i] = new ProductAccessStatus(source.ProductAccessStatus[i]);
            }
        }
        if (source.IsSameRegion != null) {
            this.IsSameRegion = new Boolean(source.IsSameRegion);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.MigrationPhase != null) {
            this.MigrationPhase = new String(source.MigrationPhase);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "MemberId", this.MemberId);
        this.setParamSimple(map, prefix + "IsConfig", this.IsConfig);
        this.setParamSimple(map, prefix + "ExistCreating", this.ExistCreating);
        this.setParamArrayObj(map, prefix + "ProductAccessStatus.", this.ProductAccessStatus);
        this.setParamSimple(map, prefix + "IsSameRegion", this.IsSameRegion);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "MigrationPhase", this.MigrationPhase);

    }
}

