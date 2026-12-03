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

public class BaselineComparisonModelSummary extends AbstractModel {

    /**
    * 模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 该模型身份下的可对比基线，按更新时间降序、基线ID升序
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Baselines")
    @Expose
    private BaselineComparisonBrief [] Baselines;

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
     * Get 该模型身份下的可对比基线，按更新时间降序、基线ID升序
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Baselines 该模型身份下的可对比基线，按更新时间降序、基线ID升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public BaselineComparisonBrief [] getBaselines() {
        return this.Baselines;
    }

    /**
     * Set 该模型身份下的可对比基线，按更新时间降序、基线ID升序
注意：此字段可能返回 null，表示取不到有效值。
     * @param Baselines 该模型身份下的可对比基线，按更新时间降序、基线ID升序
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBaselines(BaselineComparisonBrief [] Baselines) {
        this.Baselines = Baselines;
    }

    public BaselineComparisonModelSummary() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BaselineComparisonModelSummary(BaselineComparisonModelSummary source) {
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.Baselines != null) {
            this.Baselines = new BaselineComparisonBrief[source.Baselines.length];
            for (int i = 0; i < source.Baselines.length; i++) {
                this.Baselines[i] = new BaselineComparisonBrief(source.Baselines[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArrayObj(map, prefix + "Baselines.", this.Baselines);

    }
}

