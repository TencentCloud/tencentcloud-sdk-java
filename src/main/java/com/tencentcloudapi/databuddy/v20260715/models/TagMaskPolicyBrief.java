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

public class TagMaskPolicyBrief extends AbstractModel {

    /**
    * 脱敏策略 ID（前端用于跳转脱敏策略详情页）
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * 脱敏策略名称
    */
    @SerializedName("PolicyName")
    @Expose
    private String PolicyName;

    /**
    * 关联建立时间（13位时间戳）
    */
    @SerializedName("BindTime")
    @Expose
    private String BindTime;

    /**
     * Get 脱敏策略 ID（前端用于跳转脱敏策略详情页） 
     * @return PolicyId 脱敏策略 ID（前端用于跳转脱敏策略详情页）
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set 脱敏策略 ID（前端用于跳转脱敏策略详情页）
     * @param PolicyId 脱敏策略 ID（前端用于跳转脱敏策略详情页）
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get 脱敏策略名称 
     * @return PolicyName 脱敏策略名称
     */
    public String getPolicyName() {
        return this.PolicyName;
    }

    /**
     * Set 脱敏策略名称
     * @param PolicyName 脱敏策略名称
     */
    public void setPolicyName(String PolicyName) {
        this.PolicyName = PolicyName;
    }

    /**
     * Get 关联建立时间（13位时间戳） 
     * @return BindTime 关联建立时间（13位时间戳）
     */
    public String getBindTime() {
        return this.BindTime;
    }

    /**
     * Set 关联建立时间（13位时间戳）
     * @param BindTime 关联建立时间（13位时间戳）
     */
    public void setBindTime(String BindTime) {
        this.BindTime = BindTime;
    }

    public TagMaskPolicyBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TagMaskPolicyBrief(TagMaskPolicyBrief source) {
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.PolicyName != null) {
            this.PolicyName = new String(source.PolicyName);
        }
        if (source.BindTime != null) {
            this.BindTime = new String(source.BindTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "PolicyName", this.PolicyName);
        this.setParamSimple(map, prefix + "BindTime", this.BindTime);

    }
}

