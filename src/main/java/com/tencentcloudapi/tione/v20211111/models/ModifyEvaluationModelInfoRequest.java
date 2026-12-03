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

public class ModifyEvaluationModelInfoRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 按供应商维度编辑时填写；与 ModelInfo 必须且只能填写一个
    */
    @SerializedName("Supplier")
    @Expose
    private Supplier Supplier;

    /**
    * 单独编辑模型时填写；与 Supplier 必须且只能填写一个
    */
    @SerializedName("ModelInfo")
    @Expose
    private EvalModelInfo ModelInfo;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 按供应商维度编辑时填写；与 ModelInfo 必须且只能填写一个 
     * @return Supplier 按供应商维度编辑时填写；与 ModelInfo 必须且只能填写一个
     */
    public Supplier getSupplier() {
        return this.Supplier;
    }

    /**
     * Set 按供应商维度编辑时填写；与 ModelInfo 必须且只能填写一个
     * @param Supplier 按供应商维度编辑时填写；与 ModelInfo 必须且只能填写一个
     */
    public void setSupplier(Supplier Supplier) {
        this.Supplier = Supplier;
    }

    /**
     * Get 单独编辑模型时填写；与 Supplier 必须且只能填写一个 
     * @return ModelInfo 单独编辑模型时填写；与 Supplier 必须且只能填写一个
     */
    public EvalModelInfo getModelInfo() {
        return this.ModelInfo;
    }

    /**
     * Set 单独编辑模型时填写；与 Supplier 必须且只能填写一个
     * @param ModelInfo 单独编辑模型时填写；与 Supplier 必须且只能填写一个
     */
    public void setModelInfo(EvalModelInfo ModelInfo) {
        this.ModelInfo = ModelInfo;
    }

    public ModifyEvaluationModelInfoRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyEvaluationModelInfoRequest(ModifyEvaluationModelInfoRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Supplier != null) {
            this.Supplier = new Supplier(source.Supplier);
        }
        if (source.ModelInfo != null) {
            this.ModelInfo = new EvalModelInfo(source.ModelInfo);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamObj(map, prefix + "Supplier.", this.Supplier);
        this.setParamObj(map, prefix + "ModelInfo.", this.ModelInfo);

    }
}

