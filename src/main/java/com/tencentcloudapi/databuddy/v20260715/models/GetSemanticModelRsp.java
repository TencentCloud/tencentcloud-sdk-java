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

public class GetSemanticModelRsp extends AbstractModel {

    /**
    * 语义模型详情
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Model")
    @Expose
    private SemanticModelVO Model;

    /**
     * Get 语义模型详情
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Model 语义模型详情
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SemanticModelVO getModel() {
        return this.Model;
    }

    /**
     * Set 语义模型详情
注意：此字段可能返回 null，表示取不到有效值。
     * @param Model 语义模型详情
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModel(SemanticModelVO Model) {
        this.Model = Model;
    }

    public GetSemanticModelRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetSemanticModelRsp(GetSemanticModelRsp source) {
        if (source.Model != null) {
            this.Model = new SemanticModelVO(source.Model);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);

    }
}

