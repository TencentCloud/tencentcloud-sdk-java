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

public class CreateAnalysisSpaceRsp extends AbstractModel {

    /**
    * 新建分析空间唯一标识。请保存该值，用于后续 GetAnalysisSpace、UpdateAnalysisSpace、DeleteAnalysisSpace 及资源绑定相关接口。
    */
    @SerializedName("AnalysisSpaceId")
    @Expose
    private String AnalysisSpaceId;

    /**
    * <p>数据资产准备状态：同步执行时为 READY，后台准备时为 PREPARING</p>
    */
    @SerializedName("PrepareStatus")
    @Expose
    private String PrepareStatus;

    /**
     * Get 新建分析空间唯一标识。请保存该值，用于后续 GetAnalysisSpace、UpdateAnalysisSpace、DeleteAnalysisSpace 及资源绑定相关接口。 
     * @return AnalysisSpaceId 新建分析空间唯一标识。请保存该值，用于后续 GetAnalysisSpace、UpdateAnalysisSpace、DeleteAnalysisSpace 及资源绑定相关接口。
     */
    public String getAnalysisSpaceId() {
        return this.AnalysisSpaceId;
    }

    /**
     * Set 新建分析空间唯一标识。请保存该值，用于后续 GetAnalysisSpace、UpdateAnalysisSpace、DeleteAnalysisSpace 及资源绑定相关接口。
     * @param AnalysisSpaceId 新建分析空间唯一标识。请保存该值，用于后续 GetAnalysisSpace、UpdateAnalysisSpace、DeleteAnalysisSpace 及资源绑定相关接口。
     */
    public void setAnalysisSpaceId(String AnalysisSpaceId) {
        this.AnalysisSpaceId = AnalysisSpaceId;
    }

    /**
     * Get <p>数据资产准备状态：同步执行时为 READY，后台准备时为 PREPARING</p> 
     * @return PrepareStatus <p>数据资产准备状态：同步执行时为 READY，后台准备时为 PREPARING</p>
     */
    public String getPrepareStatus() {
        return this.PrepareStatus;
    }

    /**
     * Set <p>数据资产准备状态：同步执行时为 READY，后台准备时为 PREPARING</p>
     * @param PrepareStatus <p>数据资产准备状态：同步执行时为 READY，后台准备时为 PREPARING</p>
     */
    public void setPrepareStatus(String PrepareStatus) {
        this.PrepareStatus = PrepareStatus;
    }

    public CreateAnalysisSpaceRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAnalysisSpaceRsp(CreateAnalysisSpaceRsp source) {
        if (source.AnalysisSpaceId != null) {
            this.AnalysisSpaceId = new String(source.AnalysisSpaceId);
        }
        if (source.PrepareStatus != null) {
            this.PrepareStatus = new String(source.PrepareStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AnalysisSpaceId", this.AnalysisSpaceId);
        this.setParamSimple(map, prefix + "PrepareStatus", this.PrepareStatus);

    }
}

