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

public class BindDatabaseResponse extends AbstractModel {

    /**
    * <p>绑定记录 ID，以 pgbind- 开头。</p><p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BindingId")
    @Expose
    private String BindingId;

    /**
    * <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>项目 ID。</p><p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>绑定的环境变量前缀。</p><p>别名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>创建时间。</p><p>创建时间，ISO 8601</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>绑定记录 ID，以 pgbind- 开头。</p><p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BindingId <p>绑定记录 ID，以 pgbind- 开头。</p><p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getBindingId() {
        return this.BindingId;
    }

    /**
     * Set <p>绑定记录 ID，以 pgbind- 开头。</p><p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BindingId <p>绑定记录 ID，以 pgbind- 开头。</p><p>绑定记录 ID，pgbind- 开头</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBindingId(String BindingId) {
        this.BindingId = BindingId;
    }

    /**
     * Get <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>项目 ID。</p><p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProjectId <p>项目 ID。</p><p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID。</p><p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProjectId <p>项目 ID。</p><p>项目 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>绑定的环境变量前缀。</p><p>别名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Alias <p>绑定的环境变量前缀。</p><p>别名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>绑定的环境变量前缀。</p><p>别名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Alias <p>绑定的环境变量前缀。</p><p>别名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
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

    public BindDatabaseResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindDatabaseResponse(BindDatabaseResponse source) {
        if (source.BindingId != null) {
            this.BindingId = new String(source.BindingId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BindingId", this.BindingId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

