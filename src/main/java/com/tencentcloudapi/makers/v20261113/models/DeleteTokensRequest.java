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

public class DeleteTokensRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>要删除的 Token ID 列表</p>
    */
    @SerializedName("TokenIds")
    @Expose
    private String [] TokenIds;

    /**
    * <p>租户 ID。传了就作废该租户下的全部子 Token</p>
    */
    @SerializedName("TenantId")
    @Expose
    private String TenantId;

    /**
     * Get <p>Makers 站点 ID</p> 
     * @return ZoneId <p>Makers 站点 ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers 站点 ID</p>
     * @param ZoneId <p>Makers 站点 ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>要删除的 Token ID 列表</p> 
     * @return TokenIds <p>要删除的 Token ID 列表</p>
     */
    public String [] getTokenIds() {
        return this.TokenIds;
    }

    /**
     * Set <p>要删除的 Token ID 列表</p>
     * @param TokenIds <p>要删除的 Token ID 列表</p>
     */
    public void setTokenIds(String [] TokenIds) {
        this.TokenIds = TokenIds;
    }

    /**
     * Get <p>租户 ID。传了就作废该租户下的全部子 Token</p> 
     * @return TenantId <p>租户 ID。传了就作废该租户下的全部子 Token</p>
     */
    public String getTenantId() {
        return this.TenantId;
    }

    /**
     * Set <p>租户 ID。传了就作废该租户下的全部子 Token</p>
     * @param TenantId <p>租户 ID。传了就作废该租户下的全部子 Token</p>
     */
    public void setTenantId(String TenantId) {
        this.TenantId = TenantId;
    }

    public DeleteTokensRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteTokensRequest(DeleteTokensRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.TokenIds != null) {
            this.TokenIds = new String[source.TokenIds.length];
            for (int i = 0; i < source.TokenIds.length; i++) {
                this.TokenIds[i] = new String(source.TokenIds[i]);
            }
        }
        if (source.TenantId != null) {
            this.TenantId = new String(source.TenantId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArraySimple(map, prefix + "TokenIds.", this.TokenIds);
        this.setParamSimple(map, prefix + "TenantId", this.TenantId);

    }
}

