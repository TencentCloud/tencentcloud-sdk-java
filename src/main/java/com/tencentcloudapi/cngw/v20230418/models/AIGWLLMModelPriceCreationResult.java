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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWLLMModelPriceCreationResult extends AbstractModel {

    /**
    * <p>创建模型单价配置是否成功</p><p>枚举值：</p><ul><li>true： 创建成功</li><li>false： 创建失败</li></ul>
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * <p>模型单价Id</p>
    */
    @SerializedName("ModelPriceId")
    @Expose
    private String ModelPriceId;

    /**
     * Get <p>创建模型单价配置是否成功</p><p>枚举值：</p><ul><li>true： 创建成功</li><li>false： 创建失败</li></ul> 
     * @return Success <p>创建模型单价配置是否成功</p><p>枚举值：</p><ul><li>true： 创建成功</li><li>false： 创建失败</li></ul>
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set <p>创建模型单价配置是否成功</p><p>枚举值：</p><ul><li>true： 创建成功</li><li>false： 创建失败</li></ul>
     * @param Success <p>创建模型单价配置是否成功</p><p>枚举值：</p><ul><li>true： 创建成功</li><li>false： 创建失败</li></ul>
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get <p>模型单价Id</p> 
     * @return ModelPriceId <p>模型单价Id</p>
     */
    public String getModelPriceId() {
        return this.ModelPriceId;
    }

    /**
     * Set <p>模型单价Id</p>
     * @param ModelPriceId <p>模型单价Id</p>
     */
    public void setModelPriceId(String ModelPriceId) {
        this.ModelPriceId = ModelPriceId;
    }

    public AIGWLLMModelPriceCreationResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMModelPriceCreationResult(AIGWLLMModelPriceCreationResult source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.ModelPriceId != null) {
            this.ModelPriceId = new String(source.ModelPriceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "ModelPriceId", this.ModelPriceId);

    }
}

