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

public class ProjectDatabase extends AbstractModel {

    /**
    * <p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BindingId")
    @Expose
    private String BindingId;

    /**
    * <p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>库状态</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>存储是否已超限被设为只读</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StorageOverLimit")
    @Expose
    private Boolean StorageOverLimit;

    /**
    * <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>Data API 地址。没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataApiUrl")
    @Expose
    private String DataApiUrl;

    /**
     * Get <p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BindingId <p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBindingId() {
        return this.BindingId;
    }

    /**
     * Set <p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BindingId <p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBindingId(String BindingId) {
        this.BindingId = BindingId;
    }

    /**
     * Get <p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseId <p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseId <p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>数据库名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DisplayName <p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DisplayName <p>展示名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>库状态</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Status <p>库状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>库状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Status <p>库状态</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>存储是否已超限被设为只读</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StorageOverLimit <p>存储是否已超限被设为只读</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getStorageOverLimit() {
        return this.StorageOverLimit;
    }

    /**
     * Set <p>存储是否已超限被设为只读</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StorageOverLimit <p>存储是否已超限被设为只读</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStorageOverLimit(Boolean StorageOverLimit) {
        this.StorageOverLimit = StorageOverLimit;
    }

    /**
     * Get <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Alias <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Alias <p>环境变量前缀</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>Data API 地址。没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataApiUrl <p>Data API 地址。没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataApiUrl() {
        return this.DataApiUrl;
    }

    /**
     * Set <p>Data API 地址。没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataApiUrl <p>Data API 地址。没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataApiUrl(String DataApiUrl) {
        this.DataApiUrl = DataApiUrl;
    }

    public ProjectDatabase() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ProjectDatabase(ProjectDatabase source) {
        if (source.BindingId != null) {
            this.BindingId = new String(source.BindingId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.StorageOverLimit != null) {
            this.StorageOverLimit = new Boolean(source.StorageOverLimit);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.DataApiUrl != null) {
            this.DataApiUrl = new String(source.DataApiUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindingId", this.BindingId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "StorageOverLimit", this.StorageOverLimit);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "DataApiUrl", this.DataApiUrl);

    }
}

