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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GetComputeRsp extends AbstractModel {

    /**
    * 接入信息列表
    */
    @SerializedName("AccessInfos")
    @Expose
    private ComputeAccessInfo [] AccessInfos;

    /**
    * 基本信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BasicInfo")
    @Expose
    private ComputeBasicInfo BasicInfo;

    /**
    * 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
    */
    @SerializedName("BillType")
    @Expose
    private String BillType;

    /**
    * 资源能力列表：当前调用者对该计算资源拥有的操作能力，由平台 ACL 权限按最高档位收敛后返回。取值：read（查看资源）、read1（备用查看标识，历史兼容字段，始终与 read 成对返回、语义相同且无独立业务含义，调用方按 read 判断即可）、edit（编辑资源配置）、delete（删除资源）、manage（管理资源，含授权、变配与绑定）、run（启动资源）、stop（停止资源）、use（使用资源提交任务）。返回规则：MANAGE 档返回 read/read1/delete/edit/manage/run/stop/use 共 8 项；EDIT 档返回 read/read1/edit/run/stop/use；USE 档返回 read/read1/use；VIEW 档返回 read/read1；无查看权限时 GetCompute 直接返回权限错误，不返回空列表
    */
    @SerializedName("Capabilities")
    @Expose
    private String [] Capabilities;

    /**
    * 创建时间，Unix 时间戳（毫秒）
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 创建者
    */
    @SerializedName("Creator")
    @Expose
    private String Creator;

    /**
    * 描述信息
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 引擎 ID
    */
    @SerializedName("EngineId")
    @Expose
    private String EngineId;

    /**
    * 引擎地域
    */
    @SerializedName("EngineRegion")
    @Expose
    private String EngineRegion;

    /**
    * 到期时间，Unix 时间戳（毫秒）
    */
    @SerializedName("ExpirationTime")
    @Expose
    private String ExpirationTime;

    /**
    * 付费信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PayInfo")
    @Expose
    private PayInfoOpenAPI PayInfo;

    /**
    * 资源配置信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResourceConfig")
    @Expose
    private ComputeConfig ResourceConfig;

    /**
    * 更新时间，Unix 时间戳（毫秒）
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get 接入信息列表 
     * @return AccessInfos 接入信息列表
     */
    public ComputeAccessInfo [] getAccessInfos() {
        return this.AccessInfos;
    }

    /**
     * Set 接入信息列表
     * @param AccessInfos 接入信息列表
     */
    public void setAccessInfos(ComputeAccessInfo [] AccessInfos) {
        this.AccessInfos = AccessInfos;
    }

    /**
     * Get 基本信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BasicInfo 基本信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComputeBasicInfo getBasicInfo() {
        return this.BasicInfo;
    }

    /**
     * Set 基本信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param BasicInfo 基本信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBasicInfo(ComputeBasicInfo BasicInfo) {
        this.BasicInfo = BasicInfo;
    }

    /**
     * Get 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月） 
     * @return BillType 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     */
    public String getBillType() {
        return this.BillType;
    }

    /**
     * Set 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     * @param BillType 计费模式。枚举值：postpaid（按量计费）、prepaid（包年包月）
     */
    public void setBillType(String BillType) {
        this.BillType = BillType;
    }

    /**
     * Get 资源能力列表：当前调用者对该计算资源拥有的操作能力，由平台 ACL 权限按最高档位收敛后返回。取值：read（查看资源）、read1（备用查看标识，历史兼容字段，始终与 read 成对返回、语义相同且无独立业务含义，调用方按 read 判断即可）、edit（编辑资源配置）、delete（删除资源）、manage（管理资源，含授权、变配与绑定）、run（启动资源）、stop（停止资源）、use（使用资源提交任务）。返回规则：MANAGE 档返回 read/read1/delete/edit/manage/run/stop/use 共 8 项；EDIT 档返回 read/read1/edit/run/stop/use；USE 档返回 read/read1/use；VIEW 档返回 read/read1；无查看权限时 GetCompute 直接返回权限错误，不返回空列表 
     * @return Capabilities 资源能力列表：当前调用者对该计算资源拥有的操作能力，由平台 ACL 权限按最高档位收敛后返回。取值：read（查看资源）、read1（备用查看标识，历史兼容字段，始终与 read 成对返回、语义相同且无独立业务含义，调用方按 read 判断即可）、edit（编辑资源配置）、delete（删除资源）、manage（管理资源，含授权、变配与绑定）、run（启动资源）、stop（停止资源）、use（使用资源提交任务）。返回规则：MANAGE 档返回 read/read1/delete/edit/manage/run/stop/use 共 8 项；EDIT 档返回 read/read1/edit/run/stop/use；USE 档返回 read/read1/use；VIEW 档返回 read/read1；无查看权限时 GetCompute 直接返回权限错误，不返回空列表
     */
    public String [] getCapabilities() {
        return this.Capabilities;
    }

    /**
     * Set 资源能力列表：当前调用者对该计算资源拥有的操作能力，由平台 ACL 权限按最高档位收敛后返回。取值：read（查看资源）、read1（备用查看标识，历史兼容字段，始终与 read 成对返回、语义相同且无独立业务含义，调用方按 read 判断即可）、edit（编辑资源配置）、delete（删除资源）、manage（管理资源，含授权、变配与绑定）、run（启动资源）、stop（停止资源）、use（使用资源提交任务）。返回规则：MANAGE 档返回 read/read1/delete/edit/manage/run/stop/use 共 8 项；EDIT 档返回 read/read1/edit/run/stop/use；USE 档返回 read/read1/use；VIEW 档返回 read/read1；无查看权限时 GetCompute 直接返回权限错误，不返回空列表
     * @param Capabilities 资源能力列表：当前调用者对该计算资源拥有的操作能力，由平台 ACL 权限按最高档位收敛后返回。取值：read（查看资源）、read1（备用查看标识，历史兼容字段，始终与 read 成对返回、语义相同且无独立业务含义，调用方按 read 判断即可）、edit（编辑资源配置）、delete（删除资源）、manage（管理资源，含授权、变配与绑定）、run（启动资源）、stop（停止资源）、use（使用资源提交任务）。返回规则：MANAGE 档返回 read/read1/delete/edit/manage/run/stop/use 共 8 项；EDIT 档返回 read/read1/edit/run/stop/use；USE 档返回 read/read1/use；VIEW 档返回 read/read1；无查看权限时 GetCompute 直接返回权限错误，不返回空列表
     */
    public void setCapabilities(String [] Capabilities) {
        this.Capabilities = Capabilities;
    }

    /**
     * Get 创建时间，Unix 时间戳（毫秒） 
     * @return CreateTime 创建时间，Unix 时间戳（毫秒）
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间，Unix 时间戳（毫秒）
     * @param CreateTime 创建时间，Unix 时间戳（毫秒）
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 创建者 
     * @return Creator 创建者
     */
    public String getCreator() {
        return this.Creator;
    }

    /**
     * Set 创建者
     * @param Creator 创建者
     */
    public void setCreator(String Creator) {
        this.Creator = Creator;
    }

    /**
     * Get 描述信息 
     * @return Description 描述信息
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 描述信息
     * @param Description 描述信息
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 引擎 ID 
     * @return EngineId 引擎 ID
     */
    public String getEngineId() {
        return this.EngineId;
    }

    /**
     * Set 引擎 ID
     * @param EngineId 引擎 ID
     */
    public void setEngineId(String EngineId) {
        this.EngineId = EngineId;
    }

    /**
     * Get 引擎地域 
     * @return EngineRegion 引擎地域
     */
    public String getEngineRegion() {
        return this.EngineRegion;
    }

    /**
     * Set 引擎地域
     * @param EngineRegion 引擎地域
     */
    public void setEngineRegion(String EngineRegion) {
        this.EngineRegion = EngineRegion;
    }

    /**
     * Get 到期时间，Unix 时间戳（毫秒） 
     * @return ExpirationTime 到期时间，Unix 时间戳（毫秒）
     */
    public String getExpirationTime() {
        return this.ExpirationTime;
    }

    /**
     * Set 到期时间，Unix 时间戳（毫秒）
     * @param ExpirationTime 到期时间，Unix 时间戳（毫秒）
     */
    public void setExpirationTime(String ExpirationTime) {
        this.ExpirationTime = ExpirationTime;
    }

    /**
     * Get 付费信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PayInfo 付费信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PayInfoOpenAPI getPayInfo() {
        return this.PayInfo;
    }

    /**
     * Set 付费信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param PayInfo 付费信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPayInfo(PayInfoOpenAPI PayInfo) {
        this.PayInfo = PayInfo;
    }

    /**
     * Get 资源配置信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResourceConfig 资源配置信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComputeConfig getResourceConfig() {
        return this.ResourceConfig;
    }

    /**
     * Set 资源配置信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResourceConfig 资源配置信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResourceConfig(ComputeConfig ResourceConfig) {
        this.ResourceConfig = ResourceConfig;
    }

    /**
     * Get 更新时间，Unix 时间戳（毫秒） 
     * @return UpdateTime 更新时间，Unix 时间戳（毫秒）
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间，Unix 时间戳（毫秒）
     * @param UpdateTime 更新时间，Unix 时间戳（毫秒）
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public GetComputeRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetComputeRsp(GetComputeRsp source) {
        if (source.AccessInfos != null) {
            this.AccessInfos = new ComputeAccessInfo[source.AccessInfos.length];
            for (int i = 0; i < source.AccessInfos.length; i++) {
                this.AccessInfos[i] = new ComputeAccessInfo(source.AccessInfos[i]);
            }
        }
        if (source.BasicInfo != null) {
            this.BasicInfo = new ComputeBasicInfo(source.BasicInfo);
        }
        if (source.BillType != null) {
            this.BillType = new String(source.BillType);
        }
        if (source.Capabilities != null) {
            this.Capabilities = new String[source.Capabilities.length];
            for (int i = 0; i < source.Capabilities.length; i++) {
                this.Capabilities[i] = new String(source.Capabilities[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Creator != null) {
            this.Creator = new String(source.Creator);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.EngineId != null) {
            this.EngineId = new String(source.EngineId);
        }
        if (source.EngineRegion != null) {
            this.EngineRegion = new String(source.EngineRegion);
        }
        if (source.ExpirationTime != null) {
            this.ExpirationTime = new String(source.ExpirationTime);
        }
        if (source.PayInfo != null) {
            this.PayInfo = new PayInfoOpenAPI(source.PayInfo);
        }
        if (source.ResourceConfig != null) {
            this.ResourceConfig = new ComputeConfig(source.ResourceConfig);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "AccessInfos.", this.AccessInfos);
        this.setParamObj(map, prefix + "BasicInfo.", this.BasicInfo);
        this.setParamSimple(map, prefix + "BillType", this.BillType);
        this.setParamArraySimple(map, prefix + "Capabilities.", this.Capabilities);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Creator", this.Creator);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "EngineId", this.EngineId);
        this.setParamSimple(map, prefix + "EngineRegion", this.EngineRegion);
        this.setParamSimple(map, prefix + "ExpirationTime", this.ExpirationTime);
        this.setParamObj(map, prefix + "PayInfo.", this.PayInfo);
        this.setParamObj(map, prefix + "ResourceConfig.", this.ResourceConfig);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

