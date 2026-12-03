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

public class ClsTopicInfo extends AbstractModel {

    /**
    * 日志集 ID
    */
    @SerializedName("LogsetId")
    @Expose
    private String LogsetId;

    /**
    * 主题 ID
    */
    @SerializedName("TopicId")
    @Expose
    private String TopicId;

    /**
    * 主题名称
    */
    @SerializedName("TopicName")
    @Expose
    private String TopicName;

    /**
    * 主题分区个数
    */
    @SerializedName("PartitionCount")
    @Expose
    private Long PartitionCount;

    /**
    * 主题是否开启索引
    */
    @SerializedName("Index")
    @Expose
    private Boolean Index;

    /**
    * 非空则表示创建该日志主题的服务方 Uin
    */
    @SerializedName("AssumerUin")
    @Expose
    private Long AssumerUin;

    /**
    * 云产品标识
    */
    @SerializedName("AssumerName")
    @Expose
    private String AssumerName;

    /**
    * 创建时间，格式 yyyy-MM-dd HH:mm:ss
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 主题是否开启采集
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
    * 主题绑定的标签信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private ClsTag [] Tags;

    /**
    * 非空则表示创建该日志主题的服务方使用的角色
    */
    @SerializedName("RoleName")
    @Expose
    private String RoleName;

    /**
    * 该主题是否开启自动分裂
    */
    @SerializedName("AutoSplit")
    @Expose
    private Boolean AutoSplit;

    /**
    * 开启自动分裂时允许的最大分区数
    */
    @SerializedName("MaxSplitPartitions")
    @Expose
    private Long MaxSplitPartitions;

    /**
    * 主题的存储类型，hot/cold
    */
    @SerializedName("StorageType")
    @Expose
    private String StorageType;

    /**
    * 生命周期，单位天
    */
    @SerializedName("Period")
    @Expose
    private Long Period;

    /**
    * 云产品二级标识
    */
    @SerializedName("SubAssumerName")
    @Expose
    private String SubAssumerName;

    /**
    * 主题描述
    */
    @SerializedName("Describes")
    @Expose
    private String Describes;

    /**
    * 日志沉降标准存储生命周期，0 为未开启
    */
    @SerializedName("HotPeriod")
    @Expose
    private Long HotPeriod;

    /**
    * kms-cls 服务秘钥 id
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * 主题类型，0:日志主题，1:指标主题
    */
    @SerializedName("BizType")
    @Expose
    private Long BizType;

    /**
    * 免鉴权开关
    */
    @SerializedName("IsWebTracking")
    @Expose
    private Boolean IsWebTracking;

    /**
    * 日志主题扩展信息
    */
    @SerializedName("Extends")
    @Expose
    private ClsTopicExtendInfo Extends;

    /**
    * 异步迁移任务 ID
    */
    @SerializedName("TopicAsyncTaskID")
    @Expose
    private String TopicAsyncTaskID;

    /**
    * 异步迁移状态
    */
    @SerializedName("MigrationStatus")
    @Expose
    private Long MigrationStatus;

    /**
    * 异步迁移完成后预计生效日期
    */
    @SerializedName("EffectiveDate")
    @Expose
    private String EffectiveDate;

    /**
    * 是否开启记录公网来源 ip 和服务端接收时间
    */
    @SerializedName("IsSourceFrom")
    @Expose
    private Boolean IsSourceFrom;

    /**
    * 当前计费模式
    */
    @SerializedName("BillingMode")
    @Expose
    private Long BillingMode;

    /**
    * 异步任务成功后的新计费模式
    */
    @SerializedName("NewBillingMode")
    @Expose
    private Long NewBillingMode;

    /**
     * Get 日志集 ID 
     * @return LogsetId 日志集 ID
     */
    public String getLogsetId() {
        return this.LogsetId;
    }

    /**
     * Set 日志集 ID
     * @param LogsetId 日志集 ID
     */
    public void setLogsetId(String LogsetId) {
        this.LogsetId = LogsetId;
    }

    /**
     * Get 主题 ID 
     * @return TopicId 主题 ID
     */
    public String getTopicId() {
        return this.TopicId;
    }

    /**
     * Set 主题 ID
     * @param TopicId 主题 ID
     */
    public void setTopicId(String TopicId) {
        this.TopicId = TopicId;
    }

    /**
     * Get 主题名称 
     * @return TopicName 主题名称
     */
    public String getTopicName() {
        return this.TopicName;
    }

    /**
     * Set 主题名称
     * @param TopicName 主题名称
     */
    public void setTopicName(String TopicName) {
        this.TopicName = TopicName;
    }

    /**
     * Get 主题分区个数 
     * @return PartitionCount 主题分区个数
     */
    public Long getPartitionCount() {
        return this.PartitionCount;
    }

