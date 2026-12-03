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

public class ModifyPerformanceEvaluationRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * <p>压测配置</p>
    */
    @SerializedName("PerformanceEvaluation")
    @Expose
    private PerformanceEvaluation PerformanceEvaluation;

    /**
    * <p>接口修改内容</p>
    */
    @SerializedName("ModificationField")
    @Expose
    private PerformanceEvaluation ModificationField;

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
     * Get <p>压测配置</p> 
     * @return PerformanceEvaluation <p>压测配置</p>
     */
    public PerformanceEvaluation getPerformanceEvaluation() {
        return this.PerformanceEvaluation;
    }

    /**
     * Set <p>压测配置</p>
     * @param PerformanceEvaluation <p>压测配置</p>
     */
    public void setPerformanceEvaluation(PerformanceEvaluation PerformanceEvaluation) {
        this.PerformanceEvaluation = PerformanceEvaluation;
    }

    /**
     * Get <p>接口修改内容</p> 
     * @return ModificationField <p>接口修改内容</p>
     */
    public PerformanceEvaluation getModificationField() {
        return this.ModificationField;
    }

    /**
     * Set <p>接口修改内容</p>
     * @param ModificationField <p>接口修改内容</p>
     */
    public void setModificationField(PerformanceEvaluation ModificationField) {
        this.ModificationField = ModificationField;
    }

    public ModifyPerformanceEvaluationRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPerformanceEvaluationRequest(ModifyPerformanceEvaluationRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.PerformanceEvaluation != null) {
            this.PerformanceEvaluation = new PerformanceEvaluation(source.PerformanceEvaluation);
        }
        if (source.ModificationField != null) {
            this.ModificationField = new PerformanceEvaluation(source.ModificationField);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamObj(map, prefix + "PerformanceEvaluation.", this.PerformanceEvaluation);
        this.setParamObj(map, prefix + "ModificationField.", this.ModificationField);

    }
}

