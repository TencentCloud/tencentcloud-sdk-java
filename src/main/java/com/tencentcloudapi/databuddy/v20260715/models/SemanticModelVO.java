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

public class SemanticModelVO extends AbstractModel {

    /**
    * ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 标识
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 描述
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 名称
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetadataStatus")
    @Expose
    private Long MetadataStatus;

    /**
    * 负责人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerId")
    @Expose
    private String OwnerId;

    /**
    * 负责人
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerName")
    @Expose
    private String OwnerName;

    /**
    * 关联指标ID列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelatedMetricIdList")
    @Expose
    private String [] RelatedMetricIdList;

    /**
    * 关联指标列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelatedMetricList")
    @Expose
    private SimpleMetricVO [] RelatedMetricList;

    /**
    * 主节点
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MainNode")
    @Expose
    private SourceVO MainNode;

    /**
    * 节点树
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NodeTree")
    @Expose
    private NodeTreeVO NodeTree;

    /**
    * 发布人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishUserId")
    @Expose
    private String PublishUserId;

    /**
    * 发布人
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishUserName")
    @Expose
    private String PublishUserName;

    /**
    * 发布时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishTime")
    @Expose
    private String PublishTime;

    /**
    * 应用ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TenantId")
    @Expose
    private String TenantId;

    /**
    * 主账号ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerUserId")
    @Expose
    private String OwnerUserId;

    /**
    * 子账号ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * 唯一ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UniqueId")
    @Expose
    private String UniqueId;

    /**
    * 读写权限: 0-只读 1-可读写
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PermissionStatus")
    @Expose
    private Long PermissionStatus;

    /**
    * 表列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableList")
    @Expose
    private SourceVO [] TableList;

    /**
    * YAML ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("YamlId")
    @Expose
    private String YamlId;

    /**
    * 创建来源类型: 0-表单创建 1-YAML创建
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateSourceType")
    @Expose
    private Long CreateSourceType;

    /**
    * 创建人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateUserId")
    @Expose
    private String CreateUserId;

    /**
    * 创建人
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateUserName")
    @Expose
    private String CreateUserName;

    /**
    * 创建时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 更新人ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateUserId")
    @Expose
    private String UpdateUserId;

    /**
    * 更新人
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateUserName")
    @Expose
    private String UpdateUserName;

    /**
    * 更新时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 工作空间ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
    * 工作空间名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WorkspaceName")
    @Expose
    private String WorkspaceName;

    /**
    * 目录ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CatalogId")
    @Expose
    private String CatalogId;

    /**
    * 目录名
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CatalogName")
    @Expose
    private String CatalogName;

    /**
    * 权限点列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PermissionPoints")
    @Expose
    private Long [] PermissionPoints;

    /**
    * 关联维度列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("RelatedDimensionList")
    @Expose
    private SimpleDimensionVO [] RelatedDimensionList;

    /**
    * 标签列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tags")
    @Expose
    private TagRefVO [] Tags;

    /**
    * 逻辑视图列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LogicalViewList")
    @Expose
    private SimpleLogicalViewVO [] LogicalViewList;

    /**
    * <p>目录来源：TCC / SETATS；直连场景为空串</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * 主表数据源类型：主表直连时为主表数据源类型（如 MYSQL / DORIS）；主表为逻辑视图时取主逻辑视图的数据源类型；平台接入（METALAKE / SETATS）或无主表时为空串
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceType")
    @Expose
    private String DatasourceType;

    /**
     * Get ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 标识
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name 标识
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 标识
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name 标识
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 描述
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description 描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 描述
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description 描述
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 名称
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Label 名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set 名称
注意：此字段可能返回 null，表示取不到有效值。
     * @param Label 名称
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetadataStatus 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMetadataStatus() {
        return this.MetadataStatus;
    }

    /**
     * Set 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetadataStatus 元数据状态: 3-草稿 1-已发布 2-已下线
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetadataStatus(Long MetadataStatus) {
        this.MetadataStatus = MetadataStatus;
    }

    /**
     * Get 负责人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerId 负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerId() {
        return this.OwnerId;
    }

    /**
     * Set 负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerId 负责人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerId(String OwnerId) {
        this.OwnerId = OwnerId;
    }

    /**
     * Get 负责人
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerName 负责人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerName() {
        return this.OwnerName;
    }

    /**
     * Set 负责人
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerName 负责人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerName(String OwnerName) {
        this.OwnerName = OwnerName;
    }

    /**
     * Get 关联指标ID列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelatedMetricIdList 关联指标ID列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getRelatedMetricIdList() {
        return this.RelatedMetricIdList;
    }

    /**
     * Set 关联指标ID列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelatedMetricIdList 关联指标ID列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelatedMetricIdList(String [] RelatedMetricIdList) {
        this.RelatedMetricIdList = RelatedMetricIdList;
    }

    /**
     * Get 关联指标列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelatedMetricList 关联指标列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleMetricVO [] getRelatedMetricList() {
        return this.RelatedMetricList;
    }

    /**
     * Set 关联指标列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelatedMetricList 关联指标列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelatedMetricList(SimpleMetricVO [] RelatedMetricList) {
        this.RelatedMetricList = RelatedMetricList;
    }

    /**
     * Get 主节点
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MainNode 主节点
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SourceVO getMainNode() {
        return this.MainNode;
    }

    /**
     * Set 主节点
注意：此字段可能返回 null，表示取不到有效值。
     * @param MainNode 主节点
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMainNode(SourceVO MainNode) {
        this.MainNode = MainNode;
    }

    /**
     * Get 节点树
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NodeTree 节点树
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NodeTreeVO getNodeTree() {
        return this.NodeTree;
    }

    /**
     * Set 节点树
注意：此字段可能返回 null，表示取不到有效值。
     * @param NodeTree 节点树
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNodeTree(NodeTreeVO NodeTree) {
        this.NodeTree = NodeTree;
    }

    /**
     * Get 发布人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishUserId 发布人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishUserId() {
        return this.PublishUserId;
    }

    /**
     * Set 发布人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishUserId 发布人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishUserId(String PublishUserId) {
        this.PublishUserId = PublishUserId;
    }

    /**
     * Get 发布人
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishUserName 发布人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishUserName() {
        return this.PublishUserName;
    }

    /**
     * Set 发布人
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishUserName 发布人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishUserName(String PublishUserName) {
        this.PublishUserName = PublishUserName;
    }

    /**
     * Get 发布时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishTime 发布时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishTime() {
        return this.PublishTime;
    }

    /**
     * Set 发布时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishTime 发布时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishTime(String PublishTime) {
        this.PublishTime = PublishTime;
    }

    /**
     * Get 应用ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TenantId 应用ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTenantId() {
        return this.TenantId;
    }

    /**
     * Set 应用ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param TenantId 应用ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTenantId(String TenantId) {
        this.TenantId = TenantId;
    }

    /**
     * Get 主账号ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerUserId 主账号ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerUserId() {
        return this.OwnerUserId;
    }

    /**
     * Set 主账号ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerUserId 主账号ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerUserId(String OwnerUserId) {
        this.OwnerUserId = OwnerUserId;
    }

    /**
     * Get 子账号ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserId 子账号ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set 子账号ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserId 子账号ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get 唯一ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UniqueId 唯一ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUniqueId() {
        return this.UniqueId;
    }

    /**
     * Set 唯一ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param UniqueId 唯一ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUniqueId(String UniqueId) {
        this.UniqueId = UniqueId;
    }

    /**
     * Get 读写权限: 0-只读 1-可读写
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PermissionStatus 读写权限: 0-只读 1-可读写
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPermissionStatus() {
        return this.PermissionStatus;
    }

    /**
     * Set 读写权限: 0-只读 1-可读写
注意：此字段可能返回 null，表示取不到有效值。
     * @param PermissionStatus 读写权限: 0-只读 1-可读写
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPermissionStatus(Long PermissionStatus) {
        this.PermissionStatus = PermissionStatus;
    }

    /**
     * Get 表列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableList 表列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SourceVO [] getTableList() {
        return this.TableList;
    }

    /**
     * Set 表列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableList 表列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableList(SourceVO [] TableList) {
        this.TableList = TableList;
    }

    /**
     * Get YAML ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return YamlId YAML ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getYamlId() {
        return this.YamlId;
    }

    /**
     * Set YAML ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param YamlId YAML ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setYamlId(String YamlId) {
        this.YamlId = YamlId;
    }

    /**
     * Get 创建来源类型: 0-表单创建 1-YAML创建
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateSourceType 创建来源类型: 0-表单创建 1-YAML创建
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCreateSourceType() {
        return this.CreateSourceType;
    }

    /**
     * Set 创建来源类型: 0-表单创建 1-YAML创建
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateSourceType 创建来源类型: 0-表单创建 1-YAML创建
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateSourceType(Long CreateSourceType) {
        this.CreateSourceType = CreateSourceType;
    }

    /**
     * Get 创建人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateUserId 创建人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateUserId() {
        return this.CreateUserId;
    }

    /**
     * Set 创建人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateUserId 创建人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateUserId(String CreateUserId) {
        this.CreateUserId = CreateUserId;
    }

    /**
     * Get 创建人
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateUserName 创建人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateUserName() {
        return this.CreateUserName;
    }

    /**
     * Set 创建人
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateUserName 创建人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateUserName(String CreateUserName) {
        this.CreateUserName = CreateUserName;
    }

    /**
     * Get 创建时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime 创建时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime 创建时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 更新人ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateUserId 更新人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateUserId() {
        return this.UpdateUserId;
    }

    /**
     * Set 更新人ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateUserId 更新人ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateUserId(String UpdateUserId) {
        this.UpdateUserId = UpdateUserId;
    }

    /**
     * Get 更新人
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateUserName 更新人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateUserName() {
        return this.UpdateUserName;
    }

    /**
     * Set 更新人
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateUserName 更新人
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateUserName(String UpdateUserName) {
        this.UpdateUserName = UpdateUserName;
    }

    /**
     * Get 更新时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpdateTime 更新时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpdateTime 更新时间（毫秒时间戳）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get 工作空间ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WorkspaceId 工作空间ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set 工作空间ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param WorkspaceId 工作空间ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    /**
     * Get 工作空间名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WorkspaceName 工作空间名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getWorkspaceName() {
        return this.WorkspaceName;
    }

    /**
     * Set 工作空间名
注意：此字段可能返回 null，表示取不到有效值。
     * @param WorkspaceName 工作空间名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWorkspaceName(String WorkspaceName) {
        this.WorkspaceName = WorkspaceName;
    }

    /**
     * Get 目录ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CatalogId 目录ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCatalogId() {
        return this.CatalogId;
    }

    /**
     * Set 目录ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param CatalogId 目录ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCatalogId(String CatalogId) {
        this.CatalogId = CatalogId;
    }

    /**
     * Get 目录名
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CatalogName 目录名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCatalogName() {
        return this.CatalogName;
    }

    /**
     * Set 目录名
注意：此字段可能返回 null，表示取不到有效值。
     * @param CatalogName 目录名
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCatalogName(String CatalogName) {
        this.CatalogName = CatalogName;
    }

    /**
     * Get 权限点列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PermissionPoints 权限点列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long [] getPermissionPoints() {
        return this.PermissionPoints;
    }

    /**
     * Set 权限点列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param PermissionPoints 权限点列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPermissionPoints(Long [] PermissionPoints) {
        this.PermissionPoints = PermissionPoints;
    }

    /**
     * Get 关联维度列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return RelatedDimensionList 关联维度列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleDimensionVO [] getRelatedDimensionList() {
        return this.RelatedDimensionList;
    }

    /**
     * Set 关联维度列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param RelatedDimensionList 关联维度列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRelatedDimensionList(SimpleDimensionVO [] RelatedDimensionList) {
        this.RelatedDimensionList = RelatedDimensionList;
    }

    /**
     * Get 标签列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tags 标签列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TagRefVO [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tags 标签列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTags(TagRefVO [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 逻辑视图列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LogicalViewList 逻辑视图列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SimpleLogicalViewVO [] getLogicalViewList() {
        return this.LogicalViewList;
    }

    /**
     * Set 逻辑视图列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param LogicalViewList 逻辑视图列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLogicalViewList(SimpleLogicalViewVO [] LogicalViewList) {
        this.LogicalViewList = LogicalViewList;
    }

    /**
     * Get <p>目录来源：TCC / SETATS；直连场景为空串</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CatalogSource <p>目录来源：TCC / SETATS；直连场景为空串</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>目录来源：TCC / SETATS；直连场景为空串</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CatalogSource <p>目录来源：TCC / SETATS；直连场景为空串</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get 主表数据源类型：主表直连时为主表数据源类型（如 MYSQL / DORIS）；主表为逻辑视图时取主逻辑视图的数据源类型；平台接入（METALAKE / SETATS）或无主表时为空串
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceType 主表数据源类型：主表直连时为主表数据源类型（如 MYSQL / DORIS）；主表为逻辑视图时取主逻辑视图的数据源类型；平台接入（METALAKE / SETATS）或无主表时为空串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceType() {
        return this.DatasourceType;
    }

    /**
     * Set 主表数据源类型：主表直连时为主表数据源类型（如 MYSQL / DORIS）；主表为逻辑视图时取主逻辑视图的数据源类型；平台接入（METALAKE / SETATS）或无主表时为空串
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceType 主表数据源类型：主表直连时为主表数据源类型（如 MYSQL / DORIS）；主表为逻辑视图时取主逻辑视图的数据源类型；平台接入（METALAKE / SETATS）或无主表时为空串
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceType(String DatasourceType) {
        this.DatasourceType = DatasourceType;
    }

    public SemanticModelVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SemanticModelVO(SemanticModelVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.MetadataStatus != null) {
            this.MetadataStatus = new Long(source.MetadataStatus);
        }
        if (source.OwnerId != null) {
            this.OwnerId = new String(source.OwnerId);
        }
        if (source.OwnerName != null) {
            this.OwnerName = new String(source.OwnerName);
        }
        if (source.RelatedMetricIdList != null) {
            this.RelatedMetricIdList = new String[source.RelatedMetricIdList.length];
            for (int i = 0; i < source.RelatedMetricIdList.length; i++) {
                this.RelatedMetricIdList[i] = new String(source.RelatedMetricIdList[i]);
            }
        }
        if (source.RelatedMetricList != null) {
            this.RelatedMetricList = new SimpleMetricVO[source.RelatedMetricList.length];
            for (int i = 0; i < source.RelatedMetricList.length; i++) {
                this.RelatedMetricList[i] = new SimpleMetricVO(source.RelatedMetricList[i]);
            }
        }
        if (source.MainNode != null) {
            this.MainNode = new SourceVO(source.MainNode);
        }
        if (source.NodeTree != null) {
            this.NodeTree = new NodeTreeVO(source.NodeTree);
        }
        if (source.PublishUserId != null) {
            this.PublishUserId = new String(source.PublishUserId);
        }
        if (source.PublishUserName != null) {
            this.PublishUserName = new String(source.PublishUserName);
        }
        if (source.PublishTime != null) {
            this.PublishTime = new String(source.PublishTime);
        }
        if (source.TenantId != null) {
            this.TenantId = new String(source.TenantId);
        }
        if (source.OwnerUserId != null) {
            this.OwnerUserId = new String(source.OwnerUserId);
        }
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.UniqueId != null) {
            this.UniqueId = new String(source.UniqueId);
        }
        if (source.PermissionStatus != null) {
            this.PermissionStatus = new Long(source.PermissionStatus);
        }
        if (source.TableList != null) {
            this.TableList = new SourceVO[source.TableList.length];
            for (int i = 0; i < source.TableList.length; i++) {
                this.TableList[i] = new SourceVO(source.TableList[i]);
            }
        }
        if (source.YamlId != null) {
            this.YamlId = new String(source.YamlId);
        }
        if (source.CreateSourceType != null) {
            this.CreateSourceType = new Long(source.CreateSourceType);
        }
        if (source.CreateUserId != null) {
            this.CreateUserId = new String(source.CreateUserId);
        }
        if (source.CreateUserName != null) {
            this.CreateUserName = new String(source.CreateUserName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateUserId != null) {
            this.UpdateUserId = new String(source.UpdateUserId);
        }
        if (source.UpdateUserName != null) {
            this.UpdateUserName = new String(source.UpdateUserName);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
        if (source.WorkspaceName != null) {
            this.WorkspaceName = new String(source.WorkspaceName);
        }
        if (source.CatalogId != null) {
            this.CatalogId = new String(source.CatalogId);
        }
        if (source.CatalogName != null) {
            this.CatalogName = new String(source.CatalogName);
        }
        if (source.PermissionPoints != null) {
            this.PermissionPoints = new Long[source.PermissionPoints.length];
            for (int i = 0; i < source.PermissionPoints.length; i++) {
                this.PermissionPoints[i] = new Long(source.PermissionPoints[i]);
            }
        }
        if (source.RelatedDimensionList != null) {
            this.RelatedDimensionList = new SimpleDimensionVO[source.RelatedDimensionList.length];
            for (int i = 0; i < source.RelatedDimensionList.length; i++) {
                this.RelatedDimensionList[i] = new SimpleDimensionVO(source.RelatedDimensionList[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new TagRefVO[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagRefVO(source.Tags[i]);
            }
        }
        if (source.LogicalViewList != null) {
            this.LogicalViewList = new SimpleLogicalViewVO[source.LogicalViewList.length];
            for (int i = 0; i < source.LogicalViewList.length; i++) {
                this.LogicalViewList[i] = new SimpleLogicalViewVO(source.LogicalViewList[i]);
            }
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.DatasourceType != null) {
            this.DatasourceType = new String(source.DatasourceType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "MetadataStatus", this.MetadataStatus);
        this.setParamSimple(map, prefix + "OwnerId", this.OwnerId);
        this.setParamSimple(map, prefix + "OwnerName", this.OwnerName);
        this.setParamArraySimple(map, prefix + "RelatedMetricIdList.", this.RelatedMetricIdList);
        this.setParamArrayObj(map, prefix + "RelatedMetricList.", this.RelatedMetricList);
        this.setParamObj(map, prefix + "MainNode.", this.MainNode);
        this.setParamObj(map, prefix + "NodeTree.", this.NodeTree);
        this.setParamSimple(map, prefix + "PublishUserId", this.PublishUserId);
        this.setParamSimple(map, prefix + "PublishUserName", this.PublishUserName);
        this.setParamSimple(map, prefix + "PublishTime", this.PublishTime);
        this.setParamSimple(map, prefix + "TenantId", this.TenantId);
        this.setParamSimple(map, prefix + "OwnerUserId", this.OwnerUserId);
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "UniqueId", this.UniqueId);
        this.setParamSimple(map, prefix + "PermissionStatus", this.PermissionStatus);
        this.setParamArrayObj(map, prefix + "TableList.", this.TableList);
        this.setParamSimple(map, prefix + "YamlId", this.YamlId);
        this.setParamSimple(map, prefix + "CreateSourceType", this.CreateSourceType);
        this.setParamSimple(map, prefix + "CreateUserId", this.CreateUserId);
        this.setParamSimple(map, prefix + "CreateUserName", this.CreateUserName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateUserId", this.UpdateUserId);
        this.setParamSimple(map, prefix + "UpdateUserName", this.UpdateUserName);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);
        this.setParamSimple(map, prefix + "WorkspaceName", this.WorkspaceName);
        this.setParamSimple(map, prefix + "CatalogId", this.CatalogId);
        this.setParamSimple(map, prefix + "CatalogName", this.CatalogName);
        this.setParamArraySimple(map, prefix + "PermissionPoints.", this.PermissionPoints);
        this.setParamArrayObj(map, prefix + "RelatedDimensionList.", this.RelatedDimensionList);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "LogicalViewList.", this.LogicalViewList);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "DatasourceType", this.DatasourceType);

    }
}

