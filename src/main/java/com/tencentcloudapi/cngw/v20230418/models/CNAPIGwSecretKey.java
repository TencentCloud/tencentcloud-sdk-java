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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CNAPIGwSecretKey extends AbstractModel {

    /**
    * <p>绑定数</p>
    */
    @SerializedName("BindCount")
    @Expose
    private Long BindCount;

    /**
    * <p>是否可以绑定</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CanBind")
    @Expose
    private Boolean CanBind;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>密钥生成方式。</p><p>枚举值：</p><ul><li>System： 系统自动生成</li><li>Custom： 用户自定义</li><li>KMS： 使用 KMS 密钥</li></ul>
    */
    @SerializedName("GenerateType")
    @Expose
    private String GenerateType;

    /**
    * <p>JWT凭证配置</p>
    */
    @SerializedName("JWTCredentialConfig")
    @Expose
    private AIGWJWTCredentialConfig JWTCredentialConfig;

    /**
    * <p>KMS凭证名字</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("KmsKeyName")
    @Expose
    private String KmsKeyName;

    /**
    * <p>KMS凭证版本</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("KmsKeyVersion")
    @Expose
    private String KmsKeyVersion;

    /**
    * <p>修改时间</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>密钥名字</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>OAuth2凭证配置</p>
    */
    @SerializedName("OAuthCredentialConfig")
    @Expose
    private AIGWOAuthCredentialConfig OAuthCredentialConfig;

    /**
    * <p>OIDC凭证配置</p>
    */
    @SerializedName("OIDCCredentialConfig")
    @Expose
    private AIGWOIDCCredentialConfig OIDCCredentialConfig;

    /**
    * <p>Agent 密钥类型</p>
    */
    @SerializedName("Provider")
    @Expose
    private String Provider;

    /**
    * <p>密钥归属资源类型。</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ModelService： 模型服务</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>密钥id</p>
    */
    @SerializedName("SecretKeyId")
    @Expose
    private String SecretKeyId;

    /**
    * <p>密钥协议类型。</p>
    */
    @SerializedName("SecretType")
    @Expose
    private String SecretType;

    /**
    * <p>密钥明文</p>
    */
    @SerializedName("SecretValue")
    @Expose
    private String SecretValue;

    /**
    * <p>状态。</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>同步状态</p><p>枚举值：</p><ul><li>Fail： 失败</li><li>Success： 成功</li></ul>
    */
    @SerializedName("SyncStatus")
    @Expose
    private String SyncStatus;

    /**
    * <p>资源类型</p><p>枚举值：</p><ul><li>Public： 公共</li><li>Private： 私有</li><li>SourceDeleted： 资源删除</li></ul>
    */
    @SerializedName("SourceType")
    @Expose
    private String SourceType;

    /**
    * <p>同步版本</p>
    */
    @SerializedName("SyncedVersion")
    @Expose
    private String SyncedVersion;

    /**
    * <p>AK/SK凭证配置</p>
    */
    @SerializedName("AKSKCredentialConfig")
    @Expose
    private AIGWAKSKCredentialConfig AKSKCredentialConfig;

    /**
    * <p>CAM凭证配置</p>
    */
    @SerializedName("CAMCredentialConfig")
    @Expose
    private AIGWCAMCredentialConfig CAMCredentialConfig;

    /**
    * <p>Bearer Token凭证配置</p>
    */
    @SerializedName("BearerTokenCredentialConfig")
    @Expose
    private AIGWBearerTokenCredentialConfig BearerTokenCredentialConfig;

    /**
    * <p>Basic Auth凭证配置</p>
    */
    @SerializedName("BasicCredentialConfig")
    @Expose
    private AIGWBasicCredentialConfig BasicCredentialConfig;

    /**
    * <p>自定义Header凭证配置</p>
    */
    @SerializedName("CustomHeaderCredentialConfig")
    @Expose
    private AIGWCustomHeaderCredentialConfig CustomHeaderCredentialConfig;

    /**
    * <p>自定义Query参数凭证配置</p>
    */
    @SerializedName("QueryParamCredentialConfig")
    @Expose
    private AIGWQueryParamCredentialConfig QueryParamCredentialConfig;

    /**
    * <p>该消费者密钥绑定的模型密钥列表</p>
    */
    @SerializedName("BoundModelSecretKeys")
    @Expose
    private AIGWSimpleSecretKey [] BoundModelSecretKeys;

    /**
    * <p>绑定了该模型密钥的消费者密钥列表</p>
    */
    @SerializedName("BoundConsumerSecretKeys")
    @Expose
    private AIGWSimpleSecretKey [] BoundConsumerSecretKeys;

    /**
    * <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。凭证内容生成方式：System 自动生成、Custom 自定义、KMS。旧 GenerateType=AutoWithConsumer 映射为 System；其他值保持原 GenerateType，未知值由前端显示“未知”。不改写原 GenerateType。</p>
    */
    @SerializedName("CredentialGenerateType")
    @Expose
    private String CredentialGenerateType;

    /**
    * <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。创建来源：Manual 手动新建、AutoWithConsumer 随消费者自动新建、Batch 批量新建。按持久化 BatchId 和原 GenerateType 判定，不按名称前缀猜测。</p>
    */
    @SerializedName("CreationSource")
    @Expose
    private String CreationSource;

    /**
    * <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。批量创建填原批次 ID，非批量为空字符串。来源关联随密钥保留，不因批次结果过期而消失；此字段不表示批次结果或明文仍可读取。</p>
    */
    @SerializedName("BatchId")
    @Expose
    private String BatchId;

    /**
    * <p>最后一个有效整数秒，UTC RFC3339；其后一秒起到期。永久或不适用时为空字符串。</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>到期日，按 ExpireTimeZone 返回 YYYY-MM-DD；永久或不适用时为空字符串。</p>
    */
    @SerializedName("ExpireDate")
    @Expose
    private String ExpireDate;

    /**
    * <p>到期时间的 IANA 时区，如 Asia/Shanghai；永久或不适用时为空字符串。</p>
    */
    @SerializedName("ExpireTimeZone")
    @Expose
    private String ExpireTimeZone;

    /**
    * <p>到期前提醒天数，降序排列；无提醒、永久或不适用时为空数组。</p>
    */
    @SerializedName("ReminderDays")
    @Expose
    private Long [] ReminderDays;

    /**
    * <p>有效期乐观锁版本，修改时作为 ExpectedExpireVersion 传回；不适用时为 0。</p>
    */
    @SerializedName("ExpireVersion")
    @Expose
    private Long ExpireVersion;

    /**
    * <p>有效期状态：NotApplicable、Permanent、Valid、ExpiringSoon、Expired；ExpiringSoon 表示剩余有效期不超过 7 天。</p>
    */
    @SerializedName("ExpirationStatus")
    @Expose
    private String ExpirationStatus;

    /**
    * <p>有效期配置同步状态：NotApplicable、Pending、CPApplied、Failed。CPApplied 表示控制面应用完成，不代表全部数据面已确认。</p>
    */
    @SerializedName("ExpirationSyncStatus")
    @Expose
    private String ExpirationSyncStatus;

    /**
    * <p>禁用原因：空字符串、Manual、Expired、Unknown。</p>
    */
    @SerializedName("DisableReason")
    @Expose
    private String DisableReason;

    /**
    * <p>恢复启用时间，UTC RFC3339；无记录或不适用时为空字符串。</p>
    */
    @SerializedName("RecoveryTime")
    @Expose
    private String RecoveryTime;

    /**
    * <p>是否允许通过专用查看接口读取 API Key 明文；综合密钥状态、到期状态与当前调用方权限判断。</p>
    */
    @SerializedName("CanRevealSecretValue")
    @Expose
    private Boolean CanRevealSecretValue;

    /**
     * Get <p>绑定数</p> 
     * @return BindCount <p>绑定数</p>
     */
    public Long getBindCount() {
        return this.BindCount;
    }

    /**
     * Set <p>绑定数</p>
     * @param BindCount <p>绑定数</p>
     */
    public void setBindCount(Long BindCount) {
        this.BindCount = BindCount;
    }

    /**
     * Get <p>是否可以绑定</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CanBind <p>是否可以绑定</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getCanBind() {
        return this.CanBind;
    }

    /**
     * Set <p>是否可以绑定</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CanBind <p>是否可以绑定</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCanBind(Boolean CanBind) {
        this.CanBind = CanBind;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description <p>描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description <p>描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>密钥生成方式。</p><p>枚举值：</p><ul><li>System： 系统自动生成</li><li>Custom： 用户自定义</li><li>KMS： 使用 KMS 密钥</li></ul> 
     * @return GenerateType <p>密钥生成方式。</p><p>枚举值：</p><ul><li>System： 系统自动生成</li><li>Custom： 用户自定义</li><li>KMS： 使用 KMS 密钥</li></ul>
     */
    public String getGenerateType() {
        return this.GenerateType;
    }

    /**
     * Set <p>密钥生成方式。</p><p>枚举值：</p><ul><li>System： 系统自动生成</li><li>Custom： 用户自定义</li><li>KMS： 使用 KMS 密钥</li></ul>
     * @param GenerateType <p>密钥生成方式。</p><p>枚举值：</p><ul><li>System： 系统自动生成</li><li>Custom： 用户自定义</li><li>KMS： 使用 KMS 密钥</li></ul>
     */
    public void setGenerateType(String GenerateType) {
        this.GenerateType = GenerateType;
    }

    /**
     * Get <p>JWT凭证配置</p> 
     * @return JWTCredentialConfig <p>JWT凭证配置</p>
     */
    public AIGWJWTCredentialConfig getJWTCredentialConfig() {
        return this.JWTCredentialConfig;
    }

    /**
     * Set <p>JWT凭证配置</p>
     * @param JWTCredentialConfig <p>JWT凭证配置</p>
     */
    public void setJWTCredentialConfig(AIGWJWTCredentialConfig JWTCredentialConfig) {
        this.JWTCredentialConfig = JWTCredentialConfig;
    }

    /**
     * Get <p>KMS凭证名字</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return KmsKeyName <p>KMS凭证名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKmsKeyName() {
        return this.KmsKeyName;
    }

    /**
     * Set <p>KMS凭证名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param KmsKeyName <p>KMS凭证名字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKmsKeyName(String KmsKeyName) {
        this.KmsKeyName = KmsKeyName;
    }

    /**
     * Get <p>KMS凭证版本</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return KmsKeyVersion <p>KMS凭证版本</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKmsKeyVersion() {
        return this.KmsKeyVersion;
    }

    /**
     * Set <p>KMS凭证版本</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param KmsKeyVersion <p>KMS凭证版本</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKmsKeyVersion(String KmsKeyVersion) {
        this.KmsKeyVersion = KmsKeyVersion;
    }

    /**
     * Get <p>修改时间</p> 
     * @return ModifyTime <p>修改时间</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>修改时间</p>
     * @param ModifyTime <p>修改时间</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>密钥名字</p> 
     * @return Name <p>密钥名字</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>密钥名字</p>
     * @param Name <p>密钥名字</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>OAuth2凭证配置</p> 
     * @return OAuthCredentialConfig <p>OAuth2凭证配置</p>
     */
    public AIGWOAuthCredentialConfig getOAuthCredentialConfig() {
        return this.OAuthCredentialConfig;
    }

    /**
     * Set <p>OAuth2凭证配置</p>
     * @param OAuthCredentialConfig <p>OAuth2凭证配置</p>
     */
    public void setOAuthCredentialConfig(AIGWOAuthCredentialConfig OAuthCredentialConfig) {
        this.OAuthCredentialConfig = OAuthCredentialConfig;
    }

    /**
     * Get <p>OIDC凭证配置</p> 
     * @return OIDCCredentialConfig <p>OIDC凭证配置</p>
     */
    public AIGWOIDCCredentialConfig getOIDCCredentialConfig() {
        return this.OIDCCredentialConfig;
    }

    /**
     * Set <p>OIDC凭证配置</p>
     * @param OIDCCredentialConfig <p>OIDC凭证配置</p>
     */
    public void setOIDCCredentialConfig(AIGWOIDCCredentialConfig OIDCCredentialConfig) {
        this.OIDCCredentialConfig = OIDCCredentialConfig;
    }

    /**
     * Get <p>Agent 密钥类型</p> 
     * @return Provider <p>Agent 密钥类型</p>
     */
    public String getProvider() {
        return this.Provider;
    }

    /**
     * Set <p>Agent 密钥类型</p>
     * @param Provider <p>Agent 密钥类型</p>
     */
    public void setProvider(String Provider) {
        this.Provider = Provider;
    }

    /**
     * Get <p>密钥归属资源类型。</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ModelService： 模型服务</li></ul> 
     * @return ResourceType <p>密钥归属资源类型。</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ModelService： 模型服务</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>密钥归属资源类型。</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ModelService： 模型服务</li></ul>
     * @param ResourceType <p>密钥归属资源类型。</p><p>枚举值：</p><ul><li>Consumer： 消费者</li><li>ModelService： 模型服务</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>密钥id</p> 
     * @return SecretKeyId <p>密钥id</p>
     */
    public String getSecretKeyId() {
        return this.SecretKeyId;
    }

    /**
     * Set <p>密钥id</p>
     * @param SecretKeyId <p>密钥id</p>
     */
    public void setSecretKeyId(String SecretKeyId) {
        this.SecretKeyId = SecretKeyId;
    }

    /**
     * Get <p>密钥协议类型。</p> 
     * @return SecretType <p>密钥协议类型。</p>
     */
    public String getSecretType() {
        return this.SecretType;
    }

    /**
     * Set <p>密钥协议类型。</p>
     * @param SecretType <p>密钥协议类型。</p>
     */
    public void setSecretType(String SecretType) {
        this.SecretType = SecretType;
    }

    /**
     * Get <p>密钥明文</p> 
     * @return SecretValue <p>密钥明文</p>
     */
    public String getSecretValue() {
        return this.SecretValue;
    }

    /**
     * Set <p>密钥明文</p>
     * @param SecretValue <p>密钥明文</p>
     */
    public void setSecretValue(String SecretValue) {
        this.SecretValue = SecretValue;
    }

    /**
     * Get <p>状态。</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul> 
     * @return Status <p>状态。</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态。</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     * @param Status <p>状态。</p><p>枚举值：</p><ul><li>Enable： 启用</li><li>Disable： 禁用</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>同步状态</p><p>枚举值：</p><ul><li>Fail： 失败</li><li>Success： 成功</li></ul> 
     * @return SyncStatus <p>同步状态</p><p>枚举值：</p><ul><li>Fail： 失败</li><li>Success： 成功</li></ul>
     */
    public String getSyncStatus() {
        return this.SyncStatus;
    }

    /**
     * Set <p>同步状态</p><p>枚举值：</p><ul><li>Fail： 失败</li><li>Success： 成功</li></ul>
     * @param SyncStatus <p>同步状态</p><p>枚举值：</p><ul><li>Fail： 失败</li><li>Success： 成功</li></ul>
     */
    public void setSyncStatus(String SyncStatus) {
        this.SyncStatus = SyncStatus;
    }

    /**
     * Get <p>资源类型</p><p>枚举值：</p><ul><li>Public： 公共</li><li>Private： 私有</li><li>SourceDeleted： 资源删除</li></ul> 
     * @return SourceType <p>资源类型</p><p>枚举值：</p><ul><li>Public： 公共</li><li>Private： 私有</li><li>SourceDeleted： 资源删除</li></ul>
     */
    public String getSourceType() {
        return this.SourceType;
    }

    /**
     * Set <p>资源类型</p><p>枚举值：</p><ul><li>Public： 公共</li><li>Private： 私有</li><li>SourceDeleted： 资源删除</li></ul>
     * @param SourceType <p>资源类型</p><p>枚举值：</p><ul><li>Public： 公共</li><li>Private： 私有</li><li>SourceDeleted： 资源删除</li></ul>
     */
    public void setSourceType(String SourceType) {
        this.SourceType = SourceType;
    }

    /**
     * Get <p>同步版本</p> 
     * @return SyncedVersion <p>同步版本</p>
     */
    public String getSyncedVersion() {
        return this.SyncedVersion;
    }

    /**
     * Set <p>同步版本</p>
     * @param SyncedVersion <p>同步版本</p>
     */
    public void setSyncedVersion(String SyncedVersion) {
        this.SyncedVersion = SyncedVersion;
    }

    /**
     * Get <p>AK/SK凭证配置</p> 
     * @return AKSKCredentialConfig <p>AK/SK凭证配置</p>
     */
    public AIGWAKSKCredentialConfig getAKSKCredentialConfig() {
        return this.AKSKCredentialConfig;
    }

    /**
     * Set <p>AK/SK凭证配置</p>
     * @param AKSKCredentialConfig <p>AK/SK凭证配置</p>
     */
    public void setAKSKCredentialConfig(AIGWAKSKCredentialConfig AKSKCredentialConfig) {
        this.AKSKCredentialConfig = AKSKCredentialConfig;
    }

    /**
     * Get <p>CAM凭证配置</p> 
     * @return CAMCredentialConfig <p>CAM凭证配置</p>
     */
    public AIGWCAMCredentialConfig getCAMCredentialConfig() {
        return this.CAMCredentialConfig;
    }

    /**
     * Set <p>CAM凭证配置</p>
     * @param CAMCredentialConfig <p>CAM凭证配置</p>
     */
    public void setCAMCredentialConfig(AIGWCAMCredentialConfig CAMCredentialConfig) {
        this.CAMCredentialConfig = CAMCredentialConfig;
    }

    /**
     * Get <p>Bearer Token凭证配置</p> 
     * @return BearerTokenCredentialConfig <p>Bearer Token凭证配置</p>
     */
    public AIGWBearerTokenCredentialConfig getBearerTokenCredentialConfig() {
        return this.BearerTokenCredentialConfig;
    }

    /**
     * Set <p>Bearer Token凭证配置</p>
     * @param BearerTokenCredentialConfig <p>Bearer Token凭证配置</p>
     */
    public void setBearerTokenCredentialConfig(AIGWBearerTokenCredentialConfig BearerTokenCredentialConfig) {
        this.BearerTokenCredentialConfig = BearerTokenCredentialConfig;
    }

    /**
     * Get <p>Basic Auth凭证配置</p> 
     * @return BasicCredentialConfig <p>Basic Auth凭证配置</p>
     */
    public AIGWBasicCredentialConfig getBasicCredentialConfig() {
        return this.BasicCredentialConfig;
    }

    /**
     * Set <p>Basic Auth凭证配置</p>
     * @param BasicCredentialConfig <p>Basic Auth凭证配置</p>
     */
    public void setBasicCredentialConfig(AIGWBasicCredentialConfig BasicCredentialConfig) {
        this.BasicCredentialConfig = BasicCredentialConfig;
    }

    /**
     * Get <p>自定义Header凭证配置</p> 
     * @return CustomHeaderCredentialConfig <p>自定义Header凭证配置</p>
     */
    public AIGWCustomHeaderCredentialConfig getCustomHeaderCredentialConfig() {
        return this.CustomHeaderCredentialConfig;
    }

    /**
     * Set <p>自定义Header凭证配置</p>
     * @param CustomHeaderCredentialConfig <p>自定义Header凭证配置</p>
     */
    public void setCustomHeaderCredentialConfig(AIGWCustomHeaderCredentialConfig CustomHeaderCredentialConfig) {
        this.CustomHeaderCredentialConfig = CustomHeaderCredentialConfig;
    }

    /**
     * Get <p>自定义Query参数凭证配置</p> 
     * @return QueryParamCredentialConfig <p>自定义Query参数凭证配置</p>
     */
    public AIGWQueryParamCredentialConfig getQueryParamCredentialConfig() {
        return this.QueryParamCredentialConfig;
    }

    /**
     * Set <p>自定义Query参数凭证配置</p>
     * @param QueryParamCredentialConfig <p>自定义Query参数凭证配置</p>
     */
    public void setQueryParamCredentialConfig(AIGWQueryParamCredentialConfig QueryParamCredentialConfig) {
        this.QueryParamCredentialConfig = QueryParamCredentialConfig;
    }

    /**
     * Get <p>该消费者密钥绑定的模型密钥列表</p> 
     * @return BoundModelSecretKeys <p>该消费者密钥绑定的模型密钥列表</p>
     */
    public AIGWSimpleSecretKey [] getBoundModelSecretKeys() {
        return this.BoundModelSecretKeys;
    }

    /**
     * Set <p>该消费者密钥绑定的模型密钥列表</p>
     * @param BoundModelSecretKeys <p>该消费者密钥绑定的模型密钥列表</p>
     */
    public void setBoundModelSecretKeys(AIGWSimpleSecretKey [] BoundModelSecretKeys) {
        this.BoundModelSecretKeys = BoundModelSecretKeys;
    }

    /**
     * Get <p>绑定了该模型密钥的消费者密钥列表</p> 
     * @return BoundConsumerSecretKeys <p>绑定了该模型密钥的消费者密钥列表</p>
     */
    public AIGWSimpleSecretKey [] getBoundConsumerSecretKeys() {
        return this.BoundConsumerSecretKeys;
    }

    /**
     * Set <p>绑定了该模型密钥的消费者密钥列表</p>
     * @param BoundConsumerSecretKeys <p>绑定了该模型密钥的消费者密钥列表</p>
     */
    public void setBoundConsumerSecretKeys(AIGWSimpleSecretKey [] BoundConsumerSecretKeys) {
        this.BoundConsumerSecretKeys = BoundConsumerSecretKeys;
    }

    /**
     * Get <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。凭证内容生成方式：System 自动生成、Custom 自定义、KMS。旧 GenerateType=AutoWithConsumer 映射为 System；其他值保持原 GenerateType，未知值由前端显示“未知”。不改写原 GenerateType。</p> 
     * @return CredentialGenerateType <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。凭证内容生成方式：System 自动生成、Custom 自定义、KMS。旧 GenerateType=AutoWithConsumer 映射为 System；其他值保持原 GenerateType，未知值由前端显示“未知”。不改写原 GenerateType。</p>
     */
    public String getCredentialGenerateType() {
        return this.CredentialGenerateType;
    }

    /**
     * Set <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。凭证内容生成方式：System 自动生成、Custom 自定义、KMS。旧 GenerateType=AutoWithConsumer 映射为 System；其他值保持原 GenerateType，未知值由前端显示“未知”。不改写原 GenerateType。</p>
     * @param CredentialGenerateType <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。凭证内容生成方式：System 自动生成、Custom 自定义、KMS。旧 GenerateType=AutoWithConsumer 映射为 System；其他值保持原 GenerateType，未知值由前端显示“未知”。不改写原 GenerateType。</p>
     */
    public void setCredentialGenerateType(String CredentialGenerateType) {
        this.CredentialGenerateType = CredentialGenerateType;
    }

    /**
     * Get <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。创建来源：Manual 手动新建、AutoWithConsumer 随消费者自动新建、Batch 批量新建。按持久化 BatchId 和原 GenerateType 判定，不按名称前缀猜测。</p> 
     * @return CreationSource <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。创建来源：Manual 手动新建、AutoWithConsumer 随消费者自动新建、Batch 批量新建。按持久化 BatchId 和原 GenerateType 判定，不按名称前缀猜测。</p>
     */
    public String getCreationSource() {
        return this.CreationSource;
    }

    /**
     * Set <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。创建来源：Manual 手动新建、AutoWithConsumer 随消费者自动新建、Batch 批量新建。按持久化 BatchId 和原 GenerateType 判定，不按名称前缀猜测。</p>
     * @param CreationSource <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。创建来源：Manual 手动新建、AutoWithConsumer 随消费者自动新建、Batch 批量新建。按持久化 BatchId 和原 GenerateType 判定，不按名称前缀猜测。</p>
     */
    public void setCreationSource(String CreationSource) {
        this.CreationSource = CreationSource;
    }

    /**
     * Get <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。批量创建填原批次 ID，非批量为空字符串。来源关联随密钥保留，不因批次结果过期而消失；此字段不表示批次结果或明文仍可读取。</p> 
     * @return BatchId <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。批量创建填原批次 ID，非批量为空字符串。来源关联随密钥保留，不因批次结果过期而消失；此字段不表示批次结果或明文仍可读取。</p>
     */
    public String getBatchId() {
        return this.BatchId;
    }

    /**
     * Set <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。批量创建填原批次 ID，非批量为空字符串。来源关联随密钥保留，不因批次结果过期而消失；此字段不表示批次结果或明文仍可读取。</p>
     * @param BatchId <p>可选返回字段，仅 IncludeCreationInfo=true 且 ResourceType=Consumer 时存在。批量创建填原批次 ID，非批量为空字符串。来源关联随密钥保留，不因批次结果过期而消失；此字段不表示批次结果或明文仍可读取。</p>
     */
    public void setBatchId(String BatchId) {
        this.BatchId = BatchId;
    }

    /**
     * Get <p>最后一个有效整数秒，UTC RFC3339；其后一秒起到期。永久或不适用时为空字符串。</p> 
     * @return ExpireTime <p>最后一个有效整数秒，UTC RFC3339；其后一秒起到期。永久或不适用时为空字符串。</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>最后一个有效整数秒，UTC RFC3339；其后一秒起到期。永久或不适用时为空字符串。</p>
     * @param ExpireTime <p>最后一个有效整数秒，UTC RFC3339；其后一秒起到期。永久或不适用时为空字符串。</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>到期日，按 ExpireTimeZone 返回 YYYY-MM-DD；永久或不适用时为空字符串。</p> 
     * @return ExpireDate <p>到期日，按 ExpireTimeZone 返回 YYYY-MM-DD；永久或不适用时为空字符串。</p>
     */
    public String getExpireDate() {
        return this.ExpireDate;
    }

    /**
     * Set <p>到期日，按 ExpireTimeZone 返回 YYYY-MM-DD；永久或不适用时为空字符串。</p>
     * @param ExpireDate <p>到期日，按 ExpireTimeZone 返回 YYYY-MM-DD；永久或不适用时为空字符串。</p>
     */
    public void setExpireDate(String ExpireDate) {
        this.ExpireDate = ExpireDate;
    }

    /**
     * Get <p>到期时间的 IANA 时区，如 Asia/Shanghai；永久或不适用时为空字符串。</p> 
     * @return ExpireTimeZone <p>到期时间的 IANA 时区，如 Asia/Shanghai；永久或不适用时为空字符串。</p>
     */
    public String getExpireTimeZone() {
        return this.ExpireTimeZone;
    }

    /**
     * Set <p>到期时间的 IANA 时区，如 Asia/Shanghai；永久或不适用时为空字符串。</p>
     * @param ExpireTimeZone <p>到期时间的 IANA 时区，如 Asia/Shanghai；永久或不适用时为空字符串。</p>
     */
    public void setExpireTimeZone(String ExpireTimeZone) {
        this.ExpireTimeZone = ExpireTimeZone;
    }

    /**
     * Get <p>到期前提醒天数，降序排列；无提醒、永久或不适用时为空数组。</p> 
     * @return ReminderDays <p>到期前提醒天数，降序排列；无提醒、永久或不适用时为空数组。</p>
     */
    public Long [] getReminderDays() {
        return this.ReminderDays;
    }

    /**
     * Set <p>到期前提醒天数，降序排列；无提醒、永久或不适用时为空数组。</p>
     * @param ReminderDays <p>到期前提醒天数，降序排列；无提醒、永久或不适用时为空数组。</p>
     */
    public void setReminderDays(Long [] ReminderDays) {
        this.ReminderDays = ReminderDays;
    }

    /**
     * Get <p>有效期乐观锁版本，修改时作为 ExpectedExpireVersion 传回；不适用时为 0。</p> 
     * @return ExpireVersion <p>有效期乐观锁版本，修改时作为 ExpectedExpireVersion 传回；不适用时为 0。</p>
     */
    public Long getExpireVersion() {
        return this.ExpireVersion;
    }

    /**
     * Set <p>有效期乐观锁版本，修改时作为 ExpectedExpireVersion 传回；不适用时为 0。</p>
     * @param ExpireVersion <p>有效期乐观锁版本，修改时作为 ExpectedExpireVersion 传回；不适用时为 0。</p>
     */
    public void setExpireVersion(Long ExpireVersion) {
        this.ExpireVersion = ExpireVersion;
    }

    /**
     * Get <p>有效期状态：NotApplicable、Permanent、Valid、ExpiringSoon、Expired；ExpiringSoon 表示剩余有效期不超过 7 天。</p> 
     * @return ExpirationStatus <p>有效期状态：NotApplicable、Permanent、Valid、ExpiringSoon、Expired；ExpiringSoon 表示剩余有效期不超过 7 天。</p>
     */
    public String getExpirationStatus() {
        return this.ExpirationStatus;
    }

    /**
     * Set <p>有效期状态：NotApplicable、Permanent、Valid、ExpiringSoon、Expired；ExpiringSoon 表示剩余有效期不超过 7 天。</p>
     * @param ExpirationStatus <p>有效期状态：NotApplicable、Permanent、Valid、ExpiringSoon、Expired；ExpiringSoon 表示剩余有效期不超过 7 天。</p>
     */
    public void setExpirationStatus(String ExpirationStatus) {
        this.ExpirationStatus = ExpirationStatus;
    }

    /**
     * Get <p>有效期配置同步状态：NotApplicable、Pending、CPApplied、Failed。CPApplied 表示控制面应用完成，不代表全部数据面已确认。</p> 
     * @return ExpirationSyncStatus <p>有效期配置同步状态：NotApplicable、Pending、CPApplied、Failed。CPApplied 表示控制面应用完成，不代表全部数据面已确认。</p>
     */
    public String getExpirationSyncStatus() {
        return this.ExpirationSyncStatus;
    }

    /**
     * Set <p>有效期配置同步状态：NotApplicable、Pending、CPApplied、Failed。CPApplied 表示控制面应用完成，不代表全部数据面已确认。</p>
     * @param ExpirationSyncStatus <p>有效期配置同步状态：NotApplicable、Pending、CPApplied、Failed。CPApplied 表示控制面应用完成，不代表全部数据面已确认。</p>
     */
    public void setExpirationSyncStatus(String ExpirationSyncStatus) {
        this.ExpirationSyncStatus = ExpirationSyncStatus;
    }

    /**
     * Get <p>禁用原因：空字符串、Manual、Expired、Unknown。</p> 
     * @return DisableReason <p>禁用原因：空字符串、Manual、Expired、Unknown。</p>
     */
    public String getDisableReason() {
        return this.DisableReason;
    }

    /**
     * Set <p>禁用原因：空字符串、Manual、Expired、Unknown。</p>
     * @param DisableReason <p>禁用原因：空字符串、Manual、Expired、Unknown。</p>
     */
    public void setDisableReason(String DisableReason) {
        this.DisableReason = DisableReason;
    }

    /**
     * Get <p>恢复启用时间，UTC RFC3339；无记录或不适用时为空字符串。</p> 
     * @return RecoveryTime <p>恢复启用时间，UTC RFC3339；无记录或不适用时为空字符串。</p>
     */
    public String getRecoveryTime() {
        return this.RecoveryTime;
    }

    /**
     * Set <p>恢复启用时间，UTC RFC3339；无记录或不适用时为空字符串。</p>
     * @param RecoveryTime <p>恢复启用时间，UTC RFC3339；无记录或不适用时为空字符串。</p>
     */
    public void setRecoveryTime(String RecoveryTime) {
        this.RecoveryTime = RecoveryTime;
    }

    /**
     * Get <p>是否允许通过专用查看接口读取 API Key 明文；综合密钥状态、到期状态与当前调用方权限判断。</p> 
     * @return CanRevealSecretValue <p>是否允许通过专用查看接口读取 API Key 明文；综合密钥状态、到期状态与当前调用方权限判断。</p>
     */
    public Boolean getCanRevealSecretValue() {
        return this.CanRevealSecretValue;
    }

    /**
     * Set <p>是否允许通过专用查看接口读取 API Key 明文；综合密钥状态、到期状态与当前调用方权限判断。</p>
     * @param CanRevealSecretValue <p>是否允许通过专用查看接口读取 API Key 明文；综合密钥状态、到期状态与当前调用方权限判断。</p>
     */
    public void setCanRevealSecretValue(Boolean CanRevealSecretValue) {
        this.CanRevealSecretValue = CanRevealSecretValue;
    }

    public CNAPIGwSecretKey() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwSecretKey(CNAPIGwSecretKey source) {
        if (source.BindCount != null) {
            this.BindCount = new Long(source.BindCount);
        }
        if (source.CanBind != null) {
            this.CanBind = new Boolean(source.CanBind);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.GenerateType != null) {
            this.GenerateType = new String(source.GenerateType);
        }
        if (source.JWTCredentialConfig != null) {
            this.JWTCredentialConfig = new AIGWJWTCredentialConfig(source.JWTCredentialConfig);
        }
        if (source.KmsKeyName != null) {
            this.KmsKeyName = new String(source.KmsKeyName);
        }
        if (source.KmsKeyVersion != null) {
            this.KmsKeyVersion = new String(source.KmsKeyVersion);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.OAuthCredentialConfig != null) {
            this.OAuthCredentialConfig = new AIGWOAuthCredentialConfig(source.OAuthCredentialConfig);
        }
        if (source.OIDCCredentialConfig != null) {
            this.OIDCCredentialConfig = new AIGWOIDCCredentialConfig(source.OIDCCredentialConfig);
        }
        if (source.Provider != null) {
            this.Provider = new String(source.Provider);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.SecretKeyId != null) {
            this.SecretKeyId = new String(source.SecretKeyId);
        }
        if (source.SecretType != null) {
            this.SecretType = new String(source.SecretType);
        }
        if (source.SecretValue != null) {
            this.SecretValue = new String(source.SecretValue);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.SyncStatus != null) {
            this.SyncStatus = new String(source.SyncStatus);
        }
        if (source.SourceType != null) {
            this.SourceType = new String(source.SourceType);
        }
        if (source.SyncedVersion != null) {
            this.SyncedVersion = new String(source.SyncedVersion);
        }
        if (source.AKSKCredentialConfig != null) {
            this.AKSKCredentialConfig = new AIGWAKSKCredentialConfig(source.AKSKCredentialConfig);
        }
        if (source.CAMCredentialConfig != null) {
            this.CAMCredentialConfig = new AIGWCAMCredentialConfig(source.CAMCredentialConfig);
        }
        if (source.BearerTokenCredentialConfig != null) {
            this.BearerTokenCredentialConfig = new AIGWBearerTokenCredentialConfig(source.BearerTokenCredentialConfig);
        }
        if (source.BasicCredentialConfig != null) {
            this.BasicCredentialConfig = new AIGWBasicCredentialConfig(source.BasicCredentialConfig);
        }
        if (source.CustomHeaderCredentialConfig != null) {
            this.CustomHeaderCredentialConfig = new AIGWCustomHeaderCredentialConfig(source.CustomHeaderCredentialConfig);
        }
        if (source.QueryParamCredentialConfig != null) {
            this.QueryParamCredentialConfig = new AIGWQueryParamCredentialConfig(source.QueryParamCredentialConfig);
        }
        if (source.BoundModelSecretKeys != null) {
            this.BoundModelSecretKeys = new AIGWSimpleSecretKey[source.BoundModelSecretKeys.length];
            for (int i = 0; i < source.BoundModelSecretKeys.length; i++) {
                this.BoundModelSecretKeys[i] = new AIGWSimpleSecretKey(source.BoundModelSecretKeys[i]);
            }
        }
        if (source.BoundConsumerSecretKeys != null) {
            this.BoundConsumerSecretKeys = new AIGWSimpleSecretKey[source.BoundConsumerSecretKeys.length];
            for (int i = 0; i < source.BoundConsumerSecretKeys.length; i++) {
                this.BoundConsumerSecretKeys[i] = new AIGWSimpleSecretKey(source.BoundConsumerSecretKeys[i]);
            }
        }
        if (source.CredentialGenerateType != null) {
            this.CredentialGenerateType = new String(source.CredentialGenerateType);
        }
        if (source.CreationSource != null) {
            this.CreationSource = new String(source.CreationSource);
        }
        if (source.BatchId != null) {
            this.BatchId = new String(source.BatchId);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.ExpireDate != null) {
            this.ExpireDate = new String(source.ExpireDate);
        }
        if (source.ExpireTimeZone != null) {
            this.ExpireTimeZone = new String(source.ExpireTimeZone);
        }
        if (source.ReminderDays != null) {
            this.ReminderDays = new Long[source.ReminderDays.length];
            for (int i = 0; i < source.ReminderDays.length; i++) {
                this.ReminderDays[i] = new Long(source.ReminderDays[i]);
            }
        }
        if (source.ExpireVersion != null) {
            this.ExpireVersion = new Long(source.ExpireVersion);
        }
        if (source.ExpirationStatus != null) {
            this.ExpirationStatus = new String(source.ExpirationStatus);
        }
        if (source.ExpirationSyncStatus != null) {
            this.ExpirationSyncStatus = new String(source.ExpirationSyncStatus);
        }
        if (source.DisableReason != null) {
            this.DisableReason = new String(source.DisableReason);
        }
        if (source.RecoveryTime != null) {
            this.RecoveryTime = new String(source.RecoveryTime);
        }
        if (source.CanRevealSecretValue != null) {
            this.CanRevealSecretValue = new Boolean(source.CanRevealSecretValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindCount", this.BindCount);
        this.setParamSimple(map, prefix + "CanBind", this.CanBind);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "GenerateType", this.GenerateType);
        this.setParamObj(map, prefix + "JWTCredentialConfig.", this.JWTCredentialConfig);
        this.setParamSimple(map, prefix + "KmsKeyName", this.KmsKeyName);
        this.setParamSimple(map, prefix + "KmsKeyVersion", this.KmsKeyVersion);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "OAuthCredentialConfig.", this.OAuthCredentialConfig);
        this.setParamObj(map, prefix + "OIDCCredentialConfig.", this.OIDCCredentialConfig);
        this.setParamSimple(map, prefix + "Provider", this.Provider);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "SecretKeyId", this.SecretKeyId);
        this.setParamSimple(map, prefix + "SecretType", this.SecretType);
        this.setParamSimple(map, prefix + "SecretValue", this.SecretValue);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "SyncStatus", this.SyncStatus);
        this.setParamSimple(map, prefix + "SourceType", this.SourceType);
        this.setParamSimple(map, prefix + "SyncedVersion", this.SyncedVersion);
        this.setParamObj(map, prefix + "AKSKCredentialConfig.", this.AKSKCredentialConfig);
        this.setParamObj(map, prefix + "CAMCredentialConfig.", this.CAMCredentialConfig);
        this.setParamObj(map, prefix + "BearerTokenCredentialConfig.", this.BearerTokenCredentialConfig);
        this.setParamObj(map, prefix + "BasicCredentialConfig.", this.BasicCredentialConfig);
        this.setParamObj(map, prefix + "CustomHeaderCredentialConfig.", this.CustomHeaderCredentialConfig);
        this.setParamObj(map, prefix + "QueryParamCredentialConfig.", this.QueryParamCredentialConfig);
        this.setParamArrayObj(map, prefix + "BoundModelSecretKeys.", this.BoundModelSecretKeys);
        this.setParamArrayObj(map, prefix + "BoundConsumerSecretKeys.", this.BoundConsumerSecretKeys);
        this.setParamSimple(map, prefix + "CredentialGenerateType", this.CredentialGenerateType);
        this.setParamSimple(map, prefix + "CreationSource", this.CreationSource);
        this.setParamSimple(map, prefix + "BatchId", this.BatchId);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "ExpireDate", this.ExpireDate);
        this.setParamSimple(map, prefix + "ExpireTimeZone", this.ExpireTimeZone);
        this.setParamArraySimple(map, prefix + "ReminderDays.", this.ReminderDays);
        this.setParamSimple(map, prefix + "ExpireVersion", this.ExpireVersion);
        this.setParamSimple(map, prefix + "ExpirationStatus", this.ExpirationStatus);
        this.setParamSimple(map, prefix + "ExpirationSyncStatus", this.ExpirationSyncStatus);
        this.setParamSimple(map, prefix + "DisableReason", this.DisableReason);
        this.setParamSimple(map, prefix + "RecoveryTime", this.RecoveryTime);
        this.setParamSimple(map, prefix + "CanRevealSecretValue", this.CanRevealSecretValue);

    }
}

