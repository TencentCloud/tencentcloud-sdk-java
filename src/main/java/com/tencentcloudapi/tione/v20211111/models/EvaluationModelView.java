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

public class EvaluationModelView extends AbstractModel {

    /**
    * 模型配置
    */
    @SerializedName("ModelInfo")
    @Expose
    private EvalModelInfo ModelInfo;

    /**
    * 该模型所属供应商的非敏感摘要
    */
    @SerializedName("Supplier")
    @Expose
    private EvaluationModelSupplierBrief Supplier;

    /**
     * Get 模型配置 
     * @return ModelInfo 模型配置
     */
    public EvalModelInfo getModelInfo() {
        return this.ModelInfo;
    }

    /**
     * Set 模型配置
     * @param ModelInfo 模型配置
     */
    public void setModelInfo(EvalModelInfo ModelInfo) {
        this.ModelInfo = ModelInfo;
    }

    /**
     * Get 该模型所属供应商的非敏感摘要 
     * @return Supplier 该模型所属供应商的非敏感摘要
     */
    public EvaluationModelSupplierBrief getSupplier() {
        return this.Supplier;
    }

    /**
     * Set 该模型所属供应商的非敏感摘要
     * @param Supplier 该模型所属供应商的非敏感摘要
     */
    public void setSupplier(EvaluationModelSupplierBrief Supplier) {
        this.Supplier = Supplier;
    }

    public EvaluationModelView() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationModelView(EvaluationModelView source) {
        if (source.ModelInfo != null) {
            this.ModelInfo = new EvalModelInfo(source.ModelInfo);
        }
        if (source.Supplier != null) {
            this.Supplier = new EvaluationModelSupplierBrief(source.Supplier);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ModelInfo.", this.ModelInfo);
        this.setParamObj(map, prefix + "Supplier.", this.Supplier);

    }
}

