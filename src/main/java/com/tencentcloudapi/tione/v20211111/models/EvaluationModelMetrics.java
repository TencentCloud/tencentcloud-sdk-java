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

public class EvaluationModelMetrics extends AbstractModel {

    /**
    * 评测任务相关的评测指标
    */
    @SerializedName("ModelMetrics")
    @Expose
    private ModelMetrics [] ModelMetrics;

    /**
     * Get 评测任务相关的评测指标 
     * @return ModelMetrics 评测任务相关的评测指标
     */
    public ModelMetrics [] getModelMetrics() {
        return this.ModelMetrics;
    }

    /**
     * Set 评测任务相关的评测指标
     * @param ModelMetrics 评测任务相关的评测指标
     */
    public void setModelMetrics(ModelMetrics [] ModelMetrics) {
        this.ModelMetrics = ModelMetrics;
    }

    public EvaluationModelMetrics() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationModelMetrics(EvaluationModelMetrics source) {
        if (source.ModelMetrics != null) {
            this.ModelMetrics = new ModelMetrics[source.ModelMetrics.length];
            for (int i = 0; i < source.ModelMetrics.length; i++) {
                this.ModelMetrics[i] = new ModelMetrics(source.ModelMetrics[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ModelMetrics.", this.ModelMetrics);

    }
}

