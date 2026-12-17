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

public class CreateComputeRsp extends AbstractModel {

    /**
    * [已废弃，请使用 ComputeResourceId] 创建成功返回的计算资源 ID；与 ComputeResourceId 双写同值
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * 创建成功返回的计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
    */
    @SerializedName("ComputeResourceId")
    @Expose
    private String ComputeResourceId;

    /**
     * Get [已废弃，请使用 ComputeResourceId] 创建成功返回的计算资源 ID；与 ComputeResourceId 双写同值 
     * @return ResourceId [已废弃，请使用 ComputeResourceId] 创建成功返回的计算资源 ID；与 ComputeResourceId 双写同值
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set [已废弃，请使用 ComputeResourceId] 创建成功返回的计算资源 ID；与 ComputeResourceId 双写同值
     * @param ResourceId [已废弃，请使用 ComputeResourceId] 创建成功返回的计算资源 ID；与 ComputeResourceId 双写同值
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get 创建成功返回的计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值 
     * @return ComputeResourceId 创建成功返回的计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     */
    public String getComputeResourceId() {
        return this.ComputeResourceId;
    }

    /**
     * Set 创建成功返回的计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     * @param ComputeResourceId 创建成功返回的计算资源 ID（规范命名，替代已废弃的 ResourceId）；与 ResourceId 双写同值
     */
    public void setComputeResourceId(String ComputeResourceId) {
        this.ComputeResourceId = ComputeResourceId;
    }

    public CreateComputeRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateComputeRsp(CreateComputeRsp source) {
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ComputeResourceId != null) {
            this.ComputeResourceId = new String(source.ComputeResourceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ComputeResourceId", this.ComputeResourceId);

    }
}