    /**
     * Set 主题分区个数
     * @param PartitionCount 主题分区个数
     */
    public void setPartitionCount(Long PartitionCount) {
        this.PartitionCount = PartitionCount;
    }

    /**
     * Get 主题是否开启索引 
     * @return Index 主题是否开启索引
     */
    public Boolean getIndex() {
        return this.Index;
    }

    /**
     * Set 主题是否开启索引
     * @param Index 主题是否开启索引
     */
    public void setIndex(Boolean Index) {
        this.Index = Index;
    }

    /**
     * Get 非空则表示创建该日志主题的服务方 Uin 
     * @return AssumerUin 非空则表示创建该日志主题的服务方 Uin
     */
    public Long getAssumerUin() {
        return this.AssumerUin;
    }

    /**
     * Set 非空则表示创建该日志主题的服务方 Uin
     * @param AssumerUin 非空则表示创建该日志主题的服务方 Uin
     */
    public void setAssumerUin(Long AssumerUin) {
        this.AssumerUin = AssumerUin;
    }

    /**
     * Get 云产品标识 
     * @return AssumerName 云产品标识
     */
    public String getAssumerName() {
        return this.AssumerName;
    }

    /**
     * Set 云产品标识
     * @param AssumerName 云产品标识
     */
    public void setAssumerName(String AssumerName) {
        this.AssumerName = AssumerName;
    }

    /**
     * Get 创建时间，格式 yyyy-MM-dd HH:mm:ss 
     * @return CreateTime 创建时间，格式 yyyy-MM-dd HH:mm:ss
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间，格式 yyyy-MM-dd HH:mm:ss
     * @param CreateTime 创建时间，格式 yyyy-MM-dd HH:mm:ss
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 主题是否开启采集 
     * @return Status 主题是否开启采集
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set 主题是否开启采集
     * @param Status 主题是否开启采集
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    /**
     * Get 主题绑定的标签信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags 主题绑定的标签信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClsTag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 主题绑定的标签信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags 主题绑定的标签信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(ClsTag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 非空则表示创建该日志主题的服务方使用的角色 
     * @return RoleName 非空则表示创建该日志主题的服务方使用的角色
     */
    public String getRoleName() {
        return this.RoleName;
    }

    /**
     * Set 非空则表示创建该日志主题的服务方使用的角色
     * @param RoleName 非空则表示创建该日志主题的服务方使用的角色
     */
    public void setRoleName(String RoleName) {
        this.RoleName = RoleName;
    }

    /**
     * Get 该主题是否开启自动分裂 
     * @return AutoSplit 该主题是否开启自动分裂
     */
    public Boolean getAutoSplit() {
        return this.AutoSplit;
    }

    /**
     * Set 该主题是否开启自动分裂
     * @param AutoSplit 该主题是否开启自动分裂
     */
    public void setAutoSplit(Boolean AutoSplit) {
        this.AutoSplit = AutoSplit;
    }

    /**
     * Get 开启自动分裂时允许的最大分区数 
     * @return MaxSplitPartitions 开启自动分裂时允许的最大分区数
     */
    public Long getMaxSplitPartitions() {
        return this.MaxSplitPartitions;
    }

    /**
     * Set 开启自动分裂时允许的最大分区数
     * @param MaxSplitPartitions 开启自动分裂时允许的最大分区数
     */
    public void setMaxSplitPartitions(Long MaxSplitPartitions) {
        this.MaxSplitPartitions = MaxSplitPartitions;
    }

    /**
     * Get 主题的存储类型，hot/cold 
     * @return StorageType 主题的存储类型，hot/cold
     */
    public String getStorageType() {
        return this.StorageType;
    }

    /**
     * Set 主题的存储类型，hot/cold
     * @param StorageType 主题的存储类型，hot/cold
     */
    public void setStorageType(String StorageType) {
        this.StorageType = StorageType;
    }

    /**
     * Get 生命周期，单位天 
     * @return Period 生命周期，单位天
     */
    public Long getPeriod() {
        return this.Period;
    }

    /**
     * Set 生命周期，单位天
     * @param Period 生命周期，单位天
     */
    public void setPeriod(Long Period) {
        this.Period = Period;
    }

    /**
     * Get 云产品二级标识 
     * @return SubAssumerName 云产品二级标识
     */
    public String getSubAssumerName() {
        return this.SubAssumerName;
    }

    /**
     * Set 云产品二级标识
     * @param SubAssumerName 云产品二级标识
     */
    public void setSubAssumerName(String SubAssumerName) {
        this.SubAssumerName = SubAssumerName;
    }

