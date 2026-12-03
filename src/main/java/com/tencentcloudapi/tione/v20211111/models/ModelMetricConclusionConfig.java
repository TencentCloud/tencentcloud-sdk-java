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

public class ModelMetricConclusionConfig extends AbstractModel {

    /**
    * 模型名称
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * 该模型下的压测配置结论
    */
    @SerializedName("ModelPerfConfigList")
    @Expose
    private ModelPerfConfig [] ModelPerfConfigList;

    /**
     * Get 模型名称 
     * @return ModelName 模型名称
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set 模型名称
     * @param ModelName 模型名称
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get 该模型下的压测配置结论 
     * @return ModelPerfConfigList 该模型下的压测配置结论
     */
    public ModelPerfConfig [] getModelPerfConfigList() {
        return this.ModelPerfConfigList;
    }

    /**
     * Set 该模型下的压测配置结论
     * @param ModelPerfConfigList 该模型下的压测配置结论
     */
    public void setModelPerfConfigList(ModelPerfConfig [] ModelPerfConfigList) {
        this.ModelPerfConfigList = ModelPerfConfigList;
    }

    public ModelMetricConclusionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelMetricConclusionConfig(ModelMetricConclusionConfig source) {
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.ModelPerfConfigList != null) {
            this.ModelPerfConfigList = new ModelPerfConfig[source.ModelPerfConfigList.length];
            for (int i = 0; i < source.ModelPerfConfigList.length; i++) {
                this.ModelPerfConfigList[i] = new ModelPerfConfig(source.ModelPerfConfigList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamArrayObj(map, prefix + "ModelPerfConfigList.", this.ModelPerfConfigList);

    }
}

