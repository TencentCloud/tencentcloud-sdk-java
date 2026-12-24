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

public class OrganizationUserLogAccess extends AbstractModel {

    /**
    * <p>账号AppId</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>账号Uin信息</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>昵称</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>所属部门</p>
    */
    @SerializedName("NodeName")
    @Expose
    private String NodeName;

    /**
    * <p>加入方式</p>
    */
    @SerializedName("JoinType")
    @Expose
    private String JoinType;

    /**
    * <p>开启的产品列表</p>
    */
    @SerializedName("ProductList")
    @Expose
    private String [] ProductList;

    /**
    * <p>云账号类型</p>
    */
    @SerializedName("CloudType")
    @Expose
    private Long CloudType;

    /**
    * <p>成员Id</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String MemberId;

    /**
    * <p>是否共享: 1共享，2非共享</p>
    */
    @SerializedName("IsShared")
    @Expose
    private Long IsShared;

    /**
    * <p>是否自购: 1自购 2非自购</p>
    */
    @SerializedName("IsSelfBuy")
    @Expose
    private Long IsSelfBuy;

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
     * Get <p>账号AppId</p> 
     * @return AppId <p>账号AppId</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>账号AppId</p>
     * @param AppId <p>账号AppId</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>账号Uin信息</p> 
     * @return Uin <p>账号Uin信息</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>账号Uin信息</p>
     * @param Uin <p>账号Uin信息</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>昵称</p> 
     * @return NickName <p>昵称</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>昵称</p>
     * @param NickName <p>昵称</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>所属部门</p> 
     * @return NodeName <p>所属部门</p>
     */
    public String getNodeName() {
        return this.NodeName;
    }

    /**
     * Set <p>所属部门</p>
     * @param NodeName <p>所属部门</p>
     */
    public void setNodeName(String NodeName) {
        this.NodeName = NodeName;
    }

    /**
     * Get <p>加入方式</p> 
     * @return JoinType <p>加入方式</p>
     */
    public String getJoinType() {
        return this.JoinType;
    }

    /**
     * Set <p>加入方式</p>
     * @param JoinType <p>加入方式</p>
     */
    public void setJoinType(String JoinType) {
        this.JoinType = JoinType;
    }

    /**
     * Get <p>开启的产品列表</p> 
     * @return ProductList <p>开启的产品列表</p>
     */
    public String [] getProductList() {
        return this.ProductList;
    }

    /**
     * Set <p>开启的产品列表</p>
     * @param ProductList <p>开启的产品列表</p>
     */
    public void setProductList(String [] ProductList) {
        this.ProductList = ProductList;
    }

    /**
     * Get <p>云账号类型</p> 
     * @return CloudType <p>云账号类型</p>
     */
    public Long getCloudType() {
        return this.CloudType;
    }

    /**
     * Set <p>云账号类型</p>
     * @param CloudType <p>云账号类型</p>
     */
    public void setCloudType(Long CloudType) {
        this.CloudType = CloudType;
    }

    /**
     * Get <p>成员Id</p> 
     * @return MemberId <p>成员Id</p>
     */
    public String getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>成员Id</p>
     * @param MemberId <p>成员Id</p>
     */
    public void setMemberId(String MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>是否共享: 1共享，2非共享</p> 
     * @return IsShared <p>是否共享: 1共享，2非共享</p>
     */
    public Long getIsShared() {
        return this.IsShared;
    }

    /**
     * Set <p>是否共享: 1共享，2非共享</p>
     * @param IsShared <p>是否共享: 1共享，2非共享</p>
     */
    public void setIsShared(Long IsShared) {
        this.IsShared = IsShared;
    }

    /**
     * Get <p>是否自购: 1自购 2非自购</p> 
     * @return IsSelfBuy <p>是否自购: 1自购 2非自购</p>
     */
    public Long getIsSelfBuy() {
        return this.IsSelfBuy;
    }

    /**
     * Set <p>是否自购: 1自购 2非自购</p>
     * @param IsSelfBuy <p>是否自购: 1自购 2非自购</p>
     */
    public void setIsSelfBuy(Long IsSelfBuy) {
        this.IsSelfBuy = IsSelfBuy;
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

    public OrganizationUserLogAccess() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OrganizationUserLogAccess(OrganizationUserLogAccess source) {
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.NodeName != null) {
            this.NodeName = new String(source.NodeName);
        }
        if (source.JoinType != null) {
            this.JoinType = new String(source.JoinType);
        }
        if (source.ProductList != null) {
            this.ProductList = new String[source.ProductList.length];
            for (int i = 0; i < source.ProductList.length; i++) {
                this.ProductList[i] = new String(source.ProductList[i]);
            }
        }
        if (source.CloudType != null) {
            this.CloudType = new Long(source.CloudType);
        }
        if (source.MemberId != null) {
            this.MemberId = new String(source.MemberId);
        }
        if (source.IsShared != null) {
            this.IsShared = new Long(source.IsShared);
        }
        if (source.IsSelfBuy != null) {
            this.IsSelfBuy = new Long(source.IsSelfBuy);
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
        this.setParamSimple(map, prefix + "NodeName", this.NodeName);
        this.setParamSimple(map, prefix + "JoinType", this.JoinType);
        this.setParamArraySimple(map, prefix + "ProductList.", this.ProductList);
        this.setParamSimple(map, prefix + "CloudType", this.CloudType);
        this.setParamSimple(map, prefix + "MemberId", this.MemberId);
        this.setParamSimple(map, prefix + "IsShared", this.IsShared);
        this.setParamSimple(map, prefix + "IsSelfBuy", this.IsSelfBuy);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "MigrationPhase", this.MigrationPhase);

    }
}