    /**
     * Get 主题描述 
     * @return Describes 主题描述
     */
    public String getDescribes() {
        return this.Describes;
    }

    /**
     * Set 主题描述
     * @param Describes 主题描述
     */
    public void setDescribes(String Describes) {
        this.Describes = Describes;
    }

    /**
     * Get 日志沉降标准存储生命周期，0 为未开启 
     * @return HotPeriod 日志沉降标准存储生命周期，0 为未开启
     */
    public Long getHotPeriod() {
        return this.HotPeriod;
    }

    /**
     * Set 日志沉降标准存储生命周期，0 为未开启
     * @param HotPeriod 日志沉降标准存储生命周期，0 为未开启
     */
    public void setHotPeriod(Long HotPeriod) {
        this.HotPeriod = HotPeriod;
    }

    /**
     * Get kms-cls 服务秘钥 id 
     * @return KeyId kms-cls 服务秘钥 id
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set kms-cls 服务秘钥 id
     * @param KeyId kms-cls 服务秘钥 id
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get 主题类型，0:日志主题，1:指标主题 
     * @return BizType 主题类型，0:日志主题，1:指标主题
     */
    public Long getBizType() {
        return this.BizType;
    }

    /**
     * Set 主题类型，0:日志主题，1:指标主题
     * @param BizType 主题类型，0:日志主题，1:指标主题
     */
    public void setBizType(Long BizType) {
        this.BizType = BizType;
    }

    /**
     * Get 免鉴权开关 
     * @return IsWebTracking 免鉴权开关
     */
    public Boolean getIsWebTracking() {
        return this.IsWebTracking;
    }

    /**
     * Set 免鉴权开关
     * @param IsWebTracking 免鉴权开关
     */
    public void setIsWebTracking(Boolean IsWebTracking) {
        this.IsWebTracking = IsWebTracking;
    }

    /**
     * Get 日志主题扩展信息 
     * @return Extends 日志主题扩展信息
     */
    public ClsTopicExtendInfo getExtends() {
        return this.Extends;
    }

    /**
     * Set 日志主题扩展信息
     * @param Extends 日志主题扩展信息
     */
    public void setExtends(ClsTopicExtendInfo Extends) {
        this.Extends = Extends;
    }

    /**
     * Get 异步迁移任务 ID 
     * @return TopicAsyncTaskID 异步迁移任务 ID
     */
    public String getTopicAsyncTaskID() {
        return this.TopicAsyncTaskID;
    }

    /**
     * Set 异步迁移任务 ID
     * @param TopicAsyncTaskID 异步迁移任务 ID
     */
    public void setTopicAsyncTaskID(String TopicAsyncTaskID) {
        this.TopicAsyncTaskID = TopicAsyncTaskID;
    }

    /**
     * Get 异步迁移状态 
     * @return MigrationStatus 异步迁移状态
     */
    public Long getMigrationStatus() {
        return this.MigrationStatus;
    }

    /**
     * Set 异步迁移状态
     * @param MigrationStatus 异步迁移状态
     */
    public void setMigrationStatus(Long MigrationStatus) {
        this.MigrationStatus = MigrationStatus;
    }

    /**
     * Get 异步迁移完成后预计生效日期 
     * @return EffectiveDate 异步迁移完成后预计生效日期
     */
    public String getEffectiveDate() {
        return this.EffectiveDate;
    }

    /**
     * Set 异步迁移完成后预计生效日期
     * @param EffectiveDate 异步迁移完成后预计生效日期
     */
    public void setEffectiveDate(String EffectiveDate) {
        this.EffectiveDate = EffectiveDate;
    }

    /**
     * Get 是否开启记录公网来源 ip 和服务端接收时间 
     * @return IsSourceFrom 是否开启记录公网来源 ip 和服务端接收时间
     */
    public Boolean getIsSourceFrom() {
        return this.IsSourceFrom;
    }

    /**
     * Set 是否开启记录公网来源 ip 和服务端接收时间
     * @param IsSourceFrom 是否开启记录公网来源 ip 和服务端接收时间
     */
    public void setIsSourceFrom(Boolean IsSourceFrom) {
        this.IsSourceFrom = IsSourceFrom;
    }

    /**
     * Get 当前计费模式 
     * @return BillingMode 当前计费模式
     */
    public Long getBillingMode() {
        return this.BillingMode;
    }

    /**
     * Set 当前计费模式
     * @param BillingMode 当前计费模式
     */
    public void setBillingMode(Long BillingMode) {
        this.BillingMode = BillingMode;
    }

    /**
     * Get 异步任务成功后的新计费模式 
     * @return NewBillingMode 异步任务成功后的新计费模式
     */
    public Long getNewBillingMode() {
        return this.NewBillingMode;
    }

