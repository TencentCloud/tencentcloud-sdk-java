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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SessionConfigSkill extends AbstractModel {

    /**
    * 资源来源：builtin（平台内置/市场）| custom（本企业自建）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * 资源标识（必填）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * 期望版本（可选，空=最新可用）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * 授权方企业 ID（仅 authorized 使用，本期保留字段）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AuthEnterpriseId")
    @Expose
    private String AuthEnterpriseId;

    /**
     * Get 资源来源：builtin（平台内置/市场）| custom（本企业自建）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type 资源来源：builtin（平台内置/市场）| custom（本企业自建）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set 资源来源：builtin（平台内置/市场）| custom（本企业自建）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type 资源来源：builtin（平台内置/市场）| custom（本企业自建）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get 资源标识（必填）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Id 资源标识（必填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set 资源标识（必填）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Id 资源标识（必填）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get 期望版本（可选，空=最新可用）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Version 期望版本（可选，空=最新可用）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set 期望版本（可选，空=最新可用）
注意：此字段可能返回 null，表示取不到有效值。
     * @param Version 期望版本（可选，空=最新可用）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get 授权方企业 ID（仅 authorized 使用，本期保留字段）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AuthEnterpriseId 授权方企业 ID（仅 authorized 使用，本期保留字段）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getAuthEnterpriseId() {
        return this.AuthEnterpriseId;
    }

    /**
     * Set 授权方企业 ID（仅 authorized 使用，本期保留字段）
注意：此字段可能返回 null，表示取不到有效值。
     * @param AuthEnterpriseId 授权方企业 ID（仅 authorized 使用，本期保留字段）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAuthEnterpriseId(String AuthEnterpriseId) {
        this.AuthEnterpriseId = AuthEnterpriseId;
    }

    public SessionConfigSkill() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionConfigSkill(SessionConfigSkill source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.AuthEnterpriseId != null) {
            this.AuthEnterpriseId = new String(source.AuthEnterpriseId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "AuthEnterpriseId", this.AuthEnterpriseId);

    }
}

