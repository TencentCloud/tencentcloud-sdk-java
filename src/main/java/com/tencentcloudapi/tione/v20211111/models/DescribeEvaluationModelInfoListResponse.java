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

public class DescribeEvaluationModelInfoListResponse extends AbstractModel {

    /**
    * BY_SUPPLIER 模式按供应商计数，BY_MODEL 模式按模型记录计数
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 供应商视图；仅在 BY_SUPPLIER 模式返回；AuthorizationHTTPHeader.Value 永不返回
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SupplierList")
    @Expose
    private Supplier [] SupplierList;

    /**
    * 模型视图；仅在 BY_MODEL 模式返回
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelList")
    @Expose
    private EvaluationModelView [] ModelList;

    /**
    * 当前项目历史录入过的卡型候选，不是固定枚举
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GPUTypeHistoryList")
    @Expose
    private String [] GPUTypeHistoryList;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get BY_SUPPLIER 模式按供应商计数，BY_MODEL 模式按模型记录计数 
     * @return TotalCount BY_SUPPLIER 模式按供应商计数，BY_MODEL 模式按模型记录计数
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set BY_SUPPLIER 模式按供应商计数，BY_MODEL 模式按模型记录计数
     * @param TotalCount BY_SUPPLIER 模式按供应商计数，BY_MODEL 模式按模型记录计数
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 供应商视图；仅在 BY_SUPPLIER 模式返回；AuthorizationHTTPHeader.Value 永不返回
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SupplierList 供应商视图；仅在 BY_SUPPLIER 模式返回；AuthorizationHTTPHeader.Value 永不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Supplier [] getSupplierList() {
        return this.SupplierList;
    }

    /**
     * Set 供应商视图；仅在 BY_SUPPLIER 模式返回；AuthorizationHTTPHeader.Value 永不返回
注意：此字段可能返回 null，表示取不到有效值。
     * @param SupplierList 供应商视图；仅在 BY_SUPPLIER 模式返回；AuthorizationHTTPHeader.Value 永不返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSupplierList(Supplier [] SupplierList) {
        this.SupplierList = SupplierList;
    }

    /**
     * Get 模型视图；仅在 BY_MODEL 模式返回
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelList 模型视图；仅在 BY_MODEL 模式返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public EvaluationModelView [] getModelList() {
        return this.ModelList;
    }

    /**
     * Set 模型视图；仅在 BY_MODEL 模式返回
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelList 模型视图；仅在 BY_MODEL 模式返回
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelList(EvaluationModelView [] ModelList) {
        this.ModelList = ModelList;
    }

    /**
     * Get 当前项目历史录入过的卡型候选，不是固定枚举
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GPUTypeHistoryList 当前项目历史录入过的卡型候选，不是固定枚举
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getGPUTypeHistoryList() {
        return this.GPUTypeHistoryList;
    }

    /**
     * Set 当前项目历史录入过的卡型候选，不是固定枚举
注意：此字段可能返回 null，表示取不到有效值。
     * @param GPUTypeHistoryList 当前项目历史录入过的卡型候选，不是固定枚举
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGPUTypeHistoryList(String [] GPUTypeHistoryList) {
        this.GPUTypeHistoryList = GPUTypeHistoryList;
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

    public DescribeEvaluationModelInfoListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationModelInfoListResponse(DescribeEvaluationModelInfoListResponse source) {
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.SupplierList != null) {
            this.SupplierList = new Supplier[source.SupplierList.length];
            for (int i = 0; i < source.SupplierList.length; i++) {
                this.SupplierList[i] = new Supplier(source.SupplierList[i]);
            }
        }
        if (source.ModelList != null) {
            this.ModelList = new EvaluationModelView[source.ModelList.length];
            for (int i = 0; i < source.ModelList.length; i++) {
                this.ModelList[i] = new EvaluationModelView(source.ModelList[i]);
            }
        }
        if (source.GPUTypeHistoryList != null) {
            this.GPUTypeHistoryList = new String[source.GPUTypeHistoryList.length];
            for (int i = 0; i < source.GPUTypeHistoryList.length; i++) {
                this.GPUTypeHistoryList[i] = new String(source.GPUTypeHistoryList[i]);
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
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamArrayObj(map, prefix + "SupplierList.", this.SupplierList);
        this.setParamArrayObj(map, prefix + "ModelList.", this.ModelList);
        this.setParamArraySimple(map, prefix + "GPUTypeHistoryList.", this.GPUTypeHistoryList);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}

