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

public class DeleteEventSubscriptionsRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>要删除的订阅 ID 列表，每项为数字字符串，最多 100 个</p>
    */
    @SerializedName("SubscriptionIds")
    @Expose
    private String [] SubscriptionIds;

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
     * Get <p>要删除的订阅 ID 列表，每项为数字字符串，最多 100 个</p> 
     * @return SubscriptionIds <p>要删除的订阅 ID 列表，每项为数字字符串，最多 100 个</p>
     */
    public String [] getSubscriptionIds() {
        return this.SubscriptionIds;
    }

    /**
     * Set <p>要删除的订阅 ID 列表，每项为数字字符串，最多 100 个</p>
     * @param SubscriptionIds <p>要删除的订阅 ID 列表，每项为数字字符串，最多 100 个</p>
     */
    public void setSubscriptionIds(String [] SubscriptionIds) {
        this.SubscriptionIds = SubscriptionIds;
    }

    public DeleteEventSubscriptionsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteEventSubscriptionsRequest(DeleteEventSubscriptionsRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.SubscriptionIds != null) {
            this.SubscriptionIds = new String[source.SubscriptionIds.length];
            for (int i = 0; i < source.SubscriptionIds.length; i++) {
                this.SubscriptionIds[i] = new String(source.SubscriptionIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamArraySimple(map, prefix + "SubscriptionIds.", this.SubscriptionIds);

    }
}

