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

public class UpdatePolicyAttaching extends AbstractModel {

    /**
    * 目标策略 ID；非空=关联/更换，空字符串=解绑；来源：ListDataMaskPolicies 返回的 Items[].PolicyId；一个脱敏标签同一时刻只能关联 1 个脱敏策略
    */
    @SerializedName("PolicyId")
    @Expose
    private String PolicyId;

    /**
    * 关联调用方的工作空间 ID；关联/更换场景必填且禁止传 all；解绑场景可选
    */
    @SerializedName("WorkspaceId")
    @Expose
    private String WorkspaceId;

    /**
     * Get 目标策略 ID；非空=关联/更换，空字符串=解绑；来源：ListDataMaskPolicies 返回的 Items[].PolicyId；一个脱敏标签同一时刻只能关联 1 个脱敏策略 
     * @return PolicyId 目标策略 ID；非空=关联/更换，空字符串=解绑；来源：ListDataMaskPolicies 返回的 Items[].PolicyId；一个脱敏标签同一时刻只能关联 1 个脱敏策略
     */
    public String getPolicyId() {
        return this.PolicyId;
    }

    /**
     * Set 目标策略 ID；非空=关联/更换，空字符串=解绑；来源：ListDataMaskPolicies 返回的 Items[].PolicyId；一个脱敏标签同一时刻只能关联 1 个脱敏策略
     * @param PolicyId 目标策略 ID；非空=关联/更换，空字符串=解绑；来源：ListDataMaskPolicies 返回的 Items[].PolicyId；一个脱敏标签同一时刻只能关联 1 个脱敏策略
     */
    public void setPolicyId(String PolicyId) {
        this.PolicyId = PolicyId;
    }

    /**
     * Get 关联调用方的工作空间 ID；关联/更换场景必填且禁止传 all；解绑场景可选 
     * @return WorkspaceId 关联调用方的工作空间 ID；关联/更换场景必填且禁止传 all；解绑场景可选
     */
    public String getWorkspaceId() {
        return this.WorkspaceId;
    }

    /**
     * Set 关联调用方的工作空间 ID；关联/更换场景必填且禁止传 all；解绑场景可选
     * @param WorkspaceId 关联调用方的工作空间 ID；关联/更换场景必填且禁止传 all；解绑场景可选
     */
    public void setWorkspaceId(String WorkspaceId) {
        this.WorkspaceId = WorkspaceId;
    }

    public UpdatePolicyAttaching() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdatePolicyAttaching(UpdatePolicyAttaching source) {
        if (source.PolicyId != null) {
            this.PolicyId = new String(source.PolicyId);
        }
        if (source.WorkspaceId != null) {
            this.WorkspaceId = new String(source.WorkspaceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PolicyId", this.PolicyId);
        this.setParamSimple(map, prefix + "WorkspaceId", this.WorkspaceId);

    }
}

