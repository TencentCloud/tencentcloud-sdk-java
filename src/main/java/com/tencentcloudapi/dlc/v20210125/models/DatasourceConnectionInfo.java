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
package com.tencentcloudapi.dlc.v20210125.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DatasourceConnectionInfo extends AbstractModel {

    /**
    * <p>数据源数字Id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>数据源字符串Id</p>
    */
    @SerializedName("DatasourceConnectionId")
    @Expose
    private String DatasourceConnectionId;

    /**
    * <p>数据源名称</p>
    */
    @SerializedName("DatasourceConnectionName")
    @Expose
    private String DatasourceConnectionName;

    /**
    * <p>数据源描述</p>
    */
    @SerializedName("DatasourceConnectionDesc")
    @Expose
    private String DatasourceConnectionDesc;

    /**
    * <p>数据源类型，支持DataLakeCatalog、IcebergCatalog、Result、Mysql、HiveCos、HiveHdfs</p>
    */
    @SerializedName("DatasourceConnectionType")
    @Expose
    private String DatasourceConnectionType;

    /**
    * <p>数据源属性</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatasourceConnectionConfig")
    @Expose
    private DatasourceConnectionConfig DatasourceConnectionConfig;

    /**
    * <p>数据源状态：0（初始化）、1（成功）、-1（已删除）、-2（失败）、-3（删除中）</p>
    */
    @SerializedName("State")
    @Expose
    private Long State;

    /**
    * <p>地域</p>
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>用户AppId</p>
    */
    @SerializedName("AppId")
    @Expose
    private String AppId;

    /**
    * <p>数据源创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>数据源最近一次更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>数据源同步失败原因</p>
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * <p>数据源绑定的计算引擎信息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataEngines")
    @Expose
    private DataEngineInfo [] DataEngines;

    /**
    * <p>创建人</p>
    */
    @SerializedName("UserAlias")
    @Expose
    private String UserAlias;

    /**
    * <p>网络配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NetworkConnectionSet")
    @Expose
    private NetworkConnection [] NetworkConnectionSet;

    /**
    * <p>连通性状态：0（未测试，默认）、1（正常）、2（失败）</p>
    */
    @SerializedName("ConnectivityState")
    @Expose
    private Long ConnectivityState;

    /**
    * <p>连通性测试提示信息</p>
    */
    @SerializedName("ConnectivityTips")
    @Expose
    private String ConnectivityTips;

    /**
    * <p>自定义参数</p>
    */
    @SerializedName("CustomConfig")
    @Expose
    private CustomConfig [] CustomConfig;

    /**
    * <p>是否允许回退</p>
    */
    @SerializedName("AllowRollback")
    @Expose
    private Boolean AllowRollback;

    /**
    * <p>当前 Catalog 场景的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
    */
    @SerializedName("CatalogTenantType")
    @Expose
    private Long CatalogTenantType;

    /**
    * <p>是否支持多租</p>
    */
    @SerializedName("SupportTccMultiTenant")
    @Expose
    private Boolean SupportTccMultiTenant;

    /**
     * Get <p>数据源数字Id</p> 
     * @return Id <p>数据源数字Id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>数据源数字Id</p>
     * @param Id <p>数据源数字Id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>数据源字符串Id</p> 
     * @return DatasourceConnectionId <p>数据源字符串Id</p>
     */
    public String getDatasourceConnectionId() {
        return this.DatasourceConnectionId;
    }

    /**
     * Set <p>数据源字符串Id</p>
     * @param DatasourceConnectionId <p>数据源字符串Id</p>
     */
    public void setDatasourceConnectionId(String DatasourceConnectionId) {
        this.DatasourceConnectionId = DatasourceConnectionId;
    }

    /**
     * Get <p>数据源名称</p> 
     * @return DatasourceConnectionName <p>数据源名称</p>
     */
    public String getDatasourceConnectionName() {
        return this.DatasourceConnectionName;
    }

    /**
     * Set <p>数据源名称</p>
     * @param DatasourceConnectionName <p>数据源名称</p>
     */
    public void setDatasourceConnectionName(String DatasourceConnectionName) {
        this.DatasourceConnectionName = DatasourceConnectionName;
    }

    /**
     * Get <p>数据源描述</p> 
     * @return DatasourceConnectionDesc <p>数据源描述</p>
     */
    public String getDatasourceConnectionDesc() {
        return this.DatasourceConnectionDesc;
    }

    /**
     * Set <p>数据源描述</p>
     * @param DatasourceConnectionDesc <p>数据源描述</p>
     */
    public void setDatasourceConnectionDesc(String DatasourceConnectionDesc) {
        this.DatasourceConnectionDesc = DatasourceConnectionDesc;
    }

    /**
     * Get <p>数据源类型，支持DataLakeCatalog、IcebergCatalog、Result、Mysql、HiveCos、HiveHdfs</p> 
     * @return DatasourceConnectionType <p>数据源类型，支持DataLakeCatalog、IcebergCatalog、Result、Mysql、HiveCos、HiveHdfs</p>
     */
    public String getDatasourceConnectionType() {
        return this.DatasourceConnectionType;
    }

    /**
     * Set <p>数据源类型，支持DataLakeCatalog、IcebergCatalog、Result、Mysql、HiveCos、HiveHdfs</p>
     * @param DatasourceConnectionType <p>数据源类型，支持DataLakeCatalog、IcebergCatalog、Result、Mysql、HiveCos、HiveHdfs</p>
     */
    public void setDatasourceConnectionType(String DatasourceConnectionType) {
        this.DatasourceConnectionType = DatasourceConnectionType;
    }

    /**
     * Get <p>数据源属性</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatasourceConnectionConfig <p>数据源属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DatasourceConnectionConfig getDatasourceConnectionConfig() {
        return this.DatasourceConnectionConfig;
    }

    /**
     * Set <p>数据源属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatasourceConnectionConfig <p>数据源属性</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatasourceConnectionConfig(DatasourceConnectionConfig DatasourceConnectionConfig) {
        this.DatasourceConnectionConfig = DatasourceConnectionConfig;
    }

    /**
     * Get <p>数据源状态：0（初始化）、1（成功）、-1（已删除）、-2（失败）、-3（删除中）</p> 
     * @return State <p>数据源状态：0（初始化）、1（成功）、-1（已删除）、-2（失败）、-3（删除中）</p>
     */
    public Long getState() {
        return this.State;
    }

    /**
     * Set <p>数据源状态：0（初始化）、1（成功）、-1（已删除）、-2（失败）、-3（删除中）</p>
     * @param State <p>数据源状态：0（初始化）、1（成功）、-1（已删除）、-2（失败）、-3（删除中）</p>
     */
    public void setState(Long State) {
        this.State = State;
    }

    /**
     * Get <p>地域</p> 
     * @return Region <p>地域</p>
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>地域</p>
     * @param Region <p>地域</p>
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>用户AppId</p> 
     * @return AppId <p>用户AppId</p>
     */
    public String getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>用户AppId</p>
     * @param AppId <p>用户AppId</p>
     */
    public void setAppId(String AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>数据源创建时间</p> 
     * @return CreateTime <p>数据源创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>数据源创建时间</p>
     * @param CreateTime <p>数据源创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>数据源最近一次更新时间</p> 
     * @return UpdateTime <p>数据源最近一次更新时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>数据源最近一次更新时间</p>
     * @param UpdateTime <p>数据源最近一次更新时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>数据源同步失败原因</p> 
     * @return Message <p>数据源同步失败原因</p>
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set <p>数据源同步失败原因</p>
     * @param Message <p>数据源同步失败原因</p>
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get <p>数据源绑定的计算引擎信息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataEngines <p>数据源绑定的计算引擎信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public DataEngineInfo [] getDataEngines() {
        return this.DataEngines;
    }

    /**
     * Set <p>数据源绑定的计算引擎信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataEngines <p>数据源绑定的计算引擎信息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataEngines(DataEngineInfo [] DataEngines) {
        this.DataEngines = DataEngines;
    }

    /**
     * Get <p>创建人</p> 
     * @return UserAlias <p>创建人</p>
     */
    public String getUserAlias() {
        return this.UserAlias;
    }

    /**
     * Set <p>创建人</p>
     * @param UserAlias <p>创建人</p>
     */
    public void setUserAlias(String UserAlias) {
        this.UserAlias = UserAlias;
    }

    /**
     * Get <p>网络配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NetworkConnectionSet <p>网络配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NetworkConnection [] getNetworkConnectionSet() {
        return this.NetworkConnectionSet;
    }

    /**
     * Set <p>网络配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NetworkConnectionSet <p>网络配置列表</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNetworkConnectionSet(NetworkConnection [] NetworkConnectionSet) {
        this.NetworkConnectionSet = NetworkConnectionSet;
    }

    /**
     * Get <p>连通性状态：0（未测试，默认）、1（正常）、2（失败）</p> 
     * @return ConnectivityState <p>连通性状态：0（未测试，默认）、1（正常）、2（失败）</p>
     */
    public Long getConnectivityState() {
        return this.ConnectivityState;
    }

    /**
     * Set <p>连通性状态：0（未测试，默认）、1（正常）、2（失败）</p>
     * @param ConnectivityState <p>连通性状态：0（未测试，默认）、1（正常）、2（失败）</p>
     */
    public void setConnectivityState(Long ConnectivityState) {
        this.ConnectivityState = ConnectivityState;
    }

    /**
     * Get <p>连通性测试提示信息</p> 
     * @return ConnectivityTips <p>连通性测试提示信息</p>
     */
    public String getConnectivityTips() {
        return this.ConnectivityTips;
    }

    /**
     * Set <p>连通性测试提示信息</p>
     * @param ConnectivityTips <p>连通性测试提示信息</p>
     */
    public void setConnectivityTips(String ConnectivityTips) {
        this.ConnectivityTips = ConnectivityTips;
    }

    /**
     * Get <p>自定义参数</p> 
     * @return CustomConfig <p>自定义参数</p>
     */
    public CustomConfig [] getCustomConfig() {
        return this.CustomConfig;
    }

    /**
     * Set <p>自定义参数</p>
     * @param CustomConfig <p>自定义参数</p>
     */
    public void setCustomConfig(CustomConfig [] CustomConfig) {
        this.CustomConfig = CustomConfig;
    }

    /**
     * Get <p>是否允许回退</p> 
     * @return AllowRollback <p>是否允许回退</p>
     */
    public Boolean getAllowRollback() {
        return this.AllowRollback;
    }

    /**
     * Set <p>是否允许回退</p>
     * @param AllowRollback <p>是否允许回退</p>
     */
    public void setAllowRollback(Boolean AllowRollback) {
        this.AllowRollback = AllowRollback;
    }

    /**
     * Get <p>当前 Catalog 场景的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul> 
     * @return CatalogTenantType <p>当前 Catalog 场景的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     */
    public Long getCatalogTenantType() {
        return this.CatalogTenantType;
    }

    /**
     * Set <p>当前 Catalog 场景的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     * @param CatalogTenantType <p>当前 Catalog 场景的租户类型</p><p>枚举值：</p><ul><li>0： Hybris</li><li>1： TCC单租</li><li>2： TCC多租</li></ul>
     */
    public void setCatalogTenantType(Long CatalogTenantType) {
        this.CatalogTenantType = CatalogTenantType;
    }

    /**
     * Get <p>是否支持多租</p> 
     * @return SupportTccMultiTenant <p>是否支持多租</p>
     */
    public Boolean getSupportTccMultiTenant() {
        return this.SupportTccMultiTenant;
    }

    /**
     * Set <p>是否支持多租</p>
     * @param SupportTccMultiTenant <p>是否支持多租</p>
     */
    public void setSupportTccMultiTenant(Boolean SupportTccMultiTenant) {
        this.SupportTccMultiTenant = SupportTccMultiTenant;
    }

    public DatasourceConnectionInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DatasourceConnectionInfo(DatasourceConnectionInfo source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.DatasourceConnectionId != null) {
            this.DatasourceConnectionId = new String(source.DatasourceConnectionId);
        }
        if (source.DatasourceConnectionName != null) {
            this.DatasourceConnectionName = new String(source.DatasourceConnectionName);
        }
        if (source.DatasourceConnectionDesc != null) {
            this.DatasourceConnectionDesc = new String(source.DatasourceConnectionDesc);
        }
        if (source.DatasourceConnectionType != null) {
            this.DatasourceConnectionType = new String(source.DatasourceConnectionType);
        }
        if (source.DatasourceConnectionConfig != null) {
            this.DatasourceConnectionConfig = new DatasourceConnectionConfig(source.DatasourceConnectionConfig);
        }
        if (source.State != null) {
            this.State = new Long(source.State);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.AppId != null) {
            this.AppId = new String(source.AppId);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.DataEngines != null) {
            this.DataEngines = new DataEngineInfo[source.DataEngines.length];
            for (int i = 0; i < source.DataEngines.length; i++) {
                this.DataEngines[i] = new DataEngineInfo(source.DataEngines[i]);
            }
        }
        if (source.UserAlias != null) {
            this.UserAlias = new String(source.UserAlias);
        }
        if (source.NetworkConnectionSet != null) {
            this.NetworkConnectionSet = new NetworkConnection[source.NetworkConnectionSet.length];
            for (int i = 0; i < source.NetworkConnectionSet.length; i++) {
                this.NetworkConnectionSet[i] = new NetworkConnection(source.NetworkConnectionSet[i]);
            }
        }
        if (source.ConnectivityState != null) {
            this.ConnectivityState = new Long(source.ConnectivityState);
        }
        if (source.ConnectivityTips != null) {
            this.ConnectivityTips = new String(source.ConnectivityTips);
        }
        if (source.CustomConfig != null) {
            this.CustomConfig = new CustomConfig[source.CustomConfig.length];
            for (int i = 0; i < source.CustomConfig.length; i++) {
                this.CustomConfig[i] = new CustomConfig(source.CustomConfig[i]);
            }
        }
        if (source.AllowRollback != null) {
            this.AllowRollback = new Boolean(source.AllowRollback);
        }
        if (source.CatalogTenantType != null) {
            this.CatalogTenantType = new Long(source.CatalogTenantType);
        }
        if (source.SupportTccMultiTenant != null) {
            this.SupportTccMultiTenant = new Boolean(source.SupportTccMultiTenant);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "DatasourceConnectionId", this.DatasourceConnectionId);
        this.setParamSimple(map, prefix + "DatasourceConnectionName", this.DatasourceConnectionName);
        this.setParamSimple(map, prefix + "DatasourceConnectionDesc", this.DatasourceConnectionDesc);
        this.setParamSimple(map, prefix + "DatasourceConnectionType", this.DatasourceConnectionType);
        this.setParamObj(map, prefix + "DatasourceConnectionConfig.", this.DatasourceConnectionConfig);
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "DataEngines.", this.DataEngines);
        this.setParamSimple(map, prefix + "UserAlias", this.UserAlias);
        this.setParamArrayObj(map, prefix + "NetworkConnectionSet.", this.NetworkConnectionSet);
        this.setParamSimple(map, prefix + "ConnectivityState", this.ConnectivityState);
        this.setParamSimple(map, prefix + "ConnectivityTips", this.ConnectivityTips);
        this.setParamArrayObj(map, prefix + "CustomConfig.", this.CustomConfig);
        this.setParamSimple(map, prefix + "AllowRollback", this.AllowRollback);
        this.setParamSimple(map, prefix + "CatalogTenantType", this.CatalogTenantType);
        this.setParamSimple(map, prefix + "SupportTccMultiTenant", this.SupportTccMultiTenant);

    }
}

