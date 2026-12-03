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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TableMetaNoColumn extends AbstractModel {

    /**
    * <p>表的全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableId")
    @Expose
    private String TableId;

    /**
    * <p>表名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableName")
    @Expose
    private String TableName;

    /**
    * <p>责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableOwnerName")
    @Expose
    private String TableOwnerName;

    /**
    * <p>数据源全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceId")
    @Expose
    private Long DatasourceId;

    /**
    * <p>所属集群名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClusterName")
    @Expose
    private String ClusterName;

    /**
    * <p>数据源名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceName")
    @Expose
    private String DatasourceName;

    /**
    * <p>数据库名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseName")
    @Expose
    private String DatabaseName;

    /**
    * <p>表路径</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TablePath")
    @Expose
    private String TablePath;

    /**
    * <p>表中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableNameCn")
    @Expose
    private String TableNameCn;

    /**
    * <p>元数据租户ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetastoreId")
    @Expose
    private Long MetastoreId;

    /**
    * <p>技术类型，可用值:HIVE,MYSQL,KAFKA, HBASE</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetastoreType")
    @Expose
    private String MetastoreType;

    /**
    * <p>表描述</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>列分隔符</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColumnSeparator")
    @Expose
    private String ColumnSeparator;

    /**
    * <p>存储格式</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageFormat")
    @Expose
    private String StorageFormat;

    /**
    * <p>存储量，字节数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageSize")
    @Expose
    private Long StorageSize;

    /**
    * <p>表类型，如hive MANAGED_TABLE;EXTERNAL_TABLE</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableType")
    @Expose
    private String TableType;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>最近数据变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

    /**
    * <p>最近DDL变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DdlModifyTime")
    @Expose
    private String DdlModifyTime;

    /**
    * <p>数据最后访问时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LastAccessTime")
    @Expose
    private String LastAccessTime;

    /**
    * <p>所属项目英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectName")
    @Expose
    private String ProjectName;

    /**
    * <p>所属数据目录id（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BizCatalogIds")
    @Expose
    private String [] BizCatalogIds;

    /**
    * <p>所属数据目录（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BizCatalogNames")
    @Expose
    private String [] BizCatalogNames;

    /**
    * <p>true已收藏/false表示未收藏状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasFavorite")
    @Expose
    private Boolean HasFavorite;

    /**
    * <p>存储量，已转为适合的单位展示</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageSizeWithUnit")
    @Expose
    private String StorageSizeWithUnit;

    /**
    * <p>数据源引擎的实例ID：如EMR集群实例ID/数据源实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>数据来源技术类型：HIVE/MYSQL/HBASE/KAFKA等</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TechnologyType")
    @Expose
    private String TechnologyType;

    /**
    * <p>表英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableNameEn")
    @Expose
    private String TableNameEn;

    /**
    * <p>项目Id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Kafka Topic 分区数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Partitions")
    @Expose
    private String Partitions;

    /**
    * <p>Kafka Topic 副本数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ReplicationFactor")
    @Expose
    private String ReplicationFactor;

    /**
    * <p>所属项目英中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectDisplayName")
    @Expose
    private String ProjectDisplayName;

    /**
    * <p>数据最后修改时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataModifyTime")
    @Expose
    private String DataModifyTime;

    /**
    * <p>集群ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>当前用户是否有管理员权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasAdminAuthority")
    @Expose
    private Boolean HasAdminAuthority;

    /**
    * <p>数据源展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceDisplayName")
    @Expose
    private String DatasourceDisplayName;

    /**
    * <p>数据库ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>租户下对表的收藏总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FavoriteCount")
    @Expose
    private Long FavoriteCount;

    /**
    * <p>租户下对表的点赞总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LikeCount")
    @Expose
    private Long LikeCount;

    /**
    * <p>true已点赞/false表示未点赞状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasLike")
    @Expose
    private Boolean HasLike;

    /**
    * <p>表的资产评分</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TablePropertyScore")
    @Expose
    private TablePropertyScore TablePropertyScore;

    /**
    * <p>表的热度值</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableHeat")
    @Expose
    private TableHeat TableHeat;

    /**
    * <p>数据源ownerProjectId</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerProjectId")
    @Expose
    private String OwnerProjectId;

    /**
    * <p>表负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableOwnerId")
    @Expose
    private String TableOwnerId;

    /**
    * <p>系统源-CLUSTER, DB-自定义源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataSourceCategory")
    @Expose
    private String DataSourceCategory;

    /**
    * <p>表采集类型<br>TABLE, VIEW, MANAGED_TABLE(Hive管理表), EXTERNAL_TABLE(Hive外部表), VIRTUAL_VIEW(虚拟视图), MATERIALIZED_VIEW(物化视图), LATERAL_VIEW, INDEX_TABLE(索引表), END_SELECT(查询结构), INSTANCE(中间临时表类型(数据血缘)), CDW(CDW表类型)</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetaCrawlType")
    @Expose
    private String MetaCrawlType;

    /**
    * <p>是否视图</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsView")
    @Expose
    private Boolean IsView;

    /**
    * <p>存储位置</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Location")
    @Expose
    private String Location;

    /**
    * <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LifeCycleTime")
    @Expose
    private Long LifeCycleTime;

    /**
    * <p>判断是否是分区表1 是 0否</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsPartitionTable")
    @Expose
    private Long IsPartitionTable;

    /**
    * <p>分区字段 key</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PartitionColumns")
    @Expose
    private String [] PartitionColumns;

    /**
    * <p>分区时间格式：yyyy-MM-dd</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DateFormat")
    @Expose
    private String DateFormat;

    /**
    * <p>生命周期-分区保留天数【分区保留策略时有效】</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PartitionExpireDays")
    @Expose
    private Long PartitionExpireDays;

    /**
    * <p>表附属信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TableProperties")
    @Expose
    private TableMetaProperty [] TableProperties;

    /**
    * <p>环境，取值 prod或者 dev</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Environment")
    @Expose
    private String Environment;

    /**
    * <p>数据库模式</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Schema")
    @Expose
    private String Schema;

    /**
    * <p>关联数据眼信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CollectDatasourceList")
    @Expose
    private GovDatasourceInfo [] CollectDatasourceList;

    /**
    * <p>采集任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CollectJobId")
    @Expose
    private String CollectJobId;

    /**
    * <p>采集任务名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CollectJobName")
    @Expose
    private String CollectJobName;

    /**
    * <p>数据源urn</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Urn")
    @Expose
    private String Urn;

    /**
    * <p>是否有修改业务权限</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HasBizPermission")
    @Expose
    private Boolean HasBizPermission;

    /**
    * <p>引擎侧创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OwnerByEngine")
    @Expose
    private String OwnerByEngine;

    /**
    * <p>用户无映射账户，请先完成账户映射后再来申请。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorTips")
    @Expose
    private String ErrorTips;

    /**
    * <p>是否支持select or ddl</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IfSupportCreateAndDDL")
    @Expose
    private CreateAndDDLSupport IfSupportCreateAndDDL;

    /**
    * <p>资产来源 历史默认值都是CRAWLER</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataFromType")
    @Expose
    private String DataFromType;

    /**
    * <p>引擎侧责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineOwner")
    @Expose
    private String EngineOwner;

    /**
    * <p>数据分层UUID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataLayerUuid")
    @Expose
    private String DataLayerUuid;

    /**
    * <p>数据分层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataLayerName")
    @Expose
    private String DataLayerName;

    /**
    * <p>字段数量</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ColumnCount")
    @Expose
    private Long ColumnCount;

    /**
    * <p>权限标记</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TablePermissionFlag")
    @Expose
    private Boolean TablePermissionFlag;

    /**
    * <p>资产状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AssetStatus")
    @Expose
    private Long AssetStatus;

    /**
    * <p>资产等级</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AssetLevel")
    @Expose
    private Long AssetLevel;

    /**
    * <p>资产code</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AssetCode")
    @Expose
    private String AssetCode;

    /**
    * <p>审批状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AssetAuditStatus")
    @Expose
    private String AssetAuditStatus;

    /**
    * <p>发布时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishedTime")
    @Expose
    private String PublishedTime;

    /**
    * <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TagInfoList")
    @Expose
    private LabelTag [] TagInfoList;

    /**
    * <p>标签值选择列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("LabelValueSelections")
    @Expose
    private LabelValueSelection [] LabelValueSelections;

    /**
    * <p>命名空间 - 对应TC-Catalog</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Namespace")
    @Expose
    private String Namespace;

    /**
    * <p>Catalog来源</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MetaFrom")
    @Expose
    private String MetaFrom;

    /**
    * <p>引擎侧创建者</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EngineCreator")
    @Expose
    private String EngineCreator;

    /**
    * <p>项目状态：0：禁用，1：启用，-3:禁用中，2：启用中</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectStatus")
    @Expose
    private Long ProjectStatus;

    /**
     * Get <p>表的全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableId <p>表的全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableId() {
        return this.TableId;
    }

    /**
     * Set <p>表的全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableId <p>表的全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableId(String TableId) {
        this.TableId = TableId;
    }

    /**
     * Get <p>表名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableName <p>表名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableName() {
        return this.TableName;
    }

    /**
     * Set <p>表名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableName <p>表名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableName(String TableName) {
        this.TableName = TableName;
    }

    /**
     * Get <p>责任人</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableOwnerName <p>责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableOwnerName() {
        return this.TableOwnerName;
    }

    /**
     * Set <p>责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableOwnerName <p>责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableOwnerName(String TableOwnerName) {
        this.TableOwnerName = TableOwnerName;
    }

    /**
     * Get <p>数据源全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceId <p>数据源全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDatasourceId() {
        return this.DatasourceId;
    }

    /**
     * Set <p>数据源全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceId <p>数据源全局唯一ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceId(Long DatasourceId) {
        this.DatasourceId = DatasourceId;
    }

    /**
     * Get <p>所属集群名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClusterName <p>所属集群名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClusterName() {
        return this.ClusterName;
    }

    /**
     * Set <p>所属集群名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClusterName <p>所属集群名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClusterName(String ClusterName) {
        this.ClusterName = ClusterName;
    }

    /**
     * Get <p>数据源名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceName <p>数据源名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceName() {
        return this.DatasourceName;
    }

    /**
     * Set <p>数据源名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceName <p>数据源名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceName(String DatasourceName) {
        this.DatasourceName = DatasourceName;
    }

    /**
     * Get <p>数据库名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseName <p>数据库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseName() {
        return this.DatabaseName;
    }

    /**
     * Set <p>数据库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseName <p>数据库名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseName(String DatabaseName) {
        this.DatabaseName = DatabaseName;
    }

    /**
     * Get <p>表路径</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TablePath <p>表路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTablePath() {
        return this.TablePath;
    }

    /**
     * Set <p>表路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TablePath <p>表路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTablePath(String TablePath) {
        this.TablePath = TablePath;
    }

    /**
     * Get <p>表中文名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableNameCn <p>表中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableNameCn() {
        return this.TableNameCn;
    }

    /**
     * Set <p>表中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableNameCn <p>表中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableNameCn(String TableNameCn) {
        this.TableNameCn = TableNameCn;
    }

    /**
     * Get <p>元数据租户ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetastoreId <p>元数据租户ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getMetastoreId() {
        return this.MetastoreId;
    }

    /**
     * Set <p>元数据租户ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetastoreId <p>元数据租户ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetastoreId(Long MetastoreId) {
        this.MetastoreId = MetastoreId;
    }

    /**
     * Get <p>技术类型，可用值:HIVE,MYSQL,KAFKA, HBASE</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetastoreType <p>技术类型，可用值:HIVE,MYSQL,KAFKA, HBASE</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMetastoreType() {
        return this.MetastoreType;
    }

    /**
     * Set <p>技术类型，可用值:HIVE,MYSQL,KAFKA, HBASE</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetastoreType <p>技术类型，可用值:HIVE,MYSQL,KAFKA, HBASE</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetastoreType(String MetastoreType) {
        this.MetastoreType = MetastoreType;
    }

    /**
     * Get <p>表描述</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Description <p>表描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>表描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Description <p>表描述</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>列分隔符</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColumnSeparator <p>列分隔符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getColumnSeparator() {
        return this.ColumnSeparator;
    }

    /**
     * Set <p>列分隔符</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColumnSeparator <p>列分隔符</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColumnSeparator(String ColumnSeparator) {
        this.ColumnSeparator = ColumnSeparator;
    }

    /**
     * Get <p>存储格式</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageFormat <p>存储格式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStorageFormat() {
        return this.StorageFormat;
    }

    /**
     * Set <p>存储格式</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageFormat <p>存储格式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageFormat(String StorageFormat) {
        this.StorageFormat = StorageFormat;
    }

    /**
     * Get <p>存储量，字节数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageSize <p>存储量，字节数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getStorageSize() {
        return this.StorageSize;
    }

    /**
     * Set <p>存储量，字节数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageSize <p>存储量，字节数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageSize(Long StorageSize) {
        this.StorageSize = StorageSize;
    }

    /**
     * Get <p>表类型，如hive MANAGED_TABLE;EXTERNAL_TABLE</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableType <p>表类型，如hive MANAGED_TABLE;EXTERNAL_TABLE</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableType() {
        return this.TableType;
    }

    /**
     * Set <p>表类型，如hive MANAGED_TABLE;EXTERNAL_TABLE</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableType <p>表类型，如hive MANAGED_TABLE;EXTERNAL_TABLE</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableType(String TableType) {
        this.TableType = TableType;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreateTime <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>最近数据变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModifyTime <p>最近数据变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>最近数据变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModifyTime <p>最近数据变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    /**
     * Get <p>最近DDL变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DdlModifyTime <p>最近DDL变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDdlModifyTime() {
        return this.DdlModifyTime;
    }

    /**
     * Set <p>最近DDL变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DdlModifyTime <p>最近DDL变更时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDdlModifyTime(String DdlModifyTime) {
        this.DdlModifyTime = DdlModifyTime;
    }

    /**
     * Get <p>数据最后访问时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LastAccessTime <p>数据最后访问时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLastAccessTime() {
        return this.LastAccessTime;
    }

    /**
     * Set <p>数据最后访问时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LastAccessTime <p>数据最后访问时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLastAccessTime(String LastAccessTime) {
        this.LastAccessTime = LastAccessTime;
    }

    /**
     * Get <p>所属项目英文名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectName <p>所属项目英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectName() {
        return this.ProjectName;
    }

    /**
     * Set <p>所属项目英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectName <p>所属项目英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectName(String ProjectName) {
        this.ProjectName = ProjectName;
    }

    /**
     * Get <p>所属数据目录id（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BizCatalogIds <p>所属数据目录id（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getBizCatalogIds() {
        return this.BizCatalogIds;
    }

    /**
     * Set <p>所属数据目录id（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BizCatalogIds <p>所属数据目录id（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBizCatalogIds(String [] BizCatalogIds) {
        this.BizCatalogIds = BizCatalogIds;
    }

    /**
     * Get <p>所属数据目录（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BizCatalogNames <p>所属数据目录（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getBizCatalogNames() {
        return this.BizCatalogNames;
    }

    /**
     * Set <p>所属数据目录（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BizCatalogNames <p>所属数据目录（可能多个）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBizCatalogNames(String [] BizCatalogNames) {
        this.BizCatalogNames = BizCatalogNames;
    }

    /**
     * Get <p>true已收藏/false表示未收藏状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasFavorite <p>true已收藏/false表示未收藏状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasFavorite() {
        return this.HasFavorite;
    }

    /**
     * Set <p>true已收藏/false表示未收藏状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasFavorite <p>true已收藏/false表示未收藏状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasFavorite(Boolean HasFavorite) {
        this.HasFavorite = HasFavorite;
    }

    /**
     * Get <p>存储量，已转为适合的单位展示</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageSizeWithUnit <p>存储量，已转为适合的单位展示</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStorageSizeWithUnit() {
        return this.StorageSizeWithUnit;
    }

    /**
     * Set <p>存储量，已转为适合的单位展示</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageSizeWithUnit <p>存储量，已转为适合的单位展示</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageSizeWithUnit(String StorageSizeWithUnit) {
        this.StorageSizeWithUnit = StorageSizeWithUnit;
    }

    /**
     * Get <p>数据源引擎的实例ID：如EMR集群实例ID/数据源实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return InstanceId <p>数据源引擎的实例ID：如EMR集群实例ID/数据源实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>数据源引擎的实例ID：如EMR集群实例ID/数据源实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param InstanceId <p>数据源引擎的实例ID：如EMR集群实例ID/数据源实例ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>数据来源技术类型：HIVE/MYSQL/HBASE/KAFKA等</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TechnologyType <p>数据来源技术类型：HIVE/MYSQL/HBASE/KAFKA等</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTechnologyType() {
        return this.TechnologyType;
    }

    /**
     * Set <p>数据来源技术类型：HIVE/MYSQL/HBASE/KAFKA等</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TechnologyType <p>数据来源技术类型：HIVE/MYSQL/HBASE/KAFKA等</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTechnologyType(String TechnologyType) {
        this.TechnologyType = TechnologyType;
    }

    /**
     * Get <p>表英文名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableNameEn <p>表英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableNameEn() {
        return this.TableNameEn;
    }

    /**
     * Set <p>表英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableNameEn <p>表英文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableNameEn(String TableNameEn) {
        this.TableNameEn = TableNameEn;
    }

    /**
     * Get <p>项目Id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectId <p>项目Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectId <p>项目Id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Kafka Topic 分区数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Partitions <p>Kafka Topic 分区数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPartitions() {
        return this.Partitions;
    }

    /**
     * Set <p>Kafka Topic 分区数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Partitions <p>Kafka Topic 分区数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitions(String Partitions) {
        this.Partitions = Partitions;
    }

    /**
     * Get <p>Kafka Topic 副本数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ReplicationFactor <p>Kafka Topic 副本数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getReplicationFactor() {
        return this.ReplicationFactor;
    }

    /**
     * Set <p>Kafka Topic 副本数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ReplicationFactor <p>Kafka Topic 副本数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setReplicationFactor(String ReplicationFactor) {
        this.ReplicationFactor = ReplicationFactor;
    }

    /**
     * Get <p>所属项目英中文名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectDisplayName <p>所属项目英中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectDisplayName() {
        return this.ProjectDisplayName;
    }

    /**
     * Set <p>所属项目英中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectDisplayName <p>所属项目英中文名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectDisplayName(String ProjectDisplayName) {
        this.ProjectDisplayName = ProjectDisplayName;
    }

    /**
     * Get <p>数据最后修改时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataModifyTime <p>数据最后修改时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataModifyTime() {
        return this.DataModifyTime;
    }

    /**
     * Set <p>数据最后修改时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataModifyTime <p>数据最后修改时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataModifyTime(String DataModifyTime) {
        this.DataModifyTime = DataModifyTime;
    }

    /**
     * Get <p>集群ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClusterId <p>集群ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClusterId <p>集群ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>当前用户是否有管理员权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasAdminAuthority <p>当前用户是否有管理员权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasAdminAuthority() {
        return this.HasAdminAuthority;
    }

    /**
     * Set <p>当前用户是否有管理员权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasAdminAuthority <p>当前用户是否有管理员权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasAdminAuthority(Boolean HasAdminAuthority) {
        this.HasAdminAuthority = HasAdminAuthority;
    }

    /**
     * Get <p>数据源展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceDisplayName <p>数据源展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatasourceDisplayName() {
        return this.DatasourceDisplayName;
    }

    /**
     * Set <p>数据源展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceDisplayName <p>数据源展示名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceDisplayName(String DatasourceDisplayName) {
        this.DatasourceDisplayName = DatasourceDisplayName;
    }

    /**
     * Get <p>数据库ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseId <p>数据库ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>数据库ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseId <p>数据库ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>租户下对表的收藏总次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FavoriteCount <p>租户下对表的收藏总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getFavoriteCount() {
        return this.FavoriteCount;
    }

    /**
     * Set <p>租户下对表的收藏总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FavoriteCount <p>租户下对表的收藏总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFavoriteCount(Long FavoriteCount) {
        this.FavoriteCount = FavoriteCount;
    }

    /**
     * Get <p>租户下对表的点赞总次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LikeCount <p>租户下对表的点赞总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getLikeCount() {
        return this.LikeCount;
    }

    /**
     * Set <p>租户下对表的点赞总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LikeCount <p>租户下对表的点赞总次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLikeCount(Long LikeCount) {
        this.LikeCount = LikeCount;
    }

    /**
     * Get <p>true已点赞/false表示未点赞状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasLike <p>true已点赞/false表示未点赞状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasLike() {
        return this.HasLike;
    }

    /**
     * Set <p>true已点赞/false表示未点赞状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasLike <p>true已点赞/false表示未点赞状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasLike(Boolean HasLike) {
        this.HasLike = HasLike;
    }

    /**
     * Get <p>表的资产评分</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TablePropertyScore <p>表的资产评分</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TablePropertyScore getTablePropertyScore() {
        return this.TablePropertyScore;
    }

    /**
     * Set <p>表的资产评分</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TablePropertyScore <p>表的资产评分</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTablePropertyScore(TablePropertyScore TablePropertyScore) {
        this.TablePropertyScore = TablePropertyScore;
    }

    /**
     * Get <p>表的热度值</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableHeat <p>表的热度值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TableHeat getTableHeat() {
        return this.TableHeat;
    }

    /**
     * Set <p>表的热度值</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableHeat <p>表的热度值</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableHeat(TableHeat TableHeat) {
        this.TableHeat = TableHeat;
    }

    /**
     * Get <p>数据源ownerProjectId</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerProjectId <p>数据源ownerProjectId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerProjectId() {
        return this.OwnerProjectId;
    }

    /**
     * Set <p>数据源ownerProjectId</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerProjectId <p>数据源ownerProjectId</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerProjectId(String OwnerProjectId) {
        this.OwnerProjectId = OwnerProjectId;
    }

    /**
     * Get <p>表负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableOwnerId <p>表负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTableOwnerId() {
        return this.TableOwnerId;
    }

    /**
     * Set <p>表负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableOwnerId <p>表负责人ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableOwnerId(String TableOwnerId) {
        this.TableOwnerId = TableOwnerId;
    }

    /**
     * Get <p>系统源-CLUSTER, DB-自定义源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataSourceCategory <p>系统源-CLUSTER, DB-自定义源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataSourceCategory() {
        return this.DataSourceCategory;
    }

    /**
     * Set <p>系统源-CLUSTER, DB-自定义源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataSourceCategory <p>系统源-CLUSTER, DB-自定义源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataSourceCategory(String DataSourceCategory) {
        this.DataSourceCategory = DataSourceCategory;
    }

    /**
     * Get <p>表采集类型<br>TABLE, VIEW, MANAGED_TABLE(Hive管理表), EXTERNAL_TABLE(Hive外部表), VIRTUAL_VIEW(虚拟视图), MATERIALIZED_VIEW(物化视图), LATERAL_VIEW, INDEX_TABLE(索引表), END_SELECT(查询结构), INSTANCE(中间临时表类型(数据血缘)), CDW(CDW表类型)</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetaCrawlType <p>表采集类型<br>TABLE, VIEW, MANAGED_TABLE(Hive管理表), EXTERNAL_TABLE(Hive外部表), VIRTUAL_VIEW(虚拟视图), MATERIALIZED_VIEW(物化视图), LATERAL_VIEW, INDEX_TABLE(索引表), END_SELECT(查询结构), INSTANCE(中间临时表类型(数据血缘)), CDW(CDW表类型)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMetaCrawlType() {
        return this.MetaCrawlType;
    }

    /**
     * Set <p>表采集类型<br>TABLE, VIEW, MANAGED_TABLE(Hive管理表), EXTERNAL_TABLE(Hive外部表), VIRTUAL_VIEW(虚拟视图), MATERIALIZED_VIEW(物化视图), LATERAL_VIEW, INDEX_TABLE(索引表), END_SELECT(查询结构), INSTANCE(中间临时表类型(数据血缘)), CDW(CDW表类型)</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetaCrawlType <p>表采集类型<br>TABLE, VIEW, MANAGED_TABLE(Hive管理表), EXTERNAL_TABLE(Hive外部表), VIRTUAL_VIEW(虚拟视图), MATERIALIZED_VIEW(物化视图), LATERAL_VIEW, INDEX_TABLE(索引表), END_SELECT(查询结构), INSTANCE(中间临时表类型(数据血缘)), CDW(CDW表类型)</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetaCrawlType(String MetaCrawlType) {
        this.MetaCrawlType = MetaCrawlType;
    }

    /**
     * Get <p>是否视图</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsView <p>是否视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsView() {
        return this.IsView;
    }

    /**
     * Set <p>是否视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsView <p>是否视图</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsView(Boolean IsView) {
        this.IsView = IsView;
    }

    /**
     * Get <p>存储位置</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Location <p>存储位置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getLocation() {
        return this.Location;
    }

    /**
     * Set <p>存储位置</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Location <p>存储位置</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLocation(String Location) {
        this.Location = Location;
    }

    /**
     * Get <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LifeCycleTime <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getLifeCycleTime() {
        return this.LifeCycleTime;
    }

    /**
     * Set <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LifeCycleTime <p>生命周期</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLifeCycleTime(Long LifeCycleTime) {
        this.LifeCycleTime = LifeCycleTime;
    }

    /**
     * Get <p>判断是否是分区表1 是 0否</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsPartitionTable <p>判断是否是分区表1 是 0否</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getIsPartitionTable() {
        return this.IsPartitionTable;
    }

    /**
     * Set <p>判断是否是分区表1 是 0否</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsPartitionTable <p>判断是否是分区表1 是 0否</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsPartitionTable(Long IsPartitionTable) {
        this.IsPartitionTable = IsPartitionTable;
    }

    /**
     * Get <p>分区字段 key</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PartitionColumns <p>分区字段 key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getPartitionColumns() {
        return this.PartitionColumns;
    }

    /**
     * Set <p>分区字段 key</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PartitionColumns <p>分区字段 key</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitionColumns(String [] PartitionColumns) {
        this.PartitionColumns = PartitionColumns;
    }

    /**
     * Get <p>分区时间格式：yyyy-MM-dd</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DateFormat <p>分区时间格式：yyyy-MM-dd</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDateFormat() {
        return this.DateFormat;
    }

    /**
     * Set <p>分区时间格式：yyyy-MM-dd</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DateFormat <p>分区时间格式：yyyy-MM-dd</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDateFormat(String DateFormat) {
        this.DateFormat = DateFormat;
    }

    /**
     * Get <p>生命周期-分区保留天数【分区保留策略时有效】</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PartitionExpireDays <p>生命周期-分区保留天数【分区保留策略时有效】</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPartitionExpireDays() {
        return this.PartitionExpireDays;
    }

    /**
     * Set <p>生命周期-分区保留天数【分区保留策略时有效】</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PartitionExpireDays <p>生命周期-分区保留天数【分区保留策略时有效】</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPartitionExpireDays(Long PartitionExpireDays) {
        this.PartitionExpireDays = PartitionExpireDays;
    }

    /**
     * Get <p>表附属信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TableProperties <p>表附属信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TableMetaProperty [] getTableProperties() {
        return this.TableProperties;
    }

    /**
     * Set <p>表附属信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TableProperties <p>表附属信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTableProperties(TableMetaProperty [] TableProperties) {
        this.TableProperties = TableProperties;
    }

    /**
     * Get <p>环境，取值 prod或者 dev</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Environment <p>环境，取值 prod或者 dev</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEnvironment() {
        return this.Environment;
    }

    /**
     * Set <p>环境，取值 prod或者 dev</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Environment <p>环境，取值 prod或者 dev</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEnvironment(String Environment) {
        this.Environment = Environment;
    }

    /**
     * Get <p>数据库模式</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Schema <p>数据库模式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSchema() {
        return this.Schema;
    }

    /**
     * Set <p>数据库模式</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Schema <p>数据库模式</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSchema(String Schema) {
        this.Schema = Schema;
    }

    /**
     * Get <p>关联数据眼信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CollectDatasourceList <p>关联数据眼信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public GovDatasourceInfo [] getCollectDatasourceList() {
        return this.CollectDatasourceList;
    }

    /**
     * Set <p>关联数据眼信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CollectDatasourceList <p>关联数据眼信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCollectDatasourceList(GovDatasourceInfo [] CollectDatasourceList) {
        this.CollectDatasourceList = CollectDatasourceList;
    }

    /**
     * Get <p>采集任务id</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CollectJobId <p>采集任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCollectJobId() {
        return this.CollectJobId;
    }

    /**
     * Set <p>采集任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CollectJobId <p>采集任务id</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCollectJobId(String CollectJobId) {
        this.CollectJobId = CollectJobId;
    }

    /**
     * Get <p>采集任务名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CollectJobName <p>采集任务名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCollectJobName() {
        return this.CollectJobName;
    }

    /**
     * Set <p>采集任务名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CollectJobName <p>采集任务名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCollectJobName(String CollectJobName) {
        this.CollectJobName = CollectJobName;
    }

    /**
     * Get <p>数据源urn</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Urn <p>数据源urn</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUrn() {
        return this.Urn;
    }

    /**
     * Set <p>数据源urn</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Urn <p>数据源urn</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUrn(String Urn) {
        this.Urn = Urn;
    }

    /**
     * Get <p>是否有修改业务权限</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HasBizPermission <p>是否有修改业务权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getHasBizPermission() {
        return this.HasBizPermission;
    }

    /**
     * Set <p>是否有修改业务权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HasBizPermission <p>是否有修改业务权限</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHasBizPermission(Boolean HasBizPermission) {
        this.HasBizPermission = HasBizPermission;
    }

    /**
     * Get <p>引擎侧创建人</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OwnerByEngine <p>引擎侧创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getOwnerByEngine() {
        return this.OwnerByEngine;
    }

    /**
     * Set <p>引擎侧创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OwnerByEngine <p>引擎侧创建人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOwnerByEngine(String OwnerByEngine) {
        this.OwnerByEngine = OwnerByEngine;
    }

    /**
     * Get <p>用户无映射账户，请先完成账户映射后再来申请。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorTips <p>用户无映射账户，请先完成账户映射后再来申请。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getErrorTips() {
        return this.ErrorTips;
    }

    /**
     * Set <p>用户无映射账户，请先完成账户映射后再来申请。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorTips <p>用户无映射账户，请先完成账户映射后再来申请。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorTips(String ErrorTips) {
        this.ErrorTips = ErrorTips;
    }

    /**
     * Get <p>是否支持select or ddl</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IfSupportCreateAndDDL <p>是否支持select or ddl</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CreateAndDDLSupport getIfSupportCreateAndDDL() {
        return this.IfSupportCreateAndDDL;
    }

    /**
     * Set <p>是否支持select or ddl</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IfSupportCreateAndDDL <p>是否支持select or ddl</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIfSupportCreateAndDDL(CreateAndDDLSupport IfSupportCreateAndDDL) {
        this.IfSupportCreateAndDDL = IfSupportCreateAndDDL;
    }

    /**
     * Get <p>资产来源 历史默认值都是CRAWLER</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataFromType <p>资产来源 历史默认值都是CRAWLER</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataFromType() {
        return this.DataFromType;
    }

    /**
     * Set <p>资产来源 历史默认值都是CRAWLER</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataFromType <p>资产来源 历史默认值都是CRAWLER</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataFromType(String DataFromType) {
        this.DataFromType = DataFromType;
    }

    /**
     * Get <p>引擎侧责任人</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineOwner <p>引擎侧责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineOwner() {
        return this.EngineOwner;
    }

    /**
     * Set <p>引擎侧责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineOwner <p>引擎侧责任人</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineOwner(String EngineOwner) {
        this.EngineOwner = EngineOwner;
    }

    /**
     * Get <p>数据分层UUID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataLayerUuid <p>数据分层UUID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataLayerUuid() {
        return this.DataLayerUuid;
    }

    /**
     * Set <p>数据分层UUID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataLayerUuid <p>数据分层UUID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataLayerUuid(String DataLayerUuid) {
        this.DataLayerUuid = DataLayerUuid;
    }

    /**
     * Get <p>数据分层名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataLayerName <p>数据分层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataLayerName() {
        return this.DataLayerName;
    }

    /**
     * Set <p>数据分层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataLayerName <p>数据分层名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataLayerName(String DataLayerName) {
        this.DataLayerName = DataLayerName;
    }

    /**
     * Get <p>字段数量</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ColumnCount <p>字段数量</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getColumnCount() {
        return this.ColumnCount;
    }

    /**
     * Set <p>字段数量</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ColumnCount <p>字段数量</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setColumnCount(Long ColumnCount) {
        this.ColumnCount = ColumnCount;
    }

    /**
     * Get <p>权限标记</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TablePermissionFlag <p>权限标记</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getTablePermissionFlag() {
        return this.TablePermissionFlag;
    }

    /**
     * Set <p>权限标记</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TablePermissionFlag <p>权限标记</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTablePermissionFlag(Boolean TablePermissionFlag) {
        this.TablePermissionFlag = TablePermissionFlag;
    }

    /**
     * Get <p>资产状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AssetStatus <p>资产状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAssetStatus() {
        return this.AssetStatus;
    }

    /**
     * Set <p>资产状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AssetStatus <p>资产状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAssetStatus(Long AssetStatus) {
        this.AssetStatus = AssetStatus;
    }

    /**
     * Get <p>资产等级</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AssetLevel <p>资产等级</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getAssetLevel() {
        return this.AssetLevel;
    }

    /**
     * Set <p>资产等级</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AssetLevel <p>资产等级</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAssetLevel(Long AssetLevel) {
        this.AssetLevel = AssetLevel;
    }

    /**
     * Get <p>资产code</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AssetCode <p>资产code</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAssetCode() {
        return this.AssetCode;
    }

    /**
     * Set <p>资产code</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AssetCode <p>资产code</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAssetCode(String AssetCode) {
        this.AssetCode = AssetCode;
    }

    /**
     * Get <p>审批状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AssetAuditStatus <p>审批状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAssetAuditStatus() {
        return this.AssetAuditStatus;
    }

    /**
     * Set <p>审批状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AssetAuditStatus <p>审批状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAssetAuditStatus(String AssetAuditStatus) {
        this.AssetAuditStatus = AssetAuditStatus;
    }

    /**
     * Get <p>发布时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishedTime <p>发布时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishedTime() {
        return this.PublishedTime;
    }

    /**
     * Set <p>发布时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishedTime <p>发布时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishedTime(String PublishedTime) {
        this.PublishedTime = PublishedTime;
    }

    /**
     * Get <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TagInfoList <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public LabelTag [] getTagInfoList() {
        return this.TagInfoList;
    }

    /**
     * Set <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TagInfoList <p>标签列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTagInfoList(LabelTag [] TagInfoList) {
        this.TagInfoList = TagInfoList;
    }

    /**
     * Get <p>标签值选择列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return LabelValueSelections <p>标签值选择列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public LabelValueSelection [] getLabelValueSelections() {
        return this.LabelValueSelections;
    }

    /**
     * Set <p>标签值选择列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param LabelValueSelections <p>标签值选择列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setLabelValueSelections(LabelValueSelection [] LabelValueSelections) {
        this.LabelValueSelections = LabelValueSelections;
    }

    /**
     * Get <p>命名空间 - 对应TC-Catalog</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Namespace <p>命名空间 - 对应TC-Catalog</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>命名空间 - 对应TC-Catalog</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Namespace <p>命名空间 - 对应TC-Catalog</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNamespace(String Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>Catalog来源</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MetaFrom <p>Catalog来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getMetaFrom() {
        return this.MetaFrom;
    }

    /**
     * Set <p>Catalog来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MetaFrom <p>Catalog来源</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMetaFrom(String MetaFrom) {
        this.MetaFrom = MetaFrom;
    }

    /**
     * Get <p>引擎侧创建者</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EngineCreator <p>引擎侧创建者</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getEngineCreator() {
        return this.EngineCreator;
    }

    /**
     * Set <p>引擎侧创建者</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EngineCreator <p>引擎侧创建者</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEngineCreator(String EngineCreator) {
        this.EngineCreator = EngineCreator;
    }

    /**
     * Get <p>项目状态：0：禁用，1：启用，-3:禁用中，2：启用中</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectStatus <p>项目状态：0：禁用，1：启用，-3:禁用中，2：启用中</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getProjectStatus() {
        return this.ProjectStatus;
    }

    /**
     * Set <p>项目状态：0：禁用，1：启用，-3:禁用中，2：启用中</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectStatus <p>项目状态：0：禁用，1：启用，-3:禁用中，2：启用中</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectStatus(Long ProjectStatus) {
        this.ProjectStatus = ProjectStatus;
    }

    public TableMetaNoColumn() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TableMetaNoColumn(TableMetaNoColumn source) {
        if (source.TableId != null) {
            this.TableId = new String(source.TableId);
        }
        if (source.TableName != null) {
            this.TableName = new String(source.TableName);
        }
        if (source.TableOwnerName != null) {
            this.TableOwnerName = new String(source.TableOwnerName);
        }
        if (source.DatasourceId != null) {
            this.DatasourceId = new Long(source.DatasourceId);
        }
        if (source.ClusterName != null) {
            this.ClusterName = new String(source.ClusterName);
        }
        if (source.DatasourceName != null) {
            this.DatasourceName = new String(source.DatasourceName);
        }
        if (source.DatabaseName != null) {
            this.DatabaseName = new String(source.DatabaseName);
        }
        if (source.TablePath != null) {
            this.TablePath = new String(source.TablePath);
        }
        if (source.TableNameCn != null) {
            this.TableNameCn = new String(source.TableNameCn);
        }
        if (source.MetastoreId != null) {
            this.MetastoreId = new Long(source.MetastoreId);
        }
        if (source.MetastoreType != null) {
            this.MetastoreType = new String(source.MetastoreType);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ColumnSeparator != null) {
            this.ColumnSeparator = new String(source.ColumnSeparator);
        }
        if (source.StorageFormat != null) {
            this.StorageFormat = new String(source.StorageFormat);
        }
        if (source.StorageSize != null) {
            this.StorageSize = new Long(source.StorageSize);
        }
        if (source.TableType != null) {
            this.TableType = new String(source.TableType);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
        if (source.DdlModifyTime != null) {
            this.DdlModifyTime = new String(source.DdlModifyTime);
        }
        if (source.LastAccessTime != null) {
            this.LastAccessTime = new String(source.LastAccessTime);
        }
        if (source.ProjectName != null) {
            this.ProjectName = new String(source.ProjectName);
        }
        if (source.BizCatalogIds != null) {
            this.BizCatalogIds = new String[source.BizCatalogIds.length];
            for (int i = 0; i < source.BizCatalogIds.length; i++) {
                this.BizCatalogIds[i] = new String(source.BizCatalogIds[i]);
            }
        }
        if (source.BizCatalogNames != null) {
            this.BizCatalogNames = new String[source.BizCatalogNames.length];
            for (int i = 0; i < source.BizCatalogNames.length; i++) {
                this.BizCatalogNames[i] = new String(source.BizCatalogNames[i]);
            }
        }
        if (source.HasFavorite != null) {
            this.HasFavorite = new Boolean(source.HasFavorite);
        }
        if (source.StorageSizeWithUnit != null) {
            this.StorageSizeWithUnit = new String(source.StorageSizeWithUnit);
        }
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.TechnologyType != null) {
            this.TechnologyType = new String(source.TechnologyType);
        }
        if (source.TableNameEn != null) {
            this.TableNameEn = new String(source.TableNameEn);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Partitions != null) {
            this.Partitions = new String(source.Partitions);
        }
        if (source.ReplicationFactor != null) {
            this.ReplicationFactor = new String(source.ReplicationFactor);
        }
        if (source.ProjectDisplayName != null) {
            this.ProjectDisplayName = new String(source.ProjectDisplayName);
        }
        if (source.DataModifyTime != null) {
            this.DataModifyTime = new String(source.DataModifyTime);
        }
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.HasAdminAuthority != null) {
            this.HasAdminAuthority = new Boolean(source.HasAdminAuthority);
        }
        if (source.DatasourceDisplayName != null) {
            this.DatasourceDisplayName = new String(source.DatasourceDisplayName);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.FavoriteCount != null) {
            this.FavoriteCount = new Long(source.FavoriteCount);
        }
        if (source.LikeCount != null) {
            this.LikeCount = new Long(source.LikeCount);
        }
        if (source.HasLike != null) {
            this.HasLike = new Boolean(source.HasLike);
        }
        if (source.TablePropertyScore != null) {
            this.TablePropertyScore = new TablePropertyScore(source.TablePropertyScore);
        }
        if (source.TableHeat != null) {
            this.TableHeat = new TableHeat(source.TableHeat);
        }
        if (source.OwnerProjectId != null) {
            this.OwnerProjectId = new String(source.OwnerProjectId);
        }
        if (source.TableOwnerId != null) {
            this.TableOwnerId = new String(source.TableOwnerId);
        }
        if (source.DataSourceCategory != null) {
            this.DataSourceCategory = new String(source.DataSourceCategory);
        }
        if (source.MetaCrawlType != null) {
            this.MetaCrawlType = new String(source.MetaCrawlType);
        }
        if (source.IsView != null) {
            this.IsView = new Boolean(source.IsView);
        }
        if (source.Location != null) {
            this.Location = new String(source.Location);
        }
        if (source.LifeCycleTime != null) {
            this.LifeCycleTime = new Long(source.LifeCycleTime);
        }
        if (source.IsPartitionTable != null) {
            this.IsPartitionTable = new Long(source.IsPartitionTable);
        }
        if (source.PartitionColumns != null) {
            this.PartitionColumns = new String[source.PartitionColumns.length];
            for (int i = 0; i < source.PartitionColumns.length; i++) {
                this.PartitionColumns[i] = new String(source.PartitionColumns[i]);
            }
        }
        if (source.DateFormat != null) {
            this.DateFormat = new String(source.DateFormat);
        }
        if (source.PartitionExpireDays != null) {
            this.PartitionExpireDays = new Long(source.PartitionExpireDays);
        }
        if (source.TableProperties != null) {
            this.TableProperties = new TableMetaProperty[source.TableProperties.length];
            for (int i = 0; i < source.TableProperties.length; i++) {
                this.TableProperties[i] = new TableMetaProperty(source.TableProperties[i]);
            }
        }
        if (source.Environment != null) {
            this.Environment = new String(source.Environment);
        }
        if (source.Schema != null) {
            this.Schema = new String(source.Schema);
        }
        if (source.CollectDatasourceList != null) {
            this.CollectDatasourceList = new GovDatasourceInfo[source.CollectDatasourceList.length];
            for (int i = 0; i < source.CollectDatasourceList.length; i++) {
                this.CollectDatasourceList[i] = new GovDatasourceInfo(source.CollectDatasourceList[i]);
            }
        }
        if (source.CollectJobId != null) {
            this.CollectJobId = new String(source.CollectJobId);
        }
        if (source.CollectJobName != null) {
            this.CollectJobName = new String(source.CollectJobName);
        }
        if (source.Urn != null) {
            this.Urn = new String(source.Urn);
        }
        if (source.HasBizPermission != null) {
            this.HasBizPermission = new Boolean(source.HasBizPermission);
        }
        if (source.OwnerByEngine != null) {
            this.OwnerByEngine = new String(source.OwnerByEngine);
        }
        if (source.ErrorTips != null) {
            this.ErrorTips = new String(source.ErrorTips);
        }
        if (source.IfSupportCreateAndDDL != null) {
            this.IfSupportCreateAndDDL = new CreateAndDDLSupport(source.IfSupportCreateAndDDL);
        }
        if (source.DataFromType != null) {
            this.DataFromType = new String(source.DataFromType);
        }
        if (source.EngineOwner != null) {
            this.EngineOwner = new String(source.EngineOwner);
        }
        if (source.DataLayerUuid != null) {
            this.DataLayerUuid = new String(source.DataLayerUuid);
        }
        if (source.DataLayerName != null) {
            this.DataLayerName = new String(source.DataLayerName);
        }
        if (source.ColumnCount != null) {
            this.ColumnCount = new Long(source.ColumnCount);
        }
        if (source.TablePermissionFlag != null) {
            this.TablePermissionFlag = new Boolean(source.TablePermissionFlag);
        }
        if (source.AssetStatus != null) {
            this.AssetStatus = new Long(source.AssetStatus);
        }
        if (source.AssetLevel != null) {
            this.AssetLevel = new Long(source.AssetLevel);
        }
        if (source.AssetCode != null) {
            this.AssetCode = new String(source.AssetCode);
        }
        if (source.AssetAuditStatus != null) {
            this.AssetAuditStatus = new String(source.AssetAuditStatus);
        }
        if (source.PublishedTime != null) {
            this.PublishedTime = new String(source.PublishedTime);
        }
        if (source.TagInfoList != null) {
            this.TagInfoList = new LabelTag[source.TagInfoList.length];
            for (int i = 0; i < source.TagInfoList.length; i++) {
                this.TagInfoList[i] = new LabelTag(source.TagInfoList[i]);
            }
        }
        if (source.LabelValueSelections != null) {
            this.LabelValueSelections = new LabelValueSelection[source.LabelValueSelections.length];
            for (int i = 0; i < source.LabelValueSelections.length; i++) {
                this.LabelValueSelections[i] = new LabelValueSelection(source.LabelValueSelections[i]);
            }
        }
        if (source.Namespace != null) {
            this.Namespace = new String(source.Namespace);
        }
        if (source.MetaFrom != null) {
            this.MetaFrom = new String(source.MetaFrom);
        }
        if (source.EngineCreator != null) {
            this.EngineCreator = new String(source.EngineCreator);
        }
        if (source.ProjectStatus != null) {
            this.ProjectStatus = new Long(source.ProjectStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TableId", this.TableId);
        this.setParamSimple(map, prefix + "TableName", this.TableName);
        this.setParamSimple(map, prefix + "TableOwnerName", this.TableOwnerName);
        this.setParamSimple(map, prefix + "DatasourceId", this.DatasourceId);
        this.setParamSimple(map, prefix + "ClusterName", this.ClusterName);
        this.setParamSimple(map, prefix + "DatasourceName", this.DatasourceName);
        this.setParamSimple(map, prefix + "DatabaseName", this.DatabaseName);
        this.setParamSimple(map, prefix + "TablePath", this.TablePath);
        this.setParamSimple(map, prefix + "TableNameCn", this.TableNameCn);
        this.setParamSimple(map, prefix + "MetastoreId", this.MetastoreId);
        this.setParamSimple(map, prefix + "MetastoreType", this.MetastoreType);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ColumnSeparator", this.ColumnSeparator);
        this.setParamSimple(map, prefix + "StorageFormat", this.StorageFormat);
        this.setParamSimple(map, prefix + "StorageSize", this.StorageSize);
        this.setParamSimple(map, prefix + "TableType", this.TableType);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);
        this.setParamSimple(map, prefix + "DdlModifyTime", this.DdlModifyTime);
        this.setParamSimple(map, prefix + "LastAccessTime", this.LastAccessTime);
        this.setParamSimple(map, prefix + "ProjectName", this.ProjectName);
        this.setParamArraySimple(map, prefix + "BizCatalogIds.", this.BizCatalogIds);
        this.setParamArraySimple(map, prefix + "BizCatalogNames.", this.BizCatalogNames);
        this.setParamSimple(map, prefix + "HasFavorite", this.HasFavorite);
        this.setParamSimple(map, prefix + "StorageSizeWithUnit", this.StorageSizeWithUnit);
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "TechnologyType", this.TechnologyType);
        this.setParamSimple(map, prefix + "TableNameEn", this.TableNameEn);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Partitions", this.Partitions);
        this.setParamSimple(map, prefix + "ReplicationFactor", this.ReplicationFactor);
        this.setParamSimple(map, prefix + "ProjectDisplayName", this.ProjectDisplayName);
        this.setParamSimple(map, prefix + "DataModifyTime", this.DataModifyTime);
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "HasAdminAuthority", this.HasAdminAuthority);
        this.setParamSimple(map, prefix + "DatasourceDisplayName", this.DatasourceDisplayName);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "FavoriteCount", this.FavoriteCount);
        this.setParamSimple(map, prefix + "LikeCount", this.LikeCount);
        this.setParamSimple(map, prefix + "HasLike", this.HasLike);
        this.setParamObj(map, prefix + "TablePropertyScore.", this.TablePropertyScore);
        this.setParamObj(map, prefix + "TableHeat.", this.TableHeat);
        this.setParamSimple(map, prefix + "OwnerProjectId", this.OwnerProjectId);
        this.setParamSimple(map, prefix + "TableOwnerId", this.TableOwnerId);
        this.setParamSimple(map, prefix + "DataSourceCategory", this.DataSourceCategory);
        this.setParamSimple(map, prefix + "MetaCrawlType", this.MetaCrawlType);
        this.setParamSimple(map, prefix + "IsView", this.IsView);
        this.setParamSimple(map, prefix + "Location", this.Location);
        this.setParamSimple(map, prefix + "LifeCycleTime", this.LifeCycleTime);
        this.setParamSimple(map, prefix + "IsPartitionTable", this.IsPartitionTable);
        this.setParamArraySimple(map, prefix + "PartitionColumns.", this.PartitionColumns);
        this.setParamSimple(map, prefix + "DateFormat", this.DateFormat);
        this.setParamSimple(map, prefix + "PartitionExpireDays", this.PartitionExpireDays);
        this.setParamArrayObj(map, prefix + "TableProperties.", this.TableProperties);
        this.setParamSimple(map, prefix + "Environment", this.Environment);
        this.setParamSimple(map, prefix + "Schema", this.Schema);
        this.setParamArrayObj(map, prefix + "CollectDatasourceList.", this.CollectDatasourceList);
        this.setParamSimple(map, prefix + "CollectJobId", this.CollectJobId);
        this.setParamSimple(map, prefix + "CollectJobName", this.CollectJobName);
        this.setParamSimple(map, prefix + "Urn", this.Urn);
        this.setParamSimple(map, prefix + "HasBizPermission", this.HasBizPermission);
        this.setParamSimple(map, prefix + "OwnerByEngine", this.OwnerByEngine);
        this.setParamSimple(map, prefix + "ErrorTips", this.ErrorTips);
        this.setParamObj(map, prefix + "IfSupportCreateAndDDL.", this.IfSupportCreateAndDDL);
        this.setParamSimple(map, prefix + "DataFromType", this.DataFromType);
        this.setParamSimple(map, prefix + "EngineOwner", this.EngineOwner);
        this.setParamSimple(map, prefix + "DataLayerUuid", this.DataLayerUuid);
        this.setParamSimple(map, prefix + "DataLayerName", this.DataLayerName);
        this.setParamSimple(map, prefix + "ColumnCount", this.ColumnCount);
        this.setParamSimple(map, prefix + "TablePermissionFlag", this.TablePermissionFlag);
        this.setParamSimple(map, prefix + "AssetStatus", this.AssetStatus);
        this.setParamSimple(map, prefix + "AssetLevel", this.AssetLevel);
        this.setParamSimple(map, prefix + "AssetCode", this.AssetCode);
        this.setParamSimple(map, prefix + "AssetAuditStatus", this.AssetAuditStatus);
        this.setParamSimple(map, prefix + "PublishedTime", this.PublishedTime);
        this.setParamArrayObj(map, prefix + "TagInfoList.", this.TagInfoList);
        this.setParamArrayObj(map, prefix + "LabelValueSelections.", this.LabelValueSelections);
        this.setParamSimple(map, prefix + "Namespace", this.Namespace);
        this.setParamSimple(map, prefix + "MetaFrom", this.MetaFrom);
        this.setParamSimple(map, prefix + "EngineCreator", this.EngineCreator);
        this.setParamSimple(map, prefix + "ProjectStatus", this.ProjectStatus);

    }
}

