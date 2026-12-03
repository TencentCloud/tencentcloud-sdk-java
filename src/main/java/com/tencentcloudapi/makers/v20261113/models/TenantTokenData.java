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

public class TenantTokenData extends AbstractModel {

    /**
    * <p>Token ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TokenId")
    @Expose
    private String TokenId;

    /**
    * <p>Token 明文。沙箱里的 CLI 用它调 Token 网关</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Token")
    @Expose
    private String Token;

    /**
    * <p>Token 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Token 类型，恒为 tenant</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>最近活跃时间，Unix 秒。从未使用时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Active")
    @Expose
    private Long Active;

    /**
    * <p>过期时间，Unix 秒</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Expired")
    @Expose
    private Long Expired;

    /**
    * <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
     * Get <p>Token ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TokenId <p>Token ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTokenId() {
        return this.TokenId;
    }

    /**
     * Set <p>Token ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TokenId <p>Token ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTokenId(String TokenId) {
        this.TokenId = TokenId;
    }

    /**
     * Get <p>Token 明文。沙箱里的 CLI 用它调 Token 网关</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Token <p>Token 明文。沙箱里的 CLI 用它调 Token 网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getToken() {
        return this.Token;
    }

    /**
     * Set <p>Token 明文。沙箱里的 CLI 用它调 Token 网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Token <p>Token 明文。沙箱里的 CLI 用它调 Token 网关</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setToken(String Token) {
        this.Token = Token;
    }

    /**
     * Get <p>Token 名称</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Name <p>Token 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Token 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Name <p>Token 名称</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Token 类型，恒为 tenant</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Type <p>Token 类型，恒为 tenant</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Token 类型，恒为 tenant</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Type <p>Token 类型，恒为 tenant</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>最近活跃时间，Unix 秒。从未使用时为空</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Active <p>最近活跃时间，Unix 秒。从未使用时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getActive() {
        return this.Active;
    }

    /**
     * Set <p>最近活跃时间，Unix 秒。从未使用时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Active <p>最近活跃时间，Unix 秒。从未使用时为空</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setActive(Long Active) {
        this.Active = Active;
    }

    /**
     * Get <p>过期时间，Unix 秒</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Expired <p>过期时间，Unix 秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getExpired() {
        return this.Expired;
    }

    /**
     * Set <p>过期时间，Unix 秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Expired <p>过期时间，Unix 秒</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setExpired(Long Expired) {
        this.Expired = Expired;
    }

    /**
     * Get <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CreatedOn <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCreatedOn() {
        return this.CreatedOn;
    }

    /**
     * Set <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CreatedOn <p>创建时间</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCreatedOn(String CreatedOn) {
        this.CreatedOn = CreatedOn;
    }

    public TenantTokenData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TenantTokenData(TenantTokenData source) {
        if (source.TokenId != null) {
            this.TokenId = new String(source.TokenId);
        }
        if (source.Token != null) {
            this.Token = new String(source.Token);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Active != null) {
            this.Active = new Long(source.Active);
        }
        if (source.Expired != null) {
            this.Expired = new Long(source.Expired);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TokenId", this.TokenId);
        this.setParamSimple(map, prefix + "Token", this.Token);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Active", this.Active);
        this.setParamSimple(map, prefix + "Expired", this.Expired);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);

    }
}

