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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CustomRiskRuleDetailItem extends AbstractModel {

    /**
    * <p>规则开启状态</p><p>枚举值：</p><ul><li>enable： 已开启</li><li>disable： 已关闭</li></ul>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>租户ID</p>
    */
    @SerializedName("AppID")
    @Expose
    private Long AppID;

    /**
     * Get <p>规则开启状态</p><p>枚举值：</p><ul><li>enable： 已开启</li><li>disable： 已关闭</li></ul> 
     * @return Status <p>规则开启状态</p><p>枚举值：</p><ul><li>enable： 已开启</li><li>disable： 已关闭</li></ul>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>规则开启状态</p><p>枚举值：</p><ul><li>enable： 已开启</li><li>disable： 已关闭</li></ul>
     * @param Status <p>规则开启状态</p><p>枚举值：</p><ul><li>enable： 已开启</li><li>disable： 已关闭</li></ul>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>租户ID</p> 
     * @return AppID <p>租户ID</p>
     */
    public Long getAppID() {
        return this.AppID;
    }

    /**
     * Set <p>租户ID</p>
     * @param AppID <p>租户ID</p>
     */
    public void setAppID(Long AppID) {
        this.AppID = AppID;
    }

    public CustomRiskRuleDetailItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CustomRiskRuleDetailItem(CustomRiskRuleDetailItem source) {
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.AppID != null) {
            this.AppID = new Long(source.AppID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "AppID", this.AppID);

    }
}