    /**
     * Set 异步任务成功后的新计费模式
     * @param NewBillingMode 异步任务成功后的新计费模式
     */
    public void setNewBillingMode(Long NewBillingMode) {
        this.NewBillingMode = NewBillingMode;
    }

    public ClsTopicInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ClsTopicInfo(ClsTopicInfo source) {
        if (source.LogsetId != null) {
            this.LogsetId = new String(source.LogsetId);
        }
        if (source.TopicId != null) {
            this.TopicId = new String(source.TopicId);
        }
        if (source.TopicName != null) {
            this.TopicName = new String(source.TopicName);
        }
        if (source.PartitionCount != null) {
            this.PartitionCount = new Long(source.PartitionCount);
        }
        if (source.Index != null) {
            this.Index = new Boolean(source.Index);
        }
        if (source.AssumerUin != null) {
            this.AssumerUin = new Long(source.AssumerUin);
        }
        if (source.AssumerName != null) {
            this.AssumerName = new String(source.AssumerName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
        if (source.Tags != null) {
            this.Tags = new ClsTag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new ClsTag(source.Tags[i]);
            }
        }
        if (source.RoleName != null) {
            this.RoleName = new String(source.RoleName);
        }
        if (source.AutoSplit != null) {
            this.AutoSplit = new Boolean(source.AutoSplit);
        }
        if (source.MaxSplitPartitions != null) {
            this.MaxSplitPartitions = new Long(source.MaxSplitPartitions);
        }
        if (source.StorageType != null) {
            this.StorageType = new String(source.StorageType);
        }
        if (source.Period != null) {
            this.Period = new Long(source.Period);
        }
        if (source.SubAssumerName != null) {
            this.SubAssumerName = new String(source.SubAssumerName);
        }
        if (source.Describes != null) {
            this.Describes = new String(source.Describes);
        }
        if (source.HotPeriod != null) {
            this.HotPeriod = new Long(source.HotPeriod);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.BizType != null) {
            this.BizType = new Long(source.BizType);
        }
        if (source.IsWebTracking != null) {
            this.IsWebTracking = new Boolean(source.IsWebTracking);
        }
        if (source.Extends != null) {
            this.Extends = new ClsTopicExtendInfo(source.Extends);
        }
        if (source.TopicAsyncTaskID != null) {
            this.TopicAsyncTaskID = new String(source.TopicAsyncTaskID);
        }
        if (source.MigrationStatus != null) {
            this.MigrationStatus = new Long(source.MigrationStatus);
        }
        if (source.EffectiveDate != null) {
            this.EffectiveDate = new String(source.EffectiveDate);
        }
        if (source.IsSourceFrom != null) {
            this.IsSourceFrom = new Boolean(source.IsSourceFrom);
        }
        if (source.BillingMode != null) {
            this.BillingMode = new Long(source.BillingMode);
        }
        if (source.NewBillingMode != null) {
            this.NewBillingMode = new Long(source.NewBillingMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogsetId", this.LogsetId);
        this.setParamSimple(map, prefix + "TopicId", this.TopicId);
        this.setParamSimple(map, prefix + "TopicName", this.TopicName);
        this.setParamSimple(map, prefix + "PartitionCount", this.PartitionCount);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamSimple(map, prefix + "AssumerUin", this.AssumerUin);
        this.setParamSimple(map, prefix + "AssumerName", this.AssumerName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "RoleName", this.RoleName);
        this.setParamSimple(map, prefix + "AutoSplit", this.AutoSplit);
        this.setParamSimple(map, prefix + "MaxSplitPartitions", this.MaxSplitPartitions);
        this.setParamSimple(map, prefix + "StorageType", this.StorageType);
        this.setParamSimple(map, prefix + "Period", this.Period);
        this.setParamSimple(map, prefix + "SubAssumerName", this.SubAssumerName);
        this.setParamSimple(map, prefix + "Describes", this.Describes);
        this.setParamSimple(map, prefix + "HotPeriod", this.HotPeriod);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "BizType", this.BizType);
        this.setParamSimple(map, prefix + "IsWebTracking", this.IsWebTracking);
        this.setParamObj(map, prefix + "Extends.", this.Extends);
        this.setParamSimple(map, prefix + "TopicAsyncTaskID", this.TopicAsyncTaskID);
        this.setParamSimple(map, prefix + "MigrationStatus", this.MigrationStatus);
        this.setParamSimple(map, prefix + "EffectiveDate", this.EffectiveDate);
        this.setParamSimple(map, prefix + "IsSourceFrom", this.IsSourceFrom);
        this.setParamSimple(map, prefix + "BillingMode", this.BillingMode);
        this.setParamSimple(map, prefix + "NewBillingMode", this.NewBillingMode);

    }
}

