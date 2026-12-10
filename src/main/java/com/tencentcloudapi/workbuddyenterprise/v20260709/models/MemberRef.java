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

public class MemberRef extends AbstractModel {

    /**
    * 用户 ID：云上为子账号 Uin，云下为 WB 用户 ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserId")
    @Expose
    private String UserId;

    /**
    * 用户 ID 类型：TENCENTCLOUD（云上子账号 Uin）/ UID（云下 WB 用户 ID）
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UserIdType")
    @Expose
    private String UserIdType;

    /**
    * 展示名。仅云下 REST 返回（创建操作时快照）；云上不返回，由前端按用户 ID 反查
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
     * Get 用户 ID：云上为子账号 Uin，云下为 WB 用户 ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserId 用户 ID：云上为子账号 Uin，云下为 WB 用户 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserId() {
        return this.UserId;
    }

    /**
     * Set 用户 ID：云上为子账号 Uin，云下为 WB 用户 ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserId 用户 ID：云上为子账号 Uin，云下为 WB 用户 ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserId(String UserId) {
        this.UserId = UserId;
    }

    /**
     * Get 用户 ID 类型：TENCENTCLOUD（云上子账号 Uin）/ UID（云下 WB 用户 ID）
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UserIdType 用户 ID 类型：TENCENTCLOUD（云上子账号 Uin）/ UID（云下 WB 用户 ID）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getUserIdType() {
        return this.UserIdType;
    }

    /**
     * Set 用户 ID 类型：TENCENTCLOUD（云上子账号 Uin）/ UID（云下 WB 用户 ID）
注意：此字段可能返回 null，表示取不到有效值。
     * @param UserIdType 用户 ID 类型：TENCENTCLOUD（云上子账号 Uin）/ UID（云下 WB 用户 ID）
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUserIdType(String UserIdType) {
        this.UserIdType = UserIdType;
    }

    /**
     * Get 展示名。仅云下 REST 返回（创建操作时快照）；云上不返回，由前端按用户 ID 反查
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DisplayName 展示名。仅云下 REST 返回（创建操作时快照）；云上不返回，由前端按用户 ID 反查
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set 展示名。仅云下 REST 返回（创建操作时快照）；云上不返回，由前端按用户 ID 反查
注意：此字段可能返回 null，表示取不到有效值。
     * @param DisplayName 展示名。仅云下 REST 返回（创建操作时快照）；云上不返回，由前端按用户 ID 反查
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    public MemberRef() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MemberRef(MemberRef source) {
        if (source.UserId != null) {
            this.UserId = new String(source.UserId);
        }
        if (source.UserIdType != null) {
            this.UserIdType = new String(source.UserIdType);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserId", this.UserId);
        this.setParamSimple(map, prefix + "UserIdType", this.UserIdType);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);

    }
}

