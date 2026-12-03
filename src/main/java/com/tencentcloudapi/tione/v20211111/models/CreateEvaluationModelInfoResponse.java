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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateEvaluationModelInfoResponse extends AbstractModel {

    /**
    * 新建的供应商 ID
    */
    @SerializedName("SupplierId")
    @Expose
    private String SupplierId;

    /**
    * 新建的模型 ID 列表，顺序与请求的 ModelInfoList 一致
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelInfoIds")
    @Expose
    private String [] ModelInfoIds;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 新建的供应商 ID 
     * @return SupplierId 新建的供应商 ID
     */
    public String getSupplierId() {
        return this.SupplierId;
    }

    /**
     * Set 新建的供应商 ID
     * @param SupplierId 新建的供应商 ID
     */
    public void setSupplierId(String SupplierId) {
        this.SupplierId = SupplierId;
    }

    /**
     * Get 新建的模型 ID 列表，顺序与请求的 ModelInfoList 一致
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelInfoIds 新建的模型 ID 列表，顺序与请求的 ModelInfoList 一致
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getModelInfoIds() {
        return this.ModelInfoIds;
    }

    /**
     * Set 新建的模型 ID 列表，顺序与请求的 ModelInfoList 一致
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelInfoIds 新建的模型 ID 列表，顺序与请求的 ModelInfoList 一致
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelInfoIds(String [] ModelInfoIds) {
        this.ModelInfoIds = ModelInfoIds;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public CreateEvaluationModelInfoResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateEvaluationModelInfoResponse(CreateEvaluationModelInfoResponse source) {
        if (source.SupplierId != null) {
            this.SupplierId = new String(source.SupplierId);
        }
        if (source.ModelInfoIds != null) {
            this.ModelInfoIds = new String[source.ModelInfoIds.length];
            for (int i = 0; i < source.ModelInfoIds.length; i++) {
                this.ModelInfoIds[i] = new String(source.ModelInfoIds[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SupplierId", this.SupplierId);
        this.setParamArraySimple(map, prefix + "ModelInfoIds.", this.ModelInfoIds);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

