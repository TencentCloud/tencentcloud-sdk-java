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

public class DeleteAnalysisSpaceRsp extends AbstractModel {

    /**
    * 已删除的分析空间唯一标识，与请求中的 AnalysisSpaceId 一致。
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * 是否删除成功
    */
    @SerializedName("Status")
    @Expose
    private Boolean Status;

    /**
     * Get 已删除的分析空间唯一标识，与请求中的 AnalysisSpaceId 一致。 
     * @return AnalysisSpaceId 已删除的分析空间唯一标识，与请求中的 AnalysisSpaceId 一致。
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set 已删除的分析空间唯一标识，与请求中的 AnalysisSpaceId 一致。
     * @param AnalysisSpaceId 已删除的分析空间唯一标识，与请求中的 AnalysisSpaceId 一致。
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get 是否删除成功 
     * @return Status 是否删除成功
     */
    public Boolean getStatus() {
        return this.Status;
    }

    /**
     * Set 是否删除成功
     * @param Status 是否删除成功
     */
    public void setStatus(Boolean Status) {
        this.Status = Status;
    }

    public DeleteAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteAnalysisSpaceRsp(DeleteAnalysisSpaceRsp source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.Status != null) {
            this.Status = new Boolean(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

