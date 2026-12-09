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

public class RevealDatabaseCredentialResponse extends AbstractModel {

    /**
    * <p>平台托管 PostgreSQL 的库 ID。</p><p>库 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>固定为 authenticator。</p><p>固定 authenticator</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>pk_ 开头。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishableKey")
    @Expose
    private String PublishableKey;

    /**
    * <p>只在服务端使用，以 sk_ 开头；没有时不返回。</p><p>sk_ 开头。只能放服务端。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SecretKey")
    @Expose
    private String SecretKey;

    /**
    * <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataApiHost")
    @Expose
    private String DataApiHost;

    /**
    * <p>Data API 地址；不可用时不返回。</p><p>https://{DataApiHost}/rest/v1</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DataApiUrl")
    @Expose
    private String DataApiUrl;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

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
     * Get <p>固定为 authenticator。</p><p>固定 authenticator</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Scope <p>固定为 authenticator。</p><p>固定 authenticator</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>固定为 authenticator。</p><p>固定 authenticator</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Scope <p>固定为 authenticator。</p><p>固定 authenticator</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>pk_ 开头。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishableKey <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>pk_ 开头。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublishableKey() {
        return this.PublishableKey;
    }

    /**
     * Set <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>pk_ 开头。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishableKey <p>Data API 可公开密钥，以 pk_ 开头；没有时不返回。</p><p>pk_ 开头。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishableKey(String PublishableKey) {
        this.PublishableKey = PublishableKey;
    }

    /**
     * Get <p>只在服务端使用，以 sk_ 开头；没有时不返回。</p><p>sk_ 开头。只能放服务端。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SecretKey <p>只在服务端使用，以 sk_ 开头；没有时不返回。</p><p>sk_ 开头。只能放服务端。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSecretKey() {
        return this.SecretKey;
    }

    /**
     * Set <p>只在服务端使用，以 sk_ 开头；没有时不返回。</p><p>sk_ 开头。只能放服务端。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SecretKey <p>只在服务端使用，以 sk_ 开头；没有时不返回。</p><p>sk_ 开头。只能放服务端。台账里没有时不返回</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSecretKey(String SecretKey) {
        this.SecretKey = SecretKey;
    }

    /**
     * Get <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataApiHost <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataApiHost() {
        return this.DataApiHost;
    }

    /**
     * Set <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataApiHost <p>Data API 主机名；不可用时不返回。</p><p>Data API 主机名</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataApiHost(String DataApiHost) {
        this.DataApiHost = DataApiHost;
    }

    /**
     * Get <p>Data API 地址；不可用时不返回。</p><p>https://{DataApiHost}/rest/v1</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DataApiUrl <p>Data API 地址；不可用时不返回。</p><p>https://{DataApiHost}/rest/v1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDataApiUrl() {
        return this.DataApiUrl;
    }

    /**
     * Set <p>Data API 地址；不可用时不返回。</p><p>https://{DataApiHost}/rest/v1</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param DataApiUrl <p>Data API 地址；不可用时不返回。</p><p>https://{DataApiHost}/rest/v1</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDataApiUrl(String DataApiUrl) {
        this.DataApiUrl = DataApiUrl;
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

    public RevealDatabaseCredentialResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RevealDatabaseCredentialResponse(RevealDatabaseCredentialResponse source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.PublishableKey != null) {
            this.PublishableKey = new String(source.PublishableKey);
        }
        if (source.SecretKey != null) {
            this.SecretKey = new String(source.SecretKey);
        }
        if (source.DataApiHost != null) {
            this.DataApiHost = new String(source.DataApiHost);
        }
        if (source.DataApiUrl != null) {
            this.DataApiUrl = new String(source.DataApiUrl);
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
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "PublishableKey", this.PublishableKey);
        this.setParamSimple(map, prefix + "SecretKey", this.SecretKey);
        this.setParamSimple(map, prefix + "DataApiHost", this.DataApiHost);
        this.setParamSimple(map, prefix + "DataApiUrl", this.DataApiUrl);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

