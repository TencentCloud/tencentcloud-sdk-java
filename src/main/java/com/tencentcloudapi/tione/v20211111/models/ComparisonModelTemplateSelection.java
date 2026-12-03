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

public class ComparisonModelTemplateSelection extends AbstractModel {

    /**
    * 模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 显式选择；空列表表示该模型明确不选择任何模板
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EvaluationTemplateIds")
    @Expose
    private String [] EvaluationTemplateIds;

    /**
     * Get 模型身份 
     * @return Model 模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 模型身份
     * @param Model 模型身份
     */
    public void setModel(ComparisonModelIdentity Model) {
        this.Model = Model;
    }

    /**
     * Get 显式选择；空列表表示该模型明确不选择任何模板
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EvaluationTemplateIds 显式选择；空列表表示该模型明确不选择任何模板
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String [] getEvaluationTemplateIds() {
        return this.EvaluationTemplateIds;
    }

    /**
     * Set 显式选择；空列表表示该模型明确不选择任何模板
注意：此字段可能返回 null，表示取不到有效值。
     * @param EvaluationTemplateIds 显式选择；空列表表示该模型明确不选择任何模板
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEvaluationTemplateIds(String [] EvaluationTemplateIds) {
        this.EvaluationTemplateIds = EvaluationTemplateIds;
    }

    public ComparisonModelTemplateSelection() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonModelTemplateSelection(ComparisonModelTemplateSelection source) {
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.EvaluationTemplateIds != null) {
            this.EvaluationTemplateIds = new String[source.EvaluationTemplateIds.length];
            for (int i = 0; i < source.EvaluationTemplateIds.length; i++) {
                this.EvaluationTemplateIds[i] = new String(source.EvaluationTemplateIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArraySimple(map, prefix + "EvaluationTemplateIds.", this.EvaluationTemplateIds);

    }
}

