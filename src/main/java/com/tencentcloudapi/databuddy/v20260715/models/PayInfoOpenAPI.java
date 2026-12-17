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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PayInfoOpenAPI extends AbstractModel {

    /**
    * 自动续费。枚举值：0-手动续费（默认）、1-自动续费、2-明确不续费；后付费无需续费，固定 0
    */
    @SerializedName("AutoRenew")
    @Expose
    private Long AutoRenew;

    /**
    * 购买/续费时长，包年包月必填，最少 1，最长 120
    */
    @SerializedName("TimeSpan")
    @Expose
    private Long TimeSpan;

    /**
    * 时长单位。枚举值：m（月，默认）、y（年）；实时集群包年包月仅接受 m 或 y
    */
    @SerializedName("TimeUnit")
    @Expose
    private String TimeUnit;

    /**
     * Get 自动续费。枚举值：0-手动续费（默认）、1-自动续费、2-明确不续费；后付费无需续费，固定 0 
     * @return AutoRenew 自动续费。枚举值：0-手动续费（默认）、1-自动续费、2-明确不续费；后付费无需续费，固定 0
     */
    public Long getAutoRenew() {
        return this.AutoRenew;
    }

    /**
     * Set 自动续费。枚举值：0-手动续费（默认）、1-自动续费、2-明确不续费；后付费无需续费，固定 0
     * @param AutoRenew 自动续费。枚举值：0-手动续费（默认）、1-自动续费、2-明确不续费；后付费无需续费，固定 0
     */
    public void setAutoRenew(Long AutoRenew) {
        this.AutoRenew = AutoRenew;
    }

    /**
     * Get 购买/续费时长，包年包月必填，最少 1，最长 120 
     * @return TimeSpan 购买/续费时长，包年包月必填，最少 1，最长 120
     */
    public Long getTimeSpan() {
        return this.TimeSpan;
    }

    /**
     * Set 购买/续费时长，包年包月必填，最少 1，最长 120
     * @param TimeSpan 购买/续费时长，包年包月必填，最少 1，最长 120
     */
    public void setTimeSpan(Long TimeSpan) {
        this.TimeSpan = TimeSpan;
    }

    /**
     * Get 时长单位。枚举值：m（月，默认）、y（年）；实时集群包年包月仅接受 m 或 y 
     * @return TimeUnit 时长单位。枚举值：m（月，默认）、y（年）；实时集群包年包月仅接受 m 或 y
     */
    public String getTimeUnit() {
        return this.TimeUnit;
    }

    /**
     * Set 时长单位。枚举值：m（月，默认）、y（年）；实时集群包年包月仅接受 m 或 y
     * @param TimeUnit 时长单位。枚举值：m（月，默认）、y（年）；实时集群包年包月仅接受 m 或 y
     */
    public void setTimeUnit(String TimeUnit) {
        this.TimeUnit = TimeUnit;
    }

    public PayInfoOpenAPI() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PayInfoOpenAPI(PayInfoOpenAPI source) {
        if (source.AutoRenew != null) {
            this.AutoRenew = new Long(source.AutoRenew);
        }
        if (source.TimeSpan != null) {
            this.TimeSpan = new Long(source.TimeSpan);
        }
        if (source.TimeUnit != null) {
            this.TimeUnit = new String(source.TimeUnit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AutoRenew", this.AutoRenew);
        this.setParamSimple(map, prefix + "TimeSpan", this.TimeSpan);
        this.setParamSimple(map, prefix + "TimeUnit", this.TimeUnit);

    }
}

