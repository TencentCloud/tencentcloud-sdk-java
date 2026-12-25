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
package com.tencentcloudapi.essbasic.v20210526.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ApproverPinUpdateResult extends AbstractModel {

    /**
    * <p>签署方的参与角色 ID，为 32 位字符串</p>
    */
    @SerializedName("RecipientId")
    @Expose
    private String RecipientId;

    /**
    * <p>是否成功</p>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>失败原因，仅在更新失败时返回</p>
    */
    @SerializedName("FailReason")
    @Expose
    private String FailReason;

    /**
     * Get <p>签署方的参与角色 ID，为 32 位字符串</p> 
     * @return RecipientId <p>签署方的参与角色 ID，为 32 位字符串</p>
     */
    public String getRecipientId() {
        return this.RecipientId;
    }

    /**
     * Set <p>签署方的参与角色 ID，为 32 位字符串</p>
     * @param RecipientId <p>签署方的参与角色 ID，为 32 位字符串</p>
     */
    public void setRecipientId(String RecipientId) {
        this.RecipientId = RecipientId;
    }

    /**
     * Get <p>是否成功</p> 
     * @return Success <p>是否成功</p>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>是否成功</p>
     * @param Success <p>是否成功</p>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>失败原因，仅在更新失败时返回</p> 
     * @return FailReason <p>失败原因，仅在更新失败时返回</p>
     */
    public String getFailReason() {
        return this.FailReason;
    }

    /**
     * Set <p>失败原因，仅在更新失败时返回</p>
     * @param FailReason <p>失败原因，仅在更新失败时返回</p>
     */
    public void setFailReason(String FailReason) {
        this.FailReason = FailReason;
    }

    public ApproverPinUpdateResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ApproverPinUpdateResult(ApproverPinUpdateResult source) {
        if (source.RecipientId != null) {
            this.RecipientId = new String(source.RecipientId);
        }
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.FailReason != null) {
            this.FailReason = new String(source.FailReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RecipientId", this.RecipientId);
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "FailReason", this.FailReason);

    }
}

