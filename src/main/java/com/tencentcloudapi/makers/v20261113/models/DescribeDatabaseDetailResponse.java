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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeDatabaseDetailResponse extends AbstractModel {

    /**
    * <p>平台托管 PostgreSQL 的库 ID。</p><p>平台托管 PostgreSQL 的库 ID，makers- 加 8 位小写字母或数字</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>数据库名称。</p><p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>数据库展示名称。</p><p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>生效套餐，配额按此套餐计算。</p><p>按站点推导的套餐。plan-free、plan-makers-pro、plan-makers-business。库数上限按这个套餐算</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Plan")
    @Expose
    private String Plan;

    /**
    * <p>数据库所在地域，不是公共请求接入地域。</p><p>库所在地域。ap-guangzhou、ap-singapore。这是库地域，不是公共参数 Region</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * <p>数据库归属工作空间。</p><p>库归属站点</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>库状态：CREATING、READY、MIGRATING、DELETING、DELETED 或 FAILED。</p><p>库状态。CREATING、READY、MIGRATING、DELETING、DELETED、FAILED</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>建库失败码，例如 ProvisionFailed；成功时为 null。</p><p>失败码。成功时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailureCode")
    @Expose
    private String FailureCode;

    /**
    * <p>是否因存储超限被设为只读；读取失败时为 false。</p><p>存储达到配额、库已被设为只读时为 true。查询失败按 false</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageOverLimit")
    @Expose
    private Boolean StorageOverLimit;

    /**
    * <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataApiHost")
    @Expose
    private String DataApiHost;

    /**
    * <p>Data API 地址；不可用时不返回。</p><p>Data API 地址，https://{DataApiHost}/rest/v1。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataApiUrl")
    @Expose
    private String DataApiUrl;

    /**
    * <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>Data API 可公开密钥，pk_ 开头。台账里没有时不返回。sk_ 只在 RevealDatabaseCredential 下发</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishableKey")
    @Expose
    private String PublishableKey;

    /**
    * <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
    * <p>最后修改时间。</p><p>最后修改时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModifiedOn")
    @Expose
    private String ModifiedOn;

    /**
    * <p>数据库实际磁盘用量（字节）；仅 READY 且读到用量时返回，缺省不等于 0。</p>
    */
    @SerializedName("StorageUsedBytes")
    @Expose
    private Long StorageUsedBytes;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>平台托管 PostgreSQL 的库 ID。</p><p>平台托管 PostgreSQL 的库 ID，makers- 加 8 位小写字母或数字</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p><p>平台托管 PostgreSQL 的库 ID，makers- 加 8 位小写字母或数字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID。</p><p>平台托管 PostgreSQL 的库 ID，makers- 加 8 位小写字母或数字</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p><p>平台托管 PostgreSQL 的库 ID，makers- 加 8 位小写字母或数字</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>数据库名称。</p><p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>数据库名称。</p><p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>数据库名称。</p><p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>数据库名称。</p><p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>数据库展示名称。</p><p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DisplayName <p>数据库展示名称。</p><p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>数据库展示名称。</p><p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DisplayName <p>数据库展示名称。</p><p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>生效套餐，配额按此套餐计算。</p><p>按站点推导的套餐。plan-free、plan-makers-pro、plan-makers-business。库数上限按这个套餐算</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Plan <p>生效套餐，配额按此套餐计算。</p><p>按站点推导的套餐。plan-free、plan-makers-pro、plan-makers-business。库数上限按这个套餐算</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPlan() {
        return this.Plan;
    }

    /**
     * Set <p>生效套餐，配额按此套餐计算。</p><p>按站点推导的套餐。plan-free、plan-makers-pro、plan-makers-business。库数上限按这个套餐算</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Plan <p>生效套餐，配额按此套餐计算。</p><p>按站点推导的套餐。plan-free、plan-makers-pro、plan-makers-business。库数上限按这个套餐算</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPlan(String Plan) {
        this.Plan = Plan;
    }

    /**
     * Get <p>数据库所在地域，不是公共请求接入地域。</p><p>库所在地域。ap-guangzhou、ap-singapore。这是库地域，不是公共参数 Region</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Region <p>数据库所在地域，不是公共请求接入地域。</p><p>库所在地域。ap-guangzhou、ap-singapore。这是库地域，不是公共参数 Region</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set <p>数据库所在地域，不是公共请求接入地域。</p><p>库所在地域。ap-guangzhou、ap-singapore。这是库地域，不是公共参数 Region</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Region <p>数据库所在地域，不是公共请求接入地域。</p><p>库所在地域。ap-guangzhou、ap-singapore。这是库地域，不是公共参数 Region</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get <p>数据库归属工作空间。</p><p>库归属站点</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ZoneId <p>数据库归属工作空间。</p><p>库归属站点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>数据库归属工作空间。</p><p>库归属站点</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ZoneId <p>数据库归属工作空间。</p><p>库归属站点</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>库状态：CREATING、READY、MIGRATING、DELETING、DELETED 或 FAILED。</p><p>库状态。CREATING、READY、MIGRATING、DELETING、DELETED、FAILED</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>库状态：CREATING、READY、MIGRATING、DELETING、DELETED 或 FAILED。</p><p>库状态。CREATING、READY、MIGRATING、DELETING、DELETED、FAILED</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>库状态：CREATING、READY、MIGRATING、DELETING、DELETED 或 FAILED。</p><p>库状态。CREATING、READY、MIGRATING、DELETING、DELETED、FAILED</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>库状态：CREATING、READY、MIGRATING、DELETING、DELETED 或 FAILED。</p><p>库状态。CREATING、READY、MIGRATING、DELETING、DELETED、FAILED</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>建库失败码，例如 ProvisionFailed；成功时为 null。</p><p>失败码。成功时为空</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailureCode <p>建库失败码，例如 ProvisionFailed；成功时为 null。</p><p>失败码。成功时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailureCode() {
        return this.FailureCode;
    }

    /**
     * Set <p>建库失败码，例如 ProvisionFailed；成功时为 null。</p><p>失败码。成功时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailureCode <p>建库失败码，例如 ProvisionFailed；成功时为 null。</p><p>失败码。成功时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailureCode(String FailureCode) {
        this.FailureCode = FailureCode;
    }

    /**
     * Get <p>是否因存储超限被设为只读；读取失败时为 false。</p><p>存储达到配额、库已被设为只读时为 true。查询失败按 false</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageOverLimit <p>是否因存储超限被设为只读；读取失败时为 false。</p><p>存储达到配额、库已被设为只读时为 true。查询失败按 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getStorageOverLimit() {
        return this.StorageOverLimit;
    }

    /**
     * Set <p>是否因存储超限被设为只读；读取失败时为 false。</p><p>存储达到配额、库已被设为只读时为 true。查询失败按 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageOverLimit <p>是否因存储超限被设为只读；读取失败时为 false。</p><p>存储达到配额、库已被设为只读时为 true。查询失败按 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageOverLimit(Boolean StorageOverLimit) {
        this.StorageOverLimit = StorageOverLimit;
    }

    /**
     * Get <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataApiHost <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataApiHost() {
        return this.DataApiHost;
    }

    /**
     * Set <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataApiHost <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataApiHost(String DataApiHost) {
        this.DataApiHost = DataApiHost;
    }

    /**
     * Get <p>Data API 地址；不可用时不返回。</p><p>Data API 地址，https://{DataApiHost}/rest/v1。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataApiUrl <p>Data API 地址；不可用时不返回。</p><p>Data API 地址，https://{DataApiHost}/rest/v1。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataApiUrl() {
        return this.DataApiUrl;
    }

    /**
     * Set <p>Data API 地址；不可用时不返回。</p><p>Data API 地址，https://{DataApiHost}/rest/v1。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataApiUrl <p>Data API 地址；不可用时不返回。</p><p>Data API 地址，https://{DataApiHost}/rest/v1。未知地域时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataApiUrl(String DataApiUrl) {
        this.DataApiUrl = DataApiUrl;
    }

    /**
     * Get <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>Data API 可公开密钥，pk_ 开头。台账里没有时不返回。sk_ 只在 RevealDatabaseCredential 下发</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishableKey <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>Data API 可公开密钥，pk_ 开头。台账里没有时不返回。sk_ 只在 RevealDatabaseCredential 下发</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishableKey() {
        return this.PublishableKey;
    }

    /**
     * Set <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>Data API 可公开密钥，pk_ 开头。台账里没有时不返回。sk_ 只在 RevealDatabaseCredential 下发</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishableKey <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>Data API 可公开密钥，pk_ 开头。台账里没有时不返回。sk_ 只在 RevealDatabaseCredential 下发</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishableKey(String PublishableKey) {
        this.PublishableKey = PublishableKey;
    }

    /**
     * Get <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedOn <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedOn() {
        return this.CreatedOn;
    }

    /**
     * Set <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedOn <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedOn(String CreatedOn) {
        this.CreatedOn = CreatedOn;
    }

    /**
     * Get <p>最后修改时间。</p><p>最后修改时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModifiedOn <p>最后修改时间。</p><p>最后修改时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getModifiedOn() {
        return this.ModifiedOn;
    }

    /**
     * Set <p>最后修改时间。</p><p>最后修改时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModifiedOn <p>最后修改时间。</p><p>最后修改时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModifiedOn(String ModifiedOn) {
        this.ModifiedOn = ModifiedOn;
    }

    /**
     * Get <p>数据库实际磁盘用量（字节）；仅 READY 且读到用量时返回，缺省不等于 0。</p> 
     * @return StorageUsedBytes <p>数据库实际磁盘用量（字节）；仅 READY 且读到用量时返回，缺省不等于 0。</p>
     */
    public Long getStorageUsedBytes() {
        return this.StorageUsedBytes;
    }

    /**
     * Set <p>数据库实际磁盘用量（字节）；仅 READY 且读到用量时返回，缺省不等于 0。</p>
     * @param StorageUsedBytes <p>数据库实际磁盘用量（字节）；仅 READY 且读到用量时返回，缺省不等于 0。</p>
     */
    public void setStorageUsedBytes(Long StorageUsedBytes) {
        this.StorageUsedBytes = StorageUsedBytes;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeDatabaseDetailResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeDatabaseDetailResponse(DescribeDatabaseDetailResponse source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Plan != null) {
            this.Plan = new String(source.Plan);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.FailureCode != null) {
            this.FailureCode = new String(source.FailureCode);
        }
        if (source.StorageOverLimit != null) {
            this.StorageOverLimit = new Boolean(source.StorageOverLimit);
        }
        if (source.DataApiHost != null) {
            this.DataApiHost = new String(source.DataApiHost);
        }
        if (source.DataApiUrl != null) {
            this.DataApiUrl = new String(source.DataApiUrl);
        }
        if (source.PublishableKey != null) {
            this.PublishableKey = new String(source.PublishableKey);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
        if (source.ModifiedOn != null) {
            this.ModifiedOn = new String(source.ModifiedOn);
        }
        if (source.StorageUsedBytes != null) {
            this.StorageUsedBytes = new Long(source.StorageUsedBytes);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Plan", this.Plan);
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "FailureCode", this.FailureCode);
        this.setParamSimple(map, prefix + "StorageOverLimit", this.StorageOverLimit);
        this.setParamSimple(map, prefix + "DataApiHost", this.DataApiHost);
        this.setParamSimple(map, prefix + "DataApiUrl", this.DataApiUrl);
        this.setParamSimple(map, prefix + "PublishableKey", this.PublishableKey);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);
        this.setParamSimple(map, prefix + "ModifiedOn", this.ModifiedOn);
        this.setParamSimple(map, prefix + "StorageUsedBytes", this.StorageUsedBytes);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

