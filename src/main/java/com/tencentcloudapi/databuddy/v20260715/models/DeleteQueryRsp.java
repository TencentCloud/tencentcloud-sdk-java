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

public class DeleteQueryRsp extends AbstractModel {

    /**
    * SQL脚本ID
    */
    @SerializedName("QueryId")
    @Expose
    private String QueryId;

    /**
    * 操作状态：true(成功) 或 false(失败)
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get SQL脚本ID 
     * @return QueryId SQL脚本ID
     */
    public String getQueryId() {
        return this.QueryId;
    }

    /**
     * Set SQL脚本ID
     * @param QueryId SQL脚本ID
     */
    public void setQueryId(String QueryId) {
        this.QueryId = QueryId;
    }

    /**
     * Get 操作状态：true(成功) 或 false(失败) 
     * @return Status 操作状态：true(成功) 或 false(失败)
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set 操作状态：true(成功) 或 false(失败)
     * @param Status 操作状态：true(成功) 或 false(失败)
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteQueryRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteQueryRsp(DeleteQueryRsp source) {
        if (source.QueryId != null) {
            this.QueryId = new String(source.QueryId);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "QueryId", this.QueryId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

